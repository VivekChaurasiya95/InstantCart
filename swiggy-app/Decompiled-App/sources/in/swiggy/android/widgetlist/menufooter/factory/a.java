package in.swiggy.android.widgetlist.menufooter.factory;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.differentialapps.b;
import in.swiggy.android.listingkit.widgets.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.widgetitem.menufooter.e;
import in.swiggy.android.widgetitem.menufooter.h;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.listingkit.widgets.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f79555a;
    public final in.swiggy.android.menu.impl.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f79556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f79557d;

    public a(k kVar, in.swiggy.android.menu.impl.a aVar, b bVar) {
        kVar.getClass();
        bVar.getClass();
        this.f79555a = kVar;
        this.b = aVar;
        this.f79556c = bVar;
        this.f79557d = e.menu_outlet_address_v4;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final d a(int i2, String str, ListingCardEntity listingCardEntity, HashMap map, Function0 function0, HashMap map2, BusinessLine businessLine) {
        str.getClass();
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.restaddress.model.b)) {
            return null;
        }
        b bVar = this.f79556c;
        k kVar = this.f79555a;
        return new h(bVar, this.b, kVar, (in.swiggy.android.tejas.feature.menu.restaddress.model.b) listingCardEntity);
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final int b() {
        return this.f79557d;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final Class c() {
        return h.class;
    }
}
