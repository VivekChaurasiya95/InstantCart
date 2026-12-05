package in.swiggy.android.dependencyconfig;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.LocationManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.facebook.appevents.j;
import com.google.gson.JsonObject;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart.repository.i;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.repositories.cart.services.CartServiceProviderModelsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.repositories.cart.services.MroParentCartMetadata;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartGetLocalCartPayload;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DealCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DineoutMenuCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DinersCartStorageData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.EventsTicketCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.PayBillCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealLocalCartV2;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartLocation;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartMetaData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.PosContext;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.RewardsWidget;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.TicketContext;
import in.swiggy.android.swiggylynx.plugin.gifting.CouponCode;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.NudgeComms;
import in.swiggy.android.tejas.oldapi.models.cart.b0;
import in.swiggy.android.tejas.oldapi.models.cart.d1;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.addressUpdate.m;
import in.swiggy.android.utils.w;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import in.swiggy.grouporder.GroupOrderInteractionFragment;
import in.swiggy.grouporder.states.InteractionType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.l;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocationManager f41473a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f41474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IMroCartService f41475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFoodCartMetadataService f41476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IInstamartCartOperationsService f41477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f41478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f41479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.irctc.a f41480i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f41481j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.camera.view.c f41482k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f41483l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m f41484m;

    public g(LocationManager locationManager, com.moengage.core.internal.repository.e eVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, IMroCartService iMroCartService, in.swiggy.android.repositories.cart.interfaces.f fVar, IFoodCartMetadataService iFoodCartMetadataService, IInstamartCartOperationsService iInstamartCartOperationsService, in.swiggy.koordinates.compass.core.b bVar, w wVar, in.swiggy.android.tejas.feature.irctc.a aVar2, IFeatureFlags iFeatureFlags, androidx.camera.view.c cVar, i iVar, m mVar) {
        locationManager.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        iMroCartService.getClass();
        fVar.getClass();
        iFoodCartMetadataService.getClass();
        iInstamartCartOperationsService.getClass();
        bVar.getClass();
        wVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        iVar.getClass();
        this.f41473a = locationManager;
        this.b = sharedPreferences;
        this.f41474c = aVar;
        this.f41475d = iMroCartService;
        this.f41476e = iFoodCartMetadataService;
        this.f41477f = iInstamartCartOperationsService;
        this.f41478g = bVar;
        this.f41479h = wVar;
        this.f41480i = aVar2;
        this.f41481j = iFeatureFlags;
        this.f41482k = cVar;
        this.f41483l = iVar;
        this.f41484m = mVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:130:0x0354  */
    /* JADX WARN: Code duplicated, block: B:132:0x0358  */
    /* JADX WARN: Code duplicated, block: B:133:0x035c  */
    /* JADX WARN: Code duplicated, block: B:135:0x035f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final DinersCartPayLoad a(String str, DinersCartStorageData dinersCartStorageData, Boolean bool) {
        EventsTicketCartData eventsTicketCartData;
        Long lT0;
        Object failure;
        TicketContext ticketContext;
        Object failure2;
        in.swiggy.koordinates.compass.core.b bVar = this.f41478g;
        Object obj = null;
        if (str != null) {
            switch (str.hashCode()) {
                case -1817196730:
                    if (str.equals("DIGITAL_MENU")) {
                        DineoutMenuCartData dineoutMenuCartData = dinersCartStorageData instanceof DineoutMenuCartData ? (DineoutMenuCartData) dinersCartStorageData : null;
                        if (dineoutMenuCartData != null) {
                            bVar.getClass();
                            try {
                                lT0 = StringsKt.t0(dineoutMenuCartData.getRestaurantId());
                            } catch (Exception unused) {
                                lT0 = null;
                            }
                            String flowType = dineoutMenuCartData.getFlowType();
                            String flowType2 = dineoutMenuCartData.getFlowType();
                            String parentOrderId = dineoutMenuCartData.getParentOrderId();
                            String str2 = parentOrderId.length() > 0 ? parentOrderId : null;
                            String tableId = dineoutMenuCartData.getTableId();
                            return new DinersCartPayLoad(flowType, (Boolean) null, (CartMetaData) null, flowType2, (List) null, new CartLocation(com.bumptech.glide.e.t(bVar), com.bumptech.glide.e.u(bVar)), (String) null, (String) null, str2, lT0, tableId.length() > 0 ? tableId : null, dineoutMenuCartData.getCartItems(), dineoutMenuCartData.getSpecialInstructions(), (StealDealLocalCartV2) null, (JsonObject) null, (Long) null, (Long) null, (Boolean) null, 254166, (DefaultConstructorMarker) null);
                        }
                    } else {
                        if (dinersCartStorageData instanceof EventsTicketCartData) {
                            eventsTicketCartData = (EventsTicketCartData) dinersCartStorageData;
                        } else {
                            eventsTicketCartData = null;
                        }
                        if (eventsTicketCartData != null) {
                            return h.H(eventsTicketCartData, bVar);
                        }
                    }
                case -1442680764:
                    if (str.equals("TABLE_RESERVATION_CART")) {
                        DealCartData dealCartData = dinersCartStorageData instanceof DealCartData ? (DealCartData) dinersCartStorageData : null;
                        if (dealCartData != null) {
                            bVar.getClass();
                            String str3 = null;
                            String str4 = null;
                            String str5 = null;
                            return new DinersCartPayLoad(str3, (Boolean) (false ? 1 : 0), new CartMetaData(System.currentTimeMillis() / 1000, dealCartData.getRestaurantId(), dealCartData.getMataType(), dealCartData.getDealCategory(), (TicketContext) null, (PosContext) null, (String) null, (String) null, dealCartData.getReferrer(), dealCartData.getReferrerId(), (Float) null, str3, (Float) null, (RewardsWidget) null, (String) null, (String) null, (String) null, str4, str5, (in.swiggy.android.tejas.feature.common.a) null, 1047728, (DefaultConstructorMarker) null), dealCartData.getCartType(), (List) dealCartData.getItems(), new CartLocation(com.bumptech.glide.e.t(bVar), com.bumptech.glide.e.u(bVar)), str4, str5, (String) (false ? 1 : 0), (Long) null, (String) (false ? 1 : 0), (List) null, (String) null, (StealDealLocalCartV2) null, (JsonObject) null, (Long) null, (Long) null, (Boolean) null, 262083, (DefaultConstructorMarker) null);
                        }
                    } else {
                        if (dinersCartStorageData instanceof EventsTicketCartData) {
                            eventsTicketCartData = (EventsTicketCartData) dinersCartStorageData;
                        } else {
                            eventsTicketCartData = null;
                        }
                        if (eventsTicketCartData != null) {
                            return h.H(eventsTicketCartData, bVar);
                        }
                    }
                case -1361477629:
                    if (!str.equals("STEAL_DEAL_CART")) {
                        if (dinersCartStorageData instanceof EventsTicketCartData) {
                            eventsTicketCartData = (EventsTicketCartData) dinersCartStorageData;
                        } else {
                            eventsTicketCartData = null;
                        }
                        if (eventsTicketCartData != null) {
                            return h.H(eventsTicketCartData, bVar);
                        }
                    } else if (Intrinsics.e(bool, Boolean.TRUE) && j.O(this.f41481j.getValue("is_cart_optimization_v1_enable"), false)) {
                        StealDealCartData stealDealCartData = dinersCartStorageData instanceof StealDealCartData ? (StealDealCartData) dinersCartStorageData : null;
                        if (stealDealCartData != null) {
                            bVar.getClass();
                            Long requestTimeStamp = stealDealCartData.getRequestTimeStamp();
                            StealDealLocalCartV2 stealDealLocalCartV2 = new StealDealLocalCartV2(new CartLocation(com.bumptech.glide.e.t(bVar), com.bumptech.glide.e.u(bVar)), stealDealCartData.getRequestType(), new CartMetaData(requestTimeStamp != null ? requestTimeStamp.longValue() : System.currentTimeMillis() / 1000, "", (String) null, stealDealCartData.getDealCategory(), (TicketContext) null, (PosContext) null, stealDealCartData.getCouponCode(), (String) null, (String) null, (String) null, (Float) null, (String) null, (Float) null, (RewardsWidget) null, (String) null, (String) null, (String) null, (String) null, (String) null, (in.swiggy.android.tejas.feature.common.a) null, 1048500, (DefaultConstructorMarker) null), stealDealCartData.getItems(), "Prebook-Prepaid-Cart");
                            Long latestCartCallTimestamp = stealDealCartData.getLatestCartCallTimestamp();
                            long jLongValue = latestCartCallTimestamp != null ? latestCartCallTimestamp.longValue() : 0L;
                            JsonObject latestCartResponse = stealDealCartData.getLatestCartResponse();
                            if (latestCartResponse == null) {
                                latestCartResponse = new JsonObject();
                            }
                            JsonObject jsonObject = latestCartResponse;
                            Long cartResponseThresholdInMs = stealDealCartData.getCartResponseThresholdInMs();
                            return new DinersCartPayLoad((String) null, (Boolean) null, (CartMetaData) null, (String) null, (List) null, (CartLocation) null, (String) null, (String) null, (String) null, (Long) null, (String) null, (List) null, (String) null, stealDealLocalCartV2, jsonObject, Long.valueOf(cartResponseThresholdInMs != null ? cartResponseThresholdInMs.longValue() : 0L), Long.valueOf(jLongValue), (Boolean) null, 139263, (DefaultConstructorMarker) null);
                        }
                    } else {
                        StealDealCartData stealDealCartData2 = dinersCartStorageData instanceof StealDealCartData ? (StealDealCartData) dinersCartStorageData : null;
                        if (stealDealCartData2 != null) {
                            return h.O(stealDealCartData2, bVar);
                        }
                    }
                    break;
                case -902201583:
                    if (str.equals("BILL_PAYMENT_CART")) {
                        PayBillCartData payBillCartData = dinersCartStorageData instanceof PayBillCartData ? (PayBillCartData) dinersCartStorageData : null;
                        if (payBillCartData != null) {
                            bVar.getClass();
                            String couponCode = payBillCartData.getCouponCode();
                            String parentOrderId2 = payBillCartData.getParentOrderId();
                            String str6 = (parentOrderId2 == null || StringsKt.T(parentOrderId2)) ? null : parentOrderId2;
                            String dealCategory = payBillCartData.getDealCategory();
                            if (dealCategory == null) {
                                dealCategory = "";
                            }
                            String str7 = dealCategory;
                            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                            String restaurantId = payBillCartData.getRestaurantId();
                            String totalBillAmount = payBillCartData.getTotalBillAmount();
                            Integer restaurantTip = payBillCartData.getRestaurantTip();
                            float fIntValue = restaurantTip != null ? restaurantTip.intValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            RewardsWidget rewardsWidget = new RewardsWidget(0, false);
                            String ticketCtx = payBillCartData.getTicketCtx();
                            if (ticketCtx != null) {
                                try {
                                    k kVar = Result.b;
                                    kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                                    aVar.getClass();
                                    failure = (TicketContext) aVar.b(ticketCtx, TicketContext.INSTANCE.serializer());
                                } catch (Throwable th) {
                                    k kVar2 = Result.b;
                                    failure = new Result.Failure(th);
                                }
                                boolean z = failure instanceof Result.Failure;
                                Object obj2 = failure;
                                if (z) {
                                    obj2 = null;
                                }
                                ticketContext = (TicketContext) obj2;
                                break;
                            } else {
                                ticketContext = null;
                            }
                            String posCtx = payBillCartData.getPosCtx();
                            if (posCtx != null) {
                                try {
                                    k kVar3 = Result.b;
                                    kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
                                    aVar2.getClass();
                                    failure2 = (PosContext) aVar2.b(posCtx, PosContext.INSTANCE.serializer());
                                } catch (Throwable th2) {
                                    k kVar4 = Result.b;
                                    failure2 = new Result.Failure(th2);
                                }
                                obj = (PosContext) (failure2 instanceof Result.Failure ? null : failure2);
                                break;
                            }
                            return new DinersCartPayLoad((String) null, (Boolean) (false ? 1 : 0), new CartMetaData(jCurrentTimeMillis, restaurantId, "DineoutCartMetaData", str7, ticketContext, (PosContext) obj, couponCode, payBillCartData.getTableId(), (String) null, (String) null, (Float) null, totalBillAmount, Float.valueOf(fIntValue), rewardsWidget, (String) null, (String) null, (String) null, (String) null, str6, new in.swiggy.android.tejas.feature.common.a(payBillCartData.isLowNetwork()), 231168, (DefaultConstructorMarker) null), payBillCartData.getCartType(), (List) EmptyList.f87280a, new CartLocation(com.bumptech.glide.e.t(bVar), com.bumptech.glide.e.u(bVar)), payBillCartData.getDistanceFromRx(), "direct-payment-cart", (String) null, (Long) null, (String) null, (List) null, (String) null, (StealDealLocalCartV2) null, (JsonObject) null, (Long) null, (Long) null, (Boolean) null, 261891, (DefaultConstructorMarker) null);
                        }
                    } else {
                        if (dinersCartStorageData instanceof EventsTicketCartData) {
                            eventsTicketCartData = (EventsTicketCartData) dinersCartStorageData;
                        } else {
                            eventsTicketCartData = null;
                        }
                        if (eventsTicketCartData != null) {
                            return h.H(eventsTicketCartData, bVar);
                        }
                    }
                case -572024565:
                    if (str.equals("EVENT_BOOKING_CART")) {
                        EventsTicketCartData eventsTicketCartData2 = dinersCartStorageData instanceof EventsTicketCartData ? (EventsTicketCartData) dinersCartStorageData : null;
                        if (eventsTicketCartData2 != null) {
                            return h.H(eventsTicketCartData2, bVar);
                        }
                    } else {
                        if (dinersCartStorageData instanceof EventsTicketCartData) {
                            eventsTicketCartData = (EventsTicketCartData) dinersCartStorageData;
                        } else {
                            eventsTicketCartData = null;
                        }
                        if (eventsTicketCartData != null) {
                            return h.H(eventsTicketCartData, bVar);
                        }
                    }
                default:
                    if (dinersCartStorageData instanceof EventsTicketCartData) {
                        eventsTicketCartData = (EventsTicketCartData) dinersCartStorageData;
                    } else {
                        eventsTicketCartData = null;
                    }
                    if (eventsTicketCartData != null) {
                        return h.H(eventsTicketCartData, bVar);
                    }
                    break;
            }
        } else {
            if (dinersCartStorageData instanceof EventsTicketCartData) {
                eventsTicketCartData = (EventsTicketCartData) dinersCartStorageData;
            } else {
                eventsTicketCartData = null;
            }
            if (eventsTicketCartData != null) {
                return h.H(eventsTicketCartData, bVar);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002b  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Pair b(String str, String str2, String str3) {
        MroCartContext lastInteractedCartContext;
        ICartService cartService;
        ICartService cartService2;
        String strA = in.swiggy.android.swiggylynx.utils.d.a(str);
        String str4 = null;
        Object[] objArr = 0;
        if (strA != null) {
            str3 = strA;
        } else if (str3 == null || StringsKt.T(str3)) {
            str3 = null;
        }
        if (str2 == null) {
            lastInteractedCartContext = null;
        } else {
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                lastInteractedCartContext = new MroCartContext(str2, str3 == null ? CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE : str3);
            } else {
                lastInteractedCartContext = null;
            }
        }
        IFoodCartMetadataService iFoodCartMetadataService = this.f41476e;
        if (lastInteractedCartContext == null) {
            lastInteractedCartContext = iFoodCartMetadataService.getLastInteractedCartContext(str3);
        }
        IMroCartService iMroCartService = this.f41475d;
        if (lastInteractedCartContext == null || (cartService = iMroCartService.getCartService(lastInteractedCartContext)) == null) {
            String str5 = "";
            if (str3 != null) {
                cartService = iMroCartService.getCartService(new MroCartContext("", str3));
            } else {
                MroCartContext lastInteractedCartContext$default = IFoodCartMetadataService.getLastInteractedCartContext$default(iFoodCartMetadataService, null, 1, null);
                cartService = (lastInteractedCartContext$default == null || (cartService2 = iMroCartService.getCartService(lastInteractedCartContext$default)) == null) ? iMroCartService.getCartService(new MroCartContext(str5, str4, 2, objArr == true ? 1 : 0)) : cartService2;
            }
        }
        return new Pair(lastInteractedCartContext, cartService);
    }

    public final in.swiggy.android.swiggylynx.plugin.gifting.a c(ICartService iCartService, y yVar, in.swiggy.android.giftingCart.e eVar) {
        int i2;
        List list;
        String str;
        iCartService.getClass();
        yVar.getClass();
        eVar.getClass();
        in.swiggy.android.repositories.interfaces.a aVar = this.f41474c;
        aVar.getClass();
        SharedPreferences sharedPreferences = this.b;
        sharedPreferences.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        if (((in.swiggy.android.repositories.saveablecontexts.f) aVar).T()) {
            i2 = sharedPreferences.getInt("planID", 0);
        } else {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = iCartService.getCart();
            cart2.getClass();
            i2 = ((in.swiggy.android.repositories.cart.impl.c) cart2).f62754a.t;
        }
        ArrayList arrayList = new ArrayList();
        d1 d1Var = new d1();
        if (i2 != 0) {
            d1Var.b(Integer.valueOf(i2));
            d1Var.c();
            arrayList.add(d1Var);
        }
        cart.getClass();
        in.swiggy.android.repositories.cart.impl.c cVar = (in.swiggy.android.repositories.cart.impl.c) cart;
        in.swiggy.android.tejas.oldapi.models.cart.d dVarI0 = cVar.I0();
        l(dVarI0, null, null, null);
        in.swiggy.android.imCart.data.i iVar = yVar.getCart() instanceof c0 ? ((c0) yVar.getCart()).f52017a : null;
        InstamartGetLocalCartPayload instamartGetLocalCartPayloadO = iVar != null ? n.O(iVar, iVar.f52260a, null, Boolean.FALSE, null) : null;
        ArrayList arrayList2 = new ArrayList();
        String str2 = dVarI0.mCouponCode;
        if (str2 != null) {
            arrayList2.add(new CouponCode(str2, "FOOD"));
        }
        if (instamartGetLocalCartPayloadO != null && (str = instamartGetLocalCartPayloadO.f65194c) != null) {
            arrayList2.add(new CouponCode(str, OrderInfo.JOB_TYPE_INSTAMART));
        }
        String str3 = eVar.f51654c;
        if (str3 != null) {
            arrayList2.add(new CouponCode(str3, "GIFTING"));
        }
        String str4 = dVarI0.mAddressId;
        String str5 = str4 == null ? "" : str4;
        String str6 = dVarI0.mRestaurantId;
        String str7 = str6 == null ? "" : str6;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar2 = dVarI0.cartContext;
        List list2 = dVarI0.mCartItems;
        if (list2 == null) {
            list2 = EmptyList.f87280a;
        }
        List list3 = list2;
        if (instamartGetLocalCartPayloadO == null || (list = instamartGetLocalCartPayloadO.f65193a) == null) {
            list = EmptyList.f87280a;
        }
        return new in.swiggy.android.swiggylynx.plugin.gifting.a(str5, str7, cVar2, list3, list, arrayList, arrayList2, dVarI0.deTipDetails, dVarI0.cartLatLng, dVarI0.userLiveLat, dVarI0.userLiveLng, cVar.f62755c, dVarI0.cutleryComments, Integer.valueOf(dVarI0.isSld), dVarI0.cartSavedPreferences);
    }

    public final InstamartGetLocalCartPayload d() {
        boolean zA = this.f41483l.a();
        in.swiggy.android.repositories.cart.interfaces.cart.c instamartCart = this.f41477f.getInstamartCart();
        Collection collectionValues = ((in.swiggy.android.repositories.cart.impl.b) instamartCart).f62765a.values();
        collectionValues.getClass();
        in.swiggy.android.repositories.cart.impl.b bVar = (in.swiggy.android.repositories.cart.impl.b) instamartCart;
        return new InstamartGetLocalCartPayload(CollectionsKt.E0(collectionValues), bVar.f62768e, bVar.f62769f, bVar.f62770g, bVar.f62771h, bVar.f62772i, bVar.f62773j, bVar.f62774k, null, null, null, Boolean.valueOf(zA), 3840);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object e(ContinuationImpl continuationImpl) {
        SwiggyLynxInterfaceImpl$getImCartV2$1 swiggyLynxInterfaceImpl$getImCartV2$1;
        in.swiggy.android.imCart.data.i iVar;
        NudgeComms nudgeComms;
        boolean zA;
        String strF;
        String str;
        androidx.camera.view.c cVar = this.f41482k;
        dagger.a aVar = (dagger.a) cVar.f1977c;
        if (continuationImpl instanceof SwiggyLynxInterfaceImpl$getImCartV2$1) {
            swiggyLynxInterfaceImpl$getImCartV2$1 = (SwiggyLynxInterfaceImpl$getImCartV2$1) continuationImpl;
            int i2 = swiggyLynxInterfaceImpl$getImCartV2$1.f41461d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                swiggyLynxInterfaceImpl$getImCartV2$1.f41461d = i2 - Integer.MIN_VALUE;
            } else {
                swiggyLynxInterfaceImpl$getImCartV2$1 = new SwiggyLynxInterfaceImpl$getImCartV2$1(this, continuationImpl);
            }
        } else {
            swiggyLynxInterfaceImpl$getImCartV2$1 = new SwiggyLynxInterfaceImpl$getImCartV2$1(this, continuationImpl);
        }
        Object objB = swiggyLynxInterfaceImpl$getImCartV2$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = swiggyLynxInterfaceImpl$getImCartV2$1.f41461d;
        if (i3 == 0) {
            l.b(objB);
            in.swiggy.android.imCart.data.persistance.b bVar = (in.swiggy.android.imCart.data.persistance.b) aVar.get();
            swiggyLynxInterfaceImpl$getImCartV2$1.f41461d = 1;
            objB = bVar.b();
            if (objB != obj) {
            }
            return obj;
        }
        if (i3 == 1) {
            l.b(objB);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iVar = swiggyLynxInterfaceImpl$getImCartV2$1.f41459a;
            l.b(objB);
        }
        nudgeComms = (NudgeComms) objB;
        zA = this.f41483l.a();
        if (iVar != null) {
            return n.O(iVar, iVar.f52260a, nudgeComms, iVar.f52270l, Boolean.valueOf(zA));
        }
        strF = ((in.swiggy.android.instamart.repository.k) cVar.f1978d).f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "";
        }
        str = iVar != null ? iVar.f52265g : null;
        if (str != null || str.length() == 0) {
            str = "INSTANT";
        }
        return new InstamartGetLocalCartPayload(null, strF, null, null, null, null, str, null, null, null, null, null, 8125);
        in.swiggy.android.imCart.data.i iVar2 = (in.swiggy.android.imCart.data.i) objB;
        in.swiggy.android.imCart.data.persistance.b bVar2 = (in.swiggy.android.imCart.data.persistance.b) aVar.get();
        swiggyLynxInterfaceImpl$getImCartV2$1.f41459a = iVar2;
        swiggyLynxInterfaceImpl$getImCartV2$1.f41461d = 2;
        Object objC = bVar2.c();
        if (objC != obj) {
            iVar = iVar2;
            objB = objC;
            nudgeComms = (NudgeComms) objB;
            zA = this.f41483l.a();
            if (iVar != null) {
                return n.O(iVar, iVar.f52260a, nudgeComms, iVar.f52270l, Boolean.valueOf(zA));
            }
            strF = ((in.swiggy.android.instamart.repository.k) cVar.f1978d).f(StoreType.PRIMARY);
            if (strF == null) {
                strF = "";
            }
            if (iVar != null) {
            }
            if (str != null) {
                str = "INSTANT";
            } else {
                str = "INSTANT";
            }
            return new InstamartGetLocalCartPayload(null, strF, null, null, null, null, str, null, null, null, null, null, 8125);
        }
        return obj;
    }

    public final InstamartGetLocalCartPayload f() {
        androidx.camera.view.c cVar = this.f41482k;
        dagger.a aVar = (dagger.a) cVar.f1977c;
        in.swiggy.android.imCart.data.i iVarB = ((in.swiggy.android.imCart.data.persistance.b) aVar.get()).b();
        NudgeComms nudgeCommsC = ((in.swiggy.android.imCart.data.persistance.b) aVar.get()).c();
        boolean zA = this.f41483l.a();
        if (iVarB != null) {
            return n.O(iVarB, iVarB.f52260a, nudgeCommsC, iVarB.f52270l, Boolean.valueOf(zA));
        }
        String strF = ((in.swiggy.android.instamart.repository.k) cVar.f1978d).f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "";
        }
        String str = iVarB != null ? iVarB.f52265g : null;
        if (str == null || str.length() == 0) {
            str = "INSTANT";
        }
        return new InstamartGetLocalCartPayload(null, strF, null, null, null, null, str, null, null, null, null, null, 8125);
    }

    public final in.swiggy.android.tejas.oldapi.models.cart.d g(String str, String str2, String str3) {
        String scope;
        Pair pairB = b(str, str2, str3);
        MroCartContext mroCartContext = (MroCartContext) pairB.f87263a;
        ICartService iCartService = (ICartService) pairB.b;
        Integer numValueOf = null;
        if (mroCartContext == null || (scope = mroCartContext.getScope()) == null) {
            String strA = in.swiggy.android.swiggylynx.utils.d.a(str);
            if (strA != null) {
                str3 = strA;
            } else if (str3 == null || StringsKt.T(str3)) {
                str3 = null;
            }
        } else {
            str3 = scope;
        }
        if (str3 != null) {
            if (!this.f41475d.isMultiCartEnabledForScope(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                numValueOf = Integer.valueOf(this.f41476e.getSubscriptionPlanId(str3));
            }
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        cart.getClass();
        return androidx.camera.core.c.r(this.b, this.f41474c, (in.swiggy.android.repositories.cart.impl.a) cart, this.f41481j, numValueOf);
    }

    public final b0 h(String str) {
        String strA = in.swiggy.android.swiggylynx.utils.d.a(str);
        if (strA == null) {
            return null;
        }
        List<MroCartEntry> activeCartEntries = this.f41475d.getActiveCartEntries(strA);
        ArrayList arrayList = new ArrayList();
        for (Object obj : activeCartEntries) {
            if (!((MroCartEntry) obj).getCart().isEmpty()) {
                arrayList.add(obj);
            }
        }
        List listS0 = CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(23), arrayList);
        if (listS0.isEmpty()) {
            return null;
        }
        IFoodCartMetadataService iFoodCartMetadataService = this.f41476e;
        MroParentCartMetadata parentCartMetadata = iFoodCartMetadataService.getParentCartMetadata(strA);
        return androidx.camera.core.c.g(listS0, this.b, this.f41474c, this.f41481j, this.f41478g, this.f41479h, this.f41480i, parentCartMetadata, iFoodCartMetadataService.getSubscriptionPlanId(strA));
    }

    public final void i(AppCompatActivity appCompatActivity, String str) {
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GroupOrderInteractionFragment");
        GroupOrderInteractionFragment groupOrderInteractionFragment = fragmentFindFragmentByTag instanceof GroupOrderInteractionFragment ? (GroupOrderInteractionFragment) fragmentFindFragmentByTag : null;
        if (groupOrderInteractionFragment == null) {
            groupOrderInteractionFragment = new GroupOrderInteractionFragment();
            groupOrderInteractionFragment.x1(InteractionType.DELETE);
            groupOrderInteractionFragment.v1(str);
        }
        if (!groupOrderInteractionFragment.isAdded()) {
            in.swiggy.android.dodineoutwidgets.di.a.M(groupOrderInteractionFragment, supportFragmentManager, "GroupOrderInteractionFragment", false);
        }
        n.H(groupOrderInteractionFragment, "interaction_request", new e(appCompatActivity, 1));
    }

    public final void j(Activity activity, String str, Boolean bool) {
        activity.getClass();
        int i2 = TrackOrderActivity.N;
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        String localClassName = activity.getLocalClassName();
        localClassName.getClass();
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g(localClassName, "track"));
        Intent intent = new Intent(activity, (Class<?>) TrackOrderActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.addFlags(603979776);
        if (str != null) {
            intent.putExtra("TrackOrderActivityorderId", str);
        }
        intent.putExtra("hideMakePaymentButton", bool);
        intent.putExtra("showAskRating", true);
        activity.startActivity(intent);
    }

    public final void k(AppCompatActivity appCompatActivity, String str) {
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("GroupOrderInteractionFragment");
        GroupOrderInteractionFragment groupOrderInteractionFragment = fragmentFindFragmentByTag instanceof GroupOrderInteractionFragment ? (GroupOrderInteractionFragment) fragmentFindFragmentByTag : null;
        if (groupOrderInteractionFragment == null) {
            groupOrderInteractionFragment = new GroupOrderInteractionFragment();
            groupOrderInteractionFragment.x1(InteractionType.LEAVE);
            groupOrderInteractionFragment.v1(str);
        }
        int i2 = 0;
        if (!groupOrderInteractionFragment.isAdded()) {
            in.swiggy.android.dodineoutwidgets.di.a.M(groupOrderInteractionFragment, supportFragmentManager, "GroupOrderInteractionFragment", false);
        }
        n.H(groupOrderInteractionFragment, "interaction_request", new e(appCompatActivity, i2));
    }

    public final void l(in.swiggy.android.tejas.oldapi.models.cart.d dVar, String str, String str2, String str3) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((ICartService) b(str, str2, str3).b).getCart();
        cart.getClass();
        androidx.camera.core.c.F(dVar, (in.swiggy.android.repositories.cart.impl.a) cart, this.f41474c, this.f41478g, this.f41479h, this.f41480i);
    }

    public final boolean m(String str) {
        String strA = in.swiggy.android.swiggylynx.utils.d.a(str);
        return strA != null && this.f41476e.isMroCartSession(strA) && this.f41475d.isMultiCartEnabledForScope(strA);
    }
}
