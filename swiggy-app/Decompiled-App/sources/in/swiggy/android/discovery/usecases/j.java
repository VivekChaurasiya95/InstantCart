package in.swiggy.android.discovery.usecases;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f42858a;
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.toolbaritem.model.a b;

    public /* synthetic */ j(o oVar, in.swiggy.android.tejas.feature.listing.toolbaritem.model.a aVar) {
        this.f42858a = oVar;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f42858a;
        in.swiggy.android.listingkit.interfaces.k kVar = oVar.f42902h;
        in.swiggy.android.tejas.feature.listing.toolbaritem.model.a aVar = this.b;
        CTA ctaC = aVar.c();
        in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", ctaC != null ? ctaC.getLink() : null, null, 4);
        oVar.z4(aVar.a(), true);
    }
}
