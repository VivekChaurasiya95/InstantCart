package in.swiggy.android.imCart.data.network;

import android.content.SharedPreferences;
import com.google.gson.JsonElement;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.instamart.repository.i;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.store.m;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.im.feature.IInstamartApi;
import in.swiggy.android.tejas.im.feature.model.cartdata.CartMetaData;
import in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData;
import in.swiggy.android.tejas.im.feature.model.cartdata.InstamartStoresInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.PostCartData;
import in.swiggy.android.tejas.im.feature.model.cartdata.ShipmentDetail;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IInstamartApi f52293a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.imCart.shipment.a f52294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f52295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f52296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f52297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f52298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.imCart.utils.c f52299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f52300i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f52301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f52302k = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 8));

    public a(IInstamartApi iInstamartApi, String str, in.swiggy.android.imCart.shipment.a aVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.imCart.utils.c cVar, k kVar, i iVar) {
        this.f52293a = iInstamartApi;
        this.b = str;
        this.f52294c = aVar;
        this.f52295d = bVar;
        this.f52296e = sharedPreferences;
        this.f52297f = iFeatureFlags;
        this.f52298g = aVar2;
        this.f52299h = cVar;
        this.f52300i = kVar;
        this.f52301j = iVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        CartRemoteRepositoryImpl$getImCart$1 cartRemoteRepositoryImpl$getImCart$1;
        if (continuationImpl instanceof CartRemoteRepositoryImpl$getImCart$1) {
            cartRemoteRepositoryImpl$getImCart$1 = (CartRemoteRepositoryImpl$getImCart$1) continuationImpl;
            int i2 = cartRemoteRepositoryImpl$getImCart$1.f52287c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cartRemoteRepositoryImpl$getImCart$1.f52287c = i2 - Integer.MIN_VALUE;
            } else {
                cartRemoteRepositoryImpl$getImCart$1 = new CartRemoteRepositoryImpl$getImCart$1(this, continuationImpl);
            }
        } else {
            cartRemoteRepositoryImpl$getImCart$1 = new CartRemoteRepositoryImpl$getImCart$1(this, continuationImpl);
        }
        Object objT = cartRemoteRepositoryImpl$getImCart$1.f52286a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cartRemoteRepositoryImpl$getImCart$1.f52287c;
        if (i3 == 0) {
            l.b(objT);
            kotlinx.coroutines.flow.g instamartCart$default = IInstamartApi.getInstamartCart$default(this.f52293a, null, 1, null);
            cartRemoteRepositoryImpl$getImCart$1.f52287c = 1;
            objT = kotlinx.coroutines.flow.i.t(instamartCart$default, cartRemoteRepositoryImpl$getImCart$1);
            if (objT == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objT);
        }
        return c(null, (Response) objT, false);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object b(PostCartSource postCartSource, j jVar, m mVar, in.swiggy.android.imCart.data.i iVar, boolean z, ContinuationImpl continuationImpl) {
        CartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1 cartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1;
        CartMetaData cartMetaDataCopy$default;
        if (continuationImpl instanceof CartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1) {
            cartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1 = (CartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1) continuationImpl;
            int i2 = cartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1.f52289c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1.f52289c = i2 - Integer.MIN_VALUE;
            } else {
                cartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1 = new CartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1(this, continuationImpl);
            }
        } else {
            cartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1 = new CartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1(this, continuationImpl);
        }
        CartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1 cartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$2 = cartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$1;
        Object instamartCartWithLayoutDetails = cartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$2.f52288a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$2.f52289c;
        if (i3 == 0) {
            l.b(instamartCartWithLayoutDetails);
            PostCartData postCartDataG = in.swiggy.android.imCart.data.network.utils.a.g(iVar, postCartSource, jVar, mVar, this.f52296e, this.f52298g, null, null, null);
            CartMetaData cartMetaData = postCartDataG.getCartMetaData();
            if (cartMetaData != null) {
                cartMetaDataCopy$default = CartMetaData.copy$default(cartMetaData, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.valueOf(z), Intrinsics.e(iVar.f52270l, Boolean.TRUE) ? "MAX_SAVER" : OrderInfo.JOB_TYPE_INSTAMART, iVar.f52262d, null, this.f52300i.c(), 294911, null);
            } else {
                cartMetaDataCopy$default = null;
            }
            PostCartData postCartDataCopy$default = PostCartData.copy$default(postCartDataG, null, null, null, null, null, cartMetaDataCopy$default, null, 95, null);
            String value = postCartSource.getValue();
            cartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$2.f52289c = 1;
            instamartCartWithLayoutDetails = this.f52293a.getInstamartCartWithLayoutDetails(this.b, postCartDataCopy$default, value, cartRemoteRepositoryImpl$getInstamartCartWithLayoutDetails$2);
            if (instamartCartWithLayoutDetails == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(instamartCartWithLayoutDetails);
        }
        Response response = (Response) instamartCartWithLayoutDetails;
        if (!response.isSuccessful()) {
            in.swiggy.android.tejas.im.feature.h.a aVar = in.swiggy.android.tejas.im.feature.h.Companion;
            int iCode = response.code();
            ResponseBody responseBodyErrorBody = response.errorBody();
            in.swiggy.android.tejas.commons.error.g gVar = new in.swiggy.android.tejas.commons.error.g(1, new Integer(iCode), null, responseBodyErrorBody != null ? responseBodyErrorBody.string() : null);
            aVar.getClass();
            return in.swiggy.android.tejas.im.feature.h.a.a(gVar);
        }
        JsonElement jsonElement = (JsonElement) response.body();
        if (jsonElement == null) {
            in.swiggy.android.tejas.im.feature.h.a aVar2 = in.swiggy.android.tejas.im.feature.h.Companion;
            in.swiggy.android.tejas.commons.error.g gVar2 = new in.swiggy.android.tejas.commons.error.g(7, null, null, null);
            aVar2.getClass();
            return in.swiggy.android.tejas.im.feature.h.a.a(gVar2);
        }
        in.swiggy.android.tejas.im.feature.h.a aVar3 = in.swiggy.android.tejas.im.feature.h.Companion;
        kotlinx.serialization.json.a aVar4 = kotlinx.serialization.json.b.f88604d;
        String string = jsonElement.toString();
        string.getClass();
        kotlinx.serialization.json.l lVarE = aVar4.e(string);
        aVar3.getClass();
        return in.swiggy.android.tejas.im.feature.h.a.b(lVarE);
    }

    public final g c(m mVar, Response response, boolean z) {
        if (!response.isSuccessful()) {
            return new b();
        }
        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) response.body();
        GetIMCartData getIMCartData = aVar != null ? (GetIMCartData) aVar.getData() : null;
        Integer statusCode = aVar != null ? aVar.getStatusCode() : null;
        String statusMessage = aVar != null ? aVar.getStatusMessage() : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (statusCode != null) {
            linkedHashMap.put("statusCode", statusCode);
        }
        if (statusMessage != null) {
            linkedHashMap.put("statusMessage", statusMessage);
        }
        linkedHashMap.put("is_update_request", String.valueOf(z));
        linkedHashMap.put("cart_optimization_enabled", String.valueOf(((Boolean) this.f52302k.getF87262a()).booleanValue()));
        in.swiggy.android.analytics.newrelic.b bVar = this.f52295d;
        bVar.a("instamart-cart-response", linkedHashMap);
        if (getIMCartData == null) {
            Integer statusCode2 = aVar != null ? aVar.getStatusCode() : null;
            if (statusCode2 != null && statusCode2.intValue() == 189) {
                return d.f52305a;
            }
            Integer statusCode3 = aVar != null ? aVar.getStatusCode() : null;
            if ((statusCode3 != null && statusCode3.intValue() == 400) || ((statusCode3 != null && statusCode3.intValue() == 100) || (statusCode3 != null && statusCode3.intValue() == 101))) {
                return new c(new h(null, null, null, null, false, null, null, 511));
            }
            Integer statusCode4 = aVar != null ? aVar.getStatusCode() : null;
            String statusMessage2 = aVar != null ? aVar.getStatusMessage() : null;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (statusCode4 != null) {
                linkedHashMap2.put("statusCode", statusCode4);
            }
            if (statusMessage2 != null) {
                linkedHashMap2.put("statusMessage", statusMessage2);
            }
            bVar.a("instamart-unhandled-cart-response", linkedHashMap2);
            return new b(aVar != null ? aVar.getStatusMessage() : null);
        }
        List<InstamartStoresInfo> storesInfo = getIMCartData.getStoresInfo();
        m mVarL = storesInfo != null ? in.swiggy.android.imCart.data.network.utils.a.l(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.U(storesInfo, mVar)) : null;
        List<ShipmentDetail> shipmentDetailsV2 = getIMCartData.getShipmentDetailsV2();
        in.swiggy.android.imCart.shipment.a aVar2 = this.f52294c;
        LinkedHashMap linkedHashMap3 = aVar2.b;
        linkedHashMap3.clear();
        aVar2.f52449c.clear();
        SharedPreferences.Editor editorEdit = aVar2.f52448a.edit();
        editorEdit.remove("KEY_SHIPMENT_SLA_MAP");
        editorEdit.apply();
        if (shipmentDetailsV2 != null) {
            for (ShipmentDetail shipmentDetail : shipmentDetailsV2) {
                String storeId = shipmentDetail.getStoreId();
                String sla = shipmentDetail.getServiceabilityDetails().getSla();
                if (sla == null) {
                    sla = "";
                }
                String icon = shipmentDetail.getIcon();
                if (icon == null) {
                    icon = "";
                }
                in.swiggy.android.imCart.shipment.b bVar2 = new in.swiggy.android.imCart.shipment.b(sla, icon, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.U(shipmentDetail.getServiceabilityDetails().getServiceabilityStatus()), shipmentDetail.getMeta(), shipmentDetail.getStoreId());
                storeId.getClass();
                linkedHashMap3.put(storeId, bVar2);
                String id = shipmentDetail.getId();
                String sla2 = shipmentDetail.getServiceabilityDetails().getSla();
                if (sla2 == null) {
                    sla2 = "";
                }
                String icon2 = shipmentDetail.getIcon();
                if (icon2 == null) {
                    icon2 = "";
                }
                aVar2.a(id, new in.swiggy.android.imCart.shipment.b(sla2, icon2, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.U(shipmentDetail.getServiceabilityDetails().getServiceabilityStatus()), shipmentDetail.getMeta(), shipmentDetail.getStoreId()));
            }
        }
        getIMCartData.getConsents();
        if (mVar == null || mVarL == null || in.swiggy.android.feature.egregiouscart.d.Y(mVar, mVarL) || this.f52300i.f54094d) {
            return new f(new h(mVarL != null ? in.swiggy.android.imCart.data.network.utils.a.m(getIMCartData, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.m(mVar, mVarL)) : null, in.swiggy.android.imCart.data.network.utils.a.d(getIMCartData), in.swiggy.android.imCart.data.network.utils.a.c(getIMCartData), in.swiggy.android.imCart.data.network.utils.a.b(getIMCartData, mVarL), Intrinsics.e(getIMCartData.getMaxSaverUnlocked(), Boolean.TRUE), in.swiggy.android.imCart.data.network.utils.a.h(getIMCartData), in.swiggy.android.imCart.data.network.utils.a.a(getIMCartData), in.swiggy.android.imCart.data.network.utils.a.f(getIMCartData), getIMCartData.getPreSelectedSpins()));
        }
        if (!com.facebook.appevents.j.O(this.f52297f.getValue("refresh_page_on_store_id_mismatch"), true)) {
            return new c(new h(in.swiggy.android.imCart.data.network.utils.a.m(getIMCartData, mVarL), in.swiggy.android.imCart.data.network.utils.a.d(getIMCartData), in.swiggy.android.imCart.data.network.utils.a.c(getIMCartData), in.swiggy.android.imCart.data.network.utils.a.b(getIMCartData, mVarL), Intrinsics.e(getIMCartData.getMaxSaverUnlocked(), Boolean.TRUE), in.swiggy.android.imCart.data.network.utils.a.a(getIMCartData), getIMCartData.getPreSelectedSpins(), 160));
        }
        this.f52299h.a("instamart-cart", mVar, mVarL);
        return e.f52306a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object d(m mVar, in.swiggy.android.imCart.data.i iVar, j jVar, PostCartSource postCartSource, HashMap map, in.swiggy.android.imCart.operations.i iVar2, ContinuationImpl continuationImpl) {
        CartRemoteRepositoryImpl$publishCart$1 cartRemoteRepositoryImpl$publishCart$1;
        m mVar2;
        if (continuationImpl instanceof CartRemoteRepositoryImpl$publishCart$1) {
            cartRemoteRepositoryImpl$publishCart$1 = (CartRemoteRepositoryImpl$publishCart$1) continuationImpl;
            int i2 = cartRemoteRepositoryImpl$publishCart$1.f52292d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cartRemoteRepositoryImpl$publishCart$1.f52292d = i2 - Integer.MIN_VALUE;
            } else {
                cartRemoteRepositoryImpl$publishCart$1 = new CartRemoteRepositoryImpl$publishCart$1(this, continuationImpl);
            }
        } else {
            cartRemoteRepositoryImpl$publishCart$1 = new CartRemoteRepositoryImpl$publishCart$1(this, continuationImpl);
        }
        Object objUpdateCart = cartRemoteRepositoryImpl$publishCart$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cartRemoteRepositoryImpl$publishCart$1.f52292d;
        CartMetaData cartMetaDataCopy$default = null;
        if (i3 == 0) {
            l.b(objUpdateCart);
            PostCartData postCartDataG = in.swiggy.android.imCart.data.network.utils.a.g(iVar, postCartSource, jVar, mVar, this.f52296e, this.f52298g, (String) map.get("removedFreebieSpins"), (String) map.get("claimedFreebieSpin"), iVar2);
            CartMetaData cartMetaData = postCartDataG.getCartMetaData();
            if (cartMetaData != null) {
                cartMetaDataCopy$default = CartMetaData.copy$default(cartMetaData, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.valueOf(this.f52301j.a()), null, iVar.f52262d, null, this.f52300i.c(), 360447, null);
            }
            PostCartData postCartDataCopy$default = PostCartData.copy$default(postCartDataG, null, null, null, null, null, cartMetaDataCopy$default, null, 95, null);
            String value = postCartSource.getValue();
            mVar2 = mVar;
            cartRemoteRepositoryImpl$publishCart$1.f52290a = mVar2;
            cartRemoteRepositoryImpl$publishCart$1.f52292d = 1;
            objUpdateCart = this.f52293a.updateCart(this.b, postCartDataCopy$default, value, cartRemoteRepositoryImpl$publishCart$1);
            if (objUpdateCart == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m mVar3 = cartRemoteRepositoryImpl$publishCart$1.f52290a;
            l.b(objUpdateCart);
            mVar2 = mVar3;
        }
        return c(mVar2, (Response) objUpdateCart, true);
    }
}
