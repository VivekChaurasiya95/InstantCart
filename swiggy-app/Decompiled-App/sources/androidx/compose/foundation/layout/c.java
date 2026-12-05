package androidx.compose.foundation.layout;

import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.moengage.core.internal.utils.a f3545a;
    public static final in.swiggy.android.commonsui.ui.fragment.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final in.swiggy.android.discovery.sheets.a f3546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f3547d = 9;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f3548e = 6;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f3549f = 10;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f3550g = 5;

    static {
        int i2 = 6;
        f3545a = new com.moengage.core.internal.utils.a(i2);
        b = new in.swiggy.android.commonsui.ui.fragment.e(i2);
        f3546c = new in.swiggy.android.discovery.sheets.a(i2);
    }

    public static final androidx.compose.ui.q a(float f2, androidx.compose.ui.q qVar, boolean z) {
        return qVar.then(new l(f2, z, androidx.compose.ui.platform.t1.a()));
    }

    public static long b(long j2, LayoutOrientation layoutOrientation) {
        LayoutOrientation layoutOrientation2 = LayoutOrientation.Horizontal;
        return androidx.compose.ui.unit.c.a(layoutOrientation == layoutOrientation2 ? androidx.compose.ui.unit.b.k(j2) : androidx.compose.ui.unit.b.j(j2), layoutOrientation == layoutOrientation2 ? androidx.compose.ui.unit.b.i(j2) : androidx.compose.ui.unit.b.h(j2), layoutOrientation == layoutOrientation2 ? androidx.compose.ui.unit.b.j(j2) : androidx.compose.ui.unit.b.k(j2), layoutOrientation == layoutOrientation2 ? androidx.compose.ui.unit.b.h(j2) : androidx.compose.ui.unit.b.i(j2));
    }

    public static long c(int i2, long j2) {
        return androidx.compose.ui.unit.c.a(0, androidx.compose.ui.unit.b.i(j2), (i2 & 4) != 0 ? androidx.compose.ui.unit.b.j(j2) : 0, androidx.compose.ui.unit.b.h(j2));
    }

    public static final b d(androidx.compose.runtime.m mVar) {
        WeakHashMap weakHashMap = y2.v;
        return com.moengage.core.internal.utils.a.q(mVar).f3698g;
    }

    public static final boolean e(int i2, int i3, long j2) {
        int iK = androidx.compose.ui.unit.b.k(j2);
        if (i2 > androidx.compose.ui.unit.b.i(j2) || iK > i2) {
            return false;
        }
        return i3 <= androidx.compose.ui.unit.b.h(j2) && androidx.compose.ui.unit.b.j(j2) <= i3;
    }

    public static final androidx.compose.ui.q f(androidx.compose.ui.q qVar, Function1 function1) {
        return qVar.then(new c0(function1, androidx.compose.ui.platform.t1.a()));
    }

    public static final long g(long j2, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? androidx.compose.ui.unit.c.a(androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.i(j2), androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.h(j2)) : androidx.compose.ui.unit.c.a(androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.h(j2), androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.i(j2));
    }

    public static final k1 h(androidx.core.graphics.c cVar) {
        return new k1(cVar.f9751a, cVar.b, cVar.f9752c, cVar.f9753d);
    }

    public static final void i(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }

    public static final androidx.compose.ui.q j(androidx.compose.ui.q qVar, x2 x2Var) {
        return qVar.then(new g1(x2Var, androidx.compose.ui.platform.t1.a()));
    }
}
