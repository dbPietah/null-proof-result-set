package io.github.dpbietah.nullproofresultset;

import java.io.InputStream;
import java.io.Reader;
import java.lang.Integer;
import java.lang.Object;
import java.lang.String;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
class NullProofResultset {
  /**
   * @see ResultSet#getBytes(int)
   */
  @Nullable
  public static byte[] getBytes(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final byte[] value = resultSet.getBytes(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getBytes(int)
   */
  @Nullable
  public static byte[] getBytes(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final byte[] value = resultSet.getBytes(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getBytes(int)
   */
  public static byte[] requireBytes(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final byte[] value = resultSet.getBytes(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getBytes(int)
   */
  public static byte[] requireBytes(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final byte[] value = resultSet.getBytes(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getObject(int)
   */
  @Nullable
  public static Object getObject(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final Object value = resultSet.getObject(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getObject(int)
   */
  @Nullable
  public static Object getObject(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final Object value = resultSet.getObject(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getObject(int)
   */
  public static Object requireObject(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final Object value = resultSet.getObject(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getObject(int)
   */
  public static Object requireObject(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final Object value = resultSet.getObject(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getTime(int)
   */
  @Nullable
  public static Time getTime(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final Time value = resultSet.getTime(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getTime(int)
   */
  @Nullable
  public static Time getTime(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final Time value = resultSet.getTime(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getTime(int)
   */
  public static Time requireTime(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final Time value = resultSet.getTime(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getTime(int)
   */
  public static Time requireTime(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final Time value = resultSet.getTime(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getDate(int)
   */
  @Nullable
  public static Date getDate(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final Date value = resultSet.getDate(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getDate(int)
   */
  @Nullable
  public static Date getDate(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final Date value = resultSet.getDate(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getDate(int)
   */
  public static Date requireDate(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final Date value = resultSet.getDate(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getDate(int)
   */
  public static Date requireDate(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final Date value = resultSet.getDate(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getString(int)
   */
  @Nullable
  public static String getString(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final String value = resultSet.getString(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getString(int)
   */
  @Nullable
  public static String getString(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final String value = resultSet.getString(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getString(int)
   */
  public static String requireString(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final String value = resultSet.getString(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getString(int)
   */
  public static String requireString(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final String value = resultSet.getString(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getTimestamp(int)
   */
  @Nullable
  public static Timestamp getTimestamp(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final Timestamp value = resultSet.getTimestamp(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getTimestamp(int)
   */
  @Nullable
  public static Timestamp getTimestamp(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final Timestamp value = resultSet.getTimestamp(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getTimestamp(int)
   */
  public static Timestamp requireTimestamp(final ResultSet resultSet, final String columnName)
      throws SQLException {
    final Timestamp value = resultSet.getTimestamp(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getTimestamp(int)
   */
  public static Timestamp requireTimestamp(final ResultSet resultSet, final Integer columnIndex)
      throws SQLException {
    final Timestamp value = resultSet.getTimestamp(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getInt(int)
   */
  @Nullable
  public static int getInt(final ResultSet resultSet, final String columnName) throws SQLException {
    final int value = resultSet.getInt(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getInt(int)
   */
  @Nullable
  public static int getInt(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final int value = resultSet.getInt(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getInt(int)
   */
  public static int requireInt(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final int value = resultSet.getInt(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getInt(int)
   */
  public static int requireInt(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final int value = resultSet.getInt(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getAsciiStream(int)
   */
  @Nullable
  public static InputStream getAsciiStream(final ResultSet resultSet, final String columnName)
      throws SQLException {
    final InputStream value = resultSet.getAsciiStream(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getAsciiStream(int)
   */
  @Nullable
  public static InputStream getAsciiStream(final ResultSet resultSet, final Integer columnIndex)
      throws SQLException {
    final InputStream value = resultSet.getAsciiStream(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getAsciiStream(int)
   */
  public static InputStream requireAsciiStream(final ResultSet resultSet, final Integer columnIndex)
      throws SQLException {
    final InputStream value = resultSet.getAsciiStream(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getAsciiStream(int)
   */
  public static InputStream requireAsciiStream(final ResultSet resultSet, final String columnName)
      throws SQLException {
    final InputStream value = resultSet.getAsciiStream(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getBinaryStream(int)
   */
  @Nullable
  public static InputStream getBinaryStream(final ResultSet resultSet, final Integer columnIndex)
      throws SQLException {
    final InputStream value = resultSet.getBinaryStream(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getBinaryStream(int)
   */
  @Nullable
  public static InputStream getBinaryStream(final ResultSet resultSet, final String columnName)
      throws SQLException {
    final InputStream value = resultSet.getBinaryStream(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getBinaryStream(int)
   */
  public static InputStream requireBinaryStream(final ResultSet resultSet, final String columnName)
      throws SQLException {
    final InputStream value = resultSet.getBinaryStream(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getBinaryStream(int)
   */
  public static InputStream requireBinaryStream(final ResultSet resultSet,
      final Integer columnIndex) throws SQLException {
    final InputStream value = resultSet.getBinaryStream(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getCharacterStream(int)
   */
  @Nullable
  public static Reader getCharacterStream(final ResultSet resultSet, final Integer columnIndex)
      throws SQLException {
    final Reader value = resultSet.getCharacterStream(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getCharacterStream(int)
   */
  @Nullable
  public static Reader getCharacterStream(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final Reader value = resultSet.getCharacterStream(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getCharacterStream(int)
   */
  public static Reader requireCharacterStream(final ResultSet resultSet, final String columnName)
      throws SQLException {
    final Reader value = resultSet.getCharacterStream(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getCharacterStream(int)
   */
  public static Reader requireCharacterStream(final ResultSet resultSet, final Integer columnIndex)
      throws SQLException {
    final Reader value = resultSet.getCharacterStream(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getDouble(int)
   */
  @Nullable
  public static double getDouble(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final double value = resultSet.getDouble(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getDouble(int)
   */
  @Nullable
  public static double getDouble(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final double value = resultSet.getDouble(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getDouble(int)
   */
  public static double requireDouble(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final double value = resultSet.getDouble(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getDouble(int)
   */
  public static double requireDouble(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final double value = resultSet.getDouble(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getUnicodeStream(int)
   */
  @Nullable
  public static InputStream getUnicodeStream(final ResultSet resultSet, final Integer columnIndex)
      throws SQLException {
    final InputStream value = resultSet.getUnicodeStream(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getUnicodeStream(int)
   */
  @Nullable
  public static InputStream getUnicodeStream(final ResultSet resultSet, final String columnName)
      throws SQLException {
    final InputStream value = resultSet.getUnicodeStream(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getUnicodeStream(int)
   */
  public static InputStream requireUnicodeStream(final ResultSet resultSet, final String columnName)
      throws SQLException {
    final InputStream value = resultSet.getUnicodeStream(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getUnicodeStream(int)
   */
  public static InputStream requireUnicodeStream(final ResultSet resultSet,
      final Integer columnIndex) throws SQLException {
    final InputStream value = resultSet.getUnicodeStream(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getBoolean(int)
   */
  @Nullable
  public static boolean getBoolean(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final boolean value = resultSet.getBoolean(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getBoolean(int)
   */
  @Nullable
  public static boolean getBoolean(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final boolean value = resultSet.getBoolean(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getBoolean(int)
   */
  public static boolean requireBoolean(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final boolean value = resultSet.getBoolean(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getBoolean(int)
   */
  public static boolean requireBoolean(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final boolean value = resultSet.getBoolean(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getByte(int)
   */
  @Nullable
  public static byte getByte(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final byte value = resultSet.getByte(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getByte(int)
   */
  @Nullable
  public static byte getByte(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final byte value = resultSet.getByte(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getByte(int)
   */
  public static byte requireByte(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final byte value = resultSet.getByte(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getByte(int)
   */
  public static byte requireByte(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final byte value = resultSet.getByte(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getFloat(int)
   */
  @Nullable
  public static float getFloat(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final float value = resultSet.getFloat(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getFloat(int)
   */
  @Nullable
  public static float getFloat(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final float value = resultSet.getFloat(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getFloat(int)
   */
  public static float requireFloat(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final float value = resultSet.getFloat(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getFloat(int)
   */
  public static float requireFloat(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final float value = resultSet.getFloat(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getBigDecimal(int)
   */
  @Nullable
  public static BigDecimal getBigDecimal(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final BigDecimal value = resultSet.getBigDecimal(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getBigDecimal(int)
   */
  @Nullable
  public static BigDecimal getBigDecimal(final ResultSet resultSet, final Integer columnIndex)
      throws SQLException {
    final BigDecimal value = resultSet.getBigDecimal(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getBigDecimal(int)
   */
  public static BigDecimal requireBigDecimal(final ResultSet resultSet, final String columnName)
      throws SQLException {
    final BigDecimal value = resultSet.getBigDecimal(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getBigDecimal(int)
   */
  public static BigDecimal requireBigDecimal(final ResultSet resultSet, final Integer columnIndex)
      throws SQLException {
    final BigDecimal value = resultSet.getBigDecimal(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getLong(int)
   */
  @Nullable
  public static long getLong(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final long value = resultSet.getLong(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getLong(int)
   */
  @Nullable
  public static long getLong(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final long value = resultSet.getLong(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getLong(int)
   */
  public static long requireLong(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final long value = resultSet.getLong(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getLong(int)
   */
  public static long requireLong(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final long value = resultSet.getLong(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getShort(int)
   */
  @Nullable
  public static short getShort(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final short value = resultSet.getShort(columnName);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getShort(int)
   */
  @Nullable
  public static short getShort(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final short value = resultSet.getShort(columnIndex);
    return resultSet.wasNull() ? null : value;
  }

  /**
   * @see ResultSet#getShort(int)
   */
  public static short requireShort(final ResultSet resultSet, final String columnName) throws
      SQLException {
    final short value = resultSet.getShort(columnName);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }

  /**
   * @see ResultSet#getShort(int)
   */
  public static short requireShort(final ResultSet resultSet, final Integer columnIndex) throws
      SQLException {
    final short value = resultSet.getShort(columnIndex);
    if(resultSet.wasNull()) {
        throw new NullPointerException(columnName + " returned a null value");
    }
  }
}
