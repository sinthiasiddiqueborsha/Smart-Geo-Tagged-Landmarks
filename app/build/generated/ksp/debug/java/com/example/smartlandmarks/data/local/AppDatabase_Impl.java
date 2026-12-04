package com.example.smartlandmarks.data.local;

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
import com.example.smartlandmarks.data.local.dao.LandmarkDao;
import com.example.smartlandmarks.data.local.dao.LandmarkDao_Impl;
import com.example.smartlandmarks.data.local.dao.PendingQueueDao;
import com.example.smartlandmarks.data.local.dao.PendingQueueDao_Impl;
import com.example.smartlandmarks.data.local.dao.VisitRecordDao;
import com.example.smartlandmarks.data.local.dao.VisitRecordDao_Impl;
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
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile LandmarkDao _landmarkDao;

  private volatile VisitRecordDao _visitRecordDao;

  private volatile PendingQueueDao _pendingQueueDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `landmarks` (`id` INTEGER NOT NULL, `title` TEXT, `lat` REAL, `lon` REAL, `image` TEXT, `isActive` INTEGER NOT NULL, `visitCount` INTEGER NOT NULL, `avgDistance` REAL, `score` REAL NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `visit_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `landmarkId` INTEGER NOT NULL, `landmarkName` TEXT NOT NULL, `visitTimestamp` INTEGER NOT NULL, `distance` REAL, `status` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `pending_queue` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `landmarkId` INTEGER NOT NULL, `userLat` REAL NOT NULL, `userLon` REAL NOT NULL, `timestamp` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e6dc7664ad183c57d197e298e121d3e1')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `landmarks`");
        db.execSQL("DROP TABLE IF EXISTS `visit_history`");
        db.execSQL("DROP TABLE IF EXISTS `pending_queue`");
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
        final HashMap<String, TableInfo.Column> _columnsLandmarks = new HashMap<String, TableInfo.Column>(9);
        _columnsLandmarks.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLandmarks.put("title", new TableInfo.Column("title", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLandmarks.put("lat", new TableInfo.Column("lat", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLandmarks.put("lon", new TableInfo.Column("lon", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLandmarks.put("image", new TableInfo.Column("image", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLandmarks.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLandmarks.put("visitCount", new TableInfo.Column("visitCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLandmarks.put("avgDistance", new TableInfo.Column("avgDistance", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLandmarks.put("score", new TableInfo.Column("score", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysLandmarks = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesLandmarks = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLandmarks = new TableInfo("landmarks", _columnsLandmarks, _foreignKeysLandmarks, _indicesLandmarks);
        final TableInfo _existingLandmarks = TableInfo.read(db, "landmarks");
        if (!_infoLandmarks.equals(_existingLandmarks)) {
          return new RoomOpenHelper.ValidationResult(false, "landmarks(com.example.smartlandmarks.data.local.entity.LandmarkEntity).\n"
                  + " Expected:\n" + _infoLandmarks + "\n"
                  + " Found:\n" + _existingLandmarks);
        }
        final HashMap<String, TableInfo.Column> _columnsVisitHistory = new HashMap<String, TableInfo.Column>(6);
        _columnsVisitHistory.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitHistory.put("landmarkId", new TableInfo.Column("landmarkId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitHistory.put("landmarkName", new TableInfo.Column("landmarkName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitHistory.put("visitTimestamp", new TableInfo.Column("visitTimestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitHistory.put("distance", new TableInfo.Column("distance", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVisitHistory.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysVisitHistory = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesVisitHistory = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoVisitHistory = new TableInfo("visit_history", _columnsVisitHistory, _foreignKeysVisitHistory, _indicesVisitHistory);
        final TableInfo _existingVisitHistory = TableInfo.read(db, "visit_history");
        if (!_infoVisitHistory.equals(_existingVisitHistory)) {
          return new RoomOpenHelper.ValidationResult(false, "visit_history(com.example.smartlandmarks.data.local.entity.VisitRecordEntity).\n"
                  + " Expected:\n" + _infoVisitHistory + "\n"
                  + " Found:\n" + _existingVisitHistory);
        }
        final HashMap<String, TableInfo.Column> _columnsPendingQueue = new HashMap<String, TableInfo.Column>(5);
        _columnsPendingQueue.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPendingQueue.put("landmarkId", new TableInfo.Column("landmarkId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPendingQueue.put("userLat", new TableInfo.Column("userLat", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPendingQueue.put("userLon", new TableInfo.Column("userLon", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPendingQueue.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPendingQueue = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPendingQueue = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPendingQueue = new TableInfo("pending_queue", _columnsPendingQueue, _foreignKeysPendingQueue, _indicesPendingQueue);
        final TableInfo _existingPendingQueue = TableInfo.read(db, "pending_queue");
        if (!_infoPendingQueue.equals(_existingPendingQueue)) {
          return new RoomOpenHelper.ValidationResult(false, "pending_queue(com.example.smartlandmarks.data.local.entity.PendingQueueEntity).\n"
                  + " Expected:\n" + _infoPendingQueue + "\n"
                  + " Found:\n" + _existingPendingQueue);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "e6dc7664ad183c57d197e298e121d3e1", "73e3ec067c93a58ba15190612f92115a");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "landmarks","visit_history","pending_queue");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `landmarks`");
      _db.execSQL("DELETE FROM `visit_history`");
      _db.execSQL("DELETE FROM `pending_queue`");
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
    _typeConvertersMap.put(LandmarkDao.class, LandmarkDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(VisitRecordDao.class, VisitRecordDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PendingQueueDao.class, PendingQueueDao_Impl.getRequiredConverters());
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
  public LandmarkDao landmarkDao() {
    if (_landmarkDao != null) {
      return _landmarkDao;
    } else {
      synchronized(this) {
        if(_landmarkDao == null) {
          _landmarkDao = new LandmarkDao_Impl(this);
        }
        return _landmarkDao;
      }
    }
  }

  @Override
  public VisitRecordDao visitRecordDao() {
    if (_visitRecordDao != null) {
      return _visitRecordDao;
    } else {
      synchronized(this) {
        if(_visitRecordDao == null) {
          _visitRecordDao = new VisitRecordDao_Impl(this);
        }
        return _visitRecordDao;
      }
    }
  }

  @Override
  public PendingQueueDao pendingQueueDao() {
    if (_pendingQueueDao != null) {
      return _pendingQueueDao;
    } else {
      synchronized(this) {
        if(_pendingQueueDao == null) {
          _pendingQueueDao = new PendingQueueDao_Impl(this);
        }
        return _pendingQueueDao;
      }
    }
  }
}
