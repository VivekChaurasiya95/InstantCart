package androidx.compose.animation.core;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.measurement.internal.a4;
import in.swiggy.android.view.DineoutToolbar;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class v1 implements com.google.android.gms.measurement.internal.p1, kotlin.properties.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2687a;
    public Object b;

    public v1(int i2) {
        this.f2687a = i2;
        switch (i2) {
            case 1:
                this.b = new ArrayList();
                break;
            case 2:
            case 3:
            default:
                this.b = androidx.compose.runtime.t.p(Boolean.FALSE);
                break;
            case 4:
                this.b = new in.swiggy.android.commonsui.view.plainshimmer.b(1);
                break;
            case 5:
                break;
            case 6:
                this.b = new HashSet();
                break;
        }
    }

    public abstract void d(kotlin.reflect.k kVar, Comparable comparable, Comparable comparable2);

    public void e(int i2, androidx.compose.runtime.composer.gapbuffer.c cVar, Object obj) {
        ((ArrayList) this.b).add(new androidx.compose.runtime.tooling.b(i2, null, null));
    }

    public in.swiggy.android.commonsui.view.plainshimmer.b f() {
        in.swiggy.android.commonsui.view.plainshimmer.b bVar = (in.swiggy.android.commonsui.view.plainshimmer.b) this.b;
        int i2 = bVar.f32895g;
        int[] iArr = bVar.b;
        if (i2 != 1) {
            int i3 = bVar.f32894f;
            iArr[0] = i3;
            int i4 = bVar.f32893e;
            iArr[1] = i4;
            iArr[2] = i4;
            iArr[3] = i3;
        } else {
            int i5 = bVar.f32893e;
            iArr[0] = i5;
            iArr[1] = i5;
            int i6 = bVar.f32894f;
            iArr[2] = i6;
            iArr[3] = i6;
        }
        float[] fArr = bVar.f32890a;
        if (i2 != 1) {
            fArr[0] = Math.max(((1.0f - bVar.f32900l) - bVar.f32901m) / 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            fArr[1] = Math.max(((1.0f - bVar.f32900l) - 0.001f) / 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            fArr[2] = Math.min(((bVar.f32900l + 1.0f) + 0.001f) / 2.0f, 1.0f);
            fArr[3] = Math.min(((bVar.f32900l + 1.0f) + bVar.f32901m) / 2.0f, 1.0f);
            return bVar;
        }
        fArr[0] = 0.0f;
        fArr[1] = Math.min(bVar.f32900l, 1.0f);
        fArr[2] = Math.min(bVar.f32900l + bVar.f32901m, 1.0f);
        fArr[3] = 1.0f;
        return bVar;
    }

    public v1 g(TypedArray typedArray) {
        in.swiggy.android.commonsui.view.plainshimmer.b bVar = (in.swiggy.android.commonsui.view.plainshimmer.b) this.b;
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_clip_to_children)) {
            bVar.o = typedArray.getBoolean(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_clip_to_children, bVar.o);
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_auto_start)) {
            bVar.p = typedArray.getBoolean(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_auto_start, bVar.p);
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_base_alpha)) {
            bVar.f32894f = (((int) (Math.min(1.0f, Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, typedArray.getFloat(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_base_alpha, 0.3f))) * 255.0f)) << 24) | (bVar.f32894f & 16777215);
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_highlight_alpha)) {
            bVar.f32893e = (((int) (Math.min(1.0f, Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, typedArray.getFloat(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_highlight_alpha, 1.0f))) * 255.0f)) << 24) | (16777215 & bVar.f32893e);
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_duration)) {
            long j2 = typedArray.getInt(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_duration, (int) bVar.t);
            if (j2 < 0) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.k(j2, "Given a negative duration: "));
                return null;
            }
            bVar.t = j2;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_repeat_count)) {
            bVar.r = typedArray.getInt(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_repeat_count, bVar.r);
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_repeat_delay)) {
            long j3 = typedArray.getInt(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_repeat_delay, (int) bVar.u);
            if (j3 < 0) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.k(j3, "Given a negative repeat delay: "));
                return null;
            }
            bVar.u = j3;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_repeat_mode)) {
            bVar.s = typedArray.getInt(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_repeat_mode, bVar.s);
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_direction)) {
            int i2 = typedArray.getInt(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_direction, bVar.f32892d);
            if (i2 == 1) {
                bVar.f32892d = 1;
            } else if (i2 == 2) {
                bVar.f32892d = 2;
            } else if (i2 != 3) {
                bVar.f32892d = 0;
            } else {
                bVar.f32892d = 3;
            }
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_shape)) {
            if (typedArray.getInt(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_shape, bVar.f32895g) != 1) {
                bVar.f32895g = 0;
            } else {
                bVar.f32895g = 1;
            }
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_dropoff)) {
            float f2 = typedArray.getFloat(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_dropoff, bVar.f32901m);
            if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                com.google.gson.internal.c.t(com.airbnb.lottie.compose.a.j(f2, "Given invalid dropoff value: "));
                return null;
            }
            bVar.f32901m = f2;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_fixed_width)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_fixed_width, bVar.f32896h);
            if (dimensionPixelSize < 0) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(dimensionPixelSize, "Given invalid width: "));
                return null;
            }
            bVar.f32896h = dimensionPixelSize;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_fixed_height)) {
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_fixed_height, bVar.f32897i);
            if (dimensionPixelSize2 < 0) {
                com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(dimensionPixelSize2, "Given invalid height: "));
                return null;
            }
            bVar.f32897i = dimensionPixelSize2;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_intensity)) {
            float f3 = typedArray.getFloat(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_intensity, bVar.f32900l);
            if (f3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                com.google.gson.internal.c.t(com.airbnb.lottie.compose.a.j(f3, "Given invalid intensity value: "));
                return null;
            }
            bVar.f32900l = f3;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_width_ratio)) {
            float f4 = typedArray.getFloat(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_width_ratio, bVar.f32898j);
            if (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                com.google.gson.internal.c.t(com.airbnb.lottie.compose.a.j(f4, "Given invalid width ratio: "));
                return null;
            }
            bVar.f32898j = f4;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_height_ratio)) {
            float f5 = typedArray.getFloat(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_shimmer_height_ratio, bVar.f32899k);
            if (f5 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                com.google.gson.internal.c.t(com.airbnb.lottie.compose.a.j(f5, "Given invalid height ratio: "));
                return null;
            }
            bVar.f32899k = f5;
        }
        if (typedArray.hasValue(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_tilt)) {
            bVar.n = typedArray.getFloat(in.swiggy.android.commonsui.ui.p.CommonShimmerLayout_tilt, bVar.n);
        }
        return k();
    }

    @Override // kotlin.properties.d
    public Object getValue(Object obj, kotlin.reflect.k kVar) {
        kVar.getClass();
        return (Comparable) this.b;
    }

    public abstract Object h();

    public String i() {
        return (String) this.b;
    }

    public abstract Object j();

    public abstract v1 k();

    public void l(int i2, Object obj, androidx.compose.runtime.composer.gapbuffer.c cVar, Object obj2) {
        if (Intrinsics.e(obj, androidx.compose.runtime.l.f6605a)) {
            e(i2, cVar, null);
        }
    }

    public void m(View.OnClickListener onClickListener) {
        Toolbar toolbar = (Toolbar) this.b;
        DineoutToolbar dineoutToolbar = toolbar instanceof DineoutToolbar ? (DineoutToolbar) toolbar : null;
        if (dineoutToolbar != null) {
            dineoutToolbar.setNavigationOnClickListener(onClickListener);
        }
    }

    public abstract void n(Object obj);

    public void o(boolean z) {
        in.swiggy.android.doutils.databinding.a aVar;
        FrameLayout frameLayout;
        Toolbar toolbar = (Toolbar) this.b;
        DineoutToolbar dineoutToolbar = toolbar instanceof DineoutToolbar ? (DineoutToolbar) toolbar : null;
        if (dineoutToolbar == null || (aVar = dineoutToolbar.U) == null || (frameLayout = aVar.w) == null) {
            return;
        }
        frameLayout.setVisibility(z ? 0 : 8);
    }

    public void p(io.reactivex.functions.a aVar) {
        Toolbar toolbar = (Toolbar) this.b;
        DineoutToolbar dineoutToolbar = toolbar instanceof DineoutToolbar ? (DineoutToolbar) toolbar : null;
        if (dineoutToolbar != null) {
            dineoutToolbar.setShareClickListener(aVar);
        }
    }

    public void q(Object obj, kotlin.reflect.k kVar, Object obj2) {
        kVar.getClass();
        Comparable comparable = (Comparable) this.b;
        Comparable comparable2 = (Comparable) obj2;
        this.b = comparable2;
        d(kVar, comparable, comparable2);
    }

    public abstract void r(q1 q1Var);

    public abstract void s();

    public com.google.android.gms.measurement.internal.q0 t() {
        com.google.android.gms.measurement.internal.q0 q0Var = ((com.google.android.gms.measurement.internal.f1) this.b).f21417h;
        com.google.android.gms.measurement.internal.f1.b(q0Var);
        return q0Var;
    }

    public String toString() {
        switch (this.f2687a) {
            case 8:
                return "ObservableProperty(value=" + ((Comparable) this.b) + ')';
            default:
                return super.toString();
        }
    }

    public a4 u() {
        a4 a4Var = ((com.google.android.gms.measurement.internal.f1) this.b).f21421l;
        com.google.android.gms.measurement.internal.f1.b(a4Var);
        return a4Var;
    }

    public void v() {
        com.google.android.gms.measurement.internal.a1 a1Var = ((com.google.android.gms.measurement.internal.f1) this.b).f21419j;
        com.google.android.gms.measurement.internal.f1.d(a1Var);
        a1Var.v();
    }

    @Override // com.google.android.gms.measurement.internal.p1
    public Context zza() {
        return ((com.google.android.gms.measurement.internal.f1) this.b).f21411a;
    }

    @Override // com.google.android.gms.measurement.internal.p1
    public com.google.android.gms.common.util.b zzb() {
        return ((com.google.android.gms.measurement.internal.f1) this.b).n;
    }

    @Override // com.google.android.gms.measurement.internal.p1
    public com.google.android.gms.ads.internal.client.o zzd() {
        return ((com.google.android.gms.measurement.internal.f1) this.b).f21415f;
    }

    @Override // com.google.android.gms.measurement.internal.p1
    public com.google.android.gms.measurement.internal.h0 zzj() {
        com.google.android.gms.measurement.internal.h0 h0Var = ((com.google.android.gms.measurement.internal.f1) this.b).f21418i;
        com.google.android.gms.measurement.internal.f1.d(h0Var);
        return h0Var;
    }

    @Override // com.google.android.gms.measurement.internal.p1
    public com.google.android.gms.measurement.internal.a1 zzl() {
        com.google.android.gms.measurement.internal.a1 a1Var = ((com.google.android.gms.measurement.internal.f1) this.b).f21419j;
        com.google.android.gms.measurement.internal.f1.d(a1Var);
        return a1Var;
    }

    public v1(com.google.android.gms.measurement.internal.f1 f1Var) {
        this.f2687a = 3;
        com.google.android.gms.common.internal.c0.i(f1Var);
        this.b = f1Var;
    }

    public /* synthetic */ v1(Object obj, int i2) {
        this.f2687a = i2;
        this.b = obj;
    }
}
