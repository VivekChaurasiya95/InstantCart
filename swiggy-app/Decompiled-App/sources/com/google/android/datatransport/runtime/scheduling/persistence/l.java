package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import defpackage.w;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class l extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f16830c = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f16831d = 7;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List f16832e = Arrays.asList(new k(0), new k(1), new k(2), new k(3), new k(4), new k(5), new k(6));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16833a;
    public boolean b;

    public l(Context context, int i2, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i2);
        this.b = false;
        this.f16833a = i2;
    }

    public static void a(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        List list = f16832e;
        if (i3 > list.size()) {
            StringBuilder sbU = w.u("Migration from ", " to ", i2, i3, " was requested, but cannot be performed. Only ");
            sbU.append(list.size());
            sbU.append(" migrations are provided");
            throw new IllegalArgumentException(sbU.toString());
        }
        while (i2 < i3) {
            switch (((k) list.get(i2)).f16829a) {
                case 0:
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
                    }
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
                    }
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
                    }
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE INDEX events_backend_id on events(context_id)");
                    }
                    if (sQLiteDatabase != null) {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
                    } else {
                        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
                    }
                    break;
                case 1:
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
                    }
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
                    }
                    if (sQLiteDatabase != null) {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP INDEX contexts_backend_priority");
                    } else {
                        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
                    }
                    break;
                case 2:
                    if (sQLiteDatabase != null) {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE events ADD COLUMN payload_encoding TEXT");
                    } else {
                        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
                    }
                    break;
                case 3:
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
                    }
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS event_payloads");
                    }
                    if (sQLiteDatabase != null) {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
                    } else {
                        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
                    }
                    break;
                case 4:
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS log_event_dropped");
                    }
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS global_log_event_state");
                    }
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
                    }
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
                    }
                    String str = f16830c;
                    if (sQLiteDatabase != null) {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, str);
                    } else {
                        sQLiteDatabase.execSQL(str);
                    }
                    break;
                case 5:
                    if (sQLiteDatabase != null) {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE events ADD COLUMN product_id INTEGER");
                    } else {
                        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
                    }
                    break;
                default:
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
                    }
                    if (sQLiteDatabase == null) {
                        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
                    } else {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
                    }
                    if (sQLiteDatabase != null) {
                        SQLiteInstrumentation.execSQL(sQLiteDatabase, "ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
                    } else {
                        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
                    }
                    break;
            }
            i2++;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.b = true;
        String[] strArr = new String[0];
        (sQLiteDatabase == null ? sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabase, "PRAGMA busy_timeout=0;", strArr)).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (!this.b) {
            onConfigure(sQLiteDatabase);
        }
        a(sQLiteDatabase, 0, this.f16833a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE events");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE events");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE event_metadata");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE transport_contexts");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS event_payloads");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS log_event_dropped");
        }
        if (sQLiteDatabase == null) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        } else {
            SQLiteInstrumentation.execSQL(sQLiteDatabase, "DROP TABLE IF EXISTS global_log_event_state");
        }
        if (!this.b) {
            onConfigure(sQLiteDatabase);
        }
        a(sQLiteDatabase, 0, i3);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (this.b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        if (!this.b) {
            onConfigure(sQLiteDatabase);
        }
        a(sQLiteDatabase, i2, i3);
    }
}
