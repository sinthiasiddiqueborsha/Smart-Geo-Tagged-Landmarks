package com.example.smartlandmarks.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.smartlandmarks.data.local.entity.LandmarkEntity;
import java.lang.Class;
import java.lang.Double;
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
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class LandmarkDao_Impl implements LandmarkDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<LandmarkEntity> __insertionAdapterOfLandmarkEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllLandmarks;

  public LandmarkDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLandmarkEntity = new EntityInsertionAdapter<LandmarkEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `landmarks` (`id`,`title`,`lat`,`lon`,`image`,`isActive`,`visitCount`,`avgDistance`,`score`) VALUES (?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LandmarkEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getTitle() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getTitle());
        }
        if (entity.getLat() == null) {
          statement.bindNull(3);
        } else {
          statement.bindDouble(3, entity.getLat());
        }
        if (entity.getLon() == null) {
          statement.bindNull(4);
        } else {
          statement.bindDouble(4, entity.getLon());
        }
        if (entity.getImage() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getImage());
        }
        statement.bindLong(6, entity.isActive());
        statement.bindLong(7, entity.getVisitCount());
        if (entity.getAvgDistance() == null) {
          statement.bindNull(8);
        } else {
          statement.bindDouble(8, entity.getAvgDistance());
        }
        statement.bindDouble(9, entity.getScore());
      }
    };
    this.__preparedStmtOfDeleteAllLandmarks = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM landmarks";
        return _query;
      }
    };
  }

  @Override
  public Object insertLandmarks(final List<LandmarkEntity> landmarks,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfLandmarkEntity.insert(landmarks);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertLandmark(final LandmarkEntity landmark,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfLandmarkEntity.insert(landmark);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAllLandmarks(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllLandmarks.acquire();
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
          __preparedStmtOfDeleteAllLandmarks.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<LandmarkEntity>> getAllLandmarks() {
    final String _sql = "SELECT * FROM landmarks WHERE isActive != 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"landmarks"}, new Callable<List<LandmarkEntity>>() {
      @Override
      @NonNull
      public List<LandmarkEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfLat = CursorUtil.getColumnIndexOrThrow(_cursor, "lat");
          final int _cursorIndexOfLon = CursorUtil.getColumnIndexOrThrow(_cursor, "lon");
          final int _cursorIndexOfImage = CursorUtil.getColumnIndexOrThrow(_cursor, "image");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfVisitCount = CursorUtil.getColumnIndexOrThrow(_cursor, "visitCount");
          final int _cursorIndexOfAvgDistance = CursorUtil.getColumnIndexOrThrow(_cursor, "avgDistance");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final List<LandmarkEntity> _result = new ArrayList<LandmarkEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LandmarkEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final Double _tmpLat;
            if (_cursor.isNull(_cursorIndexOfLat)) {
              _tmpLat = null;
            } else {
              _tmpLat = _cursor.getDouble(_cursorIndexOfLat);
            }
            final Double _tmpLon;
            if (_cursor.isNull(_cursorIndexOfLon)) {
              _tmpLon = null;
            } else {
              _tmpLon = _cursor.getDouble(_cursorIndexOfLon);
            }
            final String _tmpImage;
            if (_cursor.isNull(_cursorIndexOfImage)) {
              _tmpImage = null;
            } else {
              _tmpImage = _cursor.getString(_cursorIndexOfImage);
            }
            final int _tmpIsActive;
            _tmpIsActive = _cursor.getInt(_cursorIndexOfIsActive);
            final int _tmpVisitCount;
            _tmpVisitCount = _cursor.getInt(_cursorIndexOfVisitCount);
            final Double _tmpAvgDistance;
            if (_cursor.isNull(_cursorIndexOfAvgDistance)) {
              _tmpAvgDistance = null;
            } else {
              _tmpAvgDistance = _cursor.getDouble(_cursorIndexOfAvgDistance);
            }
            final double _tmpScore;
            _tmpScore = _cursor.getDouble(_cursorIndexOfScore);
            _item = new LandmarkEntity(_tmpId,_tmpTitle,_tmpLat,_tmpLon,_tmpImage,_tmpIsActive,_tmpVisitCount,_tmpAvgDistance,_tmpScore);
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
  public Object getAllLandmarksSync(final Continuation<? super List<LandmarkEntity>> $completion) {
    final String _sql = "SELECT * FROM landmarks WHERE isActive != 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<LandmarkEntity>>() {
      @Override
      @NonNull
      public List<LandmarkEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfLat = CursorUtil.getColumnIndexOrThrow(_cursor, "lat");
          final int _cursorIndexOfLon = CursorUtil.getColumnIndexOrThrow(_cursor, "lon");
          final int _cursorIndexOfImage = CursorUtil.getColumnIndexOrThrow(_cursor, "image");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfVisitCount = CursorUtil.getColumnIndexOrThrow(_cursor, "visitCount");
          final int _cursorIndexOfAvgDistance = CursorUtil.getColumnIndexOrThrow(_cursor, "avgDistance");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final List<LandmarkEntity> _result = new ArrayList<LandmarkEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LandmarkEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final Double _tmpLat;
            if (_cursor.isNull(_cursorIndexOfLat)) {
              _tmpLat = null;
            } else {
              _tmpLat = _cursor.getDouble(_cursorIndexOfLat);
            }
            final Double _tmpLon;
            if (_cursor.isNull(_cursorIndexOfLon)) {
              _tmpLon = null;
            } else {
              _tmpLon = _cursor.getDouble(_cursorIndexOfLon);
            }
            final String _tmpImage;
            if (_cursor.isNull(_cursorIndexOfImage)) {
              _tmpImage = null;
            } else {
              _tmpImage = _cursor.getString(_cursorIndexOfImage);
            }
            final int _tmpIsActive;
            _tmpIsActive = _cursor.getInt(_cursorIndexOfIsActive);
            final int _tmpVisitCount;
            _tmpVisitCount = _cursor.getInt(_cursorIndexOfVisitCount);
            final Double _tmpAvgDistance;
            if (_cursor.isNull(_cursorIndexOfAvgDistance)) {
              _tmpAvgDistance = null;
            } else {
              _tmpAvgDistance = _cursor.getDouble(_cursorIndexOfAvgDistance);
            }
            final double _tmpScore;
            _tmpScore = _cursor.getDouble(_cursorIndexOfScore);
            _item = new LandmarkEntity(_tmpId,_tmpTitle,_tmpLat,_tmpLon,_tmpImage,_tmpIsActive,_tmpVisitCount,_tmpAvgDistance,_tmpScore);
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
