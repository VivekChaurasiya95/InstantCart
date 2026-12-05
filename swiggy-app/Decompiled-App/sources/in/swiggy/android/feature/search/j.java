package in.swiggy.android.feature.search;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.animation.AccelerateInterpolator;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import in.swiggy.android.searchresults.o0;
import java.util.Stack;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1 f50421a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f50422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f50423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableFloat f50424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableFloat f50425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableFloat f50426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableFloat f50427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableFloat f50428i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f50429j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f50430k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f50431l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f50432m;
    public boolean n;
    public boolean o;
    public ValueAnimator p;
    public ValueAnimator q;
    public ValueAnimator r;
    public ValueAnimator s;
    public final ObservableField t;

    public j(in.swiggy.android.mvvm.services.k kVar, r1 r1Var, boolean z) {
        kVar.getClass();
        r1Var.getClass();
        this.f50421a = r1Var;
        this.b = z;
        this.f50422c = kVar.a(in.swiggy.android.dish.d.shadow_ambient_1);
        this.f50423d = kVar.a(in.swiggy.android.dish.d.shadow_spot_1);
        this.f50424e = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f50425f = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f50426g = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f50427h = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f50428i = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int i2 = Build.VERSION.SDK_INT;
        this.f50429j = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_4dp);
        this.f50430k = kVar.s(i2 < 28 ? in.swiggy.android.commonsui.ui.g.dimen_4dp : in.swiggy.android.commonsui.ui.g.dimen_12dp);
        this.f50431l = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_28dp);
        float fS = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_28dp);
        com.google.android.material.shape.l lVar = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar2 = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar3 = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar4 = new com.google.android.material.shape.l();
        com.google.android.material.shape.a aVar = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.e eVar = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar2 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar3 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar4 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(fS);
        com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(fS);
        com.google.android.material.shape.o oVar = new com.google.android.material.shape.o();
        oVar.f22339a = lVar;
        oVar.b = lVar2;
        oVar.f22340c = lVar3;
        oVar.f22341d = lVar4;
        oVar.f22342e = aVar;
        oVar.f22343f = aVar2;
        oVar.f22344g = aVar4;
        oVar.f22345h = aVar3;
        oVar.f22346i = eVar;
        oVar.f22347j = eVar2;
        oVar.f22348k = eVar3;
        oVar.f22349l = eVar4;
        com.google.android.material.shape.l lVar5 = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar6 = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar7 = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar8 = new com.google.android.material.shape.l();
        com.google.android.material.shape.a aVar5 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar6 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar7 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.a aVar8 = new com.google.android.material.shape.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        com.google.android.material.shape.e eVar5 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar6 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar7 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.e eVar8 = new com.google.android.material.shape.e(0);
        com.google.android.material.shape.o oVar2 = new com.google.android.material.shape.o();
        oVar2.f22339a = lVar5;
        oVar2.b = lVar6;
        oVar2.f22340c = lVar7;
        oVar2.f22341d = lVar8;
        oVar2.f22342e = aVar5;
        oVar2.f22343f = aVar6;
        oVar2.f22344g = aVar7;
        oVar2.f22345h = aVar8;
        oVar2.f22346i = eVar5;
        oVar2.f22347j = eVar6;
        oVar2.f22348k = eVar7;
        oVar2.f22349l = eVar8;
        this.t = new ObservableField(z ? oVar2 : oVar);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00c0  */
    public final void a(boolean z, boolean z2, e0 e0Var) {
        boolean z3;
        char c2;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        if (this.f50432m == z && this.n == z2) {
            return;
        }
        boolean z4 = this.b;
        ObservableFloat observableFloat = this.f50426g;
        float f2 = this.f50430k;
        ObservableFloat observableFloat2 = this.f50427h;
        ObservableFloat observableFloat3 = this.f50428i;
        if (z4) {
            boolean z5 = z && !z2;
            in.swiggy.android.smart_filters.localsearch.c cVar = e0Var.l().w;
            if (cVar != null && (observableBoolean3 = cVar.f64494m) != null) {
                observableBoolean3.f(z5);
            }
            if (this.o != z2) {
                c(z2);
                b(z2);
                this.o = z2;
            }
            if (this.n != z2) {
                observableFloat3.f(z2 ? 0.0f : 1.0f);
                if (z2) {
                    f2 = 0.0f;
                }
                observableFloat2.f(f2);
                this.n = z2;
            }
            if (this.f50432m != z) {
                observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f50432m = z;
                return;
            }
            return;
        }
        in.swiggy.android.smart_filters.localsearch.c cVar2 = e0Var.l().w;
        if (cVar2 != null && (observableBoolean2 = cVar2.f64494m) != null) {
            observableBoolean2.f(z && !z2);
        }
        boolean z6 = com.facebook.appevents.j.C(Boolean.valueOf(z)) || z2;
        if (this.o != z6) {
            c(z6);
            b(z6);
            this.o = z6;
        }
        if (com.facebook.appevents.j.C(Boolean.valueOf(z2))) {
            Boolean boolValueOf = Boolean.valueOf(this.n);
            Boolean bool = Boolean.TRUE;
            if (boolValueOf.equals(bool) && com.facebook.appevents.j.C(Boolean.valueOf(z)) && Boolean.valueOf(this.f50432m).equals(bool)) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        if (this.n != z2) {
            if (com.facebook.appevents.j.C(Boolean.valueOf(z3))) {
                float f3 = z2 ? 0.0f : 1.0f;
                c2 = 0;
                ValueAnimator valueAnimator = this.s;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(observableFloat3.b, f3);
                valueAnimatorOfFloat.setDuration(300L);
                valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new i(this, 2));
                valueAnimatorOfFloat.start();
                this.s = valueAnimatorOfFloat;
                observableFloat2.f(com.facebook.appevents.j.C(Boolean.valueOf(z2)) ? f2 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            } else {
                c2 = 0;
            }
            this.n = z2;
        } else {
            c2 = 0;
        }
        if (com.facebook.appevents.j.C(Boolean.valueOf(z2)) && Boolean.valueOf(z).equals(Boolean.TRUE)) {
            observableFloat3.f(1.0f);
            observableFloat2.f(f2);
            in.swiggy.android.smart_filters.localsearch.c cVar3 = e0Var.l().w;
            if (cVar3 != null && (observableBoolean = cVar3.f64494m) != null) {
                observableBoolean.f(true);
            }
        }
        if (this.f50432m != z) {
            in.swiggy.address.v5.ui.map.j jVar = new in.swiggy.address.v5.ui.map.j(z3, this, e0Var, 6);
            float f4 = z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : -100.0f;
            ValueAnimator valueAnimator2 = this.r;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllListeners();
            }
            ValueAnimator valueAnimator3 = this.r;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
            float f5 = observableFloat.b;
            float[] fArr = new float[2];
            fArr[c2] = f5;
            fArr[1] = f4;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fArr);
            valueAnimatorOfFloat2.setDuration(300L);
            valueAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
            valueAnimatorOfFloat2.addUpdateListener(new i(this, 3));
            valueAnimatorOfFloat2.start();
            this.r = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.addListener(new androidx.camera.view.n(jVar, 15));
            this.f50432m = z;
        }
    }

    public final void b(boolean z) {
        float f2 = z ? this.f50431l : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f50425f.b, f2);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new i(this, 0));
        valueAnimatorOfFloat.start();
        this.p = valueAnimatorOfFloat;
    }

    public final void c(boolean z) {
        float f2 = z ? this.f50429j : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f50424e.b, f2);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new i(this, 1));
        valueAnimatorOfFloat.start();
        this.q = valueAnimatorOfFloat;
    }

    public final ObservableFloat d() {
        return this.f50427h;
    }

    public final ObservableField e() {
        return this.t;
    }

    public final ObservableFloat f() {
        return this.f50426g;
    }

    public final int g() {
        return this.f50422c;
    }

    public final int h() {
        return this.f50423d;
    }

    public final void i(boolean z) {
        o0 o0Var;
        this.f50432m = false;
        this.n = false;
        this.o = false;
        r1 r1Var = this.f50421a;
        Stack stack = (Stack) r1Var.f4070d;
        if (stack.size() <= 0 || !(stack.peek() instanceof o0)) {
            o0Var = null;
        } else {
            Object objPeek = stack.peek();
            objPeek.getClass();
            o0Var = (o0) objPeek;
        }
        ObservableFloat observableFloat = this.f50425f;
        ObservableFloat observableFloat2 = this.f50424e;
        if (o0Var == null || !z) {
            r1Var.p();
            observableFloat2.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            observableFloat2.f(this.f50429j);
            observableFloat.f(this.f50431l);
        }
        this.f50426g.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f50432m = true;
        ObservableFloat observableFloat3 = this.f50428i;
        ObservableFloat observableFloat4 = this.f50427h;
        if (z) {
            observableFloat4.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            observableFloat3.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            observableFloat4.f(this.f50430k);
            observableFloat3.f(1.0f);
        }
    }
}
