package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.payu.threedsbase.constants.APIConstants;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class k0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21499a = 0;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f21501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f21502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f21503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f21504g;

    public k0(String str, m0 m0Var, int i2, IOException iOException, byte[] bArr, Map map) {
        com.google.android.gms.common.internal.c0.i(m0Var);
        this.f21501d = m0Var;
        this.b = i2;
        this.f21502e = iOException;
        this.f21503f = bArr;
        this.f21500c = str;
        this.f21504g = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21499a) {
            case 0:
                q0 q0Var = ((f1) ((h0) this.f21504g).b).f21417h;
                f1.b(q0Var);
                boolean z = q0Var.f21545c;
                h0 h0Var = (h0) this.f21504g;
                if (!z) {
                    Log.println(6, h0Var.J(), "Persisted config not initialized. Not logging error/warn");
                    return;
                }
                if (h0Var.f21440d == 0) {
                    f fVar = ((f1) h0Var.b).f21416g;
                    if (fVar.f21408f == null) {
                        synchronized (fVar) {
                            try {
                                if (fVar.f21408f == null) {
                                    ApplicationInfo applicationInfo = ((f1) fVar.b).f21411a.getApplicationInfo();
                                    String strA = com.google.android.gms.common.util.g.a();
                                    if (applicationInfo != null) {
                                        String str = applicationInfo.processName;
                                        fVar.f21408f = Boolean.valueOf(str != null && str.equals(strA));
                                    }
                                    if (fVar.f21408f == null) {
                                        fVar.f21408f = Boolean.TRUE;
                                        fVar.zzj().f21443g.b("My process not in the list of running processes");
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    boolean zBooleanValue = fVar.f21408f.booleanValue();
                    h0 h0Var2 = (h0) this.f21504g;
                    if (zBooleanValue) {
                        h0Var2.f21440d = 'C';
                    } else {
                        h0Var2.f21440d = 'c';
                    }
                    break;
                }
                h0 h0Var3 = (h0) this.f21504g;
                if (h0Var3.f21441e < 0) {
                    h0Var3.f21441e = 102001L;
                }
                char cCharAt = "01VDIWEA?".charAt(this.b);
                h0 h0Var4 = (h0) this.f21504g;
                char c2 = h0Var4.f21440d;
                long j2 = h0Var4.f21441e;
                String strB = h0.B(true, this.f21500c, this.f21501d, this.f21502e, this.f21503f);
                StringBuilder sb = new StringBuilder(APIConstants.AUTH_OUTSIDE_PAYU);
                sb.append(cCharAt);
                sb.append(c2);
                sb.append(j2);
                String strV = androidx.camera.camera2.internal.l.v(sb, ":", strB);
                if (strV.length() > 1024) {
                    strV = this.f21500c.substring(0, 1024);
                }
                com.bumptech.glide.load.engine.cache.e eVar = q0Var.f21567g;
                if (eVar != null) {
                    String str2 = (String) eVar.f15187d;
                    String str3 = (String) eVar.f15186c;
                    q0 q0Var2 = (q0) eVar.f15188e;
                    q0Var2.v();
                    if (((q0) eVar.f15188e).E().getLong((String) eVar.b, 0L) == 0) {
                        eVar.b();
                    }
                    long j3 = q0Var2.E().getLong(str3, 0L);
                    if (j3 <= 0) {
                        SharedPreferences.Editor editorEdit = q0Var2.E().edit();
                        editorEdit.putString(str2, strV);
                        editorEdit.putLong(str3, 1L);
                        editorEdit.apply();
                        return;
                    }
                    long j4 = j3 + 1;
                    boolean z2 = (q0Var2.u().K0().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j4;
                    SharedPreferences.Editor editorEdit2 = q0Var2.E().edit();
                    if (z2) {
                        editorEdit2.putString(str2, strV);
                    }
                    editorEdit2.putLong(str3, j4);
                    editorEdit2.apply();
                    return;
                }
                return;
            default:
                ((m0) this.f21501d).y(this.f21500c, this.b, (Throwable) this.f21502e, (byte[]) this.f21503f, (Map) this.f21504g);
                return;
        }
    }

    public k0(h0 h0Var, int i2, String str, Object obj, Object obj2, Object obj3) {
        this.b = i2;
        this.f21500c = str;
        this.f21501d = obj;
        this.f21502e = obj2;
        this.f21503f = obj3;
        this.f21504g = h0Var;
    }
}
