package in.swiggy.android.fragments.scenesOnboarding;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commonapp.navigator.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.feature.home.bookinghud.f;
import in.swiggy.android.feature.search.j0;
import in.swiggy.android.fragmentservices.impl.l;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import in.swiggy.android.imCart.y;
import in.swiggy.android.imOverlay.multivariant.viewmodel.g;
import in.swiggy.android.imOverlay.multivariant.viewmodel.u;
import in.swiggy.android.imOverlay.ui.MiniOverlayFragment;
import in.swiggy.android.imPdp.viewmodels.c0;
import in.swiggy.android.imPdp.views.IMPdpActivity;
import in.swiggy.android.imPdp.views.IMPdpFragment;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListFragment;
import in.swiggy.android.imshoppinglist.h;
import in.swiggy.android.instamart.utils.e;
import in.swiggy.android.instamart_tooltip_kit.e0;
import in.swiggy.android.instamart_tooltip_kit.l0;
import in.swiggy.android.instamart_tooltip_kit.q1;
import in.swiggy.android.instamart_tooltip_kit.x0;
import in.swiggy.android.instamart_widgets.featuredproducts.o;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.datamodel.LabelViewAttributes;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.im.featuredproducts.FeaturedProductsHighlightType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51524a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f51524a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.instamart.models.a clickItem;
        int i2 = this.f51524a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                d dVar = (d) obj;
                dagger.a aVar = dVar.f51532k;
                if (aVar == null) {
                    Intrinsics.l("widgetRegistry");
                    throw null;
                }
                HashMap map = ((in.swiggy.android.listingkit.widgets.c) aVar.get()).f55492d;
                dagger.a aVar2 = dVar.o;
                if (aVar2 != null) {
                    map.putAll(((j0) aVar2.get()).b());
                    return map;
                }
                Intrinsics.l("searchViewProvider");
                throw null;
            case 1:
                ((PopupWindow) obj).dismiss();
                return Unit.f87273a;
            case 2:
                Optional optional = ((l) obj).r;
                if (optional == null) {
                    Intrinsics.l("optionalSearchControllerNavigatorImpl");
                    throw null;
                }
                if (!optional.isPresent()) {
                    optional = null;
                }
                if (optional != null) {
                    return (j) optional.get();
                }
                return null;
            case 3:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (MenuItemInCart menuItemInCart : ((in.swiggy.android.giftingCart.d) obj).f51642c.getCart().B()) {
                    linkedHashMap.put(menuItemInCart.m().mId, Integer.valueOf(menuItemInCart.p()));
                }
                return linkedHashMap;
            case 4:
                ((in.swiggy.android.giftingCart.crouton.b) obj).f51635d.invoke();
                return Unit.f87273a;
            case 5:
                return com.airbnb.lottie.compose.a.i(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, ((in.swiggy.android.imCart.crouton.l) obj).f52149f.getValue("android_enable_im_confetti_optimization"), false);
            case 6:
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = (in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) obj;
                return new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) aVar3.b, BusinessLine.Instamart, null, null, false, false, 1022), i.b((i) aVar3.f73383c, BucketKey$BucketKeyValue.PASSIVE, null, 2));
            case 7:
                IFeatureFlags iFeatureFlags = ((in.swiggy.android.imCart.utils.b) obj).f52485g;
                return Boolean.valueOf(com.facebook.appevents.j.O(iFeatureFlags.getValue("im_cart_sync_gate"), com.facebook.appevents.j.O("true", false)) && com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_im_storeid_mismatch_page_refresh"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
            case 8:
                return Boolean.valueOf(!f.q(((g) obj).f52613a).f69592a);
            case 9:
                u uVar = (u) obj;
                y yVar = uVar.f52656a;
                k kVar = uVar.b;
                SharedPreferences sharedPreferences = uVar.f52657c;
                yVar.getClass();
                sharedPreferences.getClass();
                return new in.swiggy.android.imCart.listeners.j(yVar, kVar, sharedPreferences);
            case 10:
                MiniOverlayFragment miniOverlayFragment = (MiniOverlayFragment) obj;
                int i3 = MiniOverlayFragment.b2;
                return new in.swiggy.android.imOverlay.navigations.a(miniOverlayFragment, (in.swiggy.android.imOverlay.viewmodels.g) miniOverlayFragment.E1(), (in.swiggy.android.imOverlay.databinding.b) miniOverlayFragment.D1());
            case 11:
                Iterator<T> it = ((in.swiggy.android.imPdp.viewmodels.u) obj).A3.iterator();
                while (it.hasNext()) {
                    ((c0) it.next()).f52854i.f(false);
                }
                return Unit.f87273a;
            case 12:
                dagger.a aVar4 = ((IMPdpActivity) obj).x;
                if (aVar4 != null) {
                    return (HashMap) ((in.swiggy.android.mvvm.g) aVar4.get()).f57544h.getF87262a();
                }
                Intrinsics.l("swiggyPreFetchViewProvidersV2");
                throw null;
            case 13:
                in.swiggy.android.commonapp.navigator.a aVar5 = IMPdpFragment.g2;
                FragmentActivity activity = ((LocationChangeFragment) obj).getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                return Unit.f87273a;
            case 14:
                ShoppingListActivity shoppingListActivity = (ShoppingListActivity) obj;
                int i4 = ShoppingListActivity.C;
                if (shoppingListActivity.w == null) {
                    shoppingListActivity.w = new h(shoppingListActivity);
                }
                androidx.work.impl.model.j jVar = shoppingListActivity.w;
                jVar.getClass();
                return new in.swiggy.android.imshoppinglist.viewmodels.b();
            case 15:
                in.swiggy.android.commonapp.navigator.d dVar2 = ShoppingListFragment.C0;
                FragmentActivity activity2 = ((ShoppingListFragment) obj).getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                return Unit.f87273a;
            case 16:
                Bundle bundle = ((in.swiggy.android.imshoppinglist.shoppingListV2.listing.j) obj).f57508a;
                Object obj2 = bundle != null ? bundle.get("parentData") : null;
                if (obj2 instanceof ArrayList) {
                    return (ArrayList) obj2;
                }
                return null;
            case 17:
                ((in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.c) obj).invoke();
                return Unit.f87273a;
            case 18:
                ((in.swiggy.android.imshoppinglist.shoppingListV2.listing.service.b) obj).g().finish();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                dagger.a aVar6 = ((in.swiggy.android.imshoppinglist.shoppingListV2.search.data.f) obj).p;
                if (aVar6 != null) {
                    return Boolean.valueOf(!f.q((IFeatureFlags) aVar6.get()).f69592a);
                }
                Intrinsics.l("featureFlags");
                throw null;
            case 20:
                try {
                    String value = ((in.swiggy.android.instamart.store.f) obj).f54136a.getValue("android_im_home_preload_config");
                    if (value == null) {
                        value = "{\"enabled\":{\"imShell\":false,\"swiggy\":false},\"ttlSeconds\":{\"minTTL\":60,\"maxTTL\":300}}";
                    }
                    kotlinx.serialization.json.a aVar7 = kotlinx.serialization.json.b.f88604d;
                    aVar7.getClass();
                    return (in.swiggy.android.instamart.store.i) aVar7.b(value, in.swiggy.android.instamart.store.i.Companion.serializer());
                } catch (Exception unused) {
                    return new in.swiggy.android.instamart.store.i(0);
                }
            case 21:
                e eVar = (e) obj;
                in.swiggy.android.instamart.models.e eVar2 = (in.swiggy.android.instamart.models.e) eVar.b.getF87262a();
                if (eVar2 != null && (clickItem = eVar2.getClickItem()) != null && clickItem.getIsConfigActive() && clickItem.getDebounceValue() > 0) {
                    eVar.f54189a = new in.swiggy.dls.componentkit.tabs.b(clickItem.getDebounceValue());
                }
                return eVar.f54189a;
            case 22:
                in.swiggy.android.instamart_tooltip_kit.k kVar2 = (in.swiggy.android.instamart_tooltip_kit.k) obj;
                return new q1(kVar2.f54366c, kVar2.b, kVar2.f54369f);
            case 23:
                e0 e0Var = (e0) obj;
                return new q1(e0Var.f54333d, e0Var.f54332c, e0Var.f54336g);
            case 24:
                l0 l0Var = (l0) obj;
                return new q1(l0Var.f54375d, l0Var.f54374c, l0Var.f54378g);
            case 25:
                x0 x0Var = (x0) obj;
                return new q1(x0Var.f54461d, x0Var.f54460c, x0Var.f54465h);
            case 26:
                return (LabelViewAttributes) obj;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.tejas.im.featuredproducts.c cVar = ((in.swiggy.android.instamart_widgets.featuredproducts.i) obj).f54552a;
                boolean z = cVar.a() == FeaturedProductsHighlightType.INSTA_UP_PRODUCT_ATTRIBUTE;
                List listD = cVar.d();
                ArrayList arrayList = new ArrayList(b0.q(listD, 10));
                int i5 = 0;
                for (Object obj3 : listD) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        a0.p();
                        throw null;
                    }
                    arrayList.add(new o((String) obj3, cVar.b(), cVar.c(), i5 > 0, z));
                    i5 = i6;
                }
                return arrayList;
            case 28:
                in.swiggy.android.tejas.im.headerwidget.a aVar8 = ((in.swiggy.android.instamart_widgets.headerwidget.d) obj).f54588a;
                List listC = aVar8.c();
                ArrayList arrayList2 = new ArrayList(b0.q(listC, 10));
                Iterator it2 = listC.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new in.swiggy.android.instamart_widgets.headerwidget.a((String) it2.next(), aVar8.d()));
                }
                return arrayList2;
            default:
                return in.swiggy.android.commonsui.utils.dls.j.a(((in.swiggy.android.instamart_widgets.pdp.content.a) obj).f54753d, BusinessLine.Instamart, null, null, false, false, RibbonData.CONTENT_MODE_TEXT);
        }
    }
}
