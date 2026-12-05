package in.swiggy.android.widget.restaurant.license.compose.factory;

import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f77321a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f77322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f77323d;

    public e(k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, h1 h1Var, in.swiggy.android.differentialapps.b bVar) {
        kVar.getClass();
        cVar.getClass();
        h1Var.getClass();
        bVar.getClass();
        this.f77321a = kVar;
        this.b = cVar;
        this.f77322c = h1Var;
        this.f77323d = bVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.menu.restlicense.model.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.restlicense.model.b ? (in.swiggy.android.tejas.feature.menu.restlicense.model.b) listingCardEntity : null;
        if (bVar == null) {
            return null;
        }
        d dVar = new d(bVar, this.f77321a, this.b, this.f77322c, this.f77323d, hVar.p);
        return new h0(dVar.f77320e, new RestaurantLicenseComposeWidgetFactory$toItemSlots$1(1, dVar, d.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new RestaurantLicenseComposeWidgetFactory$toItemSlots$2(0, dVar, d.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
