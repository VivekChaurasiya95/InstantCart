package in.swiggy.android.feature.collection;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f48062a;

    public j0(k0 k0Var) {
        this.f48062a = k0Var;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        if (i2 == 0) {
            k0 k0Var = this.f48062a;
            if (k0Var.l3 && k0Var.b6) {
                if (k0Var.E3) {
                    k0Var.U2.f(0);
                    k0Var.R7(false);
                    int i3 = k0Var.P5;
                    if (i3 <= k0Var.e6) {
                        boolean z = k0Var.O5;
                        float f2 = k0Var.H3;
                        if (z) {
                            k0Var.O5(i3 + 1, kotlin.math.c.a(((double) ((int) f2)) * 1.35d));
                        } else {
                            k0Var.O5(2, (int) f2);
                        }
                    }
                } else {
                    k0Var.F4();
                }
                k0Var.O4().i();
            }
        }
    }

    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        View viewC;
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
        in.swiggy.android.instamart_tooltip_kit.u.q();
        k0 k0Var = this.f48062a;
        ObservableBoolean observableBoolean = k0Var.F7;
        ObservableBoolean observableBoolean2 = k0Var.q6;
        ObservableInt observableInt = k0Var.U2;
        ObservableInt observableInt2 = k0Var.a3;
        if (k0Var.D3) {
            d1 layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (k0Var.Y4 && linearLayoutManager != null && linearLayoutManager.b1() == 0) {
                float f2 = k0Var.H7;
                if (i3 > 0) {
                    float f3 = f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : f2 - 0.025f;
                    if (f3 != f2) {
                        k0Var.H7 = f3;
                        k0Var.h4(new in.swiggy.android.feature.landing.navigation.s(false));
                        k0Var.h4(new in.swiggy.android.feature.landing.navigation.c(k0Var.H7));
                    }
                } else if (i3 < 0 && 1.0f != f2) {
                    k0Var.H7 = 1.0f;
                    k0Var.h4(new in.swiggy.android.feature.landing.navigation.s(true));
                    k0Var.h4(new in.swiggy.android.feature.landing.navigation.c(1.0f));
                }
                if (k0Var.H7 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    observableInt2.f(0);
                } else {
                    observableInt2.f(8);
                }
            } else if (k0Var.Y4 && i3 != 0) {
                k0Var.H7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                k0Var.h4(new in.swiggy.android.feature.landing.navigation.s(false));
                k0Var.h4(new in.swiggy.android.feature.landing.navigation.c(k0Var.H7));
                observableInt2.f(0);
            } else if (k0Var.l3 && linearLayoutManager != null && (viewC = linearLayoutManager.C(0)) != null) {
                float bottom = viewC.getBottom() - k0Var.k5();
                float height = viewC.getHeight() - k0Var.k5();
                float f4 = ((height - bottom) * 2.0f) / height;
                k0Var.S2.f(Float.valueOf(f4));
                if (f4 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    k0Var.h4(new in.swiggy.android.feature.landing.navigation.s(false));
                    observableInt.f(0);
                } else {
                    observableInt.f(8);
                    k0Var.h4(new in.swiggy.android.feature.landing.navigation.s(false));
                }
            }
        }
        k0Var.w5(recyclerView);
        d1 layoutManager2 = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
        int iB1 = linearLayoutManager2 != null ? linearLayoutManager2.b1() : -1;
        if (iB1 == -1) {
            return;
        }
        if (k0Var.g6.b) {
            if (linearLayoutManager2 != null) {
                observableBoolean2.f(linearLayoutManager2.Y0() == 0);
            } else {
                observableBoolean2.f(false);
            }
            if (!k0Var.t6) {
                observableBoolean.f(i3 < 0);
            } else if (Math.abs(i3) > ((Number) k0Var.w7.getF87262a()).intValue()) {
                k0Var.t6 = false;
                observableBoolean.f(i3 < 0);
            }
            if (k0Var.T7()) {
                k0Var.x6().d(i3, observableBoolean2.b);
            }
            if (i3 != 0) {
                k0Var.R7(observableBoolean2.b && k0Var.u6);
            }
        }
        k0Var.e6 = iB1;
        if (linearLayoutManager2 != null) {
            k0Var.D7(iB1, linearLayoutManager2);
        }
        k0Var.e6(iB1, linearLayoutManager2);
        in.swiggy.android.floatingcta.g gVarC6 = k0Var.C6();
        if (gVarC6 == null) {
            return;
        }
        Function1 function1 = k0Var.D7;
        if (function1 != null) {
            iB1 = ((Number) ((CollectionFloatingCtaCoordinator$bind$3) function1).invoke(Integer.valueOf(iB1))).intValue();
        }
        gVarC6.F = iB1;
        if (((Boolean) gVarC6.f50734f.getValue()).booleanValue()) {
            gVarC6.d(iB1);
        }
    }
}
