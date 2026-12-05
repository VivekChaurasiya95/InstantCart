package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import androidx.compose.ui.node.c1;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsTasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient;
import com.google.firebase.remoteconfig.internal.rollouts.RolloutsStateSubscriptionsHandler;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements h, com.google.android.gms.tasks.c, com.google.android.gms.tasks.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16819a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16821d;

    public /* synthetic */ f(int i2, Object obj, Object obj2, Object obj3) {
        this.f16819a = i2;
        this.b = obj;
        this.f16821d = obj2;
        this.f16820c = obj3;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.h
    /* JADX INFO: renamed from: apply */
    public Object mo1apply(Object obj) {
        Object obj2;
        j jVar;
        String str;
        long jInsert;
        int i2 = this.f16819a;
        String str2 = "bytes";
        Object obj3 = this.f16820c;
        Object obj4 = this.f16821d;
        Object obj5 = null;
        j jVar2 = (j) this.b;
        switch (i2) {
            case 0:
                ArrayList arrayList = (ArrayList) obj4;
                com.google.android.datatransport.runtime.j jVar3 = (com.google.android.datatransport.runtime.j) obj3;
                Cursor cursor = (Cursor) obj;
                while (cursor.moveToNext()) {
                    long j2 = cursor.getLong(0);
                    boolean z = cursor.getInt(7) != 0;
                    c1 c1Var = new c1();
                    c1Var.f7783g = new HashMap();
                    String string = cursor.getString(1);
                    if (string == null) {
                        Object obj6 = obj5;
                        com.google.gson.internal.c.s("Null transportName");
                        return obj6;
                    }
                    c1Var.b = string;
                    c1Var.f7781e = Long.valueOf(cursor.getLong(2));
                    c1Var.f7782f = Long.valueOf(cursor.getLong(3));
                    if (z) {
                        String string2 = cursor.getString(4);
                        c1Var.f7780d = new com.google.android.datatransport.runtime.l(string2 == null ? j.f16824f : new com.google.android.datatransport.c(string2), cursor.getBlob(5));
                        jVar = jVar2;
                        str = str2;
                        obj2 = obj5;
                    } else {
                        String string3 = cursor.getString(4);
                        com.google.android.datatransport.c cVar = string3 == null ? j.f16824f : new com.google.android.datatransport.c(string3);
                        SQLiteDatabase sQLiteDatabaseA = jVar2.a();
                        String[] strArr = {str2};
                        String[] strArr2 = {String.valueOf(j2)};
                        Cursor cursorQuery = sQLiteDatabaseA == null ? sQLiteDatabaseA.query("event_payloads", strArr, "event_id = ?", strArr2, null, null, "sequence_num") : SQLiteInstrumentation.query(sQLiteDatabaseA, "event_payloads", strArr, "event_id = ?", strArr2, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int length = 0;
                            while (cursorQuery.moveToNext()) {
                                Object obj7 = obj5;
                                byte[] blob = cursorQuery.getBlob(0);
                                arrayList2.add(blob);
                                length += blob.length;
                                obj5 = obj7;
                            }
                            obj2 = obj5;
                            byte[] bArr = new byte[length];
                            int length2 = 0;
                            int i3 = 0;
                            while (i3 < arrayList2.size()) {
                                byte[] bArr2 = (byte[]) arrayList2.get(i3);
                                j jVar4 = jVar2;
                                String str3 = str2;
                                System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
                                length2 += bArr2.length;
                                i3++;
                                jVar2 = jVar4;
                                str2 = str3;
                            }
                            jVar = jVar2;
                            str = str2;
                            cursorQuery.close();
                            c1Var.f7780d = new com.google.android.datatransport.runtime.l(cVar, bArr);
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        c1Var.f7779c = Integer.valueOf(cursor.getInt(6));
                    }
                    if (!cursor.isNull(8)) {
                        c1Var.f7784h = Integer.valueOf(cursor.getInt(8));
                    }
                    if (!cursor.isNull(9)) {
                        c1Var.f7785i = cursor.getString(9);
                    }
                    if (!cursor.isNull(10)) {
                        c1Var.f7786j = cursor.getBlob(10);
                    }
                    if (!cursor.isNull(11)) {
                        c1Var.f7787k = cursor.getBlob(11);
                    }
                    arrayList.add(new b(j2, jVar3, c1Var.x()));
                    obj5 = obj2;
                    jVar2 = jVar;
                    str2 = str;
                }
                return obj5;
            default:
                com.google.android.datatransport.runtime.i iVar = (com.google.android.datatransport.runtime.i) obj4;
                com.google.android.datatransport.runtime.l lVar = iVar.f16742c;
                String str4 = iVar.f16741a;
                com.google.android.datatransport.runtime.j jVar5 = (com.google.android.datatransport.runtime.j) obj3;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = jVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * jVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                a aVar = jVar2.f16827d;
                if (jSimpleQueryForLong >= aVar.f16808a) {
                    jVar2.q(1L, LogEventDropped$Reason.CACHE_FULL, str4);
                    return -1L;
                }
                Long lD = j.d(sQLiteDatabase, jVar5);
                if (lD != null) {
                    jInsert = lD.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", jVar5.f16750a);
                    contentValues.put(HexAttribute.HEX_ATTR_THREAD_PRI, Integer.valueOf(com.google.android.datatransport.runtime.util.a.a(jVar5.f16751c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr3 = jVar5.b;
                    if (bArr3 != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr3, 0));
                    }
                    jInsert = SQLiteInstrumentation.insert(sQLiteDatabase, "transport_contexts", null, contentValues);
                }
                int i4 = aVar.f16811e;
                byte[] bArr4 = lVar.b;
                boolean z2 = bArr4.length <= i4;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str4);
                contentValues2.put("timestamp_ms", Long.valueOf(iVar.f16743d));
                contentValues2.put("uptime_ms", Long.valueOf(iVar.f16744e));
                contentValues2.put("payload_encoding", lVar.f16758a.f16610a);
                contentValues2.put("code", iVar.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z2));
                contentValues2.put(PaymentConstants.PAYLOAD, z2 ? bArr4 : new byte[0]);
                contentValues2.put("product_id", iVar.f16746g);
                contentValues2.put("pseudonymous_id", iVar.f16747h);
                contentValues2.put("experiment_ids_clear_blob", iVar.f16748i);
                contentValues2.put("experiment_ids_encrypted_blob", iVar.f16749j);
                long jInsert2 = SQLiteInstrumentation.insert(sQLiteDatabase, "events", null, contentValues2);
                if (!z2) {
                    int iCeil = (int) Math.ceil(((double) bArr4.length) / ((double) i4));
                    for (int i5 = 1; i5 <= iCeil; i5++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr4, (i5 - 1) * i4, Math.min(i5 * i4, bArr4.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i5));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        SQLiteInstrumentation.insert(sQLiteDatabase, "event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(iVar.f16745f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    SQLiteInstrumentation.insert(sQLiteDatabase, "event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
        }
    }

    @Override // com.google.android.gms.tasks.f
    public void onSuccess(Object obj) {
        ((RolloutsStateSubscriptionsHandler) this.b).lambda$registerRolloutsStateSubscriber$1((Task) this.f16821d, (RolloutsStateSubscriber) this.f16820c, (ConfigContainer) obj);
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(Task task) {
        int i2 = this.f16819a;
        Object obj = this.f16820c;
        Object obj2 = this.f16821d;
        Object obj3 = this.b;
        switch (i2) {
            case 2:
                return CrashlyticsTasks.lambda$race$0((com.google.android.gms.tasks.i) obj3, (AtomicBoolean) obj2, (com.google.android.gms.tasks.b) obj, task);
            case 3:
                return ((FirebaseRemoteConfig) obj3).lambda$activate$2((Task) obj2, (Task) obj, task);
            default:
                return ((ConfigRealtimeHttpClient) obj3).lambda$createRealtimeConnection$0((Task) obj2, (Task) obj, task);
        }
    }
}
