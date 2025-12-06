package com.example.nrtreplacer.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@SuppressWarnings({"unchecked", "deprecation"})
public final class UserBioProfileDao_Impl implements UserBioProfileDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<UserBioProfile> __insertionAdapterOfUserBioProfile;

  public UserBioProfileDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUserBioProfile = new EntityInsertionAdapter<UserBioProfile>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `user_bio_profile` (`id`,`weightKg`,`currentKe`,`avgWakeTimeMinutes`,`avgMorningDuration`,`cToxCeiling`,`mecFloor`,`confidenceScore`,`isCalibrationMode`,`baselineDailyCapMg`,`wakeTime`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserBioProfile entity) {
        statement.bindLong(1, entity.getId());
        statement.bindDouble(2, entity.getWeightKg());
        statement.bindDouble(3, entity.getCurrentKe());
        if (entity.getAvgWakeTimeMinutes() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getAvgWakeTimeMinutes());
        }
        statement.bindLong(5, entity.getAvgMorningDuration());
        statement.bindDouble(6, entity.getCToxCeiling());
        statement.bindDouble(7, entity.getMecFloor());
        statement.bindDouble(8, entity.getConfidenceScore());
        final int _tmp = entity.isCalibrationMode() ? 1 : 0;
        statement.bindLong(9, _tmp);
        statement.bindDouble(10, entity.getBaselineDailyCapMg());
        if (entity.getWakeTime() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getWakeTime());
        }
      }
    };
  }

  @Override
  public Object insert(final UserBioProfile profile, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUserBioProfile.insert(profile);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<UserBioProfile> getProfile() {
    final String _sql = "SELECT * FROM user_bio_profile WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"user_bio_profile"}, new Callable<UserBioProfile>() {
      @Override
      @Nullable
      public UserBioProfile call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weightKg");
          final int _cursorIndexOfCurrentKe = CursorUtil.getColumnIndexOrThrow(_cursor, "currentKe");
          final int _cursorIndexOfAvgWakeTimeMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "avgWakeTimeMinutes");
          final int _cursorIndexOfAvgMorningDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "avgMorningDuration");
          final int _cursorIndexOfCToxCeiling = CursorUtil.getColumnIndexOrThrow(_cursor, "cToxCeiling");
          final int _cursorIndexOfMecFloor = CursorUtil.getColumnIndexOrThrow(_cursor, "mecFloor");
          final int _cursorIndexOfConfidenceScore = CursorUtil.getColumnIndexOrThrow(_cursor, "confidenceScore");
          final int _cursorIndexOfIsCalibrationMode = CursorUtil.getColumnIndexOrThrow(_cursor, "isCalibrationMode");
          final int _cursorIndexOfBaselineDailyCapMg = CursorUtil.getColumnIndexOrThrow(_cursor, "baselineDailyCapMg");
          final int _cursorIndexOfWakeTime = CursorUtil.getColumnIndexOrThrow(_cursor, "wakeTime");
          final UserBioProfile _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final double _tmpWeightKg;
            _tmpWeightKg = _cursor.getDouble(_cursorIndexOfWeightKg);
            final double _tmpCurrentKe;
            _tmpCurrentKe = _cursor.getDouble(_cursorIndexOfCurrentKe);
            final Integer _tmpAvgWakeTimeMinutes;
            if (_cursor.isNull(_cursorIndexOfAvgWakeTimeMinutes)) {
              _tmpAvgWakeTimeMinutes = null;
            } else {
              _tmpAvgWakeTimeMinutes = _cursor.getInt(_cursorIndexOfAvgWakeTimeMinutes);
            }
            final int _tmpAvgMorningDuration;
            _tmpAvgMorningDuration = _cursor.getInt(_cursorIndexOfAvgMorningDuration);
            final double _tmpCToxCeiling;
            _tmpCToxCeiling = _cursor.getDouble(_cursorIndexOfCToxCeiling);
            final double _tmpMecFloor;
            _tmpMecFloor = _cursor.getDouble(_cursorIndexOfMecFloor);
            final double _tmpConfidenceScore;
            _tmpConfidenceScore = _cursor.getDouble(_cursorIndexOfConfidenceScore);
            final boolean _tmpIsCalibrationMode;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCalibrationMode);
            _tmpIsCalibrationMode = _tmp != 0;
            final double _tmpBaselineDailyCapMg;
            _tmpBaselineDailyCapMg = _cursor.getDouble(_cursorIndexOfBaselineDailyCapMg);
            final String _tmpWakeTime;
            if (_cursor.isNull(_cursorIndexOfWakeTime)) {
              _tmpWakeTime = null;
            } else {
              _tmpWakeTime = _cursor.getString(_cursorIndexOfWakeTime);
            }
            _result = new UserBioProfile(_tmpId,_tmpWeightKg,_tmpCurrentKe,_tmpAvgWakeTimeMinutes,_tmpAvgMorningDuration,_tmpCToxCeiling,_tmpMecFloor,_tmpConfidenceScore,_tmpIsCalibrationMode,_tmpBaselineDailyCapMg,_tmpWakeTime);
          } else {
            _result = null;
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
  public Object getProfileSnapshot(final Continuation<? super UserBioProfile> $completion) {
    final String _sql = "SELECT * FROM user_bio_profile WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserBioProfile>() {
      @Override
      @Nullable
      public UserBioProfile call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weightKg");
          final int _cursorIndexOfCurrentKe = CursorUtil.getColumnIndexOrThrow(_cursor, "currentKe");
          final int _cursorIndexOfAvgWakeTimeMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "avgWakeTimeMinutes");
          final int _cursorIndexOfAvgMorningDuration = CursorUtil.getColumnIndexOrThrow(_cursor, "avgMorningDuration");
          final int _cursorIndexOfCToxCeiling = CursorUtil.getColumnIndexOrThrow(_cursor, "cToxCeiling");
          final int _cursorIndexOfMecFloor = CursorUtil.getColumnIndexOrThrow(_cursor, "mecFloor");
          final int _cursorIndexOfConfidenceScore = CursorUtil.getColumnIndexOrThrow(_cursor, "confidenceScore");
          final int _cursorIndexOfIsCalibrationMode = CursorUtil.getColumnIndexOrThrow(_cursor, "isCalibrationMode");
          final int _cursorIndexOfBaselineDailyCapMg = CursorUtil.getColumnIndexOrThrow(_cursor, "baselineDailyCapMg");
          final int _cursorIndexOfWakeTime = CursorUtil.getColumnIndexOrThrow(_cursor, "wakeTime");
          final UserBioProfile _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final double _tmpWeightKg;
            _tmpWeightKg = _cursor.getDouble(_cursorIndexOfWeightKg);
            final double _tmpCurrentKe;
            _tmpCurrentKe = _cursor.getDouble(_cursorIndexOfCurrentKe);
            final Integer _tmpAvgWakeTimeMinutes;
            if (_cursor.isNull(_cursorIndexOfAvgWakeTimeMinutes)) {
              _tmpAvgWakeTimeMinutes = null;
            } else {
              _tmpAvgWakeTimeMinutes = _cursor.getInt(_cursorIndexOfAvgWakeTimeMinutes);
            }
            final int _tmpAvgMorningDuration;
            _tmpAvgMorningDuration = _cursor.getInt(_cursorIndexOfAvgMorningDuration);
            final double _tmpCToxCeiling;
            _tmpCToxCeiling = _cursor.getDouble(_cursorIndexOfCToxCeiling);
            final double _tmpMecFloor;
            _tmpMecFloor = _cursor.getDouble(_cursorIndexOfMecFloor);
            final double _tmpConfidenceScore;
            _tmpConfidenceScore = _cursor.getDouble(_cursorIndexOfConfidenceScore);
            final boolean _tmpIsCalibrationMode;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCalibrationMode);
            _tmpIsCalibrationMode = _tmp != 0;
            final double _tmpBaselineDailyCapMg;
            _tmpBaselineDailyCapMg = _cursor.getDouble(_cursorIndexOfBaselineDailyCapMg);
            final String _tmpWakeTime;
            if (_cursor.isNull(_cursorIndexOfWakeTime)) {
              _tmpWakeTime = null;
            } else {
              _tmpWakeTime = _cursor.getString(_cursorIndexOfWakeTime);
            }
            _result = new UserBioProfile(_tmpId,_tmpWeightKg,_tmpCurrentKe,_tmpAvgWakeTimeMinutes,_tmpAvgMorningDuration,_tmpCToxCeiling,_tmpMecFloor,_tmpConfidenceScore,_tmpIsCalibrationMode,_tmpBaselineDailyCapMg,_tmpWakeTime);
          } else {
            _result = null;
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
