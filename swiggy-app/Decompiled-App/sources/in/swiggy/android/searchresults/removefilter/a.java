package in.swiggy.android.searchresults.removefilter;

import android.text.SpannableStringBuilder;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.view.fonts.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.removefilter.model.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f64097a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f64098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f64099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f64100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f64101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SpannableStringBuilder f64102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f64103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f64104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Function0 f64105j;

    public a(i iVar, AnalyticsData analyticsData) {
        iVar.getClass();
        this.f64097a = iVar;
        this.b = analyticsData;
        this.f64103h = new ObservableField("");
        this.f64104i = "";
        this.f64105j = new in.swiggy.android.searchresults.aisearchloader.b(2);
    }

    public final d a() {
        d dVar = this.f64098c;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("fontService");
        throw null;
    }

    public final k b() {
        k kVar = this.f64100e;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f64099d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public AnalyticsData l() {
        return this.b;
    }

    public void onClick() {
        super.onClick();
        this.f64105j.invoke();
        in.swiggy.android.listingkit.interfaces.k kVar = this.f64101f;
        if (kVar != null) {
            in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", this.f64104i, null, 4);
        } else {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
    }
}
