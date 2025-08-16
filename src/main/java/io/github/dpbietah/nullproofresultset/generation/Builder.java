package io.github.dpbietah.nullproofresultset.generation;

import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.JavaFile;
import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.TypeSpec;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import javax.lang.model.element.Modifier;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import java.util.stream.Collectors;

import static java.util.logging.Logger.getLogger;
import static javax.lang.model.element.Modifier.PUBLIC;

public class Builder {
    private static final Logger LOGGER = getLogger(Builder.class.getName());
    public static final String PACKAGE = "io.github.dpbietah.nullproofresultset";

    private final Set<String> methodNames = Set.of(
            "getBoolean",
            "getLong",
            "getString",
            "getByte",
            "getShort",
            "getInt",
            "getFloat",
            "getDouble",
            "getBytes",
            "getDate",
            "getTime",
            "getTimestamp",
            "getAsciiStream",
            "getUnicodeStream",
            "getBinaryStream",
            "getObject",
            "getCharacterStream",
            "getBigDecimal"
    );

    public void build() throws NoSuchMethodException, IOException {
        TypeSpec.Builder ongoingClassBuilder = TypeSpec.classBuilder(ClassName.get(PACKAGE, "NullProofResultset"))
                .addModifiers(Modifier.PUBLIC, Modifier.FINAL)
                .addAnnotation(NullMarked.class);

        for (String methodName : methodNames) {
            buildGetMethods(methodName).forEach(ongoingClassBuilder::addMethod);
            buildRequireMethods(methodName).forEach(ongoingClassBuilder::addMethod);
        }
        final var file = JavaFile.builder(PACKAGE, ongoingClassBuilder.build()).build();

        file.writeTo(Path.of("target", "generated"));
    }

    private Set<MethodSpec> buildGetMethods(String methodName) throws NoSuchMethodException {
        final Method declaredMethod = ResultSet.class.getDeclaredMethod(methodName, String.class);
        final Class<?> returnType = declaredMethod.getReturnType();
        final Map<String, ? extends Class<? extends Serializable>> overloads = Map.of("columnIndex", Integer.class, "columnName", String.class);

        return overloads.entrySet().stream().map(signature -> {
            LOGGER.info("Building method " + signature);
            final String parameterName = signature.getKey();
            final Class<?> parameterClass = signature.getValue();
            return MethodSpec.methodBuilder(methodName)
                    .addModifiers(Modifier.PUBLIC, Modifier.STATIC)
                    .addAnnotation(Nullable.class)
                    .returns(returnType)
                    .addParameter(ResultSet.class, "resultSet", Modifier.FINAL)
                    .addParameter(parameterClass, parameterName, Modifier.FINAL)
                    .addException(SQLException.class)
                    .addStatement("final $T value = resultSet.$L($L)",returnType, methodName,parameterName)
                    .addStatement("return resultSet.wasNull() ? null : value")
                    .addJavadoc("@see ResultSet#$L(int)", methodName)
                    .build();
        }).collect(Collectors.toUnmodifiableSet());
    }
    private Set<MethodSpec> buildRequireMethods(String originalMethodName) throws NoSuchMethodException {
        final Method declaredMethod = ResultSet.class.getDeclaredMethod(originalMethodName, String.class);
        final Class<?> returnType = declaredMethod.getReturnType();
        final Map<String, ? extends Class<? extends Serializable>> overloads = Map.of("columnIndex", Integer.class, "columnName", String.class);
        String requireMethodName = originalMethodName.replace("get","require");
        return overloads.entrySet().stream().map(signature -> {
            LOGGER.info("Building method " + signature);
            final String parameterName = signature.getKey();
            final Class<?> parameterClass = signature.getValue();
            return MethodSpec.methodBuilder(requireMethodName)
                    .addModifiers(Modifier.PUBLIC, Modifier.STATIC)
                    .returns(returnType)
                    .addParameter(ResultSet.class, "resultSet", Modifier.FINAL)
                    .addParameter(parameterClass, parameterName, Modifier.FINAL)
                    .addException(SQLException.class)
                    .addStatement("final $T value = resultSet.$L($L)",returnType, originalMethodName,parameterName)
                    .addCode("""
                            if(resultSet.wasNull()) {
                                throw new NullPointerException(columnName + " returned a null value");
                            }
                            """)
                    .addJavadoc("@see ResultSet#$L(int)", originalMethodName)
                    .build();
        }).collect(Collectors.toUnmodifiableSet());
    }


}
