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
public final class m extends a implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f42563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f42564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f42565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f42566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f42567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f42568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f42569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f42570l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f42571m;
    public final ObservableBoolean n;
    public final ObservableField o;
    public final Lazy p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ObservableInt observableInt, in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar, AnalyticsData analyticsData, ArrayList arrayList, int i2, boolean z) {
        super(fVar);
        observableInt.getClass();
        this.f42563e = observableInt;
        this.f42564f = analyticsData;
        this.f42565g = i2;
        this.f42566h = z;
        this.f42570l = fVar.b().getName();
        this.f42571m = i2 == 0;
        this.n = new ObservableBoolean(false);
        this.o = new ObservableField();
        this.p = LazyKt.lazy(new in.swiggy.android.dash.tracking.cards.viewmodels.l(13, this, fVar));
    }

    public final void R3() {
        int i2 = this.f42563e.b;
        in.swiggy.android.dls.cardcontainer.h hVar = in.swiggy.android.dls.cardcontainer.h.f44054a;
        ObservableField observableField = this.o;
        int i3 = this.f42565g;
        ObservableBoolean observableBoolean = this.n;
        if (i2 == i3) {
            observableBoolean.f(true);
            observableField.f(new in.swiggy.android.dls.cardcontainer.a(new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_PRIMARY), new in.swiggy.android.dls.cardcontainer.d(in.swiggy.android.commonsui.ui.g.dimen_14dp), hVar, CardThemeColor.COLOR_BACKGROUND_BUTTON_SECONDARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        } else {
            observableBoolean.f(false);
            observableField.f(new in.swiggy.android.dls.cardcontainer.a(in.swiggy.android.dls.cardcontainer.l.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.android.commonsui.ui.g.dimen_14dp), hVar, CardThemeColor.COLOR_BACKGROUND_SECONDARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (!this.f42569k) {
            n();
        }
        this.f42569k = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f42568j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f42564f;
    }
}
