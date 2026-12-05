package in.swiggy.android.food.behaviour;

import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import androidx.browser.customtabs.d;
import androidx.camera.view.l;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.dls.componentkit.e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f50773a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.clusterwidget.masthead.b f50774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f50775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f50776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f50777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f50778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f50779h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f50780i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f50781j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f50782k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f50783l;

    public b(c cVar, k kVar, in.swiggy.android.clusterwidget.masthead.b bVar, IFeatureFlags iFeatureFlags) {
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        this.f50773a = cVar;
        this.b = kVar;
        this.f50774c = bVar;
        this.f50775d = iFeatureFlags;
        final int i2 = 0;
        this.f50777f = new ObservableInt(0);
        this.f50778g = kVar.n(e.dls_ck_address_selector_item_height);
        this.f50779h = com.google.android.play.core.appupdate.b.Q(bVar.c(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        this.f50780i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.food.behaviour.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar2 = this.b;
                switch (i3) {
                    case 0:
                        return Integer.valueOf(bVar2.b.n(e.dls_ck_dimen_16dp));
                    default:
                        return Boolean.valueOf(Intrinsics.e(bVar2.f50775d.getValue("ux4_search_bar_sticky_xp"), "true"));
                }
            }
        });
        this.f50781j = new d(11);
        final int i3 = 1;
        this.f50782k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.food.behaviour.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar2 = this.b;
                switch (i4) {
                    case 0:
                        return Integer.valueOf(bVar2.b.n(e.dls_ck_dimen_16dp));
                    default:
                        return Boolean.valueOf(Intrinsics.e(bVar2.f50775d.getValue("ux4_search_bar_sticky_xp"), "true"));
                }
            }
        });
        this.f50783l = new ObservableBoolean(false);
    }

    public final void a(int i2, int i3, Function1 function1) {
        if (this.f50776e) {
            return;
        }
        int iQ = com.google.android.play.core.appupdate.b.Q(this.f50774c.c(), ((in.swiggy.android.commons.utils.contextservice.b) this.f50773a).f31949a);
        int i4 = this.f50778g;
        int iIntValue = ((Number) this.f50780i.getF87262a()).intValue() + iQ + i4;
        int i5 = 1;
        d dVar = this.f50781j;
        ObservableInt observableInt = this.f50777f;
        if (i2 == 0 && i3 == 0) {
            observableInt.f(0);
            if (b()) {
                ((ObservableFloat) dVar.f899f).f(1.0f);
                dVar.i();
            }
        } else if (i3 > 0) {
            if (b()) {
                if (i2 < i4 / 2) {
                    observableInt.f(i2 * (-1));
                    dVar.i();
                    ((ObservableFloat) dVar.f899f).f(1.0f);
                } else {
                    ValueAnimator valueAnimator = (ValueAnimator) dVar.f896c;
                    DecelerateInterpolator decelerateInterpolator = (DecelerateInterpolator) dVar.f898e;
                    boolean z = valueAnimator != null && valueAnimator.isRunning();
                    ValueAnimator valueAnimator2 = (ValueAnimator) dVar.f897d;
                    boolean z2 = valueAnimator2 != null && valueAnimator2.isRunning();
                    if (!dVar.b && !z && !z2) {
                        int i6 = observableInt.b;
                        int i7 = -i4;
                        in.swiggy.android.dodigitalmenu.navigator.b bVar = new in.swiggy.android.dodigitalmenu.navigator.b(this, 29);
                        ValueAnimator valueAnimator3 = (ValueAnimator) dVar.f896c;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i6, i7);
                        valueAnimatorOfInt.setDuration(320L);
                        valueAnimatorOfInt.setInterpolator(decelerateInterpolator);
                        valueAnimatorOfInt.addUpdateListener(new l(bVar, 12));
                        valueAnimatorOfInt.addListener(new in.swiggy.android.blpathways.tutorial.d(dVar, bVar, i7, i5));
                        valueAnimatorOfInt.start();
                        dVar.f896c = valueAnimatorOfInt;
                        ValueAnimator valueAnimator4 = (ValueAnimator) dVar.f897d;
                        if (valueAnimator4 != null) {
                            valueAnimator4.cancel();
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                        valueAnimatorOfFloat.setDuration(320L);
                        valueAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                        valueAnimatorOfFloat.addUpdateListener(new l(dVar, 13));
                        valueAnimatorOfFloat.addListener(new androidx.appcompat.widget.c(dVar, 13));
                        valueAnimatorOfFloat.start();
                        dVar.f897d = valueAnimatorOfFloat;
                    }
                }
            } else if (i2 < iIntValue) {
                observableInt.f(i2 * (-1));
            } else {
                observableInt.f(Math.max((Math.abs(i3) * (-1)) + observableInt.b, iIntValue * (-1)));
            }
        } else if (i3 != 0) {
            if (i2 <= i4) {
                observableInt.f(Math.min(i2 * (-1), 0));
                if (b()) {
                    ((ObservableFloat) dVar.f899f).f(1.0f);
                    dVar.i();
                }
            } else {
                observableInt.f(Math.min((i3 * (-1)) + observableInt.b, i4 * (-1)));
                if (b()) {
                    ((ObservableFloat) dVar.f899f).f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
            }
        }
        ObservableBoolean observableBoolean = this.f50783l;
        boolean z3 = observableBoolean.b;
        boolean z4 = b() && ((double) observableInt.b) <= ((double) (-i4)) * 0.5d;
        if (z3 != z4) {
            observableBoolean.f(z4);
        }
        if (!b()) {
            int i8 = observableInt.b;
            if (i8 == iIntValue * (-1)) {
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                    return;
                }
                return;
            } else if (i8 == i4 * (-1)) {
                if (function1 != null) {
                    function1.invoke(Boolean.TRUE);
                    return;
                }
                return;
            } else {
                if (i8 != 0 || function1 == null) {
                    return;
                }
                function1.invoke(Boolean.TRUE);
                return;
            }
        }
        i5 = i3 <= 0 ? 0 : 1;
        int i9 = i4 * (-1);
        int i10 = observableInt.b;
        if (i10 == i9 && i5 != 0) {
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        } else if (i10 == i9 && i5 == 0) {
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        } else {
            if (i10 != 0 || function1 == null) {
                return;
            }
            function1.invoke(Boolean.TRUE);
        }
    }

    public final boolean b() {
        return ((Boolean) this.f50782k.getF87262a()).booleanValue();
    }

    public final void c() {
        this.f50776e = true;
    }
}
