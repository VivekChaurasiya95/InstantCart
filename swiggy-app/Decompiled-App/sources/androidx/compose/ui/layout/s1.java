package androidx.compose.ui.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class s1 implements androidx.compose.ui.unit.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7697a;

    public static void C(s1 s1Var, t1 t1Var, long j2) {
        Function1 function1 = u1.f7721a;
        s1Var.getClass();
        a(s1Var, t1Var);
        t1Var.z0(androidx.compose.ui.unit.k.d(j2, t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, PlaceableKt$DefaultLayerBlock$1.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(s1 s1Var, t1 t1Var) {
        s1Var.getClass();
        if (t1Var instanceof androidx.compose.ui.node.z0) {
            ((androidx.compose.ui.node.z0) t1Var).o(s1Var.f7697a);
        }
    }

    public static void i(s1 s1Var, t1 t1Var, long j2) {
        s1Var.getClass();
        a(s1Var, t1Var);
        t1Var.z0(androidx.compose.ui.unit.k.d(j2, t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null);
    }

    public static void k(s1 s1Var, t1 t1Var, int i2, int i3) {
        long j2 = (((long) i2) << 32) | (((long) i3) & 4294967295L);
        if (s1Var.d() == LayoutDirection.Ltr || s1Var.e() == 0) {
            a(s1Var, t1Var);
            t1Var.z0(androidx.compose.ui.unit.k.d(j2, t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null);
        } else {
            int iE = (s1Var.e() - t1Var.f7711a) - ((int) (j2 >> 32));
            a(s1Var, t1Var);
            t1Var.z0(androidx.compose.ui.unit.k.d((((long) iE) << 32) | (((long) ((int) (j2 & 4294967295L))) & 4294967295L), t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null);
        }
    }

    public static void m(s1 s1Var, t1 t1Var, int i2, int i3) {
        Function1 function1 = u1.f7721a;
        long j2 = (((long) i2) << 32) | (((long) i3) & 4294967295L);
        LayoutDirection layoutDirectionD = s1Var.d();
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        PlaceableKt$DefaultLayerBlock$1 placeableKt$DefaultLayerBlock$1 = PlaceableKt$DefaultLayerBlock$1.b;
        if (layoutDirectionD == layoutDirection || s1Var.e() == 0) {
            a(s1Var, t1Var);
            t1Var.z0(androidx.compose.ui.unit.k.d(j2, t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, placeableKt$DefaultLayerBlock$1);
        } else {
            int iE = (s1Var.e() - t1Var.f7711a) - ((int) (j2 >> 32));
            a(s1Var, t1Var);
            t1Var.z0(androidx.compose.ui.unit.k.d((((long) iE) << 32) | (((long) ((int) (j2 & 4294967295L))) & 4294967295L), t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, placeableKt$DefaultLayerBlock$1);
        }
    }

    public static void o(s1 s1Var, t1 t1Var, long j2) {
        Function1 function1 = u1.f7721a;
        LayoutDirection layoutDirectionD = s1Var.d();
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        PlaceableKt$DefaultLayerBlock$1 placeableKt$DefaultLayerBlock$1 = PlaceableKt$DefaultLayerBlock$1.b;
        if (layoutDirectionD == layoutDirection || s1Var.e() == 0) {
            a(s1Var, t1Var);
            t1Var.z0(androidx.compose.ui.unit.k.d(j2, t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, placeableKt$DefaultLayerBlock$1);
        } else {
            int iE = (s1Var.e() - t1Var.f7711a) - ((int) (j2 >> 32));
            a(s1Var, t1Var);
            t1Var.z0(androidx.compose.ui.unit.k.d((((long) ((int) (j2 & 4294967295L))) & 4294967295L) | (((long) iE) << 32), t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, placeableKt$DefaultLayerBlock$1);
        }
    }

    public static void t(s1 s1Var, t1 t1Var, long j2, androidx.compose.ui.graphics.layer.b bVar) {
        if (s1Var.d() == LayoutDirection.Ltr || s1Var.e() == 0) {
            a(s1Var, t1Var);
            t1Var.w0(androidx.compose.ui.unit.k.d(j2, t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bVar);
        } else {
            int iE = (s1Var.e() - t1Var.f7711a) - ((int) (j2 >> 32));
            a(s1Var, t1Var);
            t1Var.w0(androidx.compose.ui.unit.k.d((((long) ((int) (j2 & 4294967295L))) & 4294967295L) | (((long) iE) << 32), t1Var.f7714e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bVar);
        }
    }

    public static /* synthetic */ void y(s1 s1Var, t1 t1Var, int i2, int i3, Function1 function1, int i4) {
        if ((i4 & 8) != 0) {
            Function1 function2 = u1.f7721a;
            function1 = PlaceableKt$DefaultLayerBlock$1.b;
        }
        s1Var.x(t1Var, i2, i3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, function1);
    }

    public float b(t tVar) {
        return Float.NaN;
    }

    public abstract c0 c();

    public abstract LayoutDirection d();

    public abstract int e();

    public final void f(t1 t1Var, int i2, int i3, float f2) {
        a(this, t1Var);
        t1Var.z0(androidx.compose.ui.unit.k.d((((long) i3) & 4294967295L) | (((long) i2) << 32), t1Var.f7714e), f2, null);
    }

    public final void x(t1 t1Var, int i2, int i3, float f2, Function1 function1) {
        a(this, t1Var);
        t1Var.z0(androidx.compose.ui.unit.k.d((((long) i3) & 4294967295L) | (((long) i2) << 32), t1Var.f7714e), f2, function1);
    }
}
