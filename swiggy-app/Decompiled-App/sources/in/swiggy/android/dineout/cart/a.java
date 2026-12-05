package in.swiggy.android.dineout.cart;

import com.facebook.appevents.j;
import com.google.gson.JsonObject;
import defpackage.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dineout.api.c;
import in.swiggy.android.dovoucher.models.VoucherCartData;
import in.swiggy.android.dovoucher.models.VoucherItem;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DinersCartStorageData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealLocalCartV2;
import in.swiggy.android.swiggylynx.plugin.dinersCart.g;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f41526a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f41527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f41528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f41529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IFeatureFlags f41530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f41531g;

    public a(c cVar, g gVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.repositories.interfaces.a aVar) {
        cVar.getClass();
        gVar.getClass();
        bVar.getClass();
        cVar2.getClass();
        aVar.getClass();
        this.f41526a = cVar;
        this.b = gVar;
        this.f41527c = bVar;
        this.f41528d = cVar2;
        this.f41529e = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(VoucherCartData voucherCartData, ContinuationImpl continuationImpl) {
        VoucherCartNetworkAdapter$hasCartChanged$1 voucherCartNetworkAdapter$hasCartChanged$1;
        boolean z;
        if (continuationImpl instanceof VoucherCartNetworkAdapter$hasCartChanged$1) {
            voucherCartNetworkAdapter$hasCartChanged$1 = (VoucherCartNetworkAdapter$hasCartChanged$1) continuationImpl;
            int i2 = voucherCartNetworkAdapter$hasCartChanged$1.f41502d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voucherCartNetworkAdapter$hasCartChanged$1.f41502d = i2 - Integer.MIN_VALUE;
            } else {
                voucherCartNetworkAdapter$hasCartChanged$1 = new VoucherCartNetworkAdapter$hasCartChanged$1(this, continuationImpl);
            }
        } else {
            voucherCartNetworkAdapter$hasCartChanged$1 = new VoucherCartNetworkAdapter$hasCartChanged$1(this, continuationImpl);
        }
        Object objB = voucherCartNetworkAdapter$hasCartChanged$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voucherCartNetworkAdapter$hasCartChanged$1.f41502d;
        if (i3 == 0) {
            l.b(objB);
            voucherCartNetworkAdapter$hasCartChanged$1.f41500a = voucherCartData;
            voucherCartNetworkAdapter$hasCartChanged$1.f41502d = 1;
            objB = ((in.swiggy.android.docart.persistance.a) this.b).b("STEAL_DEAL_CART");
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            voucherCartData = voucherCartNetworkAdapter$hasCartChanged$1.f41500a;
            l.b(objB);
        }
        StealDealCartData stealDealCartData = objB instanceof StealDealCartData ? (StealDealCartData) objB : null;
        List<VoucherItem> items = stealDealCartData != null ? stealDealCartData.getItems() : null;
        if (items == null) {
            items = EmptyList.f87280a;
        }
        if (voucherCartData.getItems().size() == items.size()) {
            List<VoucherItem> items2 = voucherCartData.getItems();
            if (!(items2 instanceof Collection) || !items2.isEmpty()) {
                Iterator<T> it = items2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        VoucherItem voucherItem = (VoucherItem) it.next();
                        List<VoucherItem> list = items;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    VoucherItem voucherItem2 = (VoucherItem) it2.next();
                                    if (!Intrinsics.e(voucherItem2.getItemId(), voucherItem.getItemId()) || voucherItem2.getQuantity() != voucherItem.getQuantity()) {
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                }
            }
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(!z);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0114 A[Catch: Exception -> 0x0137, CancellationException -> 0x0156, TryCatch #1 {Exception -> 0x0137, blocks: (B:63:0x010c, B:65:0x0114, B:67:0x011f), top: B:95:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:67:0x011f A[Catch: Exception -> 0x0137, CancellationException -> 0x0156, TRY_LEAVE, TryCatch #1 {Exception -> 0x0137, blocks: (B:63:0x010c, B:65:0x0114, B:67:0x011f), top: B:95:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0134  */
    /* JADX WARN: Code duplicated, block: B:74:0x0139  */
    /* JADX WARN: Code duplicated, block: B:76:0x013c A[Catch: Exception -> 0x0135, CancellationException -> 0x0156, TRY_LEAVE, TryCatch #3 {Exception -> 0x0135, blocks: (B:69:0x012e, B:76:0x013c), top: B:100:0x0112 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0166 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x0167 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x014c, code lost:
    
        if (r1 == r7) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v0, types: [in.swiggy.android.dineout.cart.a] */
    /* JADX WARN: Type inference failed for: r2v25, types: [in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.StealDealCartData] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v24, types: [in.swiggy.android.dovoucher.models.VoucherCartData] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [in.swiggy.android.dovoucher.models.VoucherCartData] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, VoucherCartData voucherCartData, ContinuationImpl continuationImpl) throws Throwable {
        VoucherCartNetworkAdapter$postCart$1 voucherCartNetworkAdapter$postCart$1;
        boolean z;
        VoucherCartData voucherCartData2;
        StealDealCartData stealDealCartData;
        StealDealCartData stealDealCartData2;
        DinersCartPayLoad dinersCartPayLoadO;
        ?? r3;
        VoucherCartData voucherCartData3;
        StealDealCartData stealDealCartData3;
        Response response;
        JsonObject jsonObject;
        Object objC;
        if (continuationImpl instanceof VoucherCartNetworkAdapter$postCart$1) {
            voucherCartNetworkAdapter$postCart$1 = (VoucherCartNetworkAdapter$postCart$1) continuationImpl;
            int i2 = voucherCartNetworkAdapter$postCart$1.f41507f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voucherCartNetworkAdapter$postCart$1.f41507f = i2 - Integer.MIN_VALUE;
            } else {
                voucherCartNetworkAdapter$postCart$1 = new VoucherCartNetworkAdapter$postCart$1(this, continuationImpl);
            }
        } else {
            voucherCartNetworkAdapter$postCart$1 = new VoucherCartNetworkAdapter$postCart$1(this, continuationImpl);
        }
        VoucherCartNetworkAdapter$postCart$1 voucherCartNetworkAdapter$postCart$2 = voucherCartNetworkAdapter$postCart$1;
        Object objD = voucherCartNetworkAdapter$postCart$2.f41505d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voucherCartNetworkAdapter$postCart$2.f41507f;
        try {
            try {
                if (i3 == 0) {
                    l.b(objD);
                    if (Intrinsics.e(str, "STEAL_DEAL_CART")) {
                        IFeatureFlags iFeatureFlags = this.f41530f;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        boolean zO = j.O(iFeatureFlags.getValue("is_cart_optimization_v1_enable"), false);
                        if (((f) this.f41529e).T() && zO) {
                            z = !((in.swiggy.android.commons.utils.contextservice.b) this.f41528d).J();
                        } else {
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                    if (!z) {
                        voucherCartNetworkAdapter$postCart$2.f41503a = voucherCartData;
                        voucherCartNetworkAdapter$postCart$2.f41507f = 1;
                        DinersCartStorageData dinersCartStorageDataB = ((in.swiggy.android.docart.persistance.a) this.b).b(str);
                        if (dinersCartStorageDataB != coroutineSingletons) {
                            objD = dinersCartStorageDataB;
                            voucherCartData2 = voucherCartData;
                        }
                        return coroutineSingletons;
                    }
                    return null;
                }
                if (i3 == 1) {
                    voucherCartData2 = voucherCartNetworkAdapter$postCart$2.f41503a;
                    l.b(objD);
                } else {
                    if (i3 != 2) {
                        if (i3 != 3 && i3 != 4) {
                            if (i3 == 5) {
                                l.b(objD);
                                return null;
                            }
                            e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        stealDealCartData3 = voucherCartNetworkAdapter$postCart$2.f41504c;
                        r3 = voucherCartNetworkAdapter$postCart$2.f41503a;
                        try {
                            l.b(objD);
                            return Response.success(null);
                        } catch (Exception unused) {
                            voucherCartNetworkAdapter$postCart$2.f41503a = null;
                            voucherCartNetworkAdapter$postCart$2.b = null;
                            voucherCartNetworkAdapter$postCart$2.f41504c = null;
                            voucherCartNetworkAdapter$postCart$2.f41507f = 5;
                            if (d(stealDealCartData3, r3, voucherCartNetworkAdapter$postCart$2) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            return null;
                        }
                    }
                    stealDealCartData3 = voucherCartNetworkAdapter$postCart$2.f41504c;
                    StealDealCartData stealDealCartData4 = voucherCartNetworkAdapter$postCart$2.b;
                    voucherCartData3 = voucherCartNetworkAdapter$postCart$2.f41503a;
                    try {
                        l.b(objD);
                        stealDealCartData2 = stealDealCartData3;
                        r3 = stealDealCartData4;
                        try {
                            response = (Response) objD;
                            try {
                                if (response.isSuccessful()) {
                                    e(response);
                                    jsonObject = (JsonObject) response.body();
                                    if (jsonObject != null) {
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        voucherCartNetworkAdapter$postCart$2.f41503a = voucherCartData3;
                                        voucherCartNetworkAdapter$postCart$2.b = null;
                                        voucherCartNetworkAdapter$postCart$2.f41504c = stealDealCartData2;
                                        voucherCartNetworkAdapter$postCart$2.f41507f = 3;
                                        ?? r2 = r3;
                                        VoucherCartData voucherCartData4 = voucherCartData3;
                                        objC = c(jsonObject, r2, voucherCartData4, jCurrentTimeMillis, voucherCartNetworkAdapter$postCart$2);
                                        r3 = voucherCartData4;
                                        if (objC == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        r3 = voucherCartData3;
                                    }
                                    stealDealCartData3 = stealDealCartData2;
                                } else {
                                    VoucherCartData voucherCartData5 = voucherCartData3;
                                    e(response);
                                    voucherCartNetworkAdapter$postCart$2.f41503a = voucherCartData5;
                                    voucherCartNetworkAdapter$postCart$2.b = null;
                                    voucherCartNetworkAdapter$postCart$2.f41504c = stealDealCartData2;
                                    voucherCartNetworkAdapter$postCart$2.f41507f = 4;
                                    Object objD2 = d(stealDealCartData2, voucherCartData5, voucherCartNetworkAdapter$postCart$2);
                                    r3 = voucherCartData5;
                                }
                                return Response.success(null);
                            } catch (Exception unused2) {
                                stealDealCartData3 = stealDealCartData2;
                                voucherCartNetworkAdapter$postCart$2.f41503a = null;
                                voucherCartNetworkAdapter$postCart$2.b = null;
                                voucherCartNetworkAdapter$postCart$2.f41504c = null;
                                voucherCartNetworkAdapter$postCart$2.f41507f = 5;
                                if (d(stealDealCartData3, r3, voucherCartNetworkAdapter$postCart$2) == coroutineSingletons) {
                                    return null;
                                }
                            }
                        } catch (Exception unused3) {
                            r3 = voucherCartData3;
                        }
                    } catch (Exception unused4) {
                        r3 = voucherCartData3;
                        voucherCartNetworkAdapter$postCart$2.f41503a = null;
                        voucherCartNetworkAdapter$postCart$2.b = null;
                        voucherCartNetworkAdapter$postCart$2.f41504c = null;
                        voucherCartNetworkAdapter$postCart$2.f41507f = 5;
                        if (d(stealDealCartData3, r3, voucherCartNetworkAdapter$postCart$2) == coroutineSingletons) {
                            return null;
                        }
                    }
                }
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                d dVar = d.f88225a;
                VoucherCartNetworkAdapter$postCart$response$1 voucherCartNetworkAdapter$postCart$response$1 = new VoucherCartNetworkAdapter$postCart$response$1(this, dinersCartPayLoadO, null);
                voucherCartNetworkAdapter$postCart$2.f41503a = voucherCartData2;
                voucherCartNetworkAdapter$postCart$2.b = stealDealCartData;
                voucherCartNetworkAdapter$postCart$2.f41504c = stealDealCartData2;
                voucherCartNetworkAdapter$postCart$2.f41507f = 2;
                objD = n.D(dVar, voucherCartNetworkAdapter$postCart$response$1, voucherCartNetworkAdapter$postCart$2);
                if (objD != coroutineSingletons) {
                    voucherCartData3 = voucherCartData2;
                    r3 = stealDealCartData;
                    response = (Response) objD;
                    if (response.isSuccessful()) {
                        e(response);
                        jsonObject = (JsonObject) response.body();
                        if (jsonObject != null) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            voucherCartNetworkAdapter$postCart$2.f41503a = voucherCartData3;
                            voucherCartNetworkAdapter$postCart$2.b = null;
                            voucherCartNetworkAdapter$postCart$2.f41504c = stealDealCartData2;
                            voucherCartNetworkAdapter$postCart$2.f41507f = 3;
                            ?? r4 = r3;
                            VoucherCartData voucherCartData6 = voucherCartData3;
                            objC = c(jsonObject, r4, voucherCartData6, jCurrentTimeMillis2, voucherCartNetworkAdapter$postCart$2);
                            r3 = voucherCartData6;
                            if (objC == coroutineSingletons) {
                            }
                        } else {
                            r3 = voucherCartData3;
                        }
                        stealDealCartData3 = stealDealCartData2;
                    } else {
                        VoucherCartData voucherCartData7 = voucherCartData3;
                        e(response);
                        voucherCartNetworkAdapter$postCart$2.f41503a = voucherCartData7;
                        voucherCartNetworkAdapter$postCart$2.b = null;
                        voucherCartNetworkAdapter$postCart$2.f41504c = stealDealCartData2;
                        voucherCartNetworkAdapter$postCart$2.f41507f = 4;
                        Object objD3 = d(stealDealCartData2, voucherCartData7, voucherCartNetworkAdapter$postCart$2);
                        r3 = voucherCartData7;
                    }
                    return Response.success(null);
                }
            } catch (Exception unused5) {
                r3 = voucherCartData2;
                stealDealCartData3 = stealDealCartData2;
                voucherCartNetworkAdapter$postCart$2.f41503a = null;
                voucherCartNetworkAdapter$postCart$2.b = null;
                voucherCartNetworkAdapter$postCart$2.f41504c = null;
                voucherCartNetworkAdapter$postCart$2.f41507f = 5;
                if (d(stealDealCartData3, r3, voucherCartNetworkAdapter$postCart$2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return null;
            }
            stealDealCartData = objD instanceof StealDealCartData ? (StealDealCartData) objD : null;
            stealDealCartData2 = new StealDealCartData(stealDealCartData != null ? stealDealCartData.getCouponCode() : null, stealDealCartData != null ? stealDealCartData.getRequestTimeStamp() : null, stealDealCartData != null ? stealDealCartData.getRestaurantId() : null, (String) null, (String) null, (String) null, voucherCartData2.getItems(), (JsonObject) null, (Long) null, (Long) null, (StealDealLocalCartV2) null, 1976, (DefaultConstructorMarker) null);
            dinersCartPayLoadO = h.O(stealDealCartData2, this.f41527c);
            return coroutineSingletons;
        } catch (CancellationException e2) {
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d9, code lost:
    
        if (kotlin.Unit.f87273a == r4) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(JsonObject jsonObject, StealDealCartData stealDealCartData, VoucherCartData voucherCartData, long j2, ContinuationImpl continuationImpl) throws Exception {
        VoucherCartNetworkAdapter$saveCartResponse$1 voucherCartNetworkAdapter$saveCartResponse$1;
        StealDealCartData stealDealCartData2;
        long j3;
        JsonObject jsonObject2;
        VoucherCartData voucherCartData2 = voucherCartData;
        if (continuationImpl instanceof VoucherCartNetworkAdapter$saveCartResponse$1) {
            voucherCartNetworkAdapter$saveCartResponse$1 = (VoucherCartNetworkAdapter$saveCartResponse$1) continuationImpl;
            int i2 = voucherCartNetworkAdapter$saveCartResponse$1.f41515g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voucherCartNetworkAdapter$saveCartResponse$1.f41515g = i2 - Integer.MIN_VALUE;
            } else {
                voucherCartNetworkAdapter$saveCartResponse$1 = new VoucherCartNetworkAdapter$saveCartResponse$1(this, continuationImpl);
            }
        } else {
            voucherCartNetworkAdapter$saveCartResponse$1 = new VoucherCartNetworkAdapter$saveCartResponse$1(this, continuationImpl);
        }
        Object obj = voucherCartNetworkAdapter$saveCartResponse$1.f41513e;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voucherCartNetworkAdapter$saveCartResponse$1.f41515g;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    j3 = voucherCartNetworkAdapter$saveCartResponse$1.f41512d;
                    voucherCartData2 = voucherCartNetworkAdapter$saveCartResponse$1.f41511c;
                    stealDealCartData2 = voucherCartNetworkAdapter$saveCartResponse$1.b;
                    JsonObject jsonObject3 = voucherCartNetworkAdapter$saveCartResponse$1.f41510a;
                    l.b(obj);
                    jsonObject2 = jsonObject3;
                } else {
                    if (i3 != 2) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
            l.b(obj);
            voucherCartNetworkAdapter$saveCartResponse$1.f41510a = jsonObject;
            stealDealCartData2 = stealDealCartData;
            voucherCartNetworkAdapter$saveCartResponse$1.b = stealDealCartData2;
            voucherCartNetworkAdapter$saveCartResponse$1.f41511c = voucherCartData2;
            j3 = j2;
            voucherCartNetworkAdapter$saveCartResponse$1.f41512d = j3;
            voucherCartNetworkAdapter$saveCartResponse$1.f41515g = 1;
            Object objA = a(voucherCartData2, voucherCartNetworkAdapter$saveCartResponse$1);
            if (objA != obj2) {
                jsonObject2 = jsonObject;
                obj = objA;
            }
            return obj2;
            if (((Boolean) obj).booleanValue()) {
                return Unit.f87273a;
            }
            String couponCode = stealDealCartData2 != null ? stealDealCartData2.getCouponCode() : null;
            Long requestTimeStamp = stealDealCartData2 != null ? stealDealCartData2.getRequestTimeStamp() : null;
            String restaurantId = stealDealCartData2 != null ? stealDealCartData2.getRestaurantId() : null;
            List<VoucherItem> items = voucherCartData2.getItems();
            IFeatureFlags iFeatureFlags = this.f41530f;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            String value = iFeatureFlags.getValue("steal_deal_threshold_ms");
            if (value == null) {
                value = "5000";
            }
            StealDealCartData stealDealCartData3 = new StealDealCartData(couponCode, requestTimeStamp, restaurantId, (String) null, (String) null, (String) null, items, jsonObject2, new Long(Long.parseLong(value)), new Long(j3), (StealDealLocalCartV2) null, 1080, (DefaultConstructorMarker) null);
            g gVar = this.b;
            voucherCartNetworkAdapter$saveCartResponse$1.f41510a = null;
            voucherCartNetworkAdapter$saveCartResponse$1.b = null;
            voucherCartNetworkAdapter$saveCartResponse$1.f41511c = null;
            voucherCartNetworkAdapter$saveCartResponse$1.f41512d = j3;
            voucherCartNetworkAdapter$saveCartResponse$1.f41515g = 2;
            ((in.swiggy.android.docart.persistance.a) gVar).d("STEAL_DEAL_CART", stealDealCartData3);
        } catch (Exception e2) {
            in.swiggy.android.analytics.newrelic.b bVar = this.f41531g;
            if (bVar == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            String message = e2.getMessage();
            if (message == null) {
                message = e2.toString();
            }
            bVar.a("dineout_voucher_cart_save_response_failure", p0.e(new Pair("error_message", message)));
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b5, code lost:
    
        if (kotlin.Unit.f87273a == r4) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(StealDealCartData stealDealCartData, VoucherCartData voucherCartData, ContinuationImpl continuationImpl) {
        VoucherCartNetworkAdapter$saveFailureCartResponse$1 voucherCartNetworkAdapter$saveFailureCartResponse$1;
        StealDealCartData stealDealCartData2;
        Object objA;
        VoucherCartData voucherCartData2 = voucherCartData;
        if (continuationImpl instanceof VoucherCartNetworkAdapter$saveFailureCartResponse$1) {
            voucherCartNetworkAdapter$saveFailureCartResponse$1 = (VoucherCartNetworkAdapter$saveFailureCartResponse$1) continuationImpl;
            int i2 = voucherCartNetworkAdapter$saveFailureCartResponse$1.f41519e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voucherCartNetworkAdapter$saveFailureCartResponse$1.f41519e = i2 - Integer.MIN_VALUE;
            } else {
                voucherCartNetworkAdapter$saveFailureCartResponse$1 = new VoucherCartNetworkAdapter$saveFailureCartResponse$1(this, continuationImpl);
            }
        } else {
            voucherCartNetworkAdapter$saveFailureCartResponse$1 = new VoucherCartNetworkAdapter$saveFailureCartResponse$1(this, continuationImpl);
        }
        Object obj = voucherCartNetworkAdapter$saveFailureCartResponse$1.f41517c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voucherCartNetworkAdapter$saveFailureCartResponse$1.f41519e;
        if (i3 == 0) {
            l.b(obj);
            stealDealCartData2 = stealDealCartData;
            voucherCartNetworkAdapter$saveFailureCartResponse$1.f41516a = stealDealCartData2;
            voucherCartNetworkAdapter$saveFailureCartResponse$1.b = voucherCartData2;
            voucherCartNetworkAdapter$saveFailureCartResponse$1.f41519e = 1;
            objA = a(voucherCartData2, voucherCartNetworkAdapter$saveFailureCartResponse$1);
            if (objA != obj2) {
            }
            return obj2;
        }
        if (i3 == 1) {
            voucherCartData2 = voucherCartNetworkAdapter$saveFailureCartResponse$1.b;
            StealDealCartData stealDealCartData3 = voucherCartNetworkAdapter$saveFailureCartResponse$1.f41516a;
            l.b(obj);
            objA = obj;
            stealDealCartData2 = stealDealCartData3;
        } else {
            if (i3 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        if (((Boolean) objA).booleanValue()) {
            return Unit.f87273a;
        }
        StealDealCartData stealDealCartData4 = new StealDealCartData(stealDealCartData2 != null ? stealDealCartData2.getCouponCode() : null, stealDealCartData2 != null ? stealDealCartData2.getRequestTimeStamp() : null, stealDealCartData2 != null ? stealDealCartData2.getRestaurantId() : null, (String) null, (String) null, (String) null, voucherCartData2.getItems(), new JsonObject(), new Long(0L), new Long(0L), (StealDealLocalCartV2) null, 1080, (DefaultConstructorMarker) null);
        voucherCartNetworkAdapter$saveFailureCartResponse$1.f41516a = null;
        voucherCartNetworkAdapter$saveFailureCartResponse$1.b = null;
        voucherCartNetworkAdapter$saveFailureCartResponse$1.f41519e = 2;
        ((in.swiggy.android.docart.persistance.a) this.b).d("STEAL_DEAL_CART", stealDealCartData4);
    }

    public final void e(Response response) {
        in.swiggy.android.analytics.newrelic.b bVar = this.f41531g;
        if (bVar != null) {
            bVar.a(response.isSuccessful() ? "dineout_voucher_cart_post_success" : "dineout_voucher_cart_post_failure", p0.e(new Pair("status_code", Integer.valueOf(response.code()))));
        } else {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
    }
}
