package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.measurement.zzqh;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class h0 extends o1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f21440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f21441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f21442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j0 f21443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0 f21444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j0 f21445i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j0 f21446j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j0 f21447k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j0 f21448l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j0 f21449m;
    public final j0 n;
    public final j0 o;

    public h0(f1 f1Var) {
        super(f1Var);
        this.f21440d = (char) 0;
        this.f21441e = -1L;
        this.f21443g = new j0(this, 6, false, false);
        this.f21444h = new j0(this, 6, true, false);
        this.f21445i = new j0(this, 6, false, true);
        this.f21446j = new j0(this, 5, false, false);
        this.f21447k = new j0(this, 5, true, false);
        this.f21448l = new j0(this, 5, false, true);
        this.f21449m = new j0(this, 4, false, false);
        this.n = new j0(this, 3, false, false);
        this.o = new j0(this, 2, false, false);
    }

    public static String A(Object obj, boolean z) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return String.valueOf(obj);
            }
            Long l2 = (Long) obj;
            if (Math.abs(l2.longValue()) < 100) {
                return String.valueOf(obj);
            }
            String str = String.valueOf(obj).charAt(0) == '-' ? "-" : "";
            String strValueOf = String.valueOf(Math.abs(l2.longValue()));
            return str + Math.round(Math.pow(10.0d, strValueOf.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof l0) {
                return ((l0) obj).f21514a;
            }
            return z ? "-" : String.valueOf(obj);
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strE = E(f1.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && E(className).equals(strE)) {
                sb.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
                sb.append(stackTraceElement);
                break;
            }
        }
        return sb.toString();
    }

    public static String B(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strA = A(obj, z);
        String strA2 = A(obj2, z);
        String strA3 = A(obj3, z);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ComposeSessionReplayConstants.Formats.COLON_SPACE;
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strA)) {
            sb.append(str2);
            sb.append(strA);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strA2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strA2);
        }
        if (!TextUtils.isEmpty(strA3)) {
            sb.append(str3);
            sb.append(strA3);
        }
        return sb.toString();
    }

    public static String E(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            return (zzqh.zza() && ((Boolean) t.C0.a(null)).booleanValue()) ? "" : str;
        }
        return str.substring(0, iLastIndexOf);
    }

    public static l0 z(String str) {
        if (str == null) {
            return null;
        }
        return new l0(str);
    }

    public final void C(int i2, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && D(i2)) {
            Log.println(i2, J(), B(false, str, obj, obj2, obj3));
        }
        if (z2 || i2 < 5) {
            return;
        }
        com.google.android.gms.common.internal.c0.i(str);
        a1 a1Var = ((f1) this.b).f21419j;
        if (a1Var == null) {
            Log.println(6, J(), "Scheduler not set. Not logging error/warn");
            return;
        }
        if (!a1Var.f21545c) {
            Log.println(6, J(), "Scheduler not initialized. Not logging error/warn");
            return;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i2 >= 9) {
            i2 = 8;
        }
        a1Var.E(new k0(this, i2, str, obj, obj2, obj3));
    }

    public final boolean D(int i2) {
        return Log.isLoggable(J(), i2);
    }

    public final j0 F() {
        return this.n;
    }

    public final j0 G() {
        return this.f21443g;
    }

    public final j0 H() {
        return this.o;
    }

    public final j0 I() {
        return this.f21446j;
    }

    public final String J() {
        String str;
        synchronized (this) {
            try {
                if (this.f21442f == null) {
                    String str2 = ((f1) this.b).f21413d;
                    if (str2 == null) {
                        str2 = "FA";
                    }
                    this.f21442f = str2;
                }
                com.google.android.gms.common.internal.c0.i(this.f21442f);
                str = this.f21442f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // com.google.android.gms.measurement.internal.o1
    public final boolean y() {
        return false;
    }
}
