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
import java.lang.Exception;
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

@SuppressWarnings({"unchecked", "deprecation"})
public final class SpatioTemporalClusterDao_Impl implements SpatioTemporalClusterDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SpatioTemporalCluster> __insertionAdapterOfSpatioTemporalCluster;

  private final EntityDeletionOrUpdateAdapter<SpatioTemporalCluster> __updateAdapterOfSpatioTemporalCluster;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public SpatioTemporalClusterDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSpatioTemporalCluster = new EntityInsertionAdapter<SpatioTemporalCluster>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `spatio_temporal_clusters` (`id`,`lat`,`lon`,`radiusMeters`,`timeSecondsStart`,`timeSecondsEnd`,`maverickScore`,`isMorningRoutine`,`label`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SpatioTemporalCluster entity) {
        statement.bindLong(1, entity.getId());
        statement.bindDouble(2, entity.getLat());
        statement.bindDouble(3, entity.getLon());
        statement.bindDouble(4, entity.getRadiusMeters());
        statement.bindLong(5, entity.getTimeSecondsStart());
        statement.bindLong(6, entity.getTimeSecondsEnd());
        statement.bindDouble(7, entity.getMaverickScore());
        final int _tmp = entity.isMorningRoutine() ? 1 : 0;
        statement.bindLong(8, _tmp);
        if (entity.getLabel() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getLabel());
        }
      }
    };
    this.__updateAdapterOfSpatioTemporalCluster = new EntityDeletionOrUpdateAdapter<SpatioTemporalCluster>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `spatio_temporal_clusters` SET `id` = ?,`lat` = ?,`lon` = ?,`radiusMeters` = ?,`timeSecondsStart` = ?,`timeSecondsEnd` = ?,`maverickScore` = ?,`isMorningRoutine` = ?,`label` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SpatioTemporalCluster entity) {
        statement.bindLong(1, entity.getId());
        statement.bindDouble(2, entity.getLat());
        statement.bindDouble(3, entity.getLon());
        statement.bindDouble(4, entity.getRadiusMeters());
        statement.bindLong(5, entity.getTimeSecondsStart());
        statement.bindLong(6, entity.getTimeSecondsEnd());
        statement.bindDouble(7, entity.getMaverickScore());
        final int _tmp = entity.isMorningRoutine() ? 1 : 0;
        statement.bindLong(8, _tmp);
        if (entity.getLabel() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getLabel());
        }
        statement.bindLong(10, entity.getId());
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM spatio_temporal_clusters";
        return _query;
      }
    };
  }

  @Override
  public Object insertAll(final List<SpatioTemporalCluster> clusters,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSpatioTemporalCluster.insert(clusters);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final SpatioTemporalCluster cluster,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfSpatioTemporalCluster.handle(cluster);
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
  public Object getAllClusters(
      final Continuation<? super List<SpatioTemporalCluster>> $completion) {
    final String _sql = "SELECT * FROM spatio_temporal_clusters";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SpatioTemporalCluster>>() {
      @Override
      @NonNull
      public List<SpatioTemporalCluster> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfLat = CursorUtil.getColumnIndexOrThrow(_cursor, "lat");
          final int _cursorIndexOfLon = CursorUtil.getColumnIndexOrThrow(_cursor, "lon");
          final int _cursorIndexOfRadiusMeters = CursorUtil.getColumnIndexOrThrow(_cursor, "radiusMeters");
          final int _cursorIndexOfTimeSecondsStart = CursorUtil.getColumnIndexOrThrow(_cursor, "timeSecondsStart");
          final int _cursorIndexOfTimeSecondsEnd = CursorUtil.getColumnIndexOrThrow(_cursor, "timeSecondsEnd");
          final int _cursorIndexOfMaverickScore = CursorUtil.getColumnIndexOrThrow(_cursor, "maverickScore");
          final int _cursorIndexOfIsMorningRoutine = CursorUtil.getColumnIndexOrThrow(_cursor, "isMorningRoutine");
          final int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
          final List<SpatioTemporalCluster> _result = new ArrayList<SpatioTemporalCluster>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SpatioTemporalCluster _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final double _tmpLat;
            _tmpLat = _cursor.getDouble(_cursorIndexOfLat);
            final double _tmpLon;
            _tmpLon = _cursor.getDouble(_cursorIndexOfLon);
            final double _tmpRadiusMeters;
            _tmpRadiusMeters = _cursor.getDouble(_cursorIndexOfRadiusMeters);
            final long _tmpTimeSecondsStart;
            _tmpTimeSecondsStart = _cursor.getLong(_cursorIndexOfTimeSecondsStart);
            final long _tmpTimeSecondsEnd;
            _tmpTimeSecondsEnd = _cursor.getLong(_cursorIndexOfTimeSecondsEnd);
            final double _tmpMaverickScore;
            _tmpMaverickScore = _cursor.getDouble(_cursorIndexOfMaverickScore);
            final boolean _tmpIsMorningRoutine;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsMorningRoutine);
            _tmpIsMorningRoutine = _tmp != 0;
            final String _tmpLabel;
            if (_cursor.isNull(_cursorIndexOfLabel)) {
              _tmpLabel = null;
            } else {
              _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            }
            _item = new SpatioTemporalCluster(_tmpId,_tmpLat,_tmpLon,_tmpRadiusMeters,_tmpTimeSecondsStart,_tmpTimeSecondsEnd,_tmpMaverickScore,_tmpIsMorningRoutine,_tmpLabel);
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
  public Object getUnnamedClusters(
      final Continuation<? super List<SpatioTemporalCluster>> $completion) {
    final String _sql = "SELECT * FROM spatio_temporal_clusters WHERE label IS NULL";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SpatioTemporalCluster>>() {
      @Override
      @NonNull
      public List<SpatioTemporalCluster> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfLat = CursorUtil.getColumnIndexOrThrow(_cursor, "lat");
          final int _cursorIndexOfLon = CursorUtil.getColumnIndexOrThrow(_cursor, "lon");
          final int _cursorIndexOfRadiusMeters = CursorUtil.getColumnIndexOrThrow(_cursor, "radiusMeters");
          final int _cursorIndexOfTimeSecondsStart = CursorUtil.getColumnIndexOrThrow(_cursor, "timeSecondsStart");
          final int _cursorIndexOfTimeSecondsEnd = CursorUtil.getColumnIndexOrThrow(_cursor, "timeSecondsEnd");
          final int _cursorIndexOfMaverickScore = CursorUtil.getColumnIndexOrThrow(_cursor, "maverickScore");
          final int _cursorIndexOfIsMorningRoutine = CursorUtil.getColumnIndexOrThrow(_cursor, "isMorningRoutine");
          final int _cursorIndexOfLabel = CursorUtil.getColumnIndexOrThrow(_cursor, "label");
          final List<SpatioTemporalCluster> _result = new ArrayList<SpatioTemporalCluster>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SpatioTemporalCluster _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final double _tmpLat;
            _tmpLat = _cursor.getDouble(_cursorIndexOfLat);
            final double _tmpLon;
            _tmpLon = _cursor.getDouble(_cursorIndexOfLon);
            final double _tmpRadiusMeters;
            _tmpRadiusMeters = _cursor.getDouble(_cursorIndexOfRadiusMeters);
            final long _tmpTimeSecondsStart;
            _tmpTimeSecondsStart = _cursor.getLong(_cursorIndexOfTimeSecondsStart);
            final long _tmpTimeSecondsEnd;
            _tmpTimeSecondsEnd = _cursor.getLong(_cursorIndexOfTimeSecondsEnd);
            final double _tmpMaverickScore;
            _tmpMaverickScore = _cursor.getDouble(_cursorIndexOfMaverickScore);
            final boolean _tmpIsMorningRoutine;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsMorningRoutine);
            _tmpIsMorningRoutine = _tmp != 0;
            final String _tmpLabel;
            if (_cursor.isNull(_cursorIndexOfLabel)) {
              _tmpLabel = null;
            } else {
              _tmpLabel = _cursor.getString(_cursorIndexOfLabel);
            }
            _item = new SpatioTemporalCluster(_tmpId,_tmpLat,_tmpLon,_tmpRadiusMeters,_tmpTimeSecondsStart,_tmpTimeSecondsEnd,_tmpMaverickScore,_tmpIsMorningRoutine,_tmpLabel);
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
