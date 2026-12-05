package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o0 {
    public static final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f11066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f11067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f11068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f11069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f11070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f11071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f11072i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f11073j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f11074k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final d f11075l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f11076m;
    public static final c n;
    public static final d o;
    public static final c p;
    public static final c q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11077a;

    static {
        boolean z = false;
        b = new d(z, 2);
        int i2 = 4;
        f11066c = new d(z, i2);
        boolean z2 = true;
        f11067d = new c(z2, i2);
        f11068e = new c(z2, 5);
        f11069f = new d(z, 3);
        f11070g = new c(z2, 6);
        f11071h = new c(z2, 7);
        f11072i = new d(z, 1);
        f11073j = new c(z2, 2);
        f11074k = new c(z2, 3);
        int i3 = 0;
        f11075l = new d(z, i3);
        f11076m = new c(z2, i3);
        n = new c(z2, 1);
        o = new d(z2, 5);
        p = new c(z2, 8);
        q = new c(z2, 9);
    }

    public o0(boolean z) {
        this.f11077a = z;
    }

    public abstract Object a(Bundle bundle, String str);

    public abstract String b();

    public Object c(Object obj, String str) {
        return d(str);
    }

    public abstract Object d(String str);

    public abstract void e(Bundle bundle, String str, Object obj);

    public String f(Object obj) {
        return String.valueOf(obj);
    }

    public boolean g(Object obj, Object obj2) {
        return Intrinsics.e(obj, obj2);
    }

    public final String toString() {
        return b();
    }
}
