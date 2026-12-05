package in.swiggy.android.discovery.utils;

import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f43223a;
    public in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.model.o f43224c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f43227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f43228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f43229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f43230i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f43232k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f43233l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f43225d = new ObservableBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f43226e = new ObservableField();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableFloat f43231j = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    public s() {
        final int i2 = 0;
        this.f43232k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.utils.p
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                s sVar = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar = sVar.f43223a;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        in.swiggy.android.mvvm.services.k kVar = sVar.b;
                        if (kVar == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        int iN = kVar.n(in.swiggy.android.commonapp.f.surge_icon_width);
                        in.swiggy.android.mvvm.services.k kVar2 = sVar.b;
                        if (kVar2 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        int iN2 = kVar2.n(in.swiggy.android.commonapp.f.surge_icon_height);
                        in.swiggy.android.tejas.feature.home.model.o oVar = sVar.f43224c;
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, iN2, oVar != null ? oVar.e() : null, BusinessLine.Instamart, 48);
                    default:
                        in.swiggy.android.tejas.feature.home.model.o oVar2 = sVar.f43224c;
                        return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(oVar2 != null ? oVar2.g() : null, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                }
            }
        });
        final int i3 = 1;
        this.f43233l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.utils.p
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                s sVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar = sVar.f43223a;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        in.swiggy.android.mvvm.services.k kVar = sVar.b;
                        if (kVar == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        int iN = kVar.n(in.swiggy.android.commonapp.f.surge_icon_width);
                        in.swiggy.android.mvvm.services.k kVar2 = sVar.b;
                        if (kVar2 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        int iN2 = kVar2.n(in.swiggy.android.commonapp.f.surge_icon_height);
                        in.swiggy.android.tejas.feature.home.model.o oVar = sVar.f43224c;
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, iN2, oVar != null ? oVar.e() : null, BusinessLine.Instamart, 48);
                    default:
                        in.swiggy.android.tejas.feature.home.model.o oVar2 = sVar.f43224c;
                        return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(oVar2 != null ? oVar2.g() : null, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                }
            }
        });
    }

    public final void a() {
        if (this.f43228g) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f43227f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        valueAnimatorOfFloat.setDuration(600L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new q(this, 1));
        valueAnimatorOfFloat.addListener(new androidx.camera.view.n(this, 4));
        valueAnimatorOfFloat.start();
        this.f43228g = true;
    }
}
