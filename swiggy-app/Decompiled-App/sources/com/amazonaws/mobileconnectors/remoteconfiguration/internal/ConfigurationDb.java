package com.amazonaws.mobileconnectors.remoteconfiguration.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.camera.camera2.internal.l;
import com.amazonaws.mobileconnectors.remoteconfiguration.Configuration;
import com.amazonaws.mobileconnectors.remoteconfiguration.exceptions.ConfigurationNotFoundException;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.gear.Checks;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfigurationImpl;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.gson.internal.c;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import defpackage.e;
import defpackage.w;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class ConfigurationDb {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f14848d = {"json", "timestamp"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f14849e = {"json", "timestamp", "entity_tag", FirebaseAnalytics.Param.ORIGIN};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Map<String, ConfigurationDb> f14850f = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f14851a;
    public SQLiteDatabase b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f14852c = new AtomicInteger(0);

    @Instrumented
    public static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File f14853a;

        public a(Context context, String str) {
            super(context, a(str), (SQLiteDatabase.CursorFactory) null, 2);
            this.f14853a = context.getDatabasePath(a(str));
        }

        public static String a(String str) {
            return l.o(str, "_ConfigurationCache.db");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) throws Throwable {
            String[] strArr = ConfigurationDb.f14848d;
            boolean z = true;
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add("CREATE TABLE configuration (_id INTEGER PRIMARY KEY, json TEXT, origin INTEGER NOT NULL CHECK (origin IN (1,2,3)), timestamp INTEGER, entity_tag TEXT);");
                sQLiteDatabase.beginTransaction();
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, (String) it.next());
                        String[] strArr2 = ConfigurationDb.f14848d;
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                    sQLiteDatabase.endTransaction();
                    try {
                        String[] strArr3 = ConfigurationDb.f14848d;
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                        if (z) {
                            this.f14853a.delete();
                            String[] strArr4 = ConfigurationDb.f14848d;
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    sQLiteDatabase.endTransaction();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            throw new DowngradeException();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            super.onOpen(sQLiteDatabase);
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("PRAGMA foreign_keys=ON;");
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, "PRAGMA foreign_keys=ON;");
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
            if (i2 != 1 || i3 != 2) {
                c.t(w.g(i2, i3, "Illegal upgrade: ", " to "));
                return;
            }
            String[] strArr = ConfigurationDb.f14848d;
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP INDEX e_tag_idx_configuration;");
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP INDEX e_tag_idx_configuration;");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP INDEX configuration_type_idx_configuration;");
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP INDEX configuration_type_idx_configuration;");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("ALTER TABLE configuration RENAME TO configuration_old;");
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE configuration RENAME TO configuration_old;");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("CREATE TABLE configuration (_id INTEGER PRIMARY KEY, json TEXT, origin INTEGER NOT NULL CHECK (origin IN (1,2,3)), timestamp INTEGER, entity_tag TEXT);");
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE configuration (_id INTEGER PRIMARY KEY, json TEXT, origin INTEGER NOT NULL CHECK (origin IN (1,2,3)), timestamp INTEGER, entity_tag TEXT);");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("INSERT INTO configuration(_id, json, origin, entity_tag, timestamp) SELECT _id, value, CASE WHEN e_tag IS NULL THEN 1 ELSE 2 END AS origin, e_tag, last_load_time FROM configuration_old WHERE configuration_type = 1;");
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, "INSERT INTO configuration(_id, json, origin, entity_tag, timestamp) SELECT _id, value, CASE WHEN e_tag IS NULL THEN 1 ELSE 2 END AS origin, e_tag, last_load_time FROM configuration_old WHERE configuration_type = 1;");
            }
            if (sQLiteDatabase == null) {
                sQLiteDatabase.execSQL("DROP TABLE configuration_old;");
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE configuration_old;");
            }
        }
    }

    public ConfigurationDb(a aVar) {
        this.f14851a = aVar;
    }

    public static ConfigurationDb getOrCreateInstance(Context context, String str) {
        ConfigurationDb configurationDb;
        String strReplace = str.replace(RemoteSettings.FORWARD_SLASH_STRING, "");
        Map<String, ConfigurationDb> map = f14850f;
        synchronized (map) {
            configurationDb = map.get(strReplace);
            if (configurationDb == null) {
                a aVar = new a(context, strReplace);
                try {
                    aVar.getWritableDatabase();
                } catch (DowngradeException unused) {
                    context.deleteDatabase(a.a(strReplace));
                    aVar = new a(context, strReplace);
                }
                ConfigurationDb configurationDb2 = new ConfigurationDb(aVar);
                f14850f.put(strReplace, configurationDb2);
                configurationDb = configurationDb2;
            }
        }
        return configurationDb;
    }

    public final void a(SQLiteDatabase sQLiteDatabase, String str, int i2, Long l2, String str2) {
        Integer numValueOf = Integer.valueOf(i2);
        ContentValues contentValues = new ContentValues();
        if (str != null) {
            contentValues.put("json", str);
        } else {
            contentValues.putNull("json");
        }
        contentValues.put(FirebaseAnalytics.Param.ORIGIN, numValueOf);
        if (l2 != null) {
            contentValues.put("timestamp", l2);
        } else {
            contentValues.putNull("timestamp");
        }
        if (str2 != null) {
            contentValues.put("entity_tag", str2);
        } else {
            contentValues.putNull("entity_tag");
        }
        if (!a(sQLiteDatabase)) {
            if (sQLiteDatabase == null) {
                sQLiteDatabase.insertOrThrow(CLConstants.INPUT_CONFIGURATION, null, contentValues);
            } else {
                SQLiteInstrumentation.insertOrThrow(sQLiteDatabase, CLConstants.INPUT_CONFIGURATION, null, contentValues);
            }
            contentValues.toString();
            return;
        }
        int iUpdate = sQLiteDatabase == null ? sQLiteDatabase.update(CLConstants.INPUT_CONFIGURATION, contentValues, null, null) : SQLiteInstrumentation.update(sQLiteDatabase, CLConstants.INPUT_CONFIGURATION, contentValues, null, null);
        if (iUpdate == 1) {
            contentValues.toString();
        } else {
            e.f(l.j(iUpdate, "Updated ", " rows while was intending to update one and only one row in configuration"));
        }
    }

    public synchronized SQLiteDatabase b() {
        try {
            if (this.f14852c.incrementAndGet() == 1) {
                this.b = this.f14851a.getWritableDatabase();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    public synchronized void deleteConfiguration() {
        SQLiteDatabase sQLiteDatabaseB;
        Throwable th;
        try {
            try {
                sQLiteDatabaseB = b();
                try {
                    sQLiteDatabaseB.beginTransaction();
                    SQLiteInstrumentation.delete(sQLiteDatabaseB, CLConstants.INPUT_CONFIGURATION, null, null);
                    sQLiteDatabaseB.setTransactionSuccessful();
                    sQLiteDatabaseB.endTransaction();
                    a();
                } catch (Throwable th2) {
                    th = th2;
                    if (sQLiteDatabaseB != null) {
                        sQLiteDatabaseB.endTransaction();
                    }
                    a();
                    throw th;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        } catch (Throwable th4) {
            sQLiteDatabaseB = null;
            th = th4;
        }
    }

    public synchronized Configuration readConfiguration() throws ConfigurationNotFoundException {
        SQLiteDatabase sQLiteDatabaseB;
        Configuration configurationA;
        Cursor cursor = null;
        try {
            try {
                sQLiteDatabaseB = b();
                try {
                    sQLiteDatabaseB.beginTransaction();
                    Cursor cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseB, CLConstants.INPUT_CONFIGURATION, f14848d, null, null, null, null, null);
                    sQLiteDatabaseB.setTransactionSuccessful();
                    if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                        throw new ConfigurationNotFoundException("Configuration not found");
                    }
                    configurationA = a(cursorQuery);
                    cursorQuery.close();
                    sQLiteDatabaseB.endTransaction();
                    a();
                } catch (Throwable th) {
                    th = th;
                    if (0 != 0) {
                        cursor.close();
                    }
                    if (sQLiteDatabaseB != null) {
                        sQLiteDatabaseB.endTransaction();
                    }
                    a();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabaseB = null;
        }
        return configurationA;
    }

    public synchronized RemoteConfiguration readRemoteConfiguration(String str) {
        Throwable th;
        SQLiteDatabase sQLiteDatabaseB;
        Cursor cursor = null;
        try {
            try {
                sQLiteDatabaseB = b();
                try {
                    sQLiteDatabaseB.beginTransaction();
                    Cursor cursorQuery = SQLiteInstrumentation.query(sQLiteDatabaseB, CLConstants.INPUT_CONFIGURATION, f14849e, null, null, null, null, null);
                    try {
                        sQLiteDatabaseB.setTransactionSuccessful();
                        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            sQLiteDatabaseB.endTransaction();
                            a();
                            return null;
                        }
                        RemoteConfigurationImpl remoteConfigurationImpl = new RemoteConfigurationImpl(a(cursorQuery), str, cursorQuery.getInt(3), cursorQuery.getString(2), false);
                        cursorQuery.close();
                        sQLiteDatabaseB.endTransaction();
                        a();
                        return remoteConfigurationImpl;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (sQLiteDatabaseB != null) {
                            sQLiteDatabaseB.endTransaction();
                        }
                        a();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
            sQLiteDatabaseB = null;
        }
    }

    public void saveConfiguration(RemoteConfiguration remoteConfiguration) throws Throwable {
        ConfigurationDb configurationDb;
        Throwable th;
        SQLiteDatabase sQLiteDatabaseB;
        if (remoteConfiguration == null) {
            c.s("The RemoteConfiguration may not be null");
            return;
        }
        if (remoteConfiguration.getConfiguration() == null) {
            c.s("The contained Configuration may not be null");
            return;
        }
        if (remoteConfiguration.getConfiguration().getTimestamp() == null) {
            c.s("The Configuration's timestamp may not be null");
            return;
        }
        String asJsonString = remoteConfiguration.getConfiguration().getAsJsonString();
        int origin = remoteConfiguration.getOrigin();
        Long lValueOf = Long.valueOf(remoteConfiguration.getConfiguration().getTimestamp().getTime());
        String entityTag = remoteConfiguration.getEntityTag();
        synchronized (this) {
            try {
                try {
                    Checks.checkNotNull(asJsonString, "configuration cannot be null");
                    Checks.checkNotNull(lValueOf, "timestamp cannot be null for non-default configuration");
                    try {
                        sQLiteDatabaseB = b();
                        try {
                            sQLiteDatabaseB.beginTransaction();
                            configurationDb = this;
                            try {
                                configurationDb.a(sQLiteDatabaseB, asJsonString, origin, lValueOf, entityTag);
                                sQLiteDatabaseB.setTransactionSuccessful();
                                sQLiteDatabaseB.endTransaction();
                                configurationDb.a();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                th = th;
                                if (sQLiteDatabaseB != null) {
                                    sQLiteDatabaseB.endTransaction();
                                }
                                configurationDb.a();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            configurationDb = this;
                        }
                    } catch (Throwable th4) {
                        configurationDb = this;
                        th = th4;
                        sQLiteDatabaseB = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        }
        throw th;
    }

    public final synchronized void a() {
        SQLiteDatabase sQLiteDatabase;
        if (this.f14852c.decrementAndGet() == 0 && (sQLiteDatabase = this.b) != null) {
            sQLiteDatabase.close();
        }
    }

    public final boolean a(SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {"_id"};
        Cursor cursorQuery = sQLiteDatabase == null ? sQLiteDatabase.query(CLConstants.INPUT_CONFIGURATION, strArr, null, null, null, null, null, "1") : SQLiteInstrumentation.query(sQLiteDatabase, CLConstants.INPUT_CONFIGURATION, strArr, null, null, null, null, null, "1");
        if (cursorQuery == null) {
            return false;
        }
        boolean zMoveToFirst = cursorQuery.moveToFirst();
        cursorQuery.close();
        return zMoveToFirst;
    }

    public final Configuration a(Cursor cursor) {
        if (cursor.getString(0) != null) {
            return new ConfigurationImpl(cursor.getString(0), cursor.isNull(1) ? null : new Date(cursor.getLong(1)));
        }
        throw new ConfigurationNotFoundException("Configuration not found");
    }
}
