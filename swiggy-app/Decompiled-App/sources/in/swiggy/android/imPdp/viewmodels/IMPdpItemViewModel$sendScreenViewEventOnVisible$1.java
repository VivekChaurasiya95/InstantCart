package in.swiggy.android.imPdp.viewmodels;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.viewmodels.IMPdpItemViewModel$sendScreenViewEventOnVisible$1", f = "IMPdpItemViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMPdpItemViewModel$sendScreenViewEventOnVisible$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f52824a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpItemViewModel$sendScreenViewEventOnVisible$1(u uVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f52824a = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMPdpItemViewModel$sendScreenViewEventOnVisible$1(this.f52824a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpItemViewModel$sendScreenViewEventOnVisible$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String itemId;
        String str;
        InstamartProduct item;
        String displayName;
        InstamartProduct item2;
        InstamartProduct item3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        u uVar = this.f52824a;
        Variation variationP4 = uVar.p4();
        String str2 = "";
        if (variationP4 == null || (itemId = variationP4.getItemId()) == null) {
            itemId = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("itemId", itemId);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVarK = uVar.k();
        in.swiggy.android.instamart.repository.k kVarR4 = uVar.r4();
        StoreType storeType = StoreType.PRIMARY;
        String strF = kVarR4.f(storeType);
        if (strF == null) {
            strF = uVar.q4(storeType);
        }
        Pair pair = new Pair("storeId", strF);
        in.swiggy.android.instamart.repository.k kVarR5 = uVar.r4();
        StoreType storeType2 = StoreType.SECONDARY;
        String strF2 = kVarR5.f(storeType2);
        if (strF2 == null) {
            strF2 = uVar.q4(storeType2);
        }
        Pair pair2 = new Pair("secondaryStoreId", strF2);
        Pair pair3 = new Pair("bl", "IM");
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        ArrayList arrayList = uVar.Y1;
        aVar.getClass();
        uVar.k().p(aVarK.s("store-item-view-instamart", "screen-view", "-", 9999, str, p0.g(pair, pair2, pair3, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList)), new Pair("fullScreen", String.valueOf(false)))));
        IMProductWithAnalytics iMProductWithAnalytics = uVar.Z1;
        if (iMProductWithAnalytics != null && (item3 = iMProductWithAnalytics.getItem()) != null) {
            try {
                kotlin.k kVar = Result.b;
                Variation variationP5 = uVar.p4();
                boolean z = (item3.isAvailable() && item3.getInStock()) ? false : true;
                Pair pair4 = new Pair("Category", variationP5 != null ? variationP5.getCategory() : null);
                Pair pair5 = new Pair("Product Name", item3.getDisplayName());
                Pair pair6 = new Pair("Item Price", uVar.t4());
                Pair pair7 = new Pair("Discount / Savings", uVar.s4());
                Pair pair8 = new Pair("Spin ID", variationP5 != null ? variationP5.getSpinId() : null);
                String productId = item3.getProductId();
                if (productId == null) {
                    productId = uVar.e2;
                }
                HashMap mapE = p0.e(pair4, pair5, pair6, pair7, pair8, new Pair("Product ID", productId), new Pair("Sold out", Boolean.valueOf(z)));
                in.swiggy.android.analytics.impl.a aVar2 = uVar.N;
                if (aVar2 == null) {
                    Intrinsics.l("mSwiggyEventLogger");
                    throw null;
                }
                aVar2.k("IM Product View", mapE);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
        try {
            HashMap map = new HashMap();
            in.swiggy.android.repositories.interfaces.a aVar3 = uVar.O;
            if (aVar3 == null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            }
            map.put("swuid", ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).J());
            String productId2 = uVar.e2;
            if (productId2 == null) {
                IMProductWithAnalytics iMProductWithAnalytics2 = uVar.Z1;
                productId2 = (iMProductWithAnalytics2 == null || (item2 = iMProductWithAnalytics2.getItem()) == null) ? null : item2.getProductId();
                if (productId2 == null) {
                    productId2 = "";
                }
            }
            map.put("product_id", productId2);
            IMProductWithAnalytics iMProductWithAnalytics3 = uVar.Z1;
            if (iMProductWithAnalytics3 != null && (item = iMProductWithAnalytics3.getItem()) != null && (displayName = item.getDisplayName()) != null) {
                str2 = displayName;
            }
            map.put("product_name", str2);
            in.swiggy.android.repositories.interfaces.a aVar4 = uVar.O;
            if (aVar4 == null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            }
            map.put("sid", ((in.swiggy.android.repositories.saveablecontexts.f) aVar4).G());
            in.swiggy.android.repositories.interfaces.a aVar5 = uVar.O;
            if (aVar5 == null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            }
            map.put("tid", ((in.swiggy.android.repositories.saveablecontexts.f) aVar5).K());
            in.swiggy.android.analytics.impl.a aVar6 = uVar.N;
            if (aVar6 != null) {
                aVar6.j("instamart_product_page", map);
                return Unit.f87273a;
            }
            Intrinsics.l("mSwiggyEventLogger");
            throw null;
        } catch (Exception e3) {
            in.swiggy.android.commons.utils.w.l("IMPdpItemViewModel", e3);
        }
    }
}
