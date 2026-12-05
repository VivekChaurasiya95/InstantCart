package in.swiggy.android.instamart_widgets.searchresults.nofilter;

import androidx.databinding.ObservableField;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_widgets.pdp.infocard.d;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets_kit.searchresults.nofilter.a f54890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f54891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f54892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f54893g = LazyKt.lazy(new d(this, 4));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f54894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f54895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k f54896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f54897k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.repositories.listing.d f54898l;

    public a(in.swiggy.android.instamart_widgets_kit.searchresults.nofilter.a aVar) {
        this.f54890d = aVar;
        this.f54891e = new ObservableField(aVar.f55048a);
        this.f54892f = new ObservableField(aVar.b);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        n();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f54894h;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return (AnalyticsData) this.f54893g.getF87262a();
    }
}
