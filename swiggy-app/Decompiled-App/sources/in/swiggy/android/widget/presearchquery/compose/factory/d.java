package in.swiggy.android.widget.presearchquery.compose.factory;

import in.swiggy.android.commonapp.search.compose.result.x;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76192a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f76193c;

    public d(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.listingkit.interfaces.k kVar, k kVar2) {
        aVar.getClass();
        kVar.getClass();
        this.f76192a = aVar;
        this.b = kVar;
        this.f76193c = kVar2;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.listing.presearchquery.model.b.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        listingCardEntity.getClass();
        c cVarA = f.a(listingCardEntity, hVar, this.f76193c, this.f76192a, this.b, null, null, null, null, 992);
        if (cVarA == null) {
            return null;
        }
        return new h0(cVarA.p, new in.swiggy.android.commonapp.search.compose.presearch.b(cVarA, 2), new PreSearchQueryComposeWidgetFactory$toItemSlots$2(0, cVarA, c.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }

    public final h0 e(in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar, in.swiggy.android.widget.compose.kit.h hVar, in.swiggy.android.listingkit.interfaces.k kVar) {
        kVar.getClass();
        if (hVar.f69886k != BusinessLine.Food) {
            return null;
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        c cVarA = f.a(bVar, hVar, this.f76193c, this.f76192a, kVar, null, new in.swiggy.android.widget.menu.filter.badge.compose.b(4, ref$BooleanRef, hVar), null, null, 800);
        if (cVarA == null) {
            return null;
        }
        return new h0(cVarA.p, new in.swiggy.android.commonapp.search.compose.presearch.b(cVarA, 3), new PreSearchQueryComposeWidgetFactory$toSearchResultItemSlot$2(0, cVarA, c.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, new x(ref$BooleanRef, 1), null, null, null, 61432);
    }
}
