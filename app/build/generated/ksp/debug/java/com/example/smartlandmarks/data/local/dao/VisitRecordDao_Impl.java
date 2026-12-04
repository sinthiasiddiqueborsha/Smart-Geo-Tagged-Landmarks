package com.example.smartlandmarks.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.smartlandmarks.data.local.entity.VisitRecordEntity;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class VisitRecordDao_Impl implements VisitRecordDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<VisitRecordEntity> __insertionAdapterOfVisitRecordEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateVisitStatus;

  public VisitRecordDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfVisitRecordEntity = new EntityInsertionAdapter<VisitRecordEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `visit_history` (`id`,`landmarkId`,`landmarkName`,`visitTimestamp`,`distance`,`status`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VisitRecordEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getLandmarkId());
        statement.bindString(3, entity.getLandmarkName());
        statement.bindLong(4, entity.getVisitTimestamp());
        if (entity.getDistance() == null) {
          statement.bindNull(5);
        } else {
          statement.bindDouble(5, entity.getDistance());
        }
        statement.bindString(6, entity.getStatus());
      }
    };
    this.__preparedStmtOfUpdateVisitStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE visit_history SET status = ?, distance = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertVisit(final VisitRecordEntity visit,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfVisitRecordEntity.insertAndReturnId(visit);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateVisitStatus(final long id, final String status, final Double distance,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateVisitStatus.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, status);
        _argIndex = 2;
        if (distance == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindDouble(_argIndex, distance);
        }
        _argIndex = 3;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfUpdateVisitStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<VisitRecordEntity>> getAllVisits() {
    final String _sql = "SELECT * FROM visit_history ORDER BY visitTimestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"visit_history"}, new Callable<List<VisitRecordEntity>>() {
      @Override
      @NonNull
      public List<VisitRecordEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfLandmarkId = CursorUtil.getColumnIndexOrThrow(_cursor, "landmarkId");
          final int _cursorIndexOfLandmarkName = CursorUtil.getColumnIndexOrThrow(_cursor, "landmarkName");
          final int _cursorIndexOfVisitTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "visitTimestamp");
          final int _cursorIndexOfDistance = CursorUtil.getColumnIndexOrThrow(_cursor, "distance");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<VisitRecordEntity> _result = new ArrayList<VisitRecordEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final VisitRecordEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final int _tmpLandmarkId;
            _tmpLandmarkId = _cursor.getInt(_cursorIndexOfLandmarkId);
            final String _tmpLandmarkName;
            _tmpLandmarkName = _cursor.getString(_cursorIndexOfLandmarkName);
            final long _tmpVisitTimestamp;
            _tmpVisitTimestamp = _cursor.getLong(_cursorIndexOfVisitTimestamp);
            final Double _tmpDistance;
            if (_cursor.isNull(_cursorIndexOfDistance)) {
              _tmpDistance = null;
            } else {
              _tmpDistance = _cursor.getDouble(_cursorIndexOfDistance);
            }
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            _item = new VisitRecordEntity(_tmpId,_tmpLandmarkId,_tmpLandmarkName,_tmpVisitTimestamp,_tmpDistance,_tmpStatus);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
