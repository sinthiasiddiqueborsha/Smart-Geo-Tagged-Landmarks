package com.example.smartlandmarks.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.smartlandmarks.data.local.entity.PendingQueueEntity;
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
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PendingQueueDao_Impl implements PendingQueueDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PendingQueueEntity> __insertionAdapterOfPendingQueueEntity;

  private final EntityDeletionOrUpdateAdapter<PendingQueueEntity> __deletionAdapterOfPendingQueueEntity;

  public PendingQueueDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPendingQueueEntity = new EntityInsertionAdapter<PendingQueueEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `pending_queue` (`id`,`landmarkId`,`userLat`,`userLon`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PendingQueueEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getLandmarkId());
        statement.bindDouble(3, entity.getUserLat());
        statement.bindDouble(4, entity.getUserLon());
        statement.bindLong(5, entity.getTimestamp());
      }
    };
    this.__deletionAdapterOfPendingQueueEntity = new EntityDeletionOrUpdateAdapter<PendingQueueEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `pending_queue` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PendingQueueEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public Object insertPending(final PendingQueueEntity pending,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPendingQueueEntity.insert(pending);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deletePending(final PendingQueueEntity pending,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPendingQueueEntity.handle(pending);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object getAllPending(final Continuation<? super List<PendingQueueEntity>> $completion) {
    final String _sql = "SELECT * FROM pending_queue";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<PendingQueueEntity>>() {
      @Override
      @NonNull
      public List<PendingQueueEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfLandmarkId = CursorUtil.getColumnIndexOrThrow(_cursor, "landmarkId");
          final int _cursorIndexOfUserLat = CursorUtil.getColumnIndexOrThrow(_cursor, "userLat");
          final int _cursorIndexOfUserLon = CursorUtil.getColumnIndexOrThrow(_cursor, "userLon");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final List<PendingQueueEntity> _result = new ArrayList<PendingQueueEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PendingQueueEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final int _tmpLandmarkId;
            _tmpLandmarkId = _cursor.getInt(_cursorIndexOfLandmarkId);
            final double _tmpUserLat;
            _tmpUserLat = _cursor.getDouble(_cursorIndexOfUserLat);
            final double _tmpUserLon;
            _tmpUserLon = _cursor.getDouble(_cursorIndexOfUserLon);
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new PendingQueueEntity(_tmpId,_tmpLandmarkId,_tmpUserLat,_tmpUserLon,_tmpTimestamp);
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
