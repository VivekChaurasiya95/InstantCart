package in.swiggy.android.widget.instamart.item.kit.helpers;

import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.TrackableObservableBoolean;
import in.swiggy.android.commonsui.utils.TrackableObservableField;
import in.swiggy.android.compose.search.result.filters.v;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.widget.cart.crouton.compose.p;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f74388a;
    public final TrackableObservableBoolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TrackableObservableField f74389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f74390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f74391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f74392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f74393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f74394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f74395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f74396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f74397k;

    public d(k kVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.listingkit.interfaces.k kVar3, in.swiggy.android.analytics.interfaces.a aVar2, IFeatureFlags iFeatureFlags, io.reactivex.internal.disposables.a aVar3) {
        kVar.getClass();
        aVar.getClass();
        kVar2.getClass();
        kVar3.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        aVar3.getClass();
        this.f74388a = kVar;
        this.b = new TrackableObservableBoolean();
        this.f74389c = new TrackableObservableField();
        this.f74390d = new ObservableField("-1");
        this.f74391e = new ObservableField("");
        this.f74392f = new ObservableField("");
        this.f74393g = LazyKt.lazy(new p(28, kVar2, this));
        int i2 = 0;
        this.f74394h = LazyKt.lazy(new b(iFeatureFlags, i2));
        this.f74395i = LazyKt.lazy(new b(iFeatureFlags, 1));
        this.f74396j = LazyKt.lazy(new v(this, aVar, aVar2, kVar3, aVar3, 17));
        this.f74397k = LazyKt.lazy(new c(this, i2));
    }

    public final i a() {
        return (i) this.f74396j.getF87262a();
    }

    public final TrackableObservableField b() {
        return this.f74389c;
    }

    public final in.swiggy.dls.im.componentkit.models.k c() {
        return (in.swiggy.dls.im.componentkit.models.k) this.f74397k.getF87262a();
    }

    public final void d(InstamartProduct instamartProduct, String str, Integer num) {
        str.getClass();
        if (!((Boolean) this.f74394h.getF87262a()).booleanValue() || instamartProduct == null) {
            return;
        }
        i iVarA = a();
        iVarA.getClass();
        iVarA.f74410j = str;
        iVarA.f74411k = instamartProduct;
        iVarA.f74412l = num;
        for (Variation variation : instamartProduct.getVariations()) {
            iVarA.n.put(variation.getSpinId(), Boolean.valueOf(variation.isWishListed()));
        }
    }

    public final TrackableObservableBoolean e() {
        return this.b;
    }

    public final void f() {
        this.b.g();
        this.f74389c.g();
        i iVarA = a();
        Iterator it = ((List) iVarA.o.getF87262a()).iterator();
        while (it.hasNext()) {
            iVarA.f74408h.a((io.reactivex.disposables.b) it.next());
        }
    }

    public final void g(Variation variation, Boolean bool) {
        if (!((Boolean) this.f74394h.getF87262a()).booleanValue() || variation == null) {
            return;
        }
        TrackableObservableBoolean trackableObservableBoolean = this.b;
        if (bool != null) {
            trackableObservableBoolean.f(bool.booleanValue());
        } else {
            Boolean bool2 = (Boolean) a().n.get(variation.getSpinId());
            trackableObservableBoolean.f(bool2 != null ? bool2.booleanValue() : variation.isWishListed());
        }
        this.f74390d.f(variation.getSpinId());
        ((a) this.f74393g.getF87262a()).a(trackableObservableBoolean.b);
    }
}
