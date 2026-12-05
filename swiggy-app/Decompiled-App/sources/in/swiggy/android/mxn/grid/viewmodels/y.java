package in.swiggy.android.mxn.grid.viewmodels;

import android.util.DisplayMetrics;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollBarInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollBarStyling;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridScrollBarInfo f59732a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f59733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f59736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f59737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f59738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f59739i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f59740j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f59741k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f59742l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f59743m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;

    public y(GridScrollBarInfo gridScrollBarInfo, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z) {
        ScrollBarStyling scrollPadding;
        kVar.getClass();
        cVar.getClass();
        this.f59732a = gridScrollBarInfo;
        this.b = kVar;
        this.f59733c = z;
        this.f59734d = in.swiggy.android.mxn.h.thumbScrollBarColor;
        this.f59735e = in.swiggy.android.mxn.h.trackScrollBarColor;
        ScrollBarStyling scrollBarStyling = new ScrollBarStyling(new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        final int i2 = 0;
        Lazy lazy = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.x
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                y yVar = this.b;
                switch (i3) {
                    case 0:
                        GridScrollBarInfo gridScrollBarInfo2 = yVar.f59732a;
                        return Integer.valueOf((gridScrollBarInfo2 == null || Integer.valueOf(gridScrollBarInfo2.getWidth()).equals(0)) ? 54 : gridScrollBarInfo2.getWidth());
                    case 1:
                        GridScrollBarInfo gridScrollBarInfo3 = yVar.f59732a;
                        return Integer.valueOf((gridScrollBarInfo3 == null || Integer.valueOf(gridScrollBarInfo3.getHeight()).equals(0)) ? 4 : gridScrollBarInfo3.getHeight());
                    case 2:
                        GridScrollBarInfo gridScrollBarInfo4 = yVar.f59732a;
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(gridScrollBarInfo4 != null ? gridScrollBarInfo4.getScrollThumbColor() : null, yVar.b.a(yVar.f59734d)));
                    case 3:
                        GridScrollBarInfo gridScrollBarInfo5 = yVar.f59732a;
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(gridScrollBarInfo5 != null ? gridScrollBarInfo5.getScrollTrackColor() : null, yVar.b.a(yVar.f59735e)));
                    default:
                        return Integer.valueOf(yVar.f59742l + yVar.p + yVar.q);
                }
            }
        });
        this.f59736f = lazy;
        final int i3 = 1;
        Lazy lazy2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.x
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                y yVar = this.b;
                switch (i4) {
                    case 0:
                        GridScrollBarInfo gridScrollBarInfo2 = yVar.f59732a;
                        return Integer.valueOf((gridScrollBarInfo2 == null || Integer.valueOf(gridScrollBarInfo2.getWidth()).equals(0)) ? 54 : gridScrollBarInfo2.getWidth());
                    case 1:
                        GridScrollBarInfo gridScrollBarInfo3 = yVar.f59732a;
                        return Integer.valueOf((gridScrollBarInfo3 == null || Integer.valueOf(gridScrollBarInfo3.getHeight()).equals(0)) ? 4 : gridScrollBarInfo3.getHeight());
                    case 2:
                        GridScrollBarInfo gridScrollBarInfo4 = yVar.f59732a;
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(gridScrollBarInfo4 != null ? gridScrollBarInfo4.getScrollThumbColor() : null, yVar.b.a(yVar.f59734d)));
                    case 3:
                        GridScrollBarInfo gridScrollBarInfo5 = yVar.f59732a;
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(gridScrollBarInfo5 != null ? gridScrollBarInfo5.getScrollTrackColor() : null, yVar.b.a(yVar.f59735e)));
                    default:
                        return Integer.valueOf(yVar.f59742l + yVar.p + yVar.q);
                }
            }
        });
        this.f59737g = lazy2;
        final int i4 = 2;
        this.f59738h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.x
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                y yVar = this.b;
                switch (i5) {
                    case 0:
                        GridScrollBarInfo gridScrollBarInfo2 = yVar.f59732a;
                        return Integer.valueOf((gridScrollBarInfo2 == null || Integer.valueOf(gridScrollBarInfo2.getWidth()).equals(0)) ? 54 : gridScrollBarInfo2.getWidth());
                    case 1:
                        GridScrollBarInfo gridScrollBarInfo3 = yVar.f59732a;
                        return Integer.valueOf((gridScrollBarInfo3 == null || Integer.valueOf(gridScrollBarInfo3.getHeight()).equals(0)) ? 4 : gridScrollBarInfo3.getHeight());
                    case 2:
                        GridScrollBarInfo gridScrollBarInfo4 = yVar.f59732a;
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(gridScrollBarInfo4 != null ? gridScrollBarInfo4.getScrollThumbColor() : null, yVar.b.a(yVar.f59734d)));
                    case 3:
                        GridScrollBarInfo gridScrollBarInfo5 = yVar.f59732a;
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(gridScrollBarInfo5 != null ? gridScrollBarInfo5.getScrollTrackColor() : null, yVar.b.a(yVar.f59735e)));
                    default:
                        return Integer.valueOf(yVar.f59742l + yVar.p + yVar.q);
                }
            }
        });
        final int i5 = 3;
        this.f59739i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.x
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                y yVar = this.b;
                switch (i6) {
                    case 0:
                        GridScrollBarInfo gridScrollBarInfo2 = yVar.f59732a;
                        return Integer.valueOf((gridScrollBarInfo2 == null || Integer.valueOf(gridScrollBarInfo2.getWidth()).equals(0)) ? 54 : gridScrollBarInfo2.getWidth());
                    case 1:
                        GridScrollBarInfo gridScrollBarInfo3 = yVar.f59732a;
                        return Integer.valueOf((gridScrollBarInfo3 == null || Integer.valueOf(gridScrollBarInfo3.getHeight()).equals(0)) ? 4 : gridScrollBarInfo3.getHeight());
                    case 2:
                        GridScrollBarInfo gridScrollBarInfo4 = yVar.f59732a;
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(gridScrollBarInfo4 != null ? gridScrollBarInfo4.getScrollThumbColor() : null, yVar.b.a(yVar.f59734d)));
                    case 3:
                        GridScrollBarInfo gridScrollBarInfo5 = yVar.f59732a;
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(gridScrollBarInfo5 != null ? gridScrollBarInfo5.getScrollTrackColor() : null, yVar.b.a(yVar.f59735e)));
                    default:
                        return Integer.valueOf(yVar.f59742l + yVar.p + yVar.q);
                }
            }
        });
        if (gridScrollBarInfo != null && (scrollPadding = gridScrollBarInfo.getScrollPadding()) != null) {
            scrollBarStyling = scrollPadding;
        }
        this.f59740j = new ObservableBoolean(false);
        this.f59741k = (int) (((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().f12685c).density * ((Number) lazy.getF87262a()).intValue());
        this.f59742l = (int) (((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().f12685c).density * ((Number) lazy2.getF87262a()).intValue());
        final int i6 = 4;
        this.f59743m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.x
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                y yVar = this.b;
                switch (i7) {
                    case 0:
                        GridScrollBarInfo gridScrollBarInfo2 = yVar.f59732a;
                        return Integer.valueOf((gridScrollBarInfo2 == null || Integer.valueOf(gridScrollBarInfo2.getWidth()).equals(0)) ? 54 : gridScrollBarInfo2.getWidth());
                    case 1:
                        GridScrollBarInfo gridScrollBarInfo3 = yVar.f59732a;
                        return Integer.valueOf((gridScrollBarInfo3 == null || Integer.valueOf(gridScrollBarInfo3.getHeight()).equals(0)) ? 4 : gridScrollBarInfo3.getHeight());
                    case 2:
                        GridScrollBarInfo gridScrollBarInfo4 = yVar.f59732a;
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(gridScrollBarInfo4 != null ? gridScrollBarInfo4.getScrollThumbColor() : null, yVar.b.a(yVar.f59734d)));
                    case 3:
                        GridScrollBarInfo gridScrollBarInfo5 = yVar.f59732a;
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(gridScrollBarInfo5 != null ? gridScrollBarInfo5.getScrollTrackColor() : null, yVar.b.a(yVar.f59735e)));
                    default:
                        return Integer.valueOf(yVar.f59742l + yVar.p + yVar.q);
                }
            }
        });
        this.n = com.google.android.play.core.appupdate.b.Q(scrollBarStyling.getPadding().getLeft(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        this.o = com.google.android.play.core.appupdate.b.Q(scrollBarStyling.getPadding().getRight(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        this.p = com.google.android.play.core.appupdate.b.Q(scrollBarStyling.getPadding().getTop(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        this.q = com.google.android.play.core.appupdate.b.Q(scrollBarStyling.getPadding().getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
    }

    public final int a() {
        return ((Number) this.f59738h.getF87262a()).intValue();
    }

    public final int b() {
        return ((Number) this.f59739i.getF87262a()).intValue();
    }

    public final void c(boolean z) {
        this.f59740j.f(this.f59732a != null && this.f59733c && z);
    }
}
