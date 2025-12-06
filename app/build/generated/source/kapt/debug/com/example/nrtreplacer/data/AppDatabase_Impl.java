package com.example.nrtreplacer.data;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile EventLogDao _eventLogDao;

  private volatile UserBioProfileDao _userBioProfileDao;

  private volatile SpatioTemporalClusterDao _spatioTemporalClusterDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `event_log` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `dayOfWeek` INTEGER NOT NULL, `hourOfDay` INTEGER NOT NULL, `minutesFromWake` INTEGER NOT NULL, `type` TEXT NOT NULL, `predictedCp` REAL NOT NULL, `keSnapshot` REAL NOT NULL, `timeSinceLastDose` INTEGER NOT NULL, `latitude` REAL, `longitude` REAL, `altitude` REAL, `gpsAccuracy` REAL, `speed` REAL, `activityType` INTEGER NOT NULL, `stepCount` INTEGER NOT NULL, `devicePitch` REAL, `deviceRoll` REAL, `ambientLux` REAL, `pressureHpa` REAL, `humidityPct` REAL, `temperatureC` REAL, `batteryLevel` INTEGER NOT NULL, `isCharging` INTEGER NOT NULL, `screenBrightness` INTEGER NOT NULL, `ringerMode` TEXT NOT NULL, `musicActive` INTEGER NOT NULL, `headphoneConnected` INTEGER NOT NULL, `networkType` TEXT NOT NULL, `wifiSsidHash` INTEGER NOT NULL, `foregroundApp` TEXT, `foregroundAppCategory` TEXT, `foregroundAppUsageTime` INTEGER, `paradoxReason` TEXT NOT NULL, `bioavailabilityScalar` REAL NOT NULL, `label` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `user_bio_profile` (`id` INTEGER NOT NULL, `weightKg` REAL NOT NULL, `currentKe` REAL NOT NULL, `avgWakeTimeMinutes` INTEGER, `avgMorningDuration` INTEGER NOT NULL, `cToxCeiling` REAL NOT NULL, `mecFloor` REAL NOT NULL, `confidenceScore` REAL NOT NULL, `isCalibrationMode` INTEGER NOT NULL, `baselineDailyCapMg` REAL NOT NULL, `wakeTime` TEXT NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `spatio_temporal_clusters` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `lat` REAL NOT NULL, `lon` REAL NOT NULL, `radiusMeters` REAL NOT NULL, `timeSecondsStart` INTEGER NOT NULL, `timeSecondsEnd` INTEGER NOT NULL, `maverickScore` REAL NOT NULL, `isMorningRoutine` INTEGER NOT NULL, `label` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'bd62debcfb2f6d551c06c12b741979c0')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `event_log`");
        db.execSQL("DROP TABLE IF EXISTS `user_bio_profile`");
        db.execSQL("DROP TABLE IF EXISTS `spatio_temporal_clusters`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsEventLog = new HashMap<String, TableInfo.Column>(36);
        _columnsEventLog.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("dayOfWeek", new TableInfo.Column("dayOfWeek", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("hourOfDay", new TableInfo.Column("hourOfDay", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("minutesFromWake", new TableInfo.Column("minutesFromWake", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("predictedCp", new TableInfo.Column("predictedCp", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("keSnapshot", new TableInfo.Column("keSnapshot", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("timeSinceLastDose", new TableInfo.Column("timeSinceLastDose", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("latitude", new TableInfo.Column("latitude", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("longitude", new TableInfo.Column("longitude", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("altitude", new TableInfo.Column("altitude", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("gpsAccuracy", new TableInfo.Column("gpsAccuracy", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("speed", new TableInfo.Column("speed", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("activityType", new TableInfo.Column("activityType", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("stepCount", new TableInfo.Column("stepCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("devicePitch", new TableInfo.Column("devicePitch", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("deviceRoll", new TableInfo.Column("deviceRoll", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("ambientLux", new TableInfo.Column("ambientLux", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("pressureHpa", new TableInfo.Column("pressureHpa", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("humidityPct", new TableInfo.Column("humidityPct", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("temperatureC", new TableInfo.Column("temperatureC", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("batteryLevel", new TableInfo.Column("batteryLevel", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("isCharging", new TableInfo.Column("isCharging", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("screenBrightness", new TableInfo.Column("screenBrightness", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("ringerMode", new TableInfo.Column("ringerMode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("musicActive", new TableInfo.Column("musicActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("headphoneConnected", new TableInfo.Column("headphoneConnected", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("networkType", new TableInfo.Column("networkType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("wifiSsidHash", new TableInfo.Column("wifiSsidHash", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("foregroundApp", new TableInfo.Column("foregroundApp", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("foregroundAppCategory", new TableInfo.Column("foregroundAppCategory", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("foregroundAppUsageTime", new TableInfo.Column("foregroundAppUsageTime", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("paradoxReason", new TableInfo.Column("paradoxReason", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("bioavailabilityScalar", new TableInfo.Column("bioavailabilityScalar", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEventLog.put("label", new TableInfo.Column("label", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysEventLog = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesEventLog = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoEventLog = new TableInfo("event_log", _columnsEventLog, _foreignKeysEventLog, _indicesEventLog);
        final TableInfo _existingEventLog = TableInfo.read(db, "event_log");
        if (!_infoEventLog.equals(_existingEventLog)) {
          return new RoomOpenHelper.ValidationResult(false, "event_log(com.example.nrtreplacer.data.EventLog).\n"
                  + " Expected:\n" + _infoEventLog + "\n"
                  + " Found:\n" + _existingEventLog);
        }
        final HashMap<String, TableInfo.Column> _columnsUserBioProfile = new HashMap<String, TableInfo.Column>(11);
        _columnsUserBioProfile.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("weightKg", new TableInfo.Column("weightKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("currentKe", new TableInfo.Column("currentKe", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("avgWakeTimeMinutes", new TableInfo.Column("avgWakeTimeMinutes", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("avgMorningDuration", new TableInfo.Column("avgMorningDuration", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("cToxCeiling", new TableInfo.Column("cToxCeiling", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("mecFloor", new TableInfo.Column("mecFloor", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("confidenceScore", new TableInfo.Column("confidenceScore", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("isCalibrationMode", new TableInfo.Column("isCalibrationMode", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("baselineDailyCapMg", new TableInfo.Column("baselineDailyCapMg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserBioProfile.put("wakeTime", new TableInfo.Column("wakeTime", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUserBioProfile = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUserBioProfile = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUserBioProfile = new TableInfo("user_bio_profile", _columnsUserBioProfile, _foreignKeysUserBioProfile, _indicesUserBioProfile);
        final TableInfo _existingUserBioProfile = TableInfo.read(db, "user_bio_profile");
        if (!_infoUserBioProfile.equals(_existingUserBioProfile)) {
          return new RoomOpenHelper.ValidationResult(false, "user_bio_profile(com.example.nrtreplacer.data.UserBioProfile).\n"
                  + " Expected:\n" + _infoUserBioProfile + "\n"
                  + " Found:\n" + _existingUserBioProfile);
        }
        final HashMap<String, TableInfo.Column> _columnsSpatioTemporalClusters = new HashMap<String, TableInfo.Column>(9);
        _columnsSpatioTemporalClusters.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("lat", new TableInfo.Column("lat", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("lon", new TableInfo.Column("lon", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("radiusMeters", new TableInfo.Column("radiusMeters", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("timeSecondsStart", new TableInfo.Column("timeSecondsStart", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("timeSecondsEnd", new TableInfo.Column("timeSecondsEnd", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("maverickScore", new TableInfo.Column("maverickScore", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("isMorningRoutine", new TableInfo.Column("isMorningRoutine", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSpatioTemporalClusters.put("label", new TableInfo.Column("label", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSpatioTemporalClusters = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSpatioTemporalClusters = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSpatioTemporalClusters = new TableInfo("spatio_temporal_clusters", _columnsSpatioTemporalClusters, _foreignKeysSpatioTemporalClusters, _indicesSpatioTemporalClusters);
        final TableInfo _existingSpatioTemporalClusters = TableInfo.read(db, "spatio_temporal_clusters");
        if (!_infoSpatioTemporalClusters.equals(_existingSpatioTemporalClusters)) {
          return new RoomOpenHelper.ValidationResult(false, "spatio_temporal_clusters(com.example.nrtreplacer.data.SpatioTemporalCluster).\n"
                  + " Expected:\n" + _infoSpatioTemporalClusters + "\n"
                  + " Found:\n" + _existingSpatioTemporalClusters);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "bd62debcfb2f6d551c06c12b741979c0", "2c34f37d1e5932e1fa01641bc3586214");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "event_log","user_bio_profile","spatio_temporal_clusters");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `event_log`");
      _db.execSQL("DELETE FROM `user_bio_profile`");
      _db.execSQL("DELETE FROM `spatio_temporal_clusters`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(EventLogDao.class, EventLogDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(UserBioProfileDao.class, UserBioProfileDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SpatioTemporalClusterDao.class, SpatioTemporalClusterDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public EventLogDao eventLogDao() {
    if (_eventLogDao != null) {
      return _eventLogDao;
    } else {
      synchronized(this) {
        if(_eventLogDao == null) {
          _eventLogDao = new EventLogDao_Impl(this);
        }
        return _eventLogDao;
      }
    }
  }

  @Override
  public UserBioProfileDao bioProfileDao() {
    if (_userBioProfileDao != null) {
      return _userBioProfileDao;
    } else {
      synchronized(this) {
        if(_userBioProfileDao == null) {
          _userBioProfileDao = new UserBioProfileDao_Impl(this);
        }
        return _userBioProfileDao;
      }
    }
  }

  @Override
  public SpatioTemporalClusterDao clusterDao() {
    if (_spatioTemporalClusterDao != null) {
      return _spatioTemporalClusterDao;
    } else {
      synchronized(this) {
        if(_spatioTemporalClusterDao == null) {
          _spatioTemporalClusterDao = new SpatioTemporalClusterDao_Impl(this);
        }
        return _spatioTemporalClusterDao;
      }
    }
  }
}
