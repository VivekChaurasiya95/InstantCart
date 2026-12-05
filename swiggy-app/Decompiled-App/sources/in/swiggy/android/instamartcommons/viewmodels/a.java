package in.swiggy.android.instamartcommons.viewmodels;

import androidx.databinding.ObservableField;
import in.swiggy.android.instamart_widgets.pdp.infocard.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.searchresultskit.interfaces.c;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.feature.listing.unserviceability.model.b;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mvvm.base.a, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f55249a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f55250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f55252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f55253f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f55254g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f55255h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f55256i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f55257j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f55258k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f55259l;

    public a(b bVar) {
        bVar.getClass();
        this.f55249a = bVar;
        RequestContextMetadata contextMetadata = bVar.getContextMetadata();
        this.f55251d = contextMetadata != null ? contextMetadata.getRequestId() : null;
        this.f55255h = new ObservableField("");
        this.f55256i = new ObservableField("");
        this.f55257j = new ObservableField("");
        this.f55258k = new ObservableField("");
        this.f55259l = LazyKt.lazy(new d(this, 9));
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final void C(String str) {
        this.f55250c = str;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String H1() {
        return this.f55251d;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String L0() {
        return null;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String Q() {
        return this.b;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String i2() {
        return this.f55250c;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        b bVar = this.f55249a;
        this.f55255h.f(bVar.a().getTitle());
        this.f55256i.f(bVar.a().getSubtitle());
        this.f55257j.f(bVar.a().getDescription());
        com.google.android.play.core.appupdate.b.u0(bVar.a().getImageId(), new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 23));
        in.swiggy.android.analytics.interfaces.a aVar = this.f55252e;
        if (aVar != null) {
            aVar.a(aVar.s("explore", "store-close-impression", this.b, 9999, super.K2(), (Map) this.f55259l.getF87262a()));
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final void o1(String str) {
        this.b = str;
    }
}
