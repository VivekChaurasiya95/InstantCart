package io.reactivex.internal.functions;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.apps.swiggy.a f86445a = new in.swiggy.android.apps.swiggy.a(15);

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void b(Object obj, String str) {
        if (obj != null) {
            return;
        }
        com.google.gson.internal.c.s(str);
    }

    public static void c(int i2, String str) {
        if (i2 > 0) {
            return;
        }
        com.google.gson.internal.c.t(androidx.compose.ui.unit.a.i(i2, str, " > 0 required but it was "));
    }
}
