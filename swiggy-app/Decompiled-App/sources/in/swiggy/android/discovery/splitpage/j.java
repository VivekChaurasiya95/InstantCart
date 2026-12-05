package in.swiggy.android.discovery.splitpage;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends a implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f42543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f42544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f42545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f42546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f42547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f42548j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f42549k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f42550l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f42551m;
    public final boolean n;
    public final ObservableBoolean o;
    public final ObservableField p;
    public final ObservableBoolean q;
    public final Lazy r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ObservableInt observableInt, in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar, AnalyticsData analyticsData, ArrayList arrayList, int i2, boolean z) {
        super(fVar);
        observableInt.getClass();
        this.f42543e = observableInt;
        this.f42544f = analyticsData;
        this.f42545g = i2;
        this.f42546h = z;
        this.f42550l = fVar.b().getName();
        this.f42551m = new ObservableBoolean(false);
        this.n = i2 == 0;
        this.o = new ObservableBoolean(false);
        this.p = new ObservableField();
        this.q = new ObservableBoolean(observableInt.b == i2);
        this.r = LazyKt.lazy(new in.swiggy.android.dash.tracking.cards.viewmodels.l(11, this, fVar));
    }

    public final void R3() {
        int i2 = this.f42543e.b;
        in.swiggy.android.dls.cardcontainer.h hVar = in.swiggy.android.dls.cardcontainer.h.f44054a;
        ObservableField observableField = this.p;
        int i3 = this.f42545g;
        ObservableBoolean observableBoolean = this.o;
        if (i2 == i3) {
            observableBoolean.f(true);
            observableField.f(new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BACKGROUND_BUTTON_PRIMARY, 4.0f), new in.swiggy.android.dls.cardcontainer.d(in.swiggy.android.commonsui.ui.g.dimen_8dp), hVar, CardThemeColor.COLOR_BACKGROUND_PRIMARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        } else {
            observableBoolean.f(false);
            observableField.f(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.l.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.android.commonsui.ui.g.dimen_8dp), hVar, CardThemeColor.COLOR_BACKGROUND_PRIMARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (!this.f42549k) {
            n();
        }
        this.f42549k = true;
        Integer entityCount = this.f42508d.b().getEntityCount();
        if (entityCount != null) {
            this.f42551m.f(entityCount.intValue() > 1);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f42548j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f42544f;
    }
}
