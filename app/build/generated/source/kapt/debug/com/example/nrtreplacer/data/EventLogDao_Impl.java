package com.example.nrtreplacer.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Float;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@SuppressWarnings({"unchecked", "deprecation"})
public final class EventLogDao_Impl implements EventLogDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<EventLog> __insertionAdapterOfEventLog;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<EventLog> __updateAdapterOfEventLog;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public EventLogDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfEventLog = new EntityInsertionAdapter<EventLog>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `event_log` (`id`,`timestamp`,`dayOfWeek`,`hourOfDay`,`minutesFromWake`,`type`,`predictedCp`,`keSnapshot`,`timeSinceLastDose`,`latitude`,`longitude`,`altitude`,`gpsAccuracy`,`speed`,`activityType`,`stepCount`,`devicePitch`,`deviceRoll`,`ambientLux`,`pressureHpa`,`humidityPct`,`temperatureC`,`batteryLevel`,`isCharging`,`screenBrightness`,`ringerMode`,`musicActive`,`headphoneConnected`,`networkType`,`wifiSsidHash`,`foregroundApp`,`foregroundAppCategory`,`foregroundAppUsageTime`,`paradoxReason`,`bioavailabilityScalar`,`label`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final EventLog entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTimestamp());
        statement.bindLong(3, entity.getDayOfWeek());
        statement.bindLong(4, entity.getHourOfDay());
        statement.bindLong(5, entity.getMinutesFromWake());
        final String _tmp = __converters.fromEventType(entity.getType());
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp);
        }
        statement.bindDouble(7, entity.getPredictedCp());
        statement.bindDouble(8, entity.getKeSnapshot());
        statement.bindLong(9, entity.getTimeSinceLastDose());
        if (entity.getLatitude() == null) {
          statement.bindNull(10);
        } else {
          statement.bindDouble(10, entity.getLatitude());
        }
        if (entity.getLongitude() == null) {
          statement.bindNull(11);
        } else {
          statement.bindDouble(11, entity.getLongitude());
        }
        if (entity.getAltitude() == null) {
          statement.bindNull(12);
        } else {
          statement.bindDouble(12, entity.getAltitude());
        }
        if (entity.getGpsAccuracy() == null) {
          statement.bindNull(13);
        } else {
          statement.bindDouble(13, entity.getGpsAccuracy());
        }
        if (entity.getSpeed() == null) {
          statement.bindNull(14);
        } else {
          statement.bindDouble(14, entity.getSpeed());
        }
        statement.bindLong(15, entity.getActivityType());
        statement.bindLong(16, entity.getStepCount());
        if (entity.getDevicePitch() == null) {
          statement.bindNull(17);
        } else {
          statement.bindDouble(17, entity.getDevicePitch());
        }
        if (entity.getDeviceRoll() == null) {
          statement.bindNull(18);
        } else {
          statement.bindDouble(18, entity.getDeviceRoll());
        }
        if (entity.getAmbientLux() == null) {
          statement.bindNull(19);
        } else {
          statement.bindDouble(19, entity.getAmbientLux());
        }
        if (entity.getPressureHpa() == null) {
          statement.bindNull(20);
        } else {
          statement.bindDouble(20, entity.getPressureHpa());
        }
        if (entity.getHumidityPct() == null) {
          statement.bindNull(21);
        } else {
          statement.bindDouble(21, entity.getHumidityPct());
        }
        if (entity.getTemperatureC() == null) {
          statement.bindNull(22);
        } else {
          statement.bindDouble(22, entity.getTemperatureC());
        }
        statement.bindLong(23, entity.getBatteryLevel());
        final int _tmp_1 = entity.isCharging() ? 1 : 0;
        statement.bindLong(24, _tmp_1);
        statement.bindLong(25, entity.getScreenBrightness());
        if (entity.getRingerMode() == null) {
          statement.bindNull(26);
        } else {
          statement.bindString(26, entity.getRingerMode());
        }
        final int _tmp_2 = entity.getMusicActive() ? 1 : 0;
        statement.bindLong(27, _tmp_2);
        final int _tmp_3 = entity.getHeadphoneConnected() ? 1 : 0;
        statement.bindLong(28, _tmp_3);
        if (entity.getNetworkType() == null) {
          statement.bindNull(29);
        } else {
          statement.bindString(29, entity.getNetworkType());
        }
        statement.bindLong(30, entity.getWifiSsidHash());
        if (entity.getForegroundApp() == null) {
          statement.bindNull(31);
        } else {
          statement.bindString(31, entity.getForegroundApp());
        }
        if (entity.getForegroundAppCategory() == null) {
          statement.bindNull(32);
        } else {
          statement.bindString(32, entity.getForegroundAppCategory());
        }
        if (entity.getForegroundAppUsageTime() == null) {
          statement.bindNull(33);
        } else {
          statement.bindLong(33, entity.getForegroundAppUsageTime());
        }
        final String _tmp_4 = __converters.fromParadoxReason(entity.getParadoxReason());
        if (_tmp_4 == null) {
          statement.bindNull(34);
        } else {
          statement.bindString(34, _tmp_4);
        }
        statement.bindDouble(35, entity.getBioavailabilityScalar());
        if (entity.getLabel() == null) {
          statement.bindNull(36);
        } else {
          statement.bindString(36, entity.getLabel());
        }
      }
    };
    this.__updateAdapterOfEventLog = new EntityDeletionOrUpdateAdapter<EventLog>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `event_log` SET `id` = ?,`timestamp` = ?,`dayOfWeek` = ?,`hourOfDay` = ?,`minutesFromWake` = ?,`type` = ?,`predictedCp` = ?,`keSnapshot` = ?,`timeSinceLastDose` = ?,`latitude` = ?,`longitude` = ?,`altitude` = ?,`gpsAccuracy` = ?,`speed` = ?,`activityType` = ?,`stepCount` = ?,`devicePitch` = ?,`deviceRoll` = ?,`ambientLux` = ?,`pressureHpa` = ?,`humidityPct` = ?,`temperatureC` = ?,`batteryLevel` = ?,`isCharging` = ?,`screenBrightness` = ?,`ringerMode` = ?,`musicActive` = ?,`headphoneConnected` = ?,`networkType` = ?,`wifiSsidHash` = ?,`foregroundApp` = ?,`foregroundAppCategory` = ?,`foregroundAppUsageTime` = ?,`paradoxReason` = ?,`bioavailabilityScalar` = ?,`label` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final EventLog entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTimestamp());
        statement.bindLong(3, entity.getDayOfWeek());
        statement.bindLong(4, entity.getHourOfDay());
        statement.bindLong(5, entity.getMinutesFromWake());
        final String _tmp = __converters.fromEventType(entity.getType());
        if (_tmp == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, _tmp);
        }
        statement.bindDouble(7, entity.getPredictedCp());
        statement.bindDouble(8, entity.getKeSnapshot());
        statement.bindLong(9, entity.getTimeSinceLastDose());
        if (entity.getLatitude() == null) {
          statement.bindNull(10);
        } else {
          statement.bindDouble(10, entity.getLatitude());
        }
        if (entity.getLongitude() == null) {
          statement.bindNull(11);
        } else {
          statement.bindDouble(11, entity.getLongitude());
        }
        if (entity.getAltitude() == null) {
          statement.bindNull(12);
        } else {
          statement.bindDouble(12, entity.getAltitude());
        }
        if (entity.getGpsAccuracy() == null) {
          statement.bindNull(13);
        } else {
          statement.bindDouble(13, entity.getGpsAccuracy());
        }
        if (entity.getSpeed() == null) {
          statement.bindNull(14);
        } else {
          statement.bindDouble(14, entity.getSpeed());
        }
        statement.bindLong(15, entity.getActivityType());
        statement.bindLong(16, entity.getStepCount());
        if (entity.getDevicePitch() == null) {
          statement.bindNull(17);
        } else {
          statement.bindDouble(17, entity.getDevicePitch());
        }
        if (entity.getDeviceRoll() == null) {
          statement.bindNull(18);
        } else {
          statement.bindDouble(18, entity.getDeviceRoll());
        }
        if (entity.getAmbientLux() == null) {
          statement.bindNull(19);
        } else {
          statement.bindDouble(19, entity.getAmbientLux());
        }
        if (entity.getPressureHpa() == null) {
          statement.bindNull(20);
        } else {
          statement.bindDouble(20, entity.getPressureHpa());
        }
        if (entity.getHumidityPct() == null) {
          statement.bindNull(21);
        } else {
          statement.bindDouble(21, entity.getHumidityPct());
        }
        if (entity.getTemperatureC() == null) {
          statement.bindNull(22);
        } else {
          statement.bindDouble(22, entity.getTemperatureC());
        }
        statement.bindLong(23, entity.getBatteryLevel());
        final int _tmp_1 = entity.isCharging() ? 1 : 0;
        statement.bindLong(24, _tmp_1);
        statement.bindLong(25, entity.getScreenBrightness());
        if (entity.getRingerMode() == null) {
          statement.bindNull(26);
        } else {
          statement.bindString(26, entity.getRingerMode());
        }
        final int _tmp_2 = entity.getMusicActive() ? 1 : 0;
        statement.bindLong(27, _tmp_2);
        final int _tmp_3 = entity.getHeadphoneConnected() ? 1 : 0;
        statement.bindLong(28, _tmp_3);
        if (entity.getNetworkType() == null) {
          statement.bindNull(29);
        } else {
          statement.bindString(29, entity.getNetworkType());
        }
        statement.bindLong(30, entity.getWifiSsidHash());
        if (entity.getForegroundApp() == null) {
          statement.bindNull(31);
        } else {
          statement.bindString(31, entity.getForegroundApp());
        }
        if (entity.getForegroundAppCategory() == null) {
          statement.bindNull(32);
        } else {
          statement.bindString(32, entity.getForegroundAppCategory());
        }
        if (entity.getForegroundAppUsageTime() == null) {
          statement.bindNull(33);
        } else {
          statement.bindLong(33, entity.getForegroundAppUsageTime());
        }
        final String _tmp_4 = __converters.fromParadoxReason(entity.getParadoxReason());
        if (_tmp_4 == null) {
          statement.bindNull(34);
        } else {
          statement.bindString(34, _tmp_4);
        }
        statement.bindDouble(35, entity.getBioavailabilityScalar());
        if (entity.getLabel() == null) {
          statement.bindNull(36);
        } else {
          statement.bindString(36, entity.getLabel());
        }
        statement.bindLong(37, entity.getId());
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM event_log";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final EventLog event, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfEventLog.insert(event);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final EventLog event, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfEventLog.handle(event);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateAll(final List<EventLog> events,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfEventLog.handleMultiple(events);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAll.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfClearAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<EventLog>> getAllEvents() {
    final String _sql = "SELECT * FROM event_log ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"event_log"}, new Callable<List<EventLog>>() {
      @Override
      @NonNull
      public List<EventLog> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfDayOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "dayOfWeek");
          final int _cursorIndexOfHourOfDay = CursorUtil.getColumnIndexOrThrow(_cursor, "hourOfDay");
          final int _cursorIndexOfMinutesFromWake = CursorUtil.getColumnIndexOrThrow(_cursor, "minutesFromWake");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfPredictedCp = CursorUtil.getColumnIndexOrThrow(_cursor, "predictedCp");
          final int _cursorIndexOfKeSnapshot = CursorUtil.getColumnIndexOrThrow(_cursor, "keSnapshot");
          final int _cursorIndexOfTimeSinceLastDose = CursorUtil.getColumnIndexOrThrow(_cursor, "timeSinceLastDose");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfAltitude = CursorUtil.getColumnIndexOrThrow(_cursor, "altitude");
          final int _cursorIndexOfGpsAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "gpsAccuracy");
          final int _cursorIndexOfSpeed = CursorUtil.getColumnIndexOrThrow(_cursor, "speed");
          final int _cursorIndexOfActivityType = CursorUtil.getColumnIndexOrThrow(_cursor, "activityType");
          final int _cursorIndexOfStepCount = CursorUtil.getColumnIndexOrThrow(_cursor, "stepCount");
          final int _cursorIndexOfDevicePitch = CursorUtil.getColumnIndexOrThrow(_cursor, "devicePitch");
          final int _cursorIndexOfDeviceRoll = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceRoll");
          final int _cursorIndexOfAmbientLux = CursorUtil.getColumnIndexOrThrow(_cursor, "ambientLux");
          final int _cursorIndexOfPressureHpa = CursorUtil.getColumnIndexOrThrow(_cursor, "pressureHpa");
          final int _cursorIndexOfHumidityPct = CursorUtil.getColumnIndexOrThrow(_cursor, "humidityPct");
          final int _cursorIndexOfTemperatureC = CursorUtil.getColumnIndexOrThrow(_cursor, "temperatureC");
          final int _cursorIndexOfBatteryLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "batteryLevel");
          final int _cursorIndexOfIsCharging = CursorUtil.getColumnIndexOrThrow(_cursor, "isCharging");
          final int _cursorIndexOfScreenBrightness = CursorUtil.getColumnIndexOrThrow(_cursor, "screenBrightness");
          final int _cursorIndexOfRingerMode = CursorUtil.getColumnIndexOrThrow(_cursor, "ringerMode");
          final int _cursorIndexOfMusicActive = CursorUtil.getColumnIndexOrThrow(_cursor, "musicActive");
          final int _cursorIndexOfHeadphoneConnected = CursorUtil.getColumnIndexOrThrow(_cursor, "headphoneConnected");
          final int _cursorIndexOfNetworkType = CursorUtil.getColumnIndexOrThrow(_cursor, "networkType");
          final int _cursorIndexOfWifiSsidHash = CursorUtil.getColumnIndexOrThrow(_cursor, "wifiSsidHash");
          final int _cursorIndexOfForegroundApp = CursorUtil.getColumnIndexOrThrow(_cursor, "foregroundApp");
          final int _cursorIndexOfForegroundAppCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "foregroundAppCategory");
          final int _cursorIndexOfForegroundAppUsageTime = CursorUtil.getColumnIndexOrThrow(_cursor, "foregroundAppUsageTime");
          final int _cursorIndexOfParadoxReason = CursorUtil.getColumnIndexOrThrow(_cursor, "paradoxReason");
          final int _cursorIndexOfBioavailabilityScalar = CursorUtil.getColumnIndexOrThrow(_cursor, "bioavailabilityScalar");
          final int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
          final List<EventLog> _result = new ArrayList<EventLog>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final EventLog _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmpDayOfWeek;
            _tmpDayOfWeek = _cursor.getInt(_cursorIndexOfDayOfWeek);
            final int _tmpHourOfDay;
            _tmpHourOfDay = _cursor.getInt(_cursorIndexOfHourOfDay);
            final int _tmpMinutesFromWake;
            _tmpMinutesFromWake = _cursor.getInt(_cursorIndexOfMinutesFromWake);
            final EventType _tmpType;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfType)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfType);
            }
            _tmpType = __converters.toEventType(_tmp);
            final double _tmpPredictedCp;
            _tmpPredictedCp = _cursor.getDouble(_cursorIndexOfPredictedCp);
            final double _tmpKeSnapshot;
            _tmpKeSnapshot = _cursor.getDouble(_cursorIndexOfKeSnapshot);
            final long _tmpTimeSinceLastDose;
            _tmpTimeSinceLastDose = _cursor.getLong(_cursorIndexOfTimeSinceLastDose);
            final Double _tmpLatitude;
            if (_cursor.isNull(_cursorIndexOfLatitude)) {
              _tmpLatitude = null;
            } else {
              _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            }
            final Double _tmpLongitude;
            if (_cursor.isNull(_cursorIndexOfLongitude)) {
              _tmpLongitude = null;
            } else {
              _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            }
            final Double _tmpAltitude;
            if (_cursor.isNull(_cursorIndexOfAltitude)) {
              _tmpAltitude = null;
            } else {
              _tmpAltitude = _cursor.getDouble(_cursorIndexOfAltitude);
            }
            final Float _tmpGpsAccuracy;
            if (_cursor.isNull(_cursorIndexOfGpsAccuracy)) {
              _tmpGpsAccuracy = null;
            } else {
              _tmpGpsAccuracy = _cursor.getFloat(_cursorIndexOfGpsAccuracy);
            }
            final Float _tmpSpeed;
            if (_cursor.isNull(_cursorIndexOfSpeed)) {
              _tmpSpeed = null;
            } else {
              _tmpSpeed = _cursor.getFloat(_cursorIndexOfSpeed);
            }
            final int _tmpActivityType;
            _tmpActivityType = _cursor.getInt(_cursorIndexOfActivityType);
            final int _tmpStepCount;
            _tmpStepCount = _cursor.getInt(_cursorIndexOfStepCount);
            final Float _tmpDevicePitch;
            if (_cursor.isNull(_cursorIndexOfDevicePitch)) {
              _tmpDevicePitch = null;
            } else {
              _tmpDevicePitch = _cursor.getFloat(_cursorIndexOfDevicePitch);
            }
            final Float _tmpDeviceRoll;
            if (_cursor.isNull(_cursorIndexOfDeviceRoll)) {
              _tmpDeviceRoll = null;
            } else {
              _tmpDeviceRoll = _cursor.getFloat(_cursorIndexOfDeviceRoll);
            }
            final Float _tmpAmbientLux;
            if (_cursor.isNull(_cursorIndexOfAmbientLux)) {
              _tmpAmbientLux = null;
            } else {
              _tmpAmbientLux = _cursor.getFloat(_cursorIndexOfAmbientLux);
            }
            final Float _tmpPressureHpa;
            if (_cursor.isNull(_cursorIndexOfPressureHpa)) {
              _tmpPressureHpa = null;
            } else {
              _tmpPressureHpa = _cursor.getFloat(_cursorIndexOfPressureHpa);
            }
            final Float _tmpHumidityPct;
            if (_cursor.isNull(_cursorIndexOfHumidityPct)) {
              _tmpHumidityPct = null;
            } else {
              _tmpHumidityPct = _cursor.getFloat(_cursorIndexOfHumidityPct);
            }
            final Float _tmpTemperatureC;
            if (_cursor.isNull(_cursorIndexOfTemperatureC)) {
              _tmpTemperatureC = null;
            } else {
              _tmpTemperatureC = _cursor.getFloat(_cursorIndexOfTemperatureC);
            }
            final int _tmpBatteryLevel;
            _tmpBatteryLevel = _cursor.getInt(_cursorIndexOfBatteryLevel);
            final boolean _tmpIsCharging;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsCharging);
            _tmpIsCharging = _tmp_1 != 0;
            final int _tmpScreenBrightness;
            _tmpScreenBrightness = _cursor.getInt(_cursorIndexOfScreenBrightness);
            final String _tmpRingerMode;
            if (_cursor.isNull(_cursorIndexOfRingerMode)) {
              _tmpRingerMode = null;
            } else {
              _tmpRingerMode = _cursor.getString(_cursorIndexOfRingerMode);
            }
            final boolean _tmpMusicActive;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfMusicActive);
            _tmpMusicActive = _tmp_2 != 0;
            final boolean _tmpHeadphoneConnected;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfHeadphoneConnected);
            _tmpHeadphoneConnected = _tmp_3 != 0;
            final String _tmpNetworkType;
            if (_cursor.isNull(_cursorIndexOfNetworkType)) {
              _tmpNetworkType = null;
            } else {
              _tmpNetworkType = _cursor.getString(_cursorIndexOfNetworkType);
            }
            final int _tmpWifiSsidHash;
            _tmpWifiSsidHash = _cursor.getInt(_cursorIndexOfWifiSsidHash);
            final String _tmpForegroundApp;
            if (_cursor.isNull(_cursorIndexOfForegroundApp)) {
              _tmpForegroundApp = null;
            } else {
              _tmpForegroundApp = _cursor.getString(_cursorIndexOfForegroundApp);
            }
            final String _tmpForegroundAppCategory;
            if (_cursor.isNull(_cursorIndexOfForegroundAppCategory)) {
              _tmpForegroundAppCategory = null;
            } else {
              _tmpForegroundAppCategory = _cursor.getString(_cursorIndexOfForegroundAppCategory);
            }
            final Long _tmpForegroundAppUsageTime;
            if (_cursor.isNull(_cursorIndexOfForegroundAppUsageTime)) {
              _tmpForegroundAppUsageTime = null;
            } else {
              _tmpForegroundAppUsageTime = _cursor.getLong(_cursorIndexOfForegroundAppUsageTime);
            }
            final ParadoxReason _tmpParadoxReason;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfParadoxReason)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfParadoxReason);
            }
            _tmpParadoxReason = __converters.toParadoxReason(_tmp_4);
            final double _tmpBioavailabilityScalar;
            _tmpBioavailabilityScalar = _cursor.getDouble(_cursorIndexOfBioavailabilityScalar);
            final String _tmpLabel;
            if (_cursor.isNull(_cursorIndexOfLabel)) {
              _tmpLabel = null;
            } else {
              _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            }
            _item = new EventLog(_tmpId,_tmpTimestamp,_tmpDayOfWeek,_tmpHourOfDay,_tmpMinutesFromWake,_tmpType,_tmpPredictedCp,_tmpKeSnapshot,_tmpTimeSinceLastDose,_tmpLatitude,_tmpLongitude,_tmpAltitude,_tmpGpsAccuracy,_tmpSpeed,_tmpActivityType,_tmpStepCount,_tmpDevicePitch,_tmpDeviceRoll,_tmpAmbientLux,_tmpPressureHpa,_tmpHumidityPct,_tmpTemperatureC,_tmpBatteryLevel,_tmpIsCharging,_tmpScreenBrightness,_tmpRingerMode,_tmpMusicActive,_tmpHeadphoneConnected,_tmpNetworkType,_tmpWifiSsidHash,_tmpForegroundApp,_tmpForegroundAppCategory,_tmpForegroundAppUsageTime,_tmpParadoxReason,_tmpBioavailabilityScalar,_tmpLabel);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getAllEventsSnapshot(final Continuation<? super List<EventLog>> $completion) {
    final String _sql = "SELECT * FROM event_log ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<EventLog>>() {
      @Override
      @NonNull
      public List<EventLog> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfDayOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "dayOfWeek");
          final int _cursorIndexOfHourOfDay = CursorUtil.getColumnIndexOrThrow(_cursor, "hourOfDay");
          final int _cursorIndexOfMinutesFromWake = CursorUtil.getColumnIndexOrThrow(_cursor, "minutesFromWake");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfPredictedCp = CursorUtil.getColumnIndexOrThrow(_cursor, "predictedCp");
          final int _cursorIndexOfKeSnapshot = CursorUtil.getColumnIndexOrThrow(_cursor, "keSnapshot");
          final int _cursorIndexOfTimeSinceLastDose = CursorUtil.getColumnIndexOrThrow(_cursor, "timeSinceLastDose");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfAltitude = CursorUtil.getColumnIndexOrThrow(_cursor, "altitude");
          final int _cursorIndexOfGpsAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "gpsAccuracy");
          final int _cursorIndexOfSpeed = CursorUtil.getColumnIndexOrThrow(_cursor, "speed");
          final int _cursorIndexOfActivityType = CursorUtil.getColumnIndexOrThrow(_cursor, "activityType");
          final int _cursorIndexOfStepCount = CursorUtil.getColumnIndexOrThrow(_cursor, "stepCount");
          final int _cursorIndexOfDevicePitch = CursorUtil.getColumnIndexOrThrow(_cursor, "devicePitch");
          final int _cursorIndexOfDeviceRoll = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceRoll");
          final int _cursorIndexOfAmbientLux = CursorUtil.getColumnIndexOrThrow(_cursor, "ambientLux");
          final int _cursorIndexOfPressureHpa = CursorUtil.getColumnIndexOrThrow(_cursor, "pressureHpa");
          final int _cursorIndexOfHumidityPct = CursorUtil.getColumnIndexOrThrow(_cursor, "humidityPct");
          final int _cursorIndexOfTemperatureC = CursorUtil.getColumnIndexOrThrow(_cursor, "temperatureC");
          final int _cursorIndexOfBatteryLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "batteryLevel");
          final int _cursorIndexOfIsCharging = CursorUtil.getColumnIndexOrThrow(_cursor, "isCharging");
          final int _cursorIndexOfScreenBrightness = CursorUtil.getColumnIndexOrThrow(_cursor, "screenBrightness");
          final int _cursorIndexOfRingerMode = CursorUtil.getColumnIndexOrThrow(_cursor, "ringerMode");
          final int _cursorIndexOfMusicActive = CursorUtil.getColumnIndexOrThrow(_cursor, "musicActive");
          final int _cursorIndexOfHeadphoneConnected = CursorUtil.getColumnIndexOrThrow(_cursor, "headphoneConnected");
          final int _cursorIndexOfNetworkType = CursorUtil.getColumnIndexOrThrow(_cursor, "networkType");
          final int _cursorIndexOfWifiSsidHash = CursorUtil.getColumnIndexOrThrow(_cursor, "wifiSsidHash");
          final int _cursorIndexOfForegroundApp = CursorUtil.getColumnIndexOrThrow(_cursor, "foregroundApp");
          final int _cursorIndexOfForegroundAppCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "foregroundAppCategory");
          final int _cursorIndexOfForegroundAppUsageTime = CursorUtil.getColumnIndexOrThrow(_cursor, "foregroundAppUsageTime");
          final int _cursorIndexOfParadoxReason = CursorUtil.getColumnIndexOrThrow(_cursor, "paradoxReason");
          final int _cursorIndexOfBioavailabilityScalar = CursorUtil.getColumnIndexOrThrow(_cursor, "bioavailabilityScalar");
          final int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
          final List<EventLog> _result = new ArrayList<EventLog>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final EventLog _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmpDayOfWeek;
            _tmpDayOfWeek = _cursor.getInt(_cursorIndexOfDayOfWeek);
            final int _tmpHourOfDay;
            _tmpHourOfDay = _cursor.getInt(_cursorIndexOfHourOfDay);
            final int _tmpMinutesFromWake;
            _tmpMinutesFromWake = _cursor.getInt(_cursorIndexOfMinutesFromWake);
            final EventType _tmpType;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfType)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfType);
            }
            _tmpType = __converters.toEventType(_tmp);
            final double _tmpPredictedCp;
            _tmpPredictedCp = _cursor.getDouble(_cursorIndexOfPredictedCp);
            final double _tmpKeSnapshot;
            _tmpKeSnapshot = _cursor.getDouble(_cursorIndexOfKeSnapshot);
            final long _tmpTimeSinceLastDose;
            _tmpTimeSinceLastDose = _cursor.getLong(_cursorIndexOfTimeSinceLastDose);
            final Double _tmpLatitude;
            if (_cursor.isNull(_cursorIndexOfLatitude)) {
              _tmpLatitude = null;
            } else {
              _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            }
            final Double _tmpLongitude;
            if (_cursor.isNull(_cursorIndexOfLongitude)) {
              _tmpLongitude = null;
            } else {
              _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            }
            final Double _tmpAltitude;
            if (_cursor.isNull(_cursorIndexOfAltitude)) {
              _tmpAltitude = null;
            } else {
              _tmpAltitude = _cursor.getDouble(_cursorIndexOfAltitude);
            }
            final Float _tmpGpsAccuracy;
            if (_cursor.isNull(_cursorIndexOfGpsAccuracy)) {
              _tmpGpsAccuracy = null;
            } else {
              _tmpGpsAccuracy = _cursor.getFloat(_cursorIndexOfGpsAccuracy);
            }
            final Float _tmpSpeed;
            if (_cursor.isNull(_cursorIndexOfSpeed)) {
              _tmpSpeed = null;
            } else {
              _tmpSpeed = _cursor.getFloat(_cursorIndexOfSpeed);
            }
            final int _tmpActivityType;
            _tmpActivityType = _cursor.getInt(_cursorIndexOfActivityType);
            final int _tmpStepCount;
            _tmpStepCount = _cursor.getInt(_cursorIndexOfStepCount);
            final Float _tmpDevicePitch;
            if (_cursor.isNull(_cursorIndexOfDevicePitch)) {
              _tmpDevicePitch = null;
            } else {
              _tmpDevicePitch = _cursor.getFloat(_cursorIndexOfDevicePitch);
            }
            final Float _tmpDeviceRoll;
            if (_cursor.isNull(_cursorIndexOfDeviceRoll)) {
              _tmpDeviceRoll = null;
            } else {
              _tmpDeviceRoll = _cursor.getFloat(_cursorIndexOfDeviceRoll);
            }
            final Float _tmpAmbientLux;
            if (_cursor.isNull(_cursorIndexOfAmbientLux)) {
              _tmpAmbientLux = null;
            } else {
              _tmpAmbientLux = _cursor.getFloat(_cursorIndexOfAmbientLux);
            }
            final Float _tmpPressureHpa;
            if (_cursor.isNull(_cursorIndexOfPressureHpa)) {
              _tmpPressureHpa = null;
            } else {
              _tmpPressureHpa = _cursor.getFloat(_cursorIndexOfPressureHpa);
            }
            final Float _tmpHumidityPct;
            if (_cursor.isNull(_cursorIndexOfHumidityPct)) {
              _tmpHumidityPct = null;
            } else {
              _tmpHumidityPct = _cursor.getFloat(_cursorIndexOfHumidityPct);
            }
            final Float _tmpTemperatureC;
            if (_cursor.isNull(_cursorIndexOfTemperatureC)) {
              _tmpTemperatureC = null;
            } else {
              _tmpTemperatureC = _cursor.getFloat(_cursorIndexOfTemperatureC);
            }
            final int _tmpBatteryLevel;
            _tmpBatteryLevel = _cursor.getInt(_cursorIndexOfBatteryLevel);
            final boolean _tmpIsCharging;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsCharging);
            _tmpIsCharging = _tmp_1 != 0;
            final int _tmpScreenBrightness;
            _tmpScreenBrightness = _cursor.getInt(_cursorIndexOfScreenBrightness);
            final String _tmpRingerMode;
            if (_cursor.isNull(_cursorIndexOfRingerMode)) {
              _tmpRingerMode = null;
            } else {
              _tmpRingerMode = _cursor.getString(_cursorIndexOfRingerMode);
            }
            final boolean _tmpMusicActive;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfMusicActive);
            _tmpMusicActive = _tmp_2 != 0;
            final boolean _tmpHeadphoneConnected;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfHeadphoneConnected);
            _tmpHeadphoneConnected = _tmp_3 != 0;
            final String _tmpNetworkType;
            if (_cursor.isNull(_cursorIndexOfNetworkType)) {
              _tmpNetworkType = null;
            } else {
              _tmpNetworkType = _cursor.getString(_cursorIndexOfNetworkType);
            }
            final int _tmpWifiSsidHash;
            _tmpWifiSsidHash = _cursor.getInt(_cursorIndexOfWifiSsidHash);
            final String _tmpForegroundApp;
            if (_cursor.isNull(_cursorIndexOfForegroundApp)) {
              _tmpForegroundApp = null;
            } else {
              _tmpForegroundApp = _cursor.getString(_cursorIndexOfForegroundApp);
            }
            final String _tmpForegroundAppCategory;
            if (_cursor.isNull(_cursorIndexOfForegroundAppCategory)) {
              _tmpForegroundAppCategory = null;
            } else {
              _tmpForegroundAppCategory = _cursor.getString(_cursorIndexOfForegroundAppCategory);
            }
            final Long _tmpForegroundAppUsageTime;
            if (_cursor.isNull(_cursorIndexOfForegroundAppUsageTime)) {
              _tmpForegroundAppUsageTime = null;
            } else {
              _tmpForegroundAppUsageTime = _cursor.getLong(_cursorIndexOfForegroundAppUsageTime);
            }
            final ParadoxReason _tmpParadoxReason;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfParadoxReason)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfParadoxReason);
            }
            _tmpParadoxReason = __converters.toParadoxReason(_tmp_4);
            final double _tmpBioavailabilityScalar;
            _tmpBioavailabilityScalar = _cursor.getDouble(_cursorIndexOfBioavailabilityScalar);
            final String _tmpLabel;
            if (_cursor.isNull(_cursorIndexOfLabel)) {
              _tmpLabel = null;
            } else {
              _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            }
            _item = new EventLog(_tmpId,_tmpTimestamp,_tmpDayOfWeek,_tmpHourOfDay,_tmpMinutesFromWake,_tmpType,_tmpPredictedCp,_tmpKeSnapshot,_tmpTimeSinceLastDose,_tmpLatitude,_tmpLongitude,_tmpAltitude,_tmpGpsAccuracy,_tmpSpeed,_tmpActivityType,_tmpStepCount,_tmpDevicePitch,_tmpDeviceRoll,_tmpAmbientLux,_tmpPressureHpa,_tmpHumidityPct,_tmpTemperatureC,_tmpBatteryLevel,_tmpIsCharging,_tmpScreenBrightness,_tmpRingerMode,_tmpMusicActive,_tmpHeadphoneConnected,_tmpNetworkType,_tmpWifiSsidHash,_tmpForegroundApp,_tmpForegroundAppCategory,_tmpForegroundAppUsageTime,_tmpParadoxReason,_tmpBioavailabilityScalar,_tmpLabel);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getRecentEventsSnapshot(final long minTimestamp,
      final Continuation<? super List<EventLog>> $completion) {
    final String _sql = "SELECT * FROM event_log WHERE timestamp >= ? ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, minTimestamp);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<EventLog>>() {
      @Override
      @NonNull
      public List<EventLog> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfDayOfWeek = CursorUtil.getColumnIndexOrThrow(_cursor, "dayOfWeek");
          final int _cursorIndexOfHourOfDay = CursorUtil.getColumnIndexOrThrow(_cursor, "hourOfDay");
          final int _cursorIndexOfMinutesFromWake = CursorUtil.getColumnIndexOrThrow(_cursor, "minutesFromWake");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfPredictedCp = CursorUtil.getColumnIndexOrThrow(_cursor, "predictedCp");
          final int _cursorIndexOfKeSnapshot = CursorUtil.getColumnIndexOrThrow(_cursor, "keSnapshot");
          final int _cursorIndexOfTimeSinceLastDose = CursorUtil.getColumnIndexOrThrow(_cursor, "timeSinceLastDose");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfAltitude = CursorUtil.getColumnIndexOrThrow(_cursor, "altitude");
          final int _cursorIndexOfGpsAccuracy = CursorUtil.getColumnIndexOrThrow(_cursor, "gpsAccuracy");
          final int _cursorIndexOfSpeed = CursorUtil.getColumnIndexOrThrow(_cursor, "speed");
          final int _cursorIndexOfActivityType = CursorUtil.getColumnIndexOrThrow(_cursor, "activityType");
          final int _cursorIndexOfStepCount = CursorUtil.getColumnIndexOrThrow(_cursor, "stepCount");
          final int _cursorIndexOfDevicePitch = CursorUtil.getColumnIndexOrThrow(_cursor, "devicePitch");
          final int _cursorIndexOfDeviceRoll = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceRoll");
          final int _cursorIndexOfAmbientLux = CursorUtil.getColumnIndexOrThrow(_cursor, "ambientLux");
          final int _cursorIndexOfPressureHpa = CursorUtil.getColumnIndexOrThrow(_cursor, "pressureHpa");
          final int _cursorIndexOfHumidityPct = CursorUtil.getColumnIndexOrThrow(_cursor, "humidityPct");
          final int _cursorIndexOfTemperatureC = CursorUtil.getColumnIndexOrThrow(_cursor, "temperatureC");
          final int _cursorIndexOfBatteryLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "batteryLevel");
          final int _cursorIndexOfIsCharging = CursorUtil.getColumnIndexOrThrow(_cursor, "isCharging");
          final int _cursorIndexOfScreenBrightness = CursorUtil.getColumnIndexOrThrow(_cursor, "screenBrightness");
          final int _cursorIndexOfRingerMode = CursorUtil.getColumnIndexOrThrow(_cursor, "ringerMode");
          final int _cursorIndexOfMusicActive = CursorUtil.getColumnIndexOrThrow(_cursor, "musicActive");
          final int _cursorIndexOfHeadphoneConnected = CursorUtil.getColumnIndexOrThrow(_cursor, "headphoneConnected");
          final int _cursorIndexOfNetworkType = CursorUtil.getColumnIndexOrThrow(_cursor, "networkType");
          final int _cursorIndexOfWifiSsidHash = CursorUtil.getColumnIndexOrThrow(_cursor, "wifiSsidHash");
          final int _cursorIndexOfForegroundApp = CursorUtil.getColumnIndexOrThrow(_cursor, "foregroundApp");
          final int _cursorIndexOfForegroundAppCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "foregroundAppCategory");
          final int _cursorIndexOfForegroundAppUsageTime = CursorUtil.getColumnIndexOrThrow(_cursor, "foregroundAppUsageTime");
          final int _cursorIndexOfParadoxReason = CursorUtil.getColumnIndexOrThrow(_cursor, "paradoxReason");
          final int _cursorIndexOfBioavailabilityScalar = CursorUtil.getColumnIndexOrThrow(_cursor, "bioavailabilityScalar");
          final int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
          final List<EventLog> _result = new ArrayList<EventLog>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final EventLog _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final int _tmpDayOfWeek;
            _tmpDayOfWeek = _cursor.getInt(_cursorIndexOfDayOfWeek);
            final int _tmpHourOfDay;
            _tmpHourOfDay = _cursor.getInt(_cursorIndexOfHourOfDay);
            final int _tmpMinutesFromWake;
            _tmpMinutesFromWake = _cursor.getInt(_cursorIndexOfMinutesFromWake);
            final EventType _tmpType;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfType)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfType);
            }
            _tmpType = __converters.toEventType(_tmp);
            final double _tmpPredictedCp;
            _tmpPredictedCp = _cursor.getDouble(_cursorIndexOfPredictedCp);
            final double _tmpKeSnapshot;
            _tmpKeSnapshot = _cursor.getDouble(_cursorIndexOfKeSnapshot);
            final long _tmpTimeSinceLastDose;
            _tmpTimeSinceLastDose = _cursor.getLong(_cursorIndexOfTimeSinceLastDose);
            final Double _tmpLatitude;
            if (_cursor.isNull(_cursorIndexOfLatitude)) {
              _tmpLatitude = null;
            } else {
              _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            }
            final Double _tmpLongitude;
            if (_cursor.isNull(_cursorIndexOfLongitude)) {
              _tmpLongitude = null;
            } else {
              _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            }
            final Double _tmpAltitude;
            if (_cursor.isNull(_cursorIndexOfAltitude)) {
              _tmpAltitude = null;
            } else {
              _tmpAltitude = _cursor.getDouble(_cursorIndexOfAltitude);
            }
            final Float _tmpGpsAccuracy;
            if (_cursor.isNull(_cursorIndexOfGpsAccuracy)) {
              _tmpGpsAccuracy = null;
            } else {
              _tmpGpsAccuracy = _cursor.getFloat(_cursorIndexOfGpsAccuracy);
            }
            final Float _tmpSpeed;
            if (_cursor.isNull(_cursorIndexOfSpeed)) {
              _tmpSpeed = null;
            } else {
              _tmpSpeed = _cursor.getFloat(_cursorIndexOfSpeed);
            }
            final int _tmpActivityType;
            _tmpActivityType = _cursor.getInt(_cursorIndexOfActivityType);
            final int _tmpStepCount;
            _tmpStepCount = _cursor.getInt(_cursorIndexOfStepCount);
            final Float _tmpDevicePitch;
            if (_cursor.isNull(_cursorIndexOfDevicePitch)) {
              _tmpDevicePitch = null;
            } else {
              _tmpDevicePitch = _cursor.getFloat(_cursorIndexOfDevicePitch);
            }
            final Float _tmpDeviceRoll;
            if (_cursor.isNull(_cursorIndexOfDeviceRoll)) {
              _tmpDeviceRoll = null;
            } else {
              _tmpDeviceRoll = _cursor.getFloat(_cursorIndexOfDeviceRoll);
            }
            final Float _tmpAmbientLux;
            if (_cursor.isNull(_cursorIndexOfAmbientLux)) {
              _tmpAmbientLux = null;
            } else {
              _tmpAmbientLux = _cursor.getFloat(_cursorIndexOfAmbientLux);
            }
            final Float _tmpPressureHpa;
            if (_cursor.isNull(_cursorIndexOfPressureHpa)) {
              _tmpPressureHpa = null;
            } else {
              _tmpPressureHpa = _cursor.getFloat(_cursorIndexOfPressureHpa);
            }
            final Float _tmpHumidityPct;
            if (_cursor.isNull(_cursorIndexOfHumidityPct)) {
              _tmpHumidityPct = null;
            } else {
              _tmpHumidityPct = _cursor.getFloat(_cursorIndexOfHumidityPct);
            }
            final Float _tmpTemperatureC;
            if (_cursor.isNull(_cursorIndexOfTemperatureC)) {
              _tmpTemperatureC = null;
            } else {
              _tmpTemperatureC = _cursor.getFloat(_cursorIndexOfTemperatureC);
            }
            final int _tmpBatteryLevel;
            _tmpBatteryLevel = _cursor.getInt(_cursorIndexOfBatteryLevel);
            final boolean _tmpIsCharging;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsCharging);
            _tmpIsCharging = _tmp_1 != 0;
            final int _tmpScreenBrightness;
            _tmpScreenBrightness = _cursor.getInt(_cursorIndexOfScreenBrightness);
            final String _tmpRingerMode;
            if (_cursor.isNull(_cursorIndexOfRingerMode)) {
              _tmpRingerMode = null;
            } else {
              _tmpRingerMode = _cursor.getString(_cursorIndexOfRingerMode);
            }
            final boolean _tmpMusicActive;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfMusicActive);
            _tmpMusicActive = _tmp_2 != 0;
            final boolean _tmpHeadphoneConnected;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfHeadphoneConnected);
            _tmpHeadphoneConnected = _tmp_3 != 0;
            final String _tmpNetworkType;
            if (_cursor.isNull(_cursorIndexOfNetworkType)) {
              _tmpNetworkType = null;
            } else {
              _tmpNetworkType = _cursor.getString(_cursorIndexOfNetworkType);
            }
            final int _tmpWifiSsidHash;
            _tmpWifiSsidHash = _cursor.getInt(_cursorIndexOfWifiSsidHash);
            final String _tmpForegroundApp;
            if (_cursor.isNull(_cursorIndexOfForegroundApp)) {
              _tmpForegroundApp = null;
            } else {
              _tmpForegroundApp = _cursor.getString(_cursorIndexOfForegroundApp);
            }
            final String _tmpForegroundAppCategory;
            if (_cursor.isNull(_cursorIndexOfForegroundAppCategory)) {
              _tmpForegroundAppCategory = null;
            } else {
              _tmpForegroundAppCategory = _cursor.getString(_cursorIndexOfForegroundAppCategory);
            }
            final Long _tmpForegroundAppUsageTime;
            if (_cursor.isNull(_cursorIndexOfForegroundAppUsageTime)) {
              _tmpForegroundAppUsageTime = null;
            } else {
              _tmpForegroundAppUsageTime = _cursor.getLong(_cursorIndexOfForegroundAppUsageTime);
            }
            final ParadoxReason _tmpParadoxReason;
            final String _tmp_4;
            if (_cursor.isNull(_cursorIndexOfParadoxReason)) {
              _tmp_4 = null;
            } else {
              _tmp_4 = _cursor.getString(_cursorIndexOfParadoxReason);
            }
            _tmpParadoxReason = __converters.toParadoxReason(_tmp_4);
            final double _tmpBioavailabilityScalar;
            _tmpBioavailabilityScalar = _cursor.getDouble(_cursorIndexOfBioavailabilityScalar);
            final String _tmpLabel;
            if (_cursor.isNull(_cursorIndexOfLabel)) {
              _tmpLabel = null;
            } else {
              _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            }
            _item = new EventLog(_tmpId,_tmpTimestamp,_tmpDayOfWeek,_tmpHourOfDay,_tmpMinutesFromWake,_tmpType,_tmpPredictedCp,_tmpKeSnapshot,_tmpTimeSinceLastDose,_tmpLatitude,_tmpLongitude,_tmpAltitude,_tmpGpsAccuracy,_tmpSpeed,_tmpActivityType,_tmpStepCount,_tmpDevicePitch,_tmpDeviceRoll,_tmpAmbientLux,_tmpPressureHpa,_tmpHumidityPct,_tmpTemperatureC,_tmpBatteryLevel,_tmpIsCharging,_tmpScreenBrightness,_tmpRingerMode,_tmpMusicActive,_tmpHeadphoneConnected,_tmpNetworkType,_tmpWifiSsidHash,_tmpForegroundApp,_tmpForegroundAppCategory,_tmpForegroundAppUsageTime,_tmpParadoxReason,_tmpBioavailabilityScalar,_tmpLabel);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
