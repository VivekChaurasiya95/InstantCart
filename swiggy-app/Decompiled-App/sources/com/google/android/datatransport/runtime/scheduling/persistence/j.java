package com.google.android.datatransport.runtime.scheduling.persistence;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.datatransport.c f16824f = new com.google.android.datatransport.c("proto");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f16825a;
    public final com.google.android.datatransport.runtime.time.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.datatransport.runtime.time.a f16826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f16827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final javax.inject.a f16828e;

    public j(com.google.android.datatransport.runtime.time.a aVar, com.google.android.datatransport.runtime.time.a aVar2, a aVar3, l lVar, javax.inject.a aVar4) {
        this.f16825a = lVar;
        this.b = aVar;
        this.f16826c = aVar2;
        this.f16827d = aVar3;
        this.f16828e = aVar4;
    }

    public static Long d(SQLiteDatabase sQLiteDatabase, com.google.android.datatransport.runtime.j jVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(jVar.f16750a, String.valueOf(com.google.android.datatransport.runtime.util.a.a(jVar.f16751c))));
        byte[] bArr = jVar.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        String[] strArr = {"_id"};
        String string = sb.toString();
        String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
        Cursor cursorQuery = sQLiteDatabase == null ? sQLiteDatabase.query("transport_contexts", strArr, string, strArr2, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabase, "transport_contexts", strArr, string, strArr2, null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String s(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((b) it.next()).f16812a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object u(Cursor cursor, h hVar) {
        try {
            return hVar.mo1apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        l lVar = this.f16825a;
        Objects.requireNonNull(lVar);
        com.google.android.datatransport.runtime.time.a aVar = this.f16826c;
        long jE = aVar.e();
        while (true) {
            try {
                return lVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e2) {
                if (aVar.e() >= ((long) this.f16827d.f16809c) + jE) {
                    throw new SynchronizationException("Timed out while trying to open db.", e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f16825a.close();
    }

    public final Object e(h hVar) {
        SQLiteDatabase sQLiteDatabaseA = a();
        sQLiteDatabaseA.beginTransaction();
        try {
            Object objMo1apply = hVar.mo1apply(sQLiteDatabaseA);
            sQLiteDatabaseA.setTransactionSuccessful();
            return objMo1apply;
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    public final ArrayList k(SQLiteDatabase sQLiteDatabase, com.google.android.datatransport.runtime.j jVar, int i2) {
        ArrayList arrayList = new ArrayList();
        Long lD = d(sQLiteDatabase, jVar);
        if (lD == null) {
            return arrayList;
        }
        u(SQLiteInstrumentation.query(sQLiteDatabase, "events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", PaymentConstants.PAYLOAD, "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lD.toString()}, null, null, null, String.valueOf(i2)), new f(0, this, arrayList, jVar));
        return arrayList;
    }

    public final void q(long j2, LogEventDropped$Reason logEventDropped$Reason, String str) {
        e(new androidx.camera.core.impl.utils.futures.h(j2, str, logEventDropped$Reason, 2));
    }

    public final Object r(com.google.android.datatransport.runtime.synchronization.a aVar) {
        SQLiteDatabase sQLiteDatabaseA = a();
        com.google.android.datatransport.runtime.time.a aVar2 = this.f16826c;
        long jE = aVar2.e();
        while (true) {
            try {
                sQLiteDatabaseA.beginTransaction();
                try {
                    Object objExecute = aVar.execute();
                    sQLiteDatabaseA.setTransactionSuccessful();
                    return objExecute;
                } finally {
                    sQLiteDatabaseA.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e2) {
                if (aVar2.e() >= ((long) this.f16827d.f16809c) + jE) {
                    throw new SynchronizationException("Timed out while trying to acquire the lock.", e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
