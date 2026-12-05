package in.swiggy.android.widget.menu.combo.item.compose.factory;

import android.content.SharedPreferences;
import androidx.camera.core.impl.utils.executor.i;
import com.google.common.collect.ImmutableSet;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f74957a;
    public final ICartServiceProvider b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f74959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f74960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f74961f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f74962g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f74963h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f74964i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Set f74965j;

    public f(k kVar, ICartServiceProvider iCartServiceProvider, in.swiggy.android.analytics.interfaces.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.commons.utils.a aVar3, in.swiggy.android.commons.utils.contextservice.c cVar, SharedPreferences sharedPreferences, io.reactivex.internal.disposables.a aVar4, ImmutableSet immutableSet) {
        kVar.getClass();
        iCartServiceProvider.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        aVar2.getClass();
        aVar3.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        aVar4.getClass();
        immutableSet.getClass();
        this.f74957a = kVar;
        this.b = iCartServiceProvider;
        this.f74958c = aVar;
        this.f74959d = iFeatureFlags;
        this.f74960e = aVar2;
        this.f74961f = aVar3;
        this.f74962g = cVar;
        this.f74963h = sharedPreferences;
        this.f74964i = aVar4;
        this.f74965j = immutableSet;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(MenuComboEntity.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        String clickObjectName;
        String requestId;
        Restaurant restaurant;
        Integer position;
        Restaurant restaurant2;
        listingCardEntity.getClass();
        MenuComboEntity menuComboEntity = listingCardEntity instanceof MenuComboEntity ? (MenuComboEntity) listingCardEntity : null;
        if (menuComboEntity == null) {
            return null;
        }
        String screenName = hVar.f69878c;
        int i2 = hVar.b;
        if (StringsKt.T(screenName)) {
            screenName = null;
        }
        if (screenName == null) {
            AnalyticsData analyticsData = menuComboEntity.getAnalyticsData();
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null || StringsKt.T(screenName)) {
                screenName = null;
            }
            if (screenName == null) {
                screenName = "menu";
            }
        }
        String str = screenName;
        String section = menuComboEntity.getSection();
        section.getClass();
        String strK = i.k("{}", "section", section);
        ListingMenuItem listingMenuItem = (ListingMenuItem) CollectionsKt.firstOrNull(menuComboEntity.getData().getItems());
        String str2 = (listingMenuItem == null || (restaurant2 = listingMenuItem.getRestaurant()) == null) ? null : restaurant2.mId;
        if (str2 == null) {
            str2 = "";
        }
        String strM = i.m(strK, "restaurantid", str2);
        AnalyticsData analyticsData2 = menuComboEntity.getAnalyticsData();
        int iIntValue = (analyticsData2 == null || (position = analyticsData2.getPosition()) == null) ? i2 : position.intValue();
        in.swiggy.android.commons.utils.gson.c cVarT = m.t();
        List<ListingMenuItem> items = menuComboEntity.getData().getItems();
        ArrayList arrayList = new ArrayList(b0.q(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(((ListingMenuItem) it.next()).getMenuItem().mId);
        }
        String strC = cVarT.c(arrayList);
        AnalyticsData analyticsData3 = menuComboEntity.getAnalyticsData();
        if (analyticsData3 == null || (clickObjectName = analyticsData3.getClickObjectName()) == null) {
            clickObjectName = "click-item";
        }
        String str3 = clickObjectName;
        AnalyticsData analyticsData4 = menuComboEntity.getAnalyticsData();
        String impressionObjectName = analyticsData4 != null ? analyticsData4.getImpressionObjectName() : null;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = menuComboEntity.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        AnalyticsData analyticsData5 = menuComboEntity.getAnalyticsData();
        Map<String, String> extraData = analyticsData5 != null ? analyticsData5.getExtraData() : null;
        aVar.getClass();
        AnalyticsData analyticsData6 = new AnalyticsData(str, strC, strM, impressionObjectName, str3, Integer.valueOf(iIntValue), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(requestId, "null", extraData), 64, null);
        analyticsData6.setPosition(Integer.valueOf(i2));
        menuComboEntity.setAnalyticsData(analyticsData6);
        int i3 = hVar.b;
        Function1 function1 = hVar.p;
        ListingMenuItem listingMenuItem2 = (ListingMenuItem) CollectionsKt.firstOrNull(menuComboEntity.getData().getItems());
        String str4 = (listingMenuItem2 == null || (restaurant = listingMenuItem2.getRestaurant()) == null) ? null : restaurant.mId;
        if (str4 == null) {
            str4 = "";
        }
        d dVar = new d(menuComboEntity, analyticsData6, i3, this.f74957a, function1, this.b.getCartService(new CartServiceProviderContext(str4, null, 2, null)), this.f74958c, this.f74959d, this.f74960e, this.f74961f, this.f74962g, this.f74963h, this.f74964i, this.f74965j, new in.swiggy.android.widget.menu.combo.item.compose.kit.c(244));
        return new h0(dVar.r, new MenuComboItemComposeWidgetFactory$toItemSlots$1(1, dVar, d.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new MenuComboItemComposeWidgetFactory$toItemSlots$2(0, dVar, d.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
