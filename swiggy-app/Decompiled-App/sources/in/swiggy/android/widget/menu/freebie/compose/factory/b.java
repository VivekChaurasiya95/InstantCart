package in.swiggy.android.widget.menu.freebie.compose.factory;

import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f75321a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ICartServiceProvider f75322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1 f75323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75324e;

    public b(k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, ICartServiceProvider iCartServiceProvider, h1 h1Var, in.swiggy.android.analytics.interfaces.a aVar) {
        kVar.getClass();
        cVar.getClass();
        iCartServiceProvider.getClass();
        h1Var.getClass();
        aVar.getClass();
        this.f75321a = kVar;
        this.b = cVar;
        this.f75322c = iCartServiceProvider;
        this.f75323d = h1Var;
        this.f75324e = aVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.menu.freebieItem.model.b.class));
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        String strB;
        String str;
        ListingMenuItem data;
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.menu.freebieItem.model.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.freebieItem.model.b ? (in.swiggy.android.tejas.feature.menu.freebieItem.model.b) listingCardEntity : null;
        if (bVar == null) {
            return null;
        }
        MenuItemV2Entity item = bVar.a().getItem();
        MenuItem menuItem = (item == null || (data = item.getData()) == null) ? null : data.getMenuItem();
        Restaurant restaurantA = this.f75323d.a();
        String str2 = restaurantA != null ? restaurantA.mId : null;
        String str3 = str2 == null ? "" : str2;
        AnalyticsData analyticsData = bVar.getAnalyticsData();
        if (analyticsData == null) {
            String str4 = menuItem != null ? menuItem.mId : null;
            String str5 = str4 == null ? "" : str4;
            RequestContextMetadata contextMetadata = bVar.getContextMetadata();
            String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
            analyticsData = new AnalyticsData("menu", str5, requestId == null ? "" : requestId, "impression-available-freebie-item-nudge", null, null, null, null, 240, null);
        }
        bVar.setAnalyticsData(analyticsData);
        int i2 = c.menu_freebie_heading_width;
        k kVar = this.f75321a;
        int iN = kVar.n(i2);
        int iN2 = kVar.n(c.menu_freebie_heading_height);
        int iN3 = kVar.n(c.menu_freebie_image_size);
        int i3 = hVar.f69877a;
        String lockedLottie = bVar.a().getLockedLottie();
        String str6 = !StringsKt.T(lockedLottie) ? lockedLottie : null;
        String strB2 = str6 != null ? in.swiggy.android.commons.utils.contextservice.c.b(iN2, iN, 224, this.b, null, str6, false, true) : null;
        if (menuItem == null || (str = menuItem.mImagePath) == null) {
            strB = null;
        } else {
            String str7 = !StringsKt.T(str) ? str : null;
            if (str7 != null) {
                strB = in.swiggy.android.commons.utils.contextservice.c.b(iN3, iN3, 224, this.b, null, str7, false, true);
            } else {
                strB = null;
            }
        }
        a aVar = new a(bVar, i3, str3, this.f75322c.getCartService(new CartServiceProviderContext(str3, null, 2, null)), strB2, strB, new in.swiggy.android.widget.faq.compose.a(this, 28), kVar.getString(d.menu_freebie_unlocked_state_text), this.f75324e);
        aVar.init();
        return new h0(aVar.f75320l, new MenuFreebieComposeWidgetFactory$toItemSlots$1(1, aVar, a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new MenuFreebieComposeWidgetFactory$toItemSlots$2(0, aVar, a.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, new MenuFreebieComposeWidgetFactory$toItemSlots$3(0, aVar, a.class, "dispose", "dispose()V", 0), null, null, null, 61432);
    }
}
