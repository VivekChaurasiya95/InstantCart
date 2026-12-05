package in.swiggy.android.widget.inlineFilters.utils;

import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.widgets.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.widget.inlineFilters.viewmodels.g;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.listingkit.widgets.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f73569a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f73570c;

    public b(dagger.b bVar) {
        bVar.getClass();
        this.f73569a = bVar;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final d a(int i2, String str, ListingCardEntity listingCardEntity, HashMap map, Function0 function0, HashMap map2, BusinessLine businessLine) {
        str.getClass();
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.instamart.inlineFilters.data.b)) {
            return null;
        }
        in.swiggy.android.tejas.instamart.inlineFilters.data.b bVar = (in.swiggy.android.tejas.instamart.inlineFilters.data.b) listingCardEntity;
        c cVar = this.b;
        if (cVar == null) {
            Intrinsics.l("contextServices");
            throw null;
        }
        k kVar = this.f73570c;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        g gVar = new g(bVar, str, cVar, kVar, i2, function0, BusinessLine.Instamart);
        this.f73569a.injectMembers(gVar);
        return gVar;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final int b() {
        return com.example.widget_inline_filters.d.layout_inline_filter;
    }

    @Override // in.swiggy.android.listingkit.widgets.a
    public final Class c() {
        return g.class;
    }
}
