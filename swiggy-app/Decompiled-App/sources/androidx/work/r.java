package androidx.work;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile r f12905c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12906a;

    public r(int i2) {
        this.f12906a = i2;
    }

    public static r e() {
        r rVar;
        synchronized (b) {
            try {
                if (f12905c == null) {
                    f12905c = new r(3);
                }
                rVar = f12905c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }

    public static String g(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public final void a(String str, String str2) {
        if (this.f12906a <= 3) {
            Log.d(str, str2);
        }
    }

    public final void b(String str, String str2, Throwable th) {
        if (this.f12906a <= 3) {
            Log.d(str, str2, th);
        }
    }

    public final void c(String str, String str2) {
        if (this.f12906a <= 6) {
            Log.e(str, str2);
        }
    }

    public final void d(String str, String str2, Throwable th) {
        if (this.f12906a <= 6) {
            Log.e(str, str2, th);
        }
    }

    public final void f(String str, String str2) {
        if (this.f12906a <= 4) {
            Log.i(str, str2);
        }
    }

    public final void h(String str, String str2) {
        if (this.f12906a <= 5) {
            Log.w(str, str2);
        }
    }
}
