package in.swiggy.android.mxn.feature.dineout.featureAds.ui;

import androidx.camera.camera2.internal.m;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.q;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.j;
import in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AnimatedFeaturedDineoutWidget f58591a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f58592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f58593d;

    public b(AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget, int i2, Ref$IntRef ref$IntRef, ViewPager2 viewPager2) {
        this.f58591a = animatedFeaturedDineoutWidget;
        this.b = i2;
        this.f58592c = ref$IntRef;
        this.f58593d = viewPager2;
    }

    @Override // androidx.viewpager2.widget.j
    public final void a(int i2) {
        AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget = this.f58591a;
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar = animatedFeaturedDineoutWidget.model;
        boolean z = aVar != null && aVar.n;
        if (z && (i2 == 1 || i2 == 2)) {
            animatedFeaturedDineoutWidget.o(false);
        }
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            animatedFeaturedDineoutWidget.t();
            if (animatedFeaturedDineoutWidget.f58579g < animatedFeaturedDineoutWidget.p(this.b)) {
                animatedFeaturedDineoutWidget.f58579g = 0;
                return;
            }
            return;
        }
        animatedFeaturedDineoutWidget.o(z);
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar2 = animatedFeaturedDineoutWidget.model;
        if (aVar2 == null || !aVar2.f58572m) {
            return;
        }
        ViewPager2 viewPager2 = this.f58593d;
        viewPager2.getClass();
        in.swiggy.android.widget.grid.meals.view.di.a.C(viewPager2, animatedFeaturedDineoutWidget.f58577e);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    @Override // androidx.viewpager2.widget.j
    public final void c(int i2) {
        Object objW;
        ObservableBoolean observableBoolean;
        q qVar;
        ObservableInt observableInt;
        AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget = this.f58591a;
        in.swiggy.android.mxn.databinding.a aVar = animatedFeaturedDineoutWidget.f58583k;
        d dVar = animatedFeaturedDineoutWidget.f58582j;
        if (dVar != null && (observableInt = dVar.Y) != null) {
            observableInt.f(i2);
        }
        int i3 = this.b;
        boolean z = false;
        int i4 = i3 <= 0 ? 0 : ((i2 % i3) + i3) % i3;
        Ref$IntRef ref$IntRef = this.f58592c;
        if (i2 == ref$IntRef.f87427a) {
            return;
        }
        v0 adapter = aVar.y.getAdapter();
        Object objW2 = null;
        in.swiggy.android.commonsui.ui.binding.a aVar2 = adapter instanceof in.swiggy.android.commonsui.ui.binding.a ? (in.swiggy.android.commonsui.ui.binding.a) adapter : null;
        if (aVar2 != null) {
            int i5 = ref$IntRef.f87427a;
            q qVar2 = aVar2.f32406i;
            if (qVar2 != null) {
                int size = qVar2.size();
                if (aVar2.f32403f) {
                    i5 %= size;
                }
                objW = CollectionsKt.W(i5, qVar2);
            } else {
                objW = null;
            }
        } else {
            objW = null;
        }
        AnimatedFeaturedDineoutWidget.s(objW, false, animatedFeaturedDineoutWidget.f58583k.y.getCurrentItem());
        ref$IntRef.f87427a = i2;
        v0 adapter2 = aVar.y.getAdapter();
        in.swiggy.android.commonsui.ui.binding.a aVar3 = adapter2 instanceof in.swiggy.android.commonsui.ui.binding.a ? (in.swiggy.android.commonsui.ui.binding.a) adapter2 : null;
        if (aVar3 != null && (qVar = aVar3.f32406i) != null) {
            objW2 = CollectionsKt.W(aVar3.f32403f ? i2 % qVar.size() : i2, qVar);
        }
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar4 = animatedFeaturedDineoutWidget.model;
        if (aVar4 != null && (observableBoolean = aVar4.f58569j) != null && observableBoolean.b) {
            z = true;
        }
        AnimatedFeaturedDineoutWidget.s(objW2, z, i2);
        aVar.x.post(new m(animatedFeaturedDineoutWidget, i4, 9));
        in.swiggy.android.mxn.feature.dineout.featureAds.model.a aVar5 = animatedFeaturedDineoutWidget.model;
        if (aVar5 != null) {
            aVar5.f58568i.invoke(Integer.valueOf(i4));
        }
        if (animatedFeaturedDineoutWidget.f58579g >= animatedFeaturedDineoutWidget.p(i3)) {
            animatedFeaturedDineoutWidget.t();
        }
    }
}
