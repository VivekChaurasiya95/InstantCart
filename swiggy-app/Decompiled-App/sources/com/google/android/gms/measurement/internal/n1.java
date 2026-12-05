package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Message;
import com.google.android.gms.internal.measurement.zzrl;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public final class n1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21534a = 1;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f21535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f21536d;

    public n1(Context context, String str, com.google.android.exoplayer2.text.pgs.c cVar) {
        this.b = context;
        this.f21535c = str;
        this.f21536d = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x017f  */
    /* JADX WARN: Code duplicated, block: B:74:? A[SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        int i2 = this.f21534a;
        Cursor cursorQuery = null;
        Object obj = this.f21536d;
        Object obj2 = this.f21535c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                u3 u3Var = ((h1) obj).f21450a;
                u3Var.X();
                zzp zzpVar = (zzp) obj3;
                Bundle bundle = (Bundle) obj2;
                u3Var.zzl().v();
                if (zzrl.zza()) {
                    f fVarM = u3Var.M();
                    String str = zzpVar.f21758a;
                    if (fVarM.I(str, t.F0) && str != null) {
                        if (bundle != null) {
                            int[] intArray = bundle.getIntArray("uriSources");
                            long[] longArray = bundle.getLongArray("uriTimestamps");
                            if (intArray != null) {
                                if (longArray == null || longArray.length != intArray.length) {
                                    u3Var.zzj().f21443g.b("Uri sources and timestamps do not match");
                                } else {
                                    for (int i3 = 0; i3 < intArray.length; i3++) {
                                        i iVar = u3Var.f21660c;
                                        u3.p(iVar);
                                        int i4 = intArray[i3];
                                        long j2 = longArray[i3];
                                        com.google.android.gms.common.internal.c0.f(str);
                                        iVar.v();
                                        iVar.z();
                                        try {
                                            SQLiteDatabase sQLiteDatabaseD = iVar.D();
                                            String[] strArr = {str, String.valueOf(i4), String.valueOf(j2)};
                                            int iDelete = sQLiteDatabaseD == null ? sQLiteDatabaseD.delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", strArr) : SQLiteInstrumentation.delete(sQLiteDatabaseD, "trigger_uris", "app_id=? and source=? and timestamp_millis<=?", strArr);
                                            iVar.zzj().o.d("Pruned " + iDelete + " trigger URIs. appId, source, timestamp", str, Integer.valueOf(i4), Long.valueOf(j2));
                                        } catch (SQLiteException e2) {
                                            iVar.zzj().f21443g.a(h0.z(str), "Error pruning trigger URIs. appId", e2);
                                        }
                                    }
                                }
                            }
                        }
                        i iVar2 = u3Var.f21660c;
                        u3.p(iVar2);
                        com.google.android.gms.common.internal.c0.f(str);
                        iVar2.v();
                        iVar2.z();
                        ArrayList arrayList = new ArrayList();
                        try {
                            try {
                                SQLiteDatabase sQLiteDatabaseD2 = iVar2.D();
                                String[] strArr2 = {"trigger_uri", "timestamp_millis", "source"};
                                String[] strArr3 = {str};
                                cursorQuery = sQLiteDatabaseD2 == null ? sQLiteDatabaseD2.query("trigger_uris", strArr2, "app_id=?", strArr3, null, null, "rowid", null) : SQLiteInstrumentation.query(sQLiteDatabaseD2, "trigger_uris", strArr2, "app_id=?", strArr3, null, null, "rowid", null);
                                if (!cursorQuery.moveToFirst()) {
                                    cursorQuery.close();
                                    return arrayList;
                                }
                                do {
                                    String string2 = cursorQuery.getString(0);
                                    if (string2 == null) {
                                        string2 = "";
                                    }
                                    arrayList.add(new zznk(cursorQuery.getInt(2), string2, cursorQuery.getLong(1)));
                                } while (cursorQuery.moveToNext());
                                cursorQuery.close();
                                return arrayList;
                            } catch (SQLiteException e3) {
                                iVar2.zzj().f21443g.a(h0.z(str), "Error querying trigger uris. appId", e3);
                                List list = Collections.EMPTY_LIST;
                                if (cursorQuery == null) {
                                    return list;
                                }
                                cursorQuery.close();
                                return list;
                            }
                        } catch (Throwable th) {
                            if (cursorQuery != null) {
                                throw th;
                            }
                            cursorQuery.close();
                            throw th;
                        }
                        if (cursorQuery != null) {
                            throw th;
                        }
                        cursorQuery.close();
                        throw th;
                    }
                }
                return new ArrayList();
            default:
                SharedPreferences sharedPreferences = ((Context) obj3).getSharedPreferences((String) obj2, 0);
                com.google.android.exoplayer2.text.pgs.c cVar = (com.google.android.exoplayer2.text.pgs.c) obj;
                if (cVar != null && (string = sharedPreferences.getString("people_distinct_id", null)) != null) {
                    com.mixpanel.android.mpmetrics.t tVar = (com.mixpanel.android.mpmetrics.t) cVar.b;
                    com.mixpanel.android.mpmetrics.i iVar3 = tVar.b;
                    com.mixpanel.android.mpmetrics.f fVar = new com.mixpanel.android.mpmetrics.f(string, tVar.f23559e);
                    iVar3.getClass();
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 4;
                    messageObtain.obj = fVar;
                    iVar3.b.b(messageObtain);
                }
                return sharedPreferences;
        }
    }

    public n1(h1 h1Var, zzp zzpVar, Bundle bundle) {
        this.b = zzpVar;
        this.f21535c = bundle;
        this.f21536d = h1Var;
    }
}
