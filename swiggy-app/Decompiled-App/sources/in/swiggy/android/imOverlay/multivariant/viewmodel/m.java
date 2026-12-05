package in.swiggy.android.imOverlay.multivariant.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.im.feature.model.MiniMxNRequestData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class m implements in.swiggy.android.instamart_overlay_kit.minimxn.b {
    public dagger.a A;
    public dagger.a B;
    public dagger.a C;
    public dagger.a D;
    public u1 E;
    public MiniMxNRequestData F;
    public int G;
    public u1 H;
    public String I;
    public boolean J;
    public boolean K;
    public IMProductWithAnalytics L;
    public in.swiggy.android.instamart_widgets.multivariant.viewmodel.f M;
    public final ObservableField N;
    public final Lazy O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public final Lazy V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imOverlay.multivariant.util.a f52626a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f52627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f52628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f52629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f52630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.viewmodelfactoryutils.error.j f52631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f52632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f52633i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f52634j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f52635k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableArrayList f52636l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f52637m;
    public dagger.a n;
    public dagger.a o;
    public dagger.a p;
    public dagger.a q;
    public dagger.a r;
    public dagger.a s;
    public Set t;
    public Set u;
    public Set v;
    public Set w;
    public dagger.a x;
    public dagger.a y;
    public dagger.a z;

    public m(in.swiggy.android.imOverlay.multivariant.util.a aVar, ArrayList arrayList, HashMap map, d0 d0Var, in.swiggy.android.analytics.newrelic.b bVar, e eVar, in.swiggy.android.viewmodelfactoryutils.error.j jVar) {
        aVar.getClass();
        bVar.getClass();
        eVar.getClass();
        jVar.getClass();
        this.f52626a = aVar;
        this.b = arrayList;
        this.f52627c = map;
        this.f52628d = d0Var;
        this.f52629e = bVar;
        this.f52630f = eVar;
        this.f52631g = jVar;
        this.f52632h = new ObservableBoolean(false);
        this.f52633i = new ObservableBoolean(false);
        this.f52634j = new ObservableField("");
        this.f52635k = new ObservableField("");
        this.f52636l = new ObservableArrayList();
        this.I = "";
        this.L = aVar.a();
        this.N = new ObservableField(Boolean.FALSE);
        this.O = LazyKt.lazy(new j(1));
        this.P = LazyKt.lazy(new j(2));
        this.Q = LazyKt.lazy(new j(3));
        this.R = LazyKt.lazy(new l(this, 0));
        this.S = LazyKt.lazy(new l(this, 1));
        this.T = LazyKt.lazy(new j(4));
        this.U = LazyKt.lazy(new l(this, 2));
        this.V = LazyKt.lazy(new l(this, 3));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x010f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0137  */
    /* JADX WARN: Code duplicated, block: B:46:0x013c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0153  */
    /* JADX WARN: Code duplicated, block: B:57:0x0191  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x018b, code lost:
    
        if (r2 == r4) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object n(m mVar, MiniMxNRequestData miniMxNRequestData, ContinuationImpl continuationImpl) {
        MultivariantMiniMxNUseCase$fetchData$1 multivariantMiniMxNUseCase$fetchData$1;
        in.swiggy.koordinates.core.e eVar;
        String str;
        String str2;
        String str3;
        in.swiggy.android.tejas.im.feature.k multivariate;
        in.swiggy.koordinates.core.e eVar2;
        String str4;
        String str5;
        String str6;
        in.swiggy.android.imOverlay.multivariant.util.a aVar;
        IMProductWithAnalytics iMProductWithAnalyticsA;
        String strC;
        String strE;
        dagger.a aVar2;
        String productId;
        String strValueOf;
        InstamartProduct item;
        InstamartProduct item2;
        m mVar2 = mVar;
        if (continuationImpl instanceof MultivariantMiniMxNUseCase$fetchData$1) {
            multivariantMiniMxNUseCase$fetchData$1 = (MultivariantMiniMxNUseCase$fetchData$1) continuationImpl;
            int i2 = multivariantMiniMxNUseCase$fetchData$1.f52560h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                multivariantMiniMxNUseCase$fetchData$1.f52560h = i2 - Integer.MIN_VALUE;
            } else {
                multivariantMiniMxNUseCase$fetchData$1 = new MultivariantMiniMxNUseCase$fetchData$1(mVar2, continuationImpl);
            }
        } else {
            multivariantMiniMxNUseCase$fetchData$1 = new MultivariantMiniMxNUseCase$fetchData$1(mVar2, continuationImpl);
        }
        Object objK = multivariantMiniMxNUseCase$fetchData$1.f52558f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = multivariantMiniMxNUseCase$fetchData$1.f52560h;
        if (i3 != 0) {
            if (i3 == 1) {
                String str7 = multivariantMiniMxNUseCase$fetchData$1.f52557e;
                str4 = multivariantMiniMxNUseCase$fetchData$1.f52556d;
                String str8 = multivariantMiniMxNUseCase$fetchData$1.f52555c;
                eVar2 = multivariantMiniMxNUseCase$fetchData$1.b;
                m mVar3 = multivariantMiniMxNUseCase$fetchData$1.f52554a;
                kotlin.l.b(objK);
                str = str8;
                str2 = str7;
                mVar2 = mVar3;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objK);
            }
            return (in.swiggy.android.tejas.f) objK;
        }
        kotlin.l.b(objK);
        dagger.a aVar3 = mVar2.o;
        if (aVar3 == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        in.swiggy.android.imOverlay.multivariant.util.a aVar4 = mVar2.f52626a;
        eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar3.get())).f85010f.getValue()).f84864a;
        Object obj = mVar2.x().get();
        obj.getClass();
        String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
        String strF2 = ((in.swiggy.android.instamart.repository.k) mVar2.x().get()).f(StoreType.SECONDARY);
        String strC2 = ((in.swiggy.android.instamart.repository.k) mVar2.x().get()).c();
        mVar2.F = miniMxNRequestData;
        if (miniMxNRequestData == null || (multivariate = miniMxNRequestData.getMultivariate()) == null) {
            str = strF;
            str2 = strC2;
            str3 = strF2;
            str5 = str2;
            str6 = str;
            aVar = mVar2.f52626a;
            iMProductWithAnalyticsA = aVar.a();
            strC = aVar.c();
            strE = aVar.e();
            aVar2 = mVar2.p;
            if (aVar2 != null) {
                Intrinsics.l("miniMxNRepository");
                throw null;
            }
            Object obj2 = aVar2.get();
            obj2.getClass();
            in.swiggy.android.instamart.repository.j jVar = (in.swiggy.android.instamart.repository.j) obj2;
            String strB = aVar.b();
            double d2 = eVar.f85061a;
            double d3 = eVar.b;
            String strD = aVar.d();
            String strB2 = aVar.b();
            if (iMProductWithAnalyticsA != null || (item2 = iMProductWithAnalyticsA.getItem()) == null) {
                productId = null;
            } else {
                productId = item2.getProductId();
            }
            Integer intOrNull = str6 != null ? StringsKt.toIntOrNull(str6) : null;
            if (iMProductWithAnalyticsA != null || (item = iMProductWithAnalyticsA.getItem()) == null) {
                strValueOf = null;
            } else {
                strValueOf = String.valueOf(item.getInStock());
            }
            kotlinx.coroutines.flow.n nVarA = jVar.a(strB, d2, d3, new in.swiggy.android.tejas.im.feature.k(productId, strC, strE, null, null, null, new in.swiggy.android.tejas.im.feature.l(strE, strValueOf, intOrNull), 56), strD, strB2, str6, str3, str5);
            multivariantMiniMxNUseCase$fetchData$1.f52554a = null;
            multivariantMiniMxNUseCase$fetchData$1.b = null;
            multivariantMiniMxNUseCase$fetchData$1.f52555c = null;
            multivariantMiniMxNUseCase$fetchData$1.f52556d = null;
            multivariantMiniMxNUseCase$fetchData$1.f52557e = null;
            multivariantMiniMxNUseCase$fetchData$1.f52560h = 2;
            objK = kotlinx.coroutines.flow.i.k(nVarA, multivariantMiniMxNUseCase$fetchData$1);
        } else {
            dagger.a aVar5 = mVar2.p;
            if (aVar5 == null) {
                Intrinsics.l("miniMxNRepository");
                throw null;
            }
            Object obj3 = aVar5.get();
            obj3.getClass();
            kotlinx.coroutines.flow.n nVarA2 = ((in.swiggy.android.instamart.repository.j) obj3).a(aVar4.b(), eVar.f85061a, eVar.b, multivariate, aVar4.d(), aVar4.b(), strF, strF2, strC2);
            str = strF;
            str2 = strC2;
            multivariantMiniMxNUseCase$fetchData$1.f52554a = mVar2;
            multivariantMiniMxNUseCase$fetchData$1.b = eVar;
            multivariantMiniMxNUseCase$fetchData$1.f52555c = str;
            multivariantMiniMxNUseCase$fetchData$1.f52556d = strF2;
            multivariantMiniMxNUseCase$fetchData$1.f52557e = str2;
            multivariantMiniMxNUseCase$fetchData$1.f52560h = 1;
            Object objK2 = kotlinx.coroutines.flow.i.k(nVarA2, multivariantMiniMxNUseCase$fetchData$1);
            if (objK2 != coroutineSingletons) {
                eVar2 = eVar;
                objK = objK2;
                str4 = strF2;
            }
        }
        return coroutineSingletons;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objK;
        if (fVar != null) {
            return fVar;
        }
        str3 = str4;
        eVar = eVar2;
        str5 = str2;
        str6 = str;
        aVar = mVar2.f52626a;
        iMProductWithAnalyticsA = aVar.a();
        strC = aVar.c();
        strE = aVar.e();
        aVar2 = mVar2.p;
        if (aVar2 != null) {
            Intrinsics.l("miniMxNRepository");
            throw null;
        }
        Object obj4 = aVar2.get();
        obj4.getClass();
        in.swiggy.android.instamart.repository.j jVar2 = (in.swiggy.android.instamart.repository.j) obj4;
        String strB3 = aVar.b();
        double d4 = eVar.f85061a;
        double d5 = eVar.b;
        String strD2 = aVar.d();
        String strB4 = aVar.b();
        if (iMProductWithAnalyticsA != null) {
            productId = null;
        } else {
            productId = null;
        }
        if (str6 != null) {
        }
        if (iMProductWithAnalyticsA != null) {
            strValueOf = null;
        } else {
            strValueOf = null;
        }
        kotlinx.coroutines.flow.n nVarA3 = jVar2.a(strB3, d4, d5, new in.swiggy.android.tejas.im.feature.k(productId, strC, strE, null, null, null, new in.swiggy.android.tejas.im.feature.l(strE, strValueOf, intOrNull), 56), strD2, strB4, str6, str3, str5);
        multivariantMiniMxNUseCase$fetchData$1.f52554a = null;
        multivariantMiniMxNUseCase$fetchData$1.b = null;
        multivariantMiniMxNUseCase$fetchData$1.f52555c = null;
        multivariantMiniMxNUseCase$fetchData$1.f52556d = null;
        multivariantMiniMxNUseCase$fetchData$1.f52557e = null;
        multivariantMiniMxNUseCase$fetchData$1.f52560h = 2;
        objK = kotlinx.coroutines.flow.i.k(nVarA3, multivariantMiniMxNUseCase$fetchData$1);
    }

    public void A() {
        d0 d0Var = this.f52628d;
        if (d0Var != null) {
            kotlinx.coroutines.n.w(d0Var, null, null, new MultivariantMiniMxNUseCase$listenForMaxSaverUnlockUpdate$1(this, null), 3);
        }
    }

    public final void B(MiniMxNRequestData miniMxNRequestData, boolean z) {
        u1 u1Var = this.E;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f52633i.f(false);
        this.f52632h.f(z);
        this.F = miniMxNRequestData;
        d0 d0Var = this.f52628d;
        this.E = d0Var != null ? kotlinx.coroutines.n.w(d0Var, null, null, new MultivariantMiniMxNUseCase$makeAPICall$1(this, miniMxNRequestData, z, null), 3) : null;
    }

    public final IMProductWithAnalytics C(IMProductWithAnalytics iMProductWithAnalytics) {
        AnalyticsData analyticsDataCopy$default;
        String str;
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        String clickObjectName;
        AnalyticsData analyticsData3;
        String impressionObjectName;
        AnalyticsData analyticsData4;
        Map<String, String> extraData;
        HashMap mapE = p0.e(new Pair("requestId", this.I));
        if (iMProductWithAnalytics != null && (analyticsData4 = iMProductWithAnalytics.getAnalyticsData()) != null && (extraData = analyticsData4.getExtraData()) != null) {
            mapE.putAll(extraData);
        }
        String strZ = (iMProductWithAnalytics == null || (analyticsData3 = iMProductWithAnalytics.getAnalyticsData()) == null || (impressionObjectName = analyticsData3.getImpressionObjectName()) == null) ? null : StringsKt.Z(impressionObjectName, "-ad");
        String strZ2 = (iMProductWithAnalytics == null || (analyticsData2 = iMProductWithAnalytics.getAnalyticsData()) == null || (clickObjectName = analyticsData2.getClickObjectName()) == null) ? null : StringsKt.Z(clickObjectName, "-ad");
        String context = (iMProductWithAnalytics == null || (analyticsData = iMProductWithAnalytics.getAnalyticsData()) == null) ? null : analyticsData.getContext();
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject(context);
                jSONObject.remove("adTrackingId");
                context = JSONObjectInstrumentation.toString(jSONObject);
            } catch (JSONException e2) {
                w.l("SearchUtils", e2);
            }
        }
        String str2 = context;
        if (iMProductWithAnalytics == null) {
            return null;
        }
        AnalyticsData analyticsData5 = iMProductWithAnalytics.getAnalyticsData();
        if (analyticsData5 != null) {
            HashMap map = this.f52627c;
            if (map == null || (str = (String) map.get("searchString")) == null) {
                str = "-";
            }
            analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData5, null, str, str2, strZ, strZ2, null, null, mapE, 97, null);
        } else {
            analyticsDataCopy$default = null;
        }
        return IMProductWithAnalytics.copy$default(iMProductWithAnalytics, null, analyticsDataCopy$default, null, null, null, false, 61, null);
    }

    public final void D() {
        InstamartProduct item;
        List<Variation> variations;
        Variation variation;
        IMProductWithAnalytics iMProductWithAnalytics = this.L;
        boolean z = false;
        if (iMProductWithAnalytics != null && (item = iMProductWithAnalytics.getItem()) != null && (variations = item.getVariations()) != null && (variation = (Variation) CollectionsKt.W(0, variations)) != null) {
            in.swiggy.android.imCart.listeners.k kVar = (in.swiggy.android.imCart.listeners.k) this.U.getF87262a();
            ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
            kVar.getClass();
            itemType.getClass();
            FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
            if (flashSalePrice != null && kVar.W1(variation.getItemId(), variation.getSpinId(), itemType) <= flashSalePrice.getRedemptionUnits()) {
                z = true;
            }
        }
        this.N.f(Boolean.valueOf(z));
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final ObservableField a() {
        return this.f52635k;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final void b() {
        B(this.F, true);
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final ObservableField c() {
        return this.f52634j;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public void e() {
        u1 u1Var = this.E;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.E = null;
        u1 u1Var2 = this.H;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.H = null;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final ObservableBoolean f() {
        return this.f52633i;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public int g() {
        return in.swiggy.android.imOverlay.f.multivariant_hc_shimmer;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final int h() {
        return ((Number) this.S.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final ObservableBoolean i() {
        return this.f52632h;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final void j() {
        A();
        B(this.F, true);
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final ObservableArrayList k() {
        return this.f52636l;
    }

    public ArrayList l(List list, MiniMxNRequestData miniMxNRequestData, String str) {
        List items;
        list.getClass();
        this.G = 0;
        if (str == null) {
            str = "";
        }
        this.I = str;
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(list);
        if (listingCardEntity != null) {
            Object data = listingCardEntity.getData();
            CardGrid cardGrid = data instanceof CardGrid ? (CardGrid) data : null;
            GridWidgetItem widgetItem = cardGrid != null ? cardGrid.getWidgetItem() : null;
            in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
            IMProductWithAnalytics iMProductWithAnalytics = (aVar == null || (items = aVar.getItems()) == null) ? null : (IMProductWithAnalytics) CollectionsKt.W(0, items);
            in.swiggy.android.tejas.commons.feature.c cVarH = aVar != null ? aVar.h() : null;
            this.L = C(iMProductWithAnalytics);
            in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVarT = cVarH != null ? t(cVarH, null) : null;
            this.M = fVarT;
            if (fVarT != null) {
                arrayList.add(fVarT);
                k kVarD = d();
                kVarD.getClass();
                kVarD.b(fVarT.f54698a);
            }
            IMProductWithAnalytics iMProductWithAnalytics2 = this.L;
            if (iMProductWithAnalytics2 != null) {
                List listC = z.c(iMProductWithAnalytics2);
                in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVar = this.M;
                ((in.swiggy.android.instamart_overlay_kit.minimxn.a) this.f52630f.v.getF87262a()).a(listC, fVar != null ? fVar.f54698a : null);
            }
        }
        if (arrayList.isEmpty()) {
            List listP = p(miniMxNRequestData != null ? miniMxNRequestData.getMultivariate() : null, true);
            if (listP != null) {
                arrayList.addAll(listP);
            }
        } else {
            this.K = false;
        }
        for (ListingCardEntity listingCardEntity2 : CollectionsKt.P(list, 1)) {
            this.G++;
            dagger.a aVar2 = this.q;
            if (aVar2 == null) {
                Intrinsics.l("viewModelFactory");
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVarC = ((in.swiggy.android.viewmodelfactoryutils.l) aVar2.get()).c(this.G, listingCardEntity2, arrayList, map, BusinessLine.Instamart, new l(this, 4), this.f52627c);
            if (aVarC != null) {
                arrayList.add(aVarC);
            }
        }
        D();
        return arrayList;
    }

    public Object m(MiniMxNRequestData miniMxNRequestData, kotlin.coroutines.d dVar) {
        return n(this, miniMxNRequestData, (ContinuationImpl) dVar);
    }

    public void o(in.swiggy.android.tejas.im.feature.k kVar, String str) {
        Variation variationV;
        InstamartProduct item;
        InstamartProduct item2;
        kVar.getClass();
        str.getClass();
        IMProductWithAnalytics iMProductWithAnalyticsA = this.f52626a.a();
        String productId = (iMProductWithAnalyticsA == null || (item2 = iMProductWithAnalyticsA.getItem()) == null) ? null : item2.getProductId();
        IMProductWithAnalytics iMProductWithAnalytics = this.L;
        String productId2 = (iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null) ? null : item.getProductId();
        B(new MiniMxNRequestData(in.swiggy.android.tejas.im.feature.k.a(kVar, null, (productId2 == null || !Intrinsics.e(productId, productId2) || !this.K || (variationV = v(kVar, iMProductWithAnalyticsA)) == null) ? null : variationV.getSpinId(), null, ModuleDescriptor.MODULE_VERSION), null, 2, null), true);
    }

    public List p(in.swiggy.android.tejas.im.feature.k kVar, boolean z) {
        String spinId;
        InstamartProduct item;
        InstamartProduct item2;
        ArrayList arrayList = new ArrayList();
        IMProductWithAnalytics iMProductWithAnalyticsC = C(this.f52626a.a());
        String productId = (iMProductWithAnalyticsC == null || (item2 = iMProductWithAnalyticsC.getItem()) == null) ? null : item2.getProductId();
        IMProductWithAnalytics iMProductWithAnalytics = this.L;
        if (!Intrinsics.e(productId, (iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null) ? null : item.getProductId())) {
            this.L = null;
            this.M = null;
            return null;
        }
        Variation variationV = v(kVar, iMProductWithAnalyticsC);
        in.swiggy.android.tejas.commons.feature.c cVar = (in.swiggy.android.tejas.commons.feature.c) ((variationV == null || iMProductWithAnalyticsC == null) ? null : new in.swiggy.android.dls.compose.filterchip.c(this, 23).invoke(variationV, iMProductWithAnalyticsC));
        this.L = (variationV == null || iMProductWithAnalyticsC == null) ? null : IMProductWithAnalytics.copy$default(iMProductWithAnalyticsC, InstamartProduct.copy$default(iMProductWithAnalyticsC.getItem(), null, null, null, null, z.c(variationV), null, null, false, false, false, null, null, null, null, null, null, null, 131055, null), null, null, null, null, false, 62, null);
        in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVarT = cVar != null ? t(cVar, null) : null;
        this.M = fVarT;
        if (fVarT != null) {
            arrayList.add(fVarT);
            this.K = true;
            if (z && variationV != null && (spinId = variationV.getSpinId()) != null) {
                try {
                    kotlin.k kVar2 = Result.b;
                    this.f52629e.h("multivariant_halfcard_fallback", p0.e(new Pair("spinId", spinId)));
                } catch (Throwable th) {
                    kotlin.k kVar3 = Result.b;
                    new Result.Failure(th);
                }
            }
            k kVarD = d();
            kVarD.getClass();
            kVarD.b(fVarT.f54698a);
        }
        IMProductWithAnalytics iMProductWithAnalytics2 = this.L;
        if (iMProductWithAnalytics2 != null) {
            List listC = z.c(iMProductWithAnalytics2);
            in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVar = this.M;
            ((in.swiggy.android.instamart_overlay_kit.minimxn.a) this.f52630f.v.getF87262a()).a(listC, fVar != null ? fVar.f54698a : null);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public List q() {
        return (List) this.T.getF87262a();
    }

    public HashMap r() {
        return (HashMap) this.P.getF87262a();
    }

    public in.swiggy.android.commonsui.view.decorations.d s() {
        return (in.swiggy.android.commonsui.view.decorations.d) this.Q.getF87262a();
    }

    public final in.swiggy.android.instamart_widgets.multivariant.viewmodel.f t(in.swiggy.android.tejas.commons.feature.c cVar, HeaderStyling headerStyling) {
        in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVarA;
        String quantitySecondaryDescription;
        InstamartProduct item;
        List<Variation> variations;
        Variation variation;
        IMProductWithAnalytics iMProductWithAnalyticsC = C(this.L);
        dagger.a aVar = this.f52637m;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) obj;
        Object obj2 = x().get();
        obj2.getClass();
        String strF = ((in.swiggy.android.instamart.repository.k) obj2).f(StoreType.PRIMARY);
        HashMap mapR = r();
        ArrayList arrayList = this.b;
        ObservableField observableField = this.N;
        in.swiggy.android.instamart_widgets_kit.multivariant.a aVar3 = new in.swiggy.android.instamart_widgets_kit.multivariant.a(iMProductWithAnalyticsC, false, arrayList, observableField, aVar2, this.f52627c, null, strF, mapR);
        dagger.a aVar4 = this.D;
        if (aVar4 == null) {
            Intrinsics.l("multiVariantViewModelFactory");
            throw null;
        }
        Object obj3 = aVar4.get();
        obj3.getClass();
        in.swiggy.android.instamart_widgets.multivariant.a aVar5 = (in.swiggy.android.instamart_widgets.multivariant.a) CollectionsKt.V((Iterable) obj3);
        if (aVar5 != null) {
            dagger.a aVar6 = this.A;
            if (aVar6 == null) {
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            }
            Object obj4 = aVar6.get();
            obj4.getClass();
            in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) obj4;
            boolean zE = Intrinsics.e(observableField.b, Boolean.TRUE);
            boolean z = this.J;
            dagger.a aVar7 = this.z;
            if (aVar7 == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            Object obj5 = aVar7.get();
            obj5.getClass();
            in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) obj5;
            Object obj6 = u().get();
            obj6.getClass();
            in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) obj6;
            MultivariantMiniMxNUseCase$getMultivariantViewModel$1 multivariantMiniMxNUseCase$getMultivariantViewModel$1 = new MultivariantMiniMxNUseCase$getMultivariantViewModel$1(2, this, m.class, "fetchMultiVariantSelectionData", "fetchMultiVariantSelectionData(Lin/swiggy/android/tejas/im/feature/PDPPostRequest;Ljava/lang/String;)V", 0);
            MultivariantMiniMxNUseCase$getMultivariantViewModel$2 multivariantMiniMxNUseCase$getMultivariantViewModel$2 = new MultivariantMiniMxNUseCase$getMultivariantViewModel$2(1, this, m.class, "showStaticImageHc", "showStaticImageHc(Lin/swiggy/android/tejas/commons/feature/PresentationInfo;)V", 0);
            boolean zBooleanValue = ((Boolean) this.R.getF87262a()).booleanValue();
            IMProductWithAnalytics iMProductWithAnalytics = this.L;
            if (iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null || (variations = item.getVariations()) == null || (variation = (Variation) CollectionsKt.W(0, variations)) == null || (quantitySecondaryDescription = variation.getQuantitySecondaryDescription()) == null) {
                quantitySecondaryDescription = "";
            }
            String str = quantitySecondaryDescription;
            in.swiggy.android.commonsui.view.decorations.d dVarS = s();
            Set set = this.t;
            if (set == null) {
                Intrinsics.l("colorVariantContainerViewModelFactory");
                throw null;
            }
            in.swiggy.android.instamart_widgets.colorvariant.c cVar2 = (in.swiggy.android.instamart_widgets.colorvariant.c) CollectionsKt.V(set);
            Set set2 = this.u;
            if (set2 == null) {
                Intrinsics.l("imageVariantContainerViewModelFactory");
                throw null;
            }
            in.swiggy.android.instamart_widgets.imagevariant.c cVar3 = (in.swiggy.android.instamart_widgets.imagevariant.c) CollectionsKt.V(set2);
            Set set3 = this.v;
            if (set3 == null) {
                Intrinsics.l("quantityVariantContainerViewModelFactory");
                throw null;
            }
            in.swiggy.android.instamart_widgets.quantityvariant.c cVar4 = (in.swiggy.android.instamart_widgets.quantityvariant.c) CollectionsKt.V(set3);
            Set set4 = this.w;
            if (set4 == null) {
                Intrinsics.l("sizeVariantContainerViewModelFactory");
                throw null;
            }
            fVarA = aVar5.a(cVar, aVar3, jVar, zE, z, iVar, kVar, multivariantMiniMxNUseCase$getMultivariantViewModel$1, multivariantMiniMxNUseCase$getMultivariantViewModel$2, zBooleanValue, str, headerStyling, dVarS, cVar2, cVar3, cVar4, (in.swiggy.android.instamart_widgets.sizevariant.c) CollectionsKt.V(set4));
        } else {
            fVarA = null;
        }
        if (fVarA != null) {
            return fVarA;
        }
        return null;
    }

    public final dagger.a u() {
        dagger.a aVar = this.r;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final Variation v(in.swiggy.android.tejas.im.feature.k kVar, IMProductWithAnalytics iMProductWithAnalytics) {
        ArrayList attributes;
        Object obj = null;
        if (iMProductWithAnalytics == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (kVar != null && (attributes = kVar.getAttributes()) != null) {
            Iterator it = attributes.iterator();
            while (it.hasNext()) {
                String value = ((in.swiggy.android.tejas.im.feature.a) it.next()).getValue();
                if (value != null && value.length() != 0) {
                    arrayList.add(value);
                }
            }
        }
        if (arrayList.isEmpty()) {
            for (Object obj2 : iMProductWithAnalytics.getItem().getVariations()) {
                if (Intrinsics.e(((Variation) obj2).getSpinId(), this.f52626a.e())) {
                    obj = obj2;
                    break;
                }
            }
            return (Variation) obj;
        }
        for (Object obj3 : iMProductWithAnalytics.getItem().getVariations()) {
            if (arrayList.contains(((Variation) obj3).getQuantityPrimaryDescription())) {
                obj = obj3;
                break;
            }
        }
        return (Variation) obj;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public k d() {
        return (k) this.V.getF87262a();
    }

    public final dagger.a x() {
        dagger.a aVar = this.n;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("storeIdRepository");
        throw null;
    }

    public void y(in.swiggy.android.tejas.g gVar) {
        gVar.getClass();
        ObservableArrayList observableArrayList = this.f52636l;
        observableArrayList.clear();
        boolean z = gVar.a() instanceof in.swiggy.android.tejas.commons.error.c;
        MiniMxNRequestData miniMxNRequestData = this.F;
        List listP = p(miniMxNRequestData != null ? miniMxNRequestData.getMultivariate() : null, z);
        if (listP != null) {
            observableArrayList.addAll(listP);
            this.f52634j.f(((in.swiggy.android.mvvm.services.k) u().get()).getString(in.swiggy.android.mxn.n.select_variant));
        } else {
            this.f52631g.d(gVar.a(), new in.swiggy.android.logging.error.a(this.f52626a.d(), "mReferrer", null), gVar.c());
            this.f52633i.f(true);
        }
    }

    public void z(in.swiggy.android.tejas.feature.listing.l lVar, boolean z, String str) {
        HomeConfig homeConfig;
        Object next;
        lVar.getClass();
        List listF = lVar.f();
        if (listF != null) {
            Iterator it = listF.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a));
            homeConfig = (HomeConfig) next;
        } else {
            homeConfig = null;
        }
        in.swiggy.android.tejas.feature.listing.splitcard.model.a aVar = homeConfig instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a ? (in.swiggy.android.tejas.feature.listing.splitcard.model.a) homeConfig : null;
        if (aVar != null) {
            this.f52634j.f(aVar.getTitle());
            this.f52635k.f(aVar.c());
        }
        ObservableArrayList observableArrayList = this.f52636l;
        observableArrayList.clear();
        observableArrayList.addAll(l(lVar.i(), this.F, lVar.h()));
    }
}
