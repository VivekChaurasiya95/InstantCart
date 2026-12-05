package in.swiggy.android.widget.restaurant.address.compose.factory;

import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Optional;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f76767a;
    public final Optional b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f76768c;

    public c(k kVar, Optional optional, in.swiggy.android.differentialapps.b bVar) {
        kVar.getClass();
        optional.getClass();
        bVar.getClass();
        this.f76767a = kVar;
        this.b = optional;
        this.f76768c = bVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.menu.restaddress.model.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.restaddress.model.b ? (in.swiggy.android.tejas.feature.menu.restaddress.model.b) listingCardEntity : null;
        if (bVar == null) {
            return null;
        }
        b bVar2 = new b(this.f76768c, (in.swiggy.android.menu.impl.a) this.b.orElse(null), this.f76767a, bVar);
        return new h0(bVar2.f76766a, new RestaurantAddressComposeWidgetFactory$toItemSlots$1(1, bVar2, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new RestaurantAddressComposeWidgetFactory$toItemSlots$2(0, bVar2, b.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
