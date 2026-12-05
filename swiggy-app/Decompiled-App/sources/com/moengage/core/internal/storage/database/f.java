package com.moengage.core.internal.storage.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.core.internal.model.DataTypes;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.storage.h;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final class f extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24590a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24591c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Context context, t tVar, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 25);
        context.getClass();
        tVar.getClass();
        this.f24590a = context;
        this.b = tVar;
        this.f24591c = "Core_DatabaseHelper";
    }

    public static String a(f fVar) {
        return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion24(): completed");
    }

    public static String d(f fVar) {
        return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion20() : completed");
    }

    public static String e(f fVar) {
        return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion23() : completed");
    }

    public static String k(f fVar) {
        return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion25(): completed");
    }

    public static String q(f fVar) {
        return l.v(new StringBuilder(), fVar.f24591c, " upgradeToVersion22() : completed");
    }

    public final void C0(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g gVarA;
        d dVar;
        t tVar = this.b;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 27), 7);
            sQLiteDatabase.beginTransaction();
            k0(sQLiteDatabase);
            sQLiteDatabase.setTransactionSuccessful();
            gVarA = tVar.a();
            dVar = new d(this, 28);
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(this, 29), 4);
                gVarA = tVar.a();
                dVar = new d(this, 28);
            } finally {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 28), 7);
                sQLiteDatabase.endTransaction();
            }
        }
        com.moengage.core.internal.logger.g.a(gVarA, 0, null, null, dVar, 7);
    }

    public final void D0(SQLiteDatabase sQLiteDatabase) {
        t tVar = this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 4), 7);
        sQLiteDatabase.beginTransaction();
        try {
            I(sQLiteDatabase);
            V(sQLiteDatabase);
            S(sQLiteDatabase);
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS moeints");
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS moemsgs");
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS moeinappmsgs");
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(this, 5), 4);
            } finally {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    public final void E(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 6), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS CARDS ( _id INTEGER PRIMARY KEY, card_id TEXT, category TEXT, campaign_state TEXT, visibility_status TEXT, last_updated_time INTEGER, campaign_payload TEXT, is_pinned INTEGER, deletion_time INTEGER, is_new_card INTEGER, is_deleted INTEGER DEFAULT 0, priority INTEGER DEFAULT 0  ) ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS CARDS ( _id INTEGER PRIMARY KEY, card_id TEXT, category TEXT, campaign_state TEXT, visibility_status TEXT, last_updated_time INTEGER, campaign_payload TEXT, is_pinned INTEGER, deletion_time INTEGER, is_new_card INTEGER, is_deleted INTEGER DEFAULT 0, priority INTEGER DEFAULT 0  ) ");
        }
    }

    public final void E0(SQLiteDatabase sQLiteDatabase) {
        t tVar = this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, 0), 7);
        sQLiteDatabase.beginTransaction();
        try {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS CHATS");
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new e(this, 1), 4);
            } finally {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    public final void F0(SQLiteDatabase sQLiteDatabase) {
        t tVar = this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 25), 7);
        sQLiteDatabase.beginTransaction();
        try {
            if (in.swiggy.android.widget.grid.rxcards.view.di.b.n0(sQLiteDatabase)) {
                SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE INAPPS ADD COLUMN TYPE INTEGER");
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(this, 26), 4);
            } finally {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    public final void G(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 2), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS CRASH_DATA ( _id INTEGER PRIMARY KEY, trace TEXT, crash_time INTEGER, crash_id TEXT  ) ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS CRASH_DATA ( _id INTEGER PRIMARY KEY, trace TEXT, crash_time INTEGER, crash_id TEXT  ) ");
        }
    }

    public final void H(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 12), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS CUSTOM_DEVICE_ATTRIBUTES ( _id INTEGER PRIMARY KEY, name TEXT, value TEXT, tracked_time INTEGER DEFAULT 0, datatype TEXT, sync_status INTEGER DEFAULT 0 ) ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS CUSTOM_DEVICE_ATTRIBUTES ( _id INTEGER PRIMARY KEY, name TEXT, value TEXT, tracked_time INTEGER DEFAULT 0, datatype TEXT, sync_status INTEGER DEFAULT 0 ) ");
        }
    }

    public final void H0(SQLiteDatabase sQLiteDatabase) {
        t tVar = this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, 5), 7);
        sQLiteDatabase.beginTransaction();
        try {
            I(sQLiteDatabase);
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS EVENTS");
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new e(this, 6), 4);
            } finally {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    public final void I(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 18), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS DATAPOINTS ( _id INTEGER PRIMARY KEY, gtime INTEGER, details TEXT  ); ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS DATAPOINTS ( _id INTEGER PRIMARY KEY, gtime INTEGER, details TEXT  ); ");
        }
    }

    public final void M(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 15), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS USERATTRIBUTES ( _id INTEGER PRIMARY KEY, attribute_name TEXT, attribute_value TEXT ); ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS USERATTRIBUTES ( _id INTEGER PRIMARY KEY, attribute_name TEXT, attribute_value TEXT ); ");
        }
    }

    public final void P(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 5), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS DEVICE_TRIGGERS ( _id INTEGER PRIMARY KEY, campaign_id TEXT, event_name TEXT, payload TEXT, campaign_payload TEXT, campaign_type TEXT, max_count INTEGER DEFAULT 0, minimum_delay INTEGER DEFAULT 0, should_show_offline INTEGER DEFAULT 0, max_sync_delay_time INTEGER DEFAULT 0, expiry_time INTEGER, priority INTEGER DEFAULT 3, last_show_time INTEGER DEFAULT 0, show_count INTEGER DEFAULT 0, last_updated_time INTEGER DEFAULT 0, status TEXT, should_ignore_dnd INTEGER DEFAULT 0, delay_before_showing INTEGER DEFAULT 0  ) ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS DEVICE_TRIGGERS ( _id INTEGER PRIMARY KEY, campaign_id TEXT, event_name TEXT, payload TEXT, campaign_payload TEXT, campaign_type TEXT, max_count INTEGER DEFAULT 0, minimum_delay INTEGER DEFAULT 0, should_show_offline INTEGER DEFAULT 0, max_sync_delay_time INTEGER DEFAULT 0, expiry_time INTEGER, priority INTEGER DEFAULT 3, last_show_time INTEGER DEFAULT 0, show_count INTEGER DEFAULT 0, last_updated_time INTEGER DEFAULT 0, status TEXT, should_ignore_dnd INTEGER DEFAULT 0, delay_before_showing INTEGER DEFAULT 0  ) ");
        }
    }

    public final void P0(SQLiteDatabase sQLiteDatabase) {
        t tVar = this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 1), 7);
        sQLiteDatabase.beginTransaction();
        try {
            r(sQLiteDatabase);
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(this, 2), 4);
            } finally {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    public final void Q(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 10), 7);
        SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS INAPP_STATS ( _id INTEGER PRIMARY KEY, timestamp INTEGER, payload TEXT, request_id TEXT, version INTEGER DEFAULT 1  ) ");
    }

    public final void S(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 7), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS INAPPMSG ( _id INTEGER PRIMARY KEY, gtime INTEGER, campaign_id TEXT, align_type TEXT, inapp_type TEXT, ttl INTEGER DEFAULT 0, min_delay INTEGER DEFAULT 0, max_times INTEGER DEFAULT 0, shown_count INTEGER DEFAULT 0, persistent INTEGER DEFAULT 0, priority INTEGER DEFAULT 0, context TEXT, last_shown INTEGER DEFAULT 0, is_clicked INTEGER DEFAULT 0, has_errors INTEGER DEFAULT 0, auto_dismiss INTEGER DEFAULT 0, cancelable INTEGER DEFAULT 0, content TEXT, show_only_in TEXT, status TEXT, dim_style TEXT );");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS INAPPMSG ( _id INTEGER PRIMARY KEY, gtime INTEGER, campaign_id TEXT, align_type TEXT, inapp_type TEXT, ttl INTEGER DEFAULT 0, min_delay INTEGER DEFAULT 0, max_times INTEGER DEFAULT 0, shown_count INTEGER DEFAULT 0, persistent INTEGER DEFAULT 0, priority INTEGER DEFAULT 0, context TEXT, last_shown INTEGER DEFAULT 0, is_clicked INTEGER DEFAULT 0, has_errors INTEGER DEFAULT 0, auto_dismiss INTEGER DEFAULT 0, cancelable INTEGER DEFAULT 0, content TEXT, show_only_in TEXT, status TEXT, dim_style TEXT );");
        }
    }

    public final void U(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 16), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS INAPP_V3 ( _id INTEGER PRIMARY KEY, campaign_id TEXT, type TEXT, status TEXT, state TEXT, priority INTEGER, last_updated_time INTEGER, template_type TEXT, deletion_time INTEGER, last_received_time INTEGER DEFAULT 0, campaign_meta TEXT  ) ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS INAPP_V3 ( _id INTEGER PRIMARY KEY, campaign_id TEXT, type TEXT, status TEXT, state TEXT, priority INTEGER, last_updated_time INTEGER, template_type TEXT, deletion_time INTEGER, last_received_time INTEGER DEFAULT 0, campaign_meta TEXT  ) ");
        }
    }

    public final void V(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 17), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS MESSAGES ( _id INTEGER PRIMARY KEY, msg TEXT, msgclicked INTEGER DEFAULT 0, msgttl INTEGER, gtime INTEGER, msg_tag TEXT, campaign_id TEXT )");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS MESSAGES ( _id INTEGER PRIMARY KEY, msg TEXT, msgclicked INTEGER DEFAULT 0, msgttl INTEGER, gtime INTEGER, msg_tag TEXT, campaign_id TEXT )");
        }
    }

    public final void W(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 19), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS KEY_VALUE_STORE ( _id INTEGER PRIMARY KEY, key TEXT, value TEXT, timestamp INTEGER  ) ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS KEY_VALUE_STORE ( _id INTEGER PRIMARY KEY, key TEXT, value TEXT, timestamp INTEGER  ) ");
        }
    }

    public final void X(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 1), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS SYNCED_CRASHES ( _id INTEGER PRIMARY KEY, trace TEXT, synced_time INTEGER  ) ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS SYNCED_CRASHES ( _id INTEGER PRIMARY KEY, trace TEXT, synced_time INTEGER  ) ");
        }
    }

    public final void b0(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 14), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS PUSH_REPOST_CAMPAIGNS ( _id INTEGER PRIMARY KEY, campaign_id TEXT, campaign_payload TEXT, expiry_time INTEGER );");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS PUSH_REPOST_CAMPAIGNS ( _id INTEGER PRIMARY KEY, campaign_id TEXT, campaign_payload TEXT, expiry_time INTEGER );");
        }
    }

    public final void f0(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 11), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS TEST_INAPP_BATCH_DATA ( _id INTEGER PRIMARY KEY, batch_data TEXT, bid TEXT ) ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS TEST_INAPP_BATCH_DATA ( _id INTEGER PRIMARY KEY, batch_data TEXT, bid TEXT ) ");
        }
    }

    public final void g0(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 8), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS TEST_INAPP_DATAPOINTS ( _id INTEGER PRIMARY KEY, gtime INTEGER, details TEXT, campaign_id TEXT ) ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS TEST_INAPP_DATAPOINTS ( _id INTEGER PRIMARY KEY, gtime INTEGER, details TEXT, campaign_id TEXT ) ");
        }
    }

    public final void h0(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 4), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS TRIGGERED_CAMPAIGN_PATHS ( _id INTEGER PRIMARY KEY, campaign_id TEXT, module TEXT, trigger_campaign_path TEXT, primary_event_time INTEGER DEFAULT -1, campaign_expiry_time INTEGER, time_for_secondary_event INTEGER DEFAULT -1, job_id INTEGER DEFAULT -1, last_primary_event TEXT  ) ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS TRIGGERED_CAMPAIGN_PATHS ( _id INTEGER PRIMARY KEY, campaign_id TEXT, module TEXT, trigger_campaign_path TEXT, primary_event_time INTEGER DEFAULT -1, campaign_expiry_time INTEGER, time_for_secondary_event INTEGER DEFAULT -1, job_id INTEGER DEFAULT -1, last_primary_event TEXT  ) ");
        }
    }

    public final void k0(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 21), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ULINK_DATA_POINTS ( _id INTEGER PRIMARY KEY, campaign_info TEXT, event_timestamp INTEGER, debug_meta TEXT, meta TEXT  ) ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS ULINK_DATA_POINTS ( _id INTEGER PRIMARY KEY, campaign_info TEXT, event_timestamp INTEGER, debug_meta TEXT, meta TEXT  ) ");
        }
    }

    public final void l0(SQLiteDatabase sQLiteDatabase) {
        Throwable th;
        String string;
        t tVar = this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 3), 7);
        s(sQLiteDatabase);
        Cursor cursor = null;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, 2), 7);
            sQLiteDatabase.beginTransaction();
            Cursor cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabase, "SELECT attribute_name, attribute_value FROM USERATTRIBUTES WHERE attribute_name = ?", new String[]{"USER_ATTRIBUTE_UNIQUE_ID"});
            if (cursorRawQuery != null) {
                try {
                    if (cursorRawQuery.moveToFirst() && (string = cursorRawQuery.getString(1)) != null && !StringsKt.T(string)) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.activity.compose.g(24, this, string), 7);
                        com.google.android.play.core.integrity.d dVar = h.f24596a;
                        h.c(this.f24590a, tVar).putString("user_attribute_unique_id", string);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("name", "USER_ATTRIBUTE_UNIQUE_ID");
                        contentValues.put("value", string);
                        contentValues.put("last_tracked_time", (Integer) 0);
                        contentValues.put("datatype", DataTypes.STRING.toString());
                        SQLiteInstrumentation.insert(sQLiteDatabase, "ATTRIBUTE_CACHE", null, contentValues);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorRawQuery;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new e(this, 3), 4);
                        return;
                    } finally {
                        if (cursor != null) {
                            cursor.close();
                        }
                        sQLiteDatabase.endTransaction();
                    }
                }
            }
            sQLiteDatabase.setTransactionSuccessful();
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            sQLiteDatabase.endTransaction();
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void o0(SQLiteDatabase sQLiteDatabase) {
        t tVar = this.b;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 17), 7);
            W(sQLiteDatabase);
            com.google.android.play.core.integrity.d dVar = h.f24596a;
            com.moengage.core.internal.storage.preference.c cVarC = h.c(this.f24590a, tVar);
            String string = cVarC.getString("remote_configuration", null);
            if (string == null) {
                sQLiteDatabase.endTransaction();
                return;
            }
            cVarC.e("remote_configuration");
            cVarC.e("last_config_sync_time");
            ContentValues contentValues = new ContentValues();
            contentValues.put(PayU3DS2Constants.KEY, "remote_configuration");
            contentValues.put("value", string);
            contentValues.put("timestamp", Long.valueOf(System.currentTimeMillis()));
            sQLiteDatabase.beginTransaction();
            SQLiteInstrumentation.insert(sQLiteDatabase, "KEY_VALUE_STORE", null, contentValues);
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(this, 18), 4);
            } finally {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        t tVar = this.b;
        sQLiteDatabase.getClass();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new c(this, 13), 7);
            V(sQLiteDatabase);
            S(sQLiteDatabase);
            M(sQLiteDatabase);
            v(sQLiteDatabase);
            I(sQLiteDatabase);
            u(sQLiteDatabase);
            P(sQLiteDatabase);
            s(sQLiteDatabase);
            Q(sQLiteDatabase);
            U(sQLiteDatabase);
            E(sQLiteDatabase);
            W(sQLiteDatabase);
            b0(sQLiteDatabase);
            g0(sQLiteDatabase);
            f0(sQLiteDatabase);
            h0(sQLiteDatabase);
            G(sQLiteDatabase);
            X(sQLiteDatabase);
            H(sQLiteDatabase);
            k0(sQLiteDatabase);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new c(this, 20), 4);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        t tVar = this.b;
        sQLiteDatabase.getClass();
        int i4 = 23;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new b(this, i2, i3, 0), 7);
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ref$IntRef.f87427a = i2 + 1;
            while (ref$IntRef.f87427a <= i3) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new androidx.activity.compose.g(i4, this, ref$IntRef), 7);
                switch (ref$IntRef.f87427a) {
                    case 3:
                        D0(sQLiteDatabase);
                        break;
                    case 4:
                        break;
                    case 5:
                        E0(sQLiteDatabase);
                        break;
                    case 6:
                        F0(sQLiteDatabase);
                        break;
                    case 7:
                        H0(sQLiteDatabase);
                        break;
                    case 8:
                        P0(sQLiteDatabase);
                        break;
                    case 9:
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, 7), 7);
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS INAPPS");
                        S(sQLiteDatabase);
                        r(sQLiteDatabase);
                        break;
                    case 10:
                        M(sQLiteDatabase);
                        break;
                    case 11:
                        v(sQLiteDatabase);
                        break;
                    case 12:
                        u(sQLiteDatabase);
                        break;
                    case 13:
                        P(sQLiteDatabase);
                        break;
                    case 14:
                        l0(sQLiteDatabase);
                        break;
                    case 15:
                        if (!in.swiggy.android.widget.grid.rxcards.view.di.b.R(tVar, sQLiteDatabase, FirebaseAnalytics.Param.CAMPAIGN_ID)) {
                            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 19), 7);
                            SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE MESSAGES ADD COLUMN campaign_id TEXT");
                        }
                        break;
                    case 16:
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 0), 7);
                        U(sQLiteDatabase);
                        Q(sQLiteDatabase);
                        break;
                    case 17:
                        E(sQLiteDatabase);
                        break;
                    case 18:
                        o0(sQLiteDatabase);
                        break;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        b0(sQLiteDatabase);
                        break;
                    case 20:
                        p0(sQLiteDatabase);
                        break;
                    case 21:
                        h0(sQLiteDatabase);
                        break;
                    case 22:
                        r0(sQLiteDatabase);
                        break;
                    case 23:
                        s0(sQLiteDatabase);
                        break;
                    case 24:
                        u0(sQLiteDatabase);
                        break;
                    case 25:
                        C0(sQLiteDatabase);
                        break;
                    default:
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 12), 7);
                        break;
                }
                ref$IntRef.f87427a++;
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(this, 23), 4);
        }
    }

    public final void p0(SQLiteDatabase sQLiteDatabase) {
        t tVar = this.b;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 6), 7);
            sQLiteDatabase.beginTransaction();
            g0(sQLiteDatabase);
            f0(sQLiteDatabase);
            SQLiteInstrumentation.execSQL(sQLiteDatabase, " ALTER TABLE BATCH_DATA ADD COLUMN retry_count INTEGER ");
            SQLiteInstrumentation.execSQL(sQLiteDatabase, " ALTER TABLE BATCH_DATA ADD COLUMN retry_reason STRING ");
            sQLiteDatabase.setTransactionSuccessful();
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 7), 7);
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(this, 8), 4);
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 7), 7);
            } finally {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 7), 7);
                sQLiteDatabase.endTransaction();
            }
        }
    }

    public final void r(SQLiteDatabase sQLiteDatabase) {
        t tVar = this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, 4), 7);
        if (in.swiggy.android.widget.grid.rxcards.view.di.b.R(tVar, sQLiteDatabase, "msg_tag")) {
            return;
        }
        SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE MESSAGES ADD COLUMN msg_tag TEXT");
    }

    public final void r0(SQLiteDatabase sQLiteDatabase) {
        t tVar = this.b;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 14), 7);
            sQLiteDatabase.beginTransaction();
            G(sQLiteDatabase);
            X(sQLiteDatabase);
            SQLiteInstrumentation.execSQL(sQLiteDatabase, " ALTER TABLE CAMPAIGNLIST ADD COLUMN notification_id STRING ");
            SQLiteInstrumentation.execSQL(sQLiteDatabase, " ALTER TABLE CAMPAIGNLIST ADD COLUMN sent_time INTEGER ");
            sQLiteDatabase.setTransactionSuccessful();
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 15), 7);
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(this, 16), 4);
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 15), 7);
            } finally {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 15), 7);
                sQLiteDatabase.endTransaction();
            }
        }
    }

    public final void s(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 3), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ATTRIBUTE_CACHE ( _id INTEGER PRIMARY KEY, name TEXT, value TEXT, last_tracked_time INTEGER DEFAULT 0, datatype TEXT, attribute_level TEXT DEFAULT 'PROJECT'  ) ");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS ATTRIBUTE_CACHE ( _id INTEGER PRIMARY KEY, name TEXT, value TEXT, last_tracked_time INTEGER DEFAULT 0, datatype TEXT, attribute_level TEXT DEFAULT 'PROJECT'  ) ");
        }
    }

    public final void s0(SQLiteDatabase sQLiteDatabase) {
        SQLiteDatabase sQLiteDatabase2;
        com.moengage.core.internal.logger.g gVarA;
        d dVar;
        t tVar = this.b;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 9), 7);
            sQLiteDatabase.beginTransaction();
            sQLiteDatabase2 = sQLiteDatabase;
            try {
                SQLiteInstrumentation.execSQL(sQLiteDatabase2, " ALTER TABLE INAPP_STATS ADD COLUMN version INTEGER DEFAULT 1 ");
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 10), 7);
                H(sQLiteDatabase);
                sQLiteDatabase2.setTransactionSuccessful();
                gVarA = tVar.a();
                dVar = new d(this, 11);
            } catch (Throwable th) {
                th = th;
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(this, 13), 4);
                    gVarA = tVar.a();
                    dVar = new d(this, 11);
                } finally {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 11), 7);
                    sQLiteDatabase2.endTransaction();
                }
            }
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase2 = sQLiteDatabase;
        }
        com.moengage.core.internal.logger.g.a(gVarA, 0, null, null, dVar, 7);
    }

    public final void u(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 0), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS BATCH_DATA ( _id INTEGER PRIMARY KEY, batch_data TEXT, retry_count INTEGER, retry_reason TEXT );");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS BATCH_DATA ( _id INTEGER PRIMARY KEY, batch_data TEXT, retry_count INTEGER, retry_reason TEXT );");
        }
    }

    public final void u0(SQLiteDatabase sQLiteDatabase) {
        SQLiteDatabase sQLiteDatabase2;
        com.moengage.core.internal.logger.g gVarA;
        d dVar;
        t tVar = this.b;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 20), 7);
            sQLiteDatabase.beginTransaction();
            sQLiteDatabase2 = sQLiteDatabase;
            try {
                SQLiteInstrumentation.execSQL(sQLiteDatabase2, " ALTER TABLE ATTRIBUTE_CACHE ADD COLUMN attribute_level TEXT DEFAULT 'PROJECT' ");
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 21), 7);
                sQLiteDatabase2.setTransactionSuccessful();
                gVarA = tVar.a();
                dVar = new d(this, 22);
            } catch (Throwable th) {
                th = th;
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(this, 24), 4);
                    gVarA = tVar.a();
                    dVar = new d(this, 22);
                } finally {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(this, 22), 7);
                    sQLiteDatabase2.endTransaction();
                }
            }
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase2 = sQLiteDatabase;
        }
        com.moengage.core.internal.logger.g.a(gVarA, 0, null, null, dVar, 7);
    }

    public final void v(SQLiteDatabase sQLiteDatabase) {
        com.moengage.core.internal.logger.g.a(this.b.a(), 0, null, null, new c(this, 9), 7);
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS CAMPAIGNLIST ( _id INTEGER PRIMARY KEY, campaign_id TEXT, ttl INTEGER,notification_id TEXT,sent_time INTEGER );");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE IF NOT EXISTS CAMPAIGNLIST ( _id INTEGER PRIMARY KEY, campaign_id TEXT, ttl INTEGER,notification_id TEXT,sent_time INTEGER );");
        }
    }
}
