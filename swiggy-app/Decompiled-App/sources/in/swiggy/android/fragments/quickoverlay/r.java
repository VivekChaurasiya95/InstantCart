package in.swiggy.android.fragments.quickoverlay;

import android.content.SharedPreferences;
import android.util.DisplayMetrics;
import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.ViewModelKt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.activities.PDPLaunchType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import in.swiggy.android.tejas.im.pdp.data.ActionCardEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51495a;
    public final /* synthetic */ v b;

    public /* synthetic */ r(v vVar, int i2) {
        this.f51495a = i2;
        this.b = vVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CTA actionCta;
        int i2 = this.f51495a;
        String str = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        boolean z = true;
        z = true;
        final int i3 = 0;
        final v vVar = this.b;
        switch (i2) {
            case 0:
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(vVar), null, null, new QuickOverlayViewModel$changeLocation$1(vVar, null), 3);
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(vVar), null, null, new QuickOverlayViewModel$subscribeForLocationChange$1(vVar, null), 3);
                return Unit.f87273a;
            case 1:
                in.swiggy.android.commonsui.utils.dls.j jVar = vVar.f51502d;
                BusinessLine businessLineH4 = vVar.H4();
                in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) vVar.f51504f;
                return in.swiggy.android.commonsui.utils.dls.j.a(jVar, businessLineH4, Integer.valueOf(bVar.b.d()), Integer.valueOf(bVar.b.d()), false, false, 994);
            case 2:
                return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) vVar.f51504f).b.d());
            case 3:
                boolean zO = com.facebook.appevents.j.O(vVar.r4().getValue("enable_quick_pdp_image_optimization"), false);
                in.swiggy.android.commonsui.utils.dls.i iVar = vVar.f51503e;
                if (zO) {
                    return in.swiggy.android.commonsui.utils.dls.i.e(iVar, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, vVar.H4());
                }
                return in.swiggy.android.commonsui.utils.dls.i.c(iVar, vVar.C3.b ? in.swiggy.dls.giftstore_component_kit.b.gf_ck_placeholder : in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
            case 4:
                return Boolean.valueOf(com.facebook.appevents.j.O(vVar.r4().getValue("enable_im_native_migration_pdp_full_screen_preview_zoom"), false));
            case 5:
                y yVarF4 = vVar.F4();
                in.swiggy.android.listingkit.interfaces.k kVarI = vVar.I();
                SharedPreferences sharedPreferences = vVar.w;
                if (sharedPreferences != null) {
                    return new in.swiggy.android.imCart.listeners.j(yVarF4, kVarI, sharedPreferences);
                }
                Intrinsics.l("lynxSharedPreferences");
                throw null;
            case 6:
                Set set = vVar.X;
                if (set == null) {
                    Intrinsics.l("productDetailsCTAViewModelFactories");
                    throw null;
                }
                in.swiggy.android.instamart_widgets.pdp.productdetailscta.b bVar2 = (in.swiggy.android.instamart_widgets.pdp.productdetailscta.b) CollectionsKt.V(set);
                if (bVar2 == null) {
                    return null;
                }
                boolean z2 = vVar.C3.b;
                Function2 function2 = new Function2() { // from class: in.swiggy.android.fragments.quickoverlay.s
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String itemId;
                        HashMap map;
                        String itemId2;
                        int i4 = i3;
                        String strC = null;
                        String str2 = "";
                        v vVar2 = vVar;
                        switch (i4) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                if (((Boolean) obj2).booleanValue()) {
                                    v.D5(vVar2, 3);
                                } else {
                                    ObservableArrayList observableArrayList = vVar2.R2;
                                    ArrayList<in.swiggy.android.mvvm.base.a> arrayList = vVar2.U2;
                                    Variation variationM5 = vVar2.m5();
                                    if (variationM5 != null && (itemId = variationM5.getItemId()) != null) {
                                        str2 = itemId;
                                    }
                                    boolean z3 = vVar2.A1 == PDPLaunchType.FULL_SCREEN;
                                    try {
                                        Pair pair = new Pair("itemId", str2);
                                        in.swiggy.android.instamart.repository.k kVarS5 = vVar2.s5();
                                        StoreType storeType = StoreType.PRIMARY;
                                        String strF = kVarS5.f(storeType);
                                        if (strF == null) {
                                            strF = vVar2.r5(storeType);
                                        }
                                        Pair pair2 = new Pair("storeId", strF);
                                        in.swiggy.android.instamart.repository.k kVarS6 = vVar2.s5();
                                        StoreType storeType2 = StoreType.SECONDARY;
                                        String strF2 = kVarS6.f(storeType2);
                                        if (strF2 == null) {
                                            strF2 = vVar2.r5(storeType2);
                                        }
                                        strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(pair, pair2, new Pair("secondaryStoreId", strF2)));
                                    } catch (Exception e2) {
                                        w.g(e2.getMessage());
                                    }
                                    String str3 = strC;
                                    HashMap map2 = new HashMap();
                                    ArrayList arrayList2 = vVar2.c1;
                                    if (arrayList2 != null) {
                                        x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList2, map2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                                    }
                                    map2.put("fullScreen", String.valueOf(z3));
                                    vVar2.E5(map2);
                                    in.swiggy.android.analytics.gtm.c cVarS = vVar2.k().s(vVar2.j(), "click-view-product-details", "-", 9999, str3, map2);
                                    if (cVarS != null) {
                                        vVar2.k().d(cVarS);
                                    }
                                    if (zBooleanValue) {
                                        for (in.swiggy.android.mvvm.base.a aVar : arrayList) {
                                            if (aVar instanceof in.swiggy.android.instamart_widgets_kit.pdp.b) {
                                                ((in.swiggy.android.instamart_widgets_kit.pdp.b) aVar).M0();
                                            }
                                        }
                                        observableArrayList.addAll(arrayList);
                                    } else {
                                        observableArrayList.removeAll(CollectionsKt.I0(arrayList));
                                    }
                                }
                                break;
                            default:
                                String str4 = (String) obj;
                                String str5 = (String) obj2;
                                str4.getClass();
                                str5.getClass();
                                HashMap map3 = vVar2.C0;
                                if (map3 != null) {
                                    map3.put("fullScreen", String.valueOf(vVar2.A1 == PDPLaunchType.FULL_SCREEN));
                                    Variation variationM6 = vVar2.m5();
                                    if (variationM6 != null && (itemId2 = variationM6.getItemId()) != null) {
                                        str2 = itemId2;
                                    }
                                    map3.put("itemId", str2);
                                    map3.put(EntityTileTextContainer.TITLE, str5);
                                    map = map3;
                                } else {
                                    map = null;
                                }
                                vVar2.k().d(vVar2.k().i("store-item-view-instamart", str4, "-", "-", "-", map));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                final int i4 = z ? 1 : 0;
                in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVar = new in.swiggy.android.instamart_widgets.pdp.productdetailscta.a(function2, z2, false, new Function2() { // from class: in.swiggy.android.fragments.quickoverlay.s
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String itemId;
                        HashMap map;
                        String itemId2;
                        int i5 = i4;
                        String strC = null;
                        String str2 = "";
                        v vVar2 = vVar;
                        switch (i5) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                if (((Boolean) obj2).booleanValue()) {
                                    v.D5(vVar2, 3);
                                } else {
                                    ObservableArrayList observableArrayList = vVar2.R2;
                                    ArrayList<in.swiggy.android.mvvm.base.a> arrayList = vVar2.U2;
                                    Variation variationM5 = vVar2.m5();
                                    if (variationM5 != null && (itemId = variationM5.getItemId()) != null) {
                                        str2 = itemId;
                                    }
                                    boolean z3 = vVar2.A1 == PDPLaunchType.FULL_SCREEN;
                                    try {
                                        Pair pair = new Pair("itemId", str2);
                                        in.swiggy.android.instamart.repository.k kVarS5 = vVar2.s5();
                                        StoreType storeType = StoreType.PRIMARY;
                                        String strF = kVarS5.f(storeType);
                                        if (strF == null) {
                                            strF = vVar2.r5(storeType);
                                        }
                                        Pair pair2 = new Pair("storeId", strF);
                                        in.swiggy.android.instamart.repository.k kVarS6 = vVar2.s5();
                                        StoreType storeType2 = StoreType.SECONDARY;
                                        String strF2 = kVarS6.f(storeType2);
                                        if (strF2 == null) {
                                            strF2 = vVar2.r5(storeType2);
                                        }
                                        strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(pair, pair2, new Pair("secondaryStoreId", strF2)));
                                    } catch (Exception e2) {
                                        w.g(e2.getMessage());
                                    }
                                    String str3 = strC;
                                    HashMap map2 = new HashMap();
                                    ArrayList arrayList2 = vVar2.c1;
                                    if (arrayList2 != null) {
                                        x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList2, map2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                                    }
                                    map2.put("fullScreen", String.valueOf(z3));
                                    vVar2.E5(map2);
                                    in.swiggy.android.analytics.gtm.c cVarS = vVar2.k().s(vVar2.j(), "click-view-product-details", "-", 9999, str3, map2);
                                    if (cVarS != null) {
                                        vVar2.k().d(cVarS);
                                    }
                                    if (zBooleanValue) {
                                        for (in.swiggy.android.mvvm.base.a aVar2 : arrayList) {
                                            if (aVar2 instanceof in.swiggy.android.instamart_widgets_kit.pdp.b) {
                                                ((in.swiggy.android.instamart_widgets_kit.pdp.b) aVar2).M0();
                                            }
                                        }
                                        observableArrayList.addAll(arrayList);
                                    } else {
                                        observableArrayList.removeAll(CollectionsKt.I0(arrayList));
                                    }
                                }
                                break;
                            default:
                                String str4 = (String) obj;
                                String str5 = (String) obj2;
                                str4.getClass();
                                str5.getClass();
                                HashMap map3 = vVar2.C0;
                                if (map3 != null) {
                                    map3.put("fullScreen", String.valueOf(vVar2.A1 == PDPLaunchType.FULL_SCREEN));
                                    Variation variationM6 = vVar2.m5();
                                    if (variationM6 != null && (itemId2 = variationM6.getItemId()) != null) {
                                        str2 = itemId2;
                                    }
                                    map3.put("itemId", str2);
                                    map3.put(EntityTileTextContainer.TITLE, str5);
                                    map = map3;
                                } else {
                                    map = null;
                                }
                                vVar2.k().d(vVar2.k().i("store-item-view-instamart", str4, "-", "-", "-", map));
                                break;
                        }
                        return Unit.f87273a;
                    }
                });
                bVar2.f54836a.injectMembers(aVar);
                return aVar;
            case 7:
                IFeatureFlags iFeatureFlagsR4 = vVar.r4();
                if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlagsR4) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlagsR4)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 8:
                return kotlinx.coroutines.flow.i.r(vVar.F4().A());
            case 9:
                return kotlinx.coroutines.flow.i.r(vVar.F4().t());
            case 10:
                return kotlinx.coroutines.flow.i.r(vVar.F4().O());
            case 11:
                ProductCardWidgetDataModel productCardWidgetDataModel = vVar.p1;
                if (productCardWidgetDataModel == null || (actionCta = productCardWidgetDataModel.getActionCta()) == null) {
                    return null;
                }
                Set set2 = vVar.F;
                if (set2 == null) {
                    Intrinsics.l("actionCardViewModelFactories");
                    throw null;
                }
                in.swiggy.android.instamart_widgets.pdp.actioncard.c cVar = (in.swiggy.android.instamart_widgets.pdp.actioncard.c) CollectionsKt.V(set2);
                if (cVar == null) {
                    return null;
                }
                return cVar.a(new ActionCardEntity(null, new in.swiggy.android.tejas.im.pdp.data.a(actionCta.getCreativeId(), actionCta, null), 1, null), BusinessLine.Gifting, vVar.j(), null, null, null);
            case 12:
                String value = vVar.r4().getValue("im_pdp_share_image_url");
                if (value != null) {
                    str = value;
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(str, false));
            case 13:
                return Boolean.valueOf(org.slf4j.helpers.g.p(vVar.r4()));
            case 14:
                Set set3 = vVar.s;
                if (set3 == null) {
                    Intrinsics.l("rxDescriptionViewModelFactories");
                    throw null;
                }
                if (((in.swiggy.android.instamart_widgets.rxdescription.b) CollectionsKt.V(set3)) == null) {
                    return null;
                }
                in.swiggy.android.commonsui.utils.dls.j jVar2 = vVar.f51502d;
                IFeatureFlags iFeatureFlagsR5 = vVar.r4();
                in.swiggy.android.commonsui.utils.dls.i iVar2 = vVar.f51503e;
                in.swiggy.android.imCart.shipment.a aVar2 = vVar.r;
                if (aVar2 == null) {
                    Intrinsics.l("deliverySlaProvider");
                    throw null;
                }
                in.swiggy.android.mvvm.services.k kVar = vVar.f51505g;
                jVar2.getClass();
                iVar2.getClass();
                kVar.getClass();
                return new in.swiggy.android.instamart_widgets.rxdescription.a(jVar2, iFeatureFlagsR5, iVar2, aVar2, kVar);
            case 15:
                in.swiggy.android.viewmodelfactoryutils.error.j jVar3 = new in.swiggy.android.viewmodelfactoryutils.error.j(in.swiggy.android.commonsui.ui.h.connection_error, "", new r(vVar, i3), new r(vVar, 23), new r(vVar, 24));
                dagger.b bVar3 = vVar.T;
                if (bVar3 != null) {
                    bVar3.injectMembers(jVar3);
                    return jVar3;
                }
                Intrinsics.l("instamartErrorVmFactoryMembersInjector");
                throw null;
            case 16:
                return t.f51497a[vVar.C1.ordinal()] == 1 ? "store-item-view-gifting" : "store-item-view-instamart";
            case 17:
                ProductCardWidgetDataModel productCardWidgetDataModel2 = vVar.p1;
                return (productCardWidgetDataModel2 != null ? productCardWidgetDataModel2.getAsMenuItemV2Entity() : null) != null ? BusinessLine.Food : BusinessLine.Instamart;
            case 18:
                h1 h1Var = (h1) vVar.G4().get();
                if (h1Var != null) {
                    return h1Var.a();
                }
                return null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return ((in.swiggy.android.discovery.gifting.f) vVar.z4().get()).a();
            case 20:
                vVar.H5();
                return Unit.f87273a;
            case 21:
                return vVar.c1;
            case 22:
                return vVar.c1;
            case 23:
                vVar.I5();
                return Unit.f87273a;
            case 24:
                dagger.a aVar3 = vVar.q;
                if (aVar3 == null) {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
                Object obj = aVar3.get();
                obj.getClass();
                ((in.swiggy.android.mndutils.interfaces.p) obj).q(vVar.j(), false);
                return Unit.f87273a;
            case 25:
                String value2 = vVar.r4().getValue("im_pdp_ard_changes");
                if (value2 != null) {
                    str = value2;
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(str, false));
            case 26:
                return new in.swiggy.android.listingkit.f(vVar.R2, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, vVar.H4(), vVar.f51506h, ((Boolean) vVar.F3.getF87262a()).booleanValue(), 62);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.listingkit.f(vVar.V2, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, vVar.H4(), vVar.f51506h, ((Boolean) vVar.F3.getF87262a()).booleanValue(), 62);
            default:
                return Integer.valueOf(((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) vVar.f51504f).u().f12685c).heightPixels - vVar.f51505g.n(in.swiggy.android.commonsui.ui.g.dimen_110dp));
        }
    }
}
