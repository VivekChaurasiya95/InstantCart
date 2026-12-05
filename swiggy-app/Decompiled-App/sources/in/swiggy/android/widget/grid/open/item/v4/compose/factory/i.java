package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import androidx.camera.camera2.internal.f2;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.TrackableObservableBoolean;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.imCart.quantity.OpenItemIncrementEvent;
import in.swiggy.android.instamart.discovery.landing.compose.screen.f1;
import in.swiggy.android.instamart_base.product.Analytics;
import in.swiggy.android.instamart_base.product.CalloutInfo;
import in.swiggy.android.instamart_base.product.CalloutType;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.OfferCalloutType;
import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.s0;
import in.swiggy.android.widget.compose.kit.y1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.collections.z0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i extends in.swiggy.android.widget.compose.kit.o {
    public final d A;
    public final d B;
    public final kotlinx.coroutines.flow.e0 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMProductWithAnalytics f72523a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0 f72524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.q f72525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.concurrent.futures.q f72527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.helpers.d f72528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f72529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Variation f72530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f72531j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f72532k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f72533l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public s0 f72534m;
    public int n;
    public in.swiggy.android.widget.griddishfirst.view.di.a o;
    public boolean p;
    public androidx.camera.view.c q;
    public long r;
    public u1 s;
    public long t;
    public f2 u;
    public in.swiggy.android.widget.instamart.item.kit.interfaces.c v;
    public final q0 w;
    public final boolean x;
    public final Lazy y;
    public final g z;

    /* JADX WARN: Code duplicated, block: B:17:0x0091  */
    public i(c2 c2Var, IMProductWithAnalytics iMProductWithAnalytics, z zVar, c0 c0Var, in.swiggy.android.widget.compose.kit.q qVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        boolean z;
        this.f72523a = iMProductWithAnalytics;
        this.b = zVar;
        this.f72524c = c0Var;
        this.f72525d = qVar;
        this.f72526e = aVar;
        w1 w1VarD = kotlinx.coroutines.n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f72527f = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
        Object obj = c0Var.f72505e.get();
        obj.getClass();
        this.f72528g = (in.swiggy.android.widget.instamart.item.kit.helpers.d) obj;
        this.f72529h = kotlinx.coroutines.flow.i.a(c2Var);
        Variation variationB = zVar.b(iMProductWithAnalytics);
        if (variationB == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.f72530i = variationB;
        this.o = aVar2;
        this.r = Long.MIN_VALUE;
        this.t = Long.MIN_VALUE;
        this.w = kotlinx.coroutines.flow.i.a(Boolean.TRUE);
        int size = iMProductWithAnalytics.getItem().getVariations().size();
        int i2 = 0;
        int i3 = 1;
        if (size == 1) {
            Collection collectionValues = qVar.f69942a.f69926a.f69880e.values();
            if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                z = false;
            } else {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.e((String) it.next(), "VARIANT_INSTAMART_SPIN_COLLECTION_ITEM")) {
                        z = true;
                    }
                }
                z = false;
            }
        } else {
            z = false;
        }
        this.x = z;
        this.y = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new a(this, i3));
        q0 q0Var = this.f72529h;
        c2 c2VarV = v((c2) q0Var.getValue());
        q0Var.getClass();
        q0Var.l(null, c2VarV);
        this.z = new g(this);
        this.A = new d(this, i2);
        this.B = new d(this, i3);
        this.C = kotlinx.coroutines.flow.i.d(this.f72529h);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object g(i iVar, int i2, ContinuationImpl continuationImpl) {
        BaseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1 baseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1;
        kotlinx.coroutines.flow.a aVarF;
        if (continuationImpl instanceof BaseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1) {
            baseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1 = (BaseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1) continuationImpl;
            int i3 = baseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1.f72478d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                baseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1.f72478d = i3 - Integer.MIN_VALUE;
            } else {
                baseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1 = new BaseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1(iVar, continuationImpl);
            }
        } else {
            baseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1 = new BaseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1(iVar, continuationImpl);
        }
        Object obj = baseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = baseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1.f72478d;
        if (i4 != 0) {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = baseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1.f72476a;
        }
        kotlin.l.b(obj);
        do {
            if (in.swiggy.android.imCart.customisation.b.b.get() >= i2 && in.swiggy.android.imCart.customisation.b.f52159a.get() <= 0) {
                return Unit.f87273a;
            }
            aVarF = kotlinx.coroutines.flow.i.f(new BaseGridOpenItemV4ComposeViewModel$switchHalfCardDismissalEvents$1(2, null));
            baseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1.f72476a = i2;
            baseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1.f72478d = 1;
        } while (kotlinx.coroutines.flow.i.k(aVarF, baseGridOpenItemV4ComposeViewModel$awaitHalfCardsClear$1) != coroutineSingletons);
        return coroutineSingletons;
    }

    public static final boolean h(i iVar, String str, String str2) {
        IMProductWithAnalytics iMProductWithAnalytics = iVar.f72523a;
        if (Intrinsics.e(str, iMProductWithAnalytics.getItem().getProductId())) {
            return str2 == null || str2.equals(iMProductWithAnalytics.getItem().getUniqueItemId());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0132  */
    public static final void i(i iVar, in.swiggy.android.imCart.e0 e0Var) {
        in.swiggy.android.imCart.c0 c0Var;
        int i2;
        int i3;
        List<in.swiggy.android.imCart.data.l> list;
        int i4;
        int i5;
        List<in.swiggy.android.imCart.data.l> list2;
        Variation variation = iVar.f72530i;
        boolean z = true;
        if (Build.VERSION.SDK_INT < 29 || !Trace.isEnabled()) {
            c0Var = e0Var instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) e0Var : null;
            if (c0Var == null || (list = c0Var.f52017a.b) == null) {
                i2 = 0;
                i3 = 0;
            } else {
                i2 = 0;
                i3 = 0;
                for (in.swiggy.android.imCart.data.l lVar : list) {
                    boolean zY = iVar.y(lVar);
                    Variation variation2 = lVar.f52274c;
                    int i6 = lVar.b;
                    if (zY) {
                        i2 += i6;
                        if (Intrinsics.e(variation2.getItemId(), variation.getItemId()) || Intrinsics.e(variation2.getSpinId(), variation.getSpinId())) {
                            i3 += i6;
                        }
                    }
                }
            }
            if (variation.getPrice().getFlashSalePrice() != null) {
                int i7 = iVar.n;
                FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
                boolean z2 = flashSalePrice != null && i7 <= flashSalePrice.getRedemptionUnits();
                FlashSalePrice flashSalePrice2 = variation.getPrice().getFlashSalePrice();
                z = z2 != (flashSalePrice2 != null && i3 <= flashSalePrice2.getRedemptionUnits());
            }
            iVar.n = i3;
            if (z) {
                iVar.D();
            }
            iVar.I(i2);
            return;
        }
        Trace.beginSection("OICV4VM.updateCartState");
        try {
            c0Var = e0Var instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) e0Var : null;
            if (c0Var == null || (list2 = c0Var.f52017a.b) == null) {
                i4 = 0;
                i5 = 0;
            } else {
                i4 = 0;
                i5 = 0;
                for (in.swiggy.android.imCart.data.l lVar2 : list2) {
                    boolean zY2 = iVar.y(lVar2);
                    Variation variation3 = lVar2.f52274c;
                    int i8 = lVar2.b;
                    if (zY2) {
                        i5 += i8;
                        if (Intrinsics.e(variation3.getItemId(), variation.getItemId()) || Intrinsics.e(variation3.getSpinId(), variation.getSpinId())) {
                            i4 += i8;
                        }
                    }
                }
            }
            if (variation.getPrice().getFlashSalePrice() != null) {
                int i9 = iVar.n;
                FlashSalePrice flashSalePrice3 = variation.getPrice().getFlashSalePrice();
                boolean z3 = flashSalePrice3 != null && i9 <= flashSalePrice3.getRedemptionUnits();
                FlashSalePrice flashSalePrice4 = variation.getPrice().getFlashSalePrice();
                if (z3 == (flashSalePrice4 != null && i4 <= flashSalePrice4.getRedemptionUnits())) {
                    z = false;
                }
            } else {
                z = false;
            }
            iVar.n = i4;
            if (z) {
                iVar.D();
            }
            iVar.I(i5);
        } finally {
            Trace.endSection();
        }
    }

    public static final void o(i iVar, boolean z) {
        q0 q0Var = iVar.f72529h;
        if (Build.VERSION.SDK_INT < 29 || !Trace.isEnabled()) {
            if (iVar.p != z) {
                iVar.p = z;
                if (((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) q0Var.getValue()).e().f72727k != null) {
                    iVar.D();
                    return;
                }
                return;
            }
            return;
        }
        Trace.beginSection("OICV4VM.updateMaxSaverState");
        try {
            if (iVar.p != z) {
                iVar.p = z;
                if (((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) q0Var.getValue()).e().f72727k != null) {
                    iVar.D();
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void p(i iVar, String str, boolean z) {
        q0 q0Var = iVar.f72529h;
        if (Build.VERSION.SDK_INT < 29 || !Trace.isEnabled()) {
            c2 c2Var = (c2) q0Var.getValue();
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0 d0Var = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) c2Var;
            String itemId = d0Var.getItemId();
            if (itemId == null) {
                itemId = c2Var.k();
            }
            if (!Intrinsics.e(itemId, str) || d0Var.g().f72677f == z) {
                return;
            }
            q0Var.l(null, d0Var.c(in.swiggy.android.widget.grid.open.item.v4.compose.kit.o.a(d0Var.g(), 0, 0L, null, z, 63)));
            return;
        }
        Trace.beginSection("OICV4VM.updateSwitchTooltipVisibility");
        try {
            c2 c2Var2 = (c2) q0Var.getValue();
            String itemId2 = ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) c2Var2).getItemId();
            if (itemId2 == null) {
                itemId2 = c2Var2.k();
            }
            if (Intrinsics.e(itemId2, str) && ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) c2Var2).g().f72677f != z) {
                c2 c2VarC = ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) c2Var2).c(in.swiggy.android.widget.grid.open.item.v4.compose.kit.o.a(((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) c2Var2).g(), 0, 0L, null, z, 63));
                q0Var.getClass();
                q0Var.l(null, c2VarC);
            }
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    public final void A() {
        boolean z;
        PrebookInfo prebookInfo;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.r;
        if (j2 == Long.MIN_VALUE || jElapsedRealtime - j2 >= 500) {
            this.r = jElapsedRealtime;
            c0 c0Var = this.f72524c;
            b2 b2Var = c0Var.f72503c;
            IMProductWithAnalytics iMProductWithAnalytics = this.f72523a;
            Pair pair = new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics);
            Boolean bool = (Boolean) this.y.getF87262a();
            bool.booleanValue();
            Pair pair2 = new Pair("INSTAMART_SHOW_CROSS_SELL", bool);
            if (((Boolean) c0Var.o.getF87262a()).booleanValue()) {
                Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
                z = true;
                if (variation != null && (prebookInfo = variation.getPrebookInfo()) != null && prebookInfo.getShowHalfCard()) {
                    z = false;
                }
            } else {
                z = false;
            }
            HashMap mapE = p0.e(pair, pair2, new Pair("INSTAMART_SHOW_MULTI_VARIANT_HC", Boolean.valueOf(z)));
            BusinessLine businessLine = BusinessLine.Instamart;
            ArrayList arrayListC = C();
            LinkedHashMap linkedHashMapT = t();
            AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
            String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            businessLine.getClass();
            HashMap map = new HashMap();
            map.putAll(linkedHashMapT);
            if (screenName != null) {
                map.put("screenName", screenName);
            }
            ArrayList arrayList = new ArrayList();
            if (arrayListC != null) {
                arrayList.addAll(arrayListC);
            }
            n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
            map.remove("storeId");
            arrayList.add(map);
            b2Var.f69854a.a(new h1("OPEN_VARIANT_SELECTION", null, mapE, arrayList, new HashMap(this.f72525d.f69943c), null, null, null, 226));
        }
    }

    public final ArrayList C() {
        return (ArrayList) this.f72525d.f69942a.f69926a.f69882g.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D() {
        in.swiggy.android.widget.compose.kit.m mVar = this.f72525d.f69942a;
        int i2 = Build.VERSION.SDK_INT;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar = this.f72526e;
        IMProductWithAnalytics iMProductWithAnalytics = this.f72523a;
        z zVar = this.b;
        in.swiggy.android.widget.instamart.item.kit.helpers.d dVar = this.f72528g;
        q0 q0Var = this.f72529h;
        if (i2 >= 29 && Trace.isEnabled()) {
            Trace.beginSection("OICV4VM.remapItem");
            try {
                Object obj = (c2) q0Var.getValue();
                in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = this.o;
                RequestContextMetadata contextMetadata = mVar.b.getContextMetadata();
                c2 c2VarA = zVar.a(iMProductWithAnalytics, aVar, aVar2, contextMetadata != null ? contextMetadata.getRequestId() : null, this.n, this.p, mVar.f69926a.v);
                if (c2VarA != 0) {
                    in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0 d0Var = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) v(c2VarA)).c(in.swiggy.android.widget.grid.open.item.v4.compose.kit.o.a(((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) c2VarA).g(), ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj).g().f72673a, ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj).g().f72675d, ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj).g().f72676e, ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj).g().f72677f, 14));
                    in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVarH = ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) c2VarA).h();
                    boolean z = ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj).h().f72684a;
                    boolean z2 = dVar.b.b;
                    qVarH.getClass();
                    c2 c2VarB = d0Var.b(new in.swiggy.android.widget.grid.open.item.v4.compose.kit.q(z, z2));
                    q0Var.getClass();
                    q0Var.l(null, c2VarB);
                }
                return;
            } finally {
                Trace.endSection();
            }
        }
        Object obj2 = (c2) q0Var.getValue();
        in.swiggy.android.widget.griddishfirst.view.di.a aVar3 = this.o;
        RequestContextMetadata contextMetadata2 = mVar.b.getContextMetadata();
        c2 c2VarA2 = zVar.a(iMProductWithAnalytics, aVar, aVar3, contextMetadata2 != null ? contextMetadata2.getRequestId() : null, this.n, this.p, mVar.f69926a.v);
        if (c2VarA2 == 0) {
            return;
        }
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0 d0Var2 = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) v(c2VarA2);
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0 d0Var3 = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) c2VarA2;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0 d0Var4 = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj2;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0 d0Var5 = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) d0Var2.c(in.swiggy.android.widget.grid.open.item.v4.compose.kit.o.a(d0Var3.g(), d0Var4.g().f72673a, d0Var4.g().f72675d, d0Var4.g().f72676e, d0Var4.g().f72677f, 14));
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVarH2 = d0Var3.h();
        boolean z3 = d0Var4.h().f72684a;
        boolean z4 = dVar.b.b;
        qVarH2.getClass();
        c2 c2VarB2 = d0Var5.b(new in.swiggy.android.widget.grid.open.item.v4.compose.kit.q(z3, z4));
        q0Var.getClass();
        q0Var.l(null, c2VarB2);
    }

    public final String F() {
        String screenName;
        AnalyticsData analyticsData = this.f72523a.getAnalyticsData();
        if (analyticsData != null && (screenName = analyticsData.getScreenName()) != null) {
            if (StringsKt.T(screenName)) {
                screenName = null;
            }
            if (screenName != null) {
                return screenName;
            }
        }
        return this.f72524c.f72507g;
    }

    public final void G(EventType eventType, String str) {
        IMProductWithAnalytics iMProductWithAnalytics = this.f72523a;
        AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
        if (analyticsData == null) {
            return;
        }
        String impressionObjectName = analyticsData.getImpressionObjectName();
        String clickObjectName = analyticsData.getClickObjectName();
        String context = analyticsData.getContext();
        eventType.getClass();
        int i2 = l.f72551a[eventType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                impressionObjectName = eventType.getObjName();
                if (context != null && StringsKt.K(context, "adTrackingId", false) && eventType != EventType.CLICK_DEC) {
                    impressionObjectName = androidx.camera.camera2.internal.l.o(impressionObjectName, "-ad");
                }
            } else {
                impressionObjectName = clickObjectName;
            }
        }
        if (impressionObjectName == null || StringsKt.T(impressionObjectName)) {
            impressionObjectName = null;
        }
        String str2 = impressionObjectName == null ? "-" : impressionObjectName;
        LinkedHashMap linkedHashMap = new LinkedHashMap(t());
        c0 c0Var = this.f72524c;
        if (str != null) {
            String strG = c0Var.f72506f.f74363a.g(str);
            linkedHashMap.put("storeId", str);
            if (strG == null) {
                strG = "-";
            }
            if (!strG.equals("-") || !linkedHashMap.containsKey("storeIDflag")) {
                linkedHashMap.put("storeIDflag", strG);
            }
        }
        String strValueOf = (String) linkedHashMap.get("vposw");
        if (strValueOf == null) {
            strValueOf = String.valueOf(this.f72525d.b + 1);
        }
        String str3 = strValueOf;
        in.swiggy.android.analytics.interfaces.a aVar = c0Var.f72504d;
        String screenName = analyticsData.getScreenName();
        if (StringsKt.T(screenName)) {
            screenName = F();
        }
        String str4 = screenName;
        String value = analyticsData.getValue();
        if (value == null) {
            value = iMProductWithAnalytics.getItem().getProductId();
        }
        in.swiggy.android.analytics.gtm.c cVarI = aVar.i(str4, str2, value, str3, analyticsData.getContext(), linkedHashMap);
        EventType eventType2 = EventType.IMPRESSION;
        in.swiggy.android.analytics.interfaces.a aVar2 = c0Var.f72504d;
        if (eventType == eventType2) {
            aVar2.a(cVarI);
        } else {
            aVar2.d(cVarI);
        }
    }

    public final void H(Boolean bool, boolean z) {
        int i2 = Build.VERSION.SDK_INT;
        q0 q0Var = this.f72529h;
        if (i2 < 29 || !Trace.isEnabled()) {
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0 d0Var = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) ((c2) q0Var.getValue());
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVarH = d0Var.h();
            boolean zBooleanValue = bool != null ? bool.booleanValue() : d0Var.h().f72684a;
            qVarH.getClass();
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.q(zBooleanValue, z);
            if (qVar.equals(d0Var.h())) {
                return;
            }
            c2 c2VarB = d0Var.b(qVar);
            q0Var.getClass();
            q0Var.l(null, c2VarB);
            return;
        }
        Trace.beginSection("OICV4VM.updateFavourite");
        try {
            Object obj = (c2) q0Var.getValue();
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVarH2 = ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj).h();
            boolean zBooleanValue2 = bool != null ? bool.booleanValue() : ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj).h().f72684a;
            qVarH2.getClass();
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar2 = new in.swiggy.android.widget.grid.open.item.v4.compose.kit.q(zBooleanValue2, z);
            if (!qVar2.equals(((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj).h())) {
                c2 c2VarB2 = ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj).b(qVar2);
                q0Var.getClass();
                q0Var.l(null, c2VarB2);
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void I(int i2) {
        int i3 = Build.VERSION.SDK_INT;
        q0 q0Var = this.f72529h;
        if (i3 < 29 || !Trace.isEnabled()) {
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0 d0Var = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) ((c2) q0Var.getValue());
            if (d0Var.g().f72673a != i2) {
                c2 c2VarC = d0Var.c(in.swiggy.android.widget.grid.open.item.v4.compose.kit.o.a(d0Var.g(), i2, 0L, null, false, 126));
                q0Var.getClass();
                q0Var.l(null, c2VarC);
                return;
            }
            return;
        }
        Trace.beginSection("OICV4VM.updateQuantity");
        try {
            Object obj = (c2) q0Var.getValue();
            if (((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj).g().f72673a != i2) {
                c2 c2VarC2 = ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj).c(in.swiggy.android.widget.grid.open.item.v4.compose.kit.o.a(((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) obj).g(), i2, 0L, null, false, 126));
                q0Var.getClass();
                q0Var.l(null, c2VarC2);
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void a() {
        if (this.f72532k) {
            return;
        }
        this.f72532k = true;
        in.swiggy.android.widget.instamart.item.kit.helpers.d dVar = this.f72528g;
        dVar.b.y3(this.A);
        dVar.f74389c.y3(this.B);
        dVar.f();
        androidx.camera.view.c cVar = this.q;
        if (cVar != null) {
            g gVar = this.z;
            gVar.getClass();
            LinkedHashSet linkedHashSet = (LinkedHashSet) cVar.f1977c;
            linkedHashSet.remove(gVar);
            if (linkedHashSet.isEmpty() && !cVar.f1976a) {
                cVar.f1976a = true;
                u1 u1Var = (u1) cVar.f1979e;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                u1 u1Var2 = (u1) cVar.f1980f;
                if (u1Var2 != null) {
                    u1Var2.e(null);
                }
                kotlinx.coroutines.n.h((androidx.concurrent.futures.q) cVar.f1978d, null);
            }
        }
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar2 = this.v;
        if (cVar2 != null) {
            cVar2.a();
        }
        this.v = null;
        u1 u1Var3 = this.s;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        f2 f2Var = this.u;
        if (f2Var != null) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) f2Var.f1069d;
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                ((y) it.next()).d();
            }
            linkedHashMap.clear();
            ((LinkedHashSet) f2Var.f1070e).clear();
        }
        kotlinx.coroutines.n.h(this.f72527f, null);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final kotlinx.coroutines.flow.p0 b() {
        return this.C;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019b A[PHI: r2
  0x019b: PHI (r2v45 java.lang.Integer) = (r2v27 java.lang.Integer), (r2v30 java.lang.Integer), (r2v33 java.lang.Integer) binds: [B:99:0x0199, B:121:0x01ed, B:137:0x0228] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:240:0x048c  */
    /* JADX WARN: Code duplicated, block: B:242:0x0493  */
    /* JADX WARN: Code duplicated, block: B:244:0x0499  */
    /* JADX WARN: Code duplicated, block: B:245:0x049c  */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        Object dVar;
        OpenItemIncrementEvent openItemIncrementEvent;
        PrebookInfo prebookInfo;
        in.swiggy.android.imCart.quantity.a aVar;
        OfferCallout offerCallout;
        boolean zA;
        int i2;
        int iIntValue;
        c0 c0Var = this.f72524c;
        b2 b2Var = c0Var.f72503c;
        bVar.getClass();
        if (this.f72532k) {
            return;
        }
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.i iVar = bVar instanceof in.swiggy.android.widget.grid.open.item.v4.compose.kit.i ? (in.swiggy.android.widget.grid.open.item.v4.compose.kit.i) bVar : null;
        if (iVar == null) {
            return;
        }
        boolean zEquals = iVar.equals(in.swiggy.android.widget.grid.open.item.v4.compose.kit.a.f72618a);
        in.swiggy.android.imCart.quantity.c cVar = in.swiggy.android.imCart.quantity.c.f52441a;
        boolean z = this.x;
        Variation variation = this.f72530i;
        IMProductWithAnalytics iMProductWithAnalytics = this.f72523a;
        if (zEquals || iVar.equals(in.swiggy.android.widget.grid.open.item.v4.compose.kit.g.f72637a)) {
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0 d0Var = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) ((c2) this.f72529h.getValue());
            if (d0Var.g().b) {
                InstamartProduct item = iMProductWithAnalytics.getItem();
                List<in.swiggy.android.imCart.data.l> listS = s();
                ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
                boolean z2 = d0Var.a() > 1;
                boolean zBooleanValue = ((Boolean) c0Var.o.getF87262a()).booleanValue();
                boolean zBooleanValue2 = ((Boolean) c0Var.p.getF87262a()).booleanValue();
                boolean zBooleanValue3 = ((Boolean) this.y.getF87262a()).booleanValue();
                item.getClass();
                listS.getClass();
                itemType.getClass();
                Variation variation2 = (Variation) CollectionsKt.firstOrNull(item.getVariations());
                if (variation2 == null) {
                    dVar = cVar;
                } else {
                    String productId = item.getProductId();
                    int i3 = 0;
                    for (in.swiggy.android.imCart.data.l lVar : listS) {
                        i3 += ((z ? Intrinsics.e(lVar.f52274c.getItemId(), variation2.getItemId()) || Intrinsics.e(lVar.f52274c.getSpinId(), variation2.getSpinId()) : Intrinsics.e(lVar.f52273a, productId)) && in.swiggy.android.dovoucher.di.a.x(lVar, itemType)) ? lVar.b : 0;
                    }
                    if (z) {
                        if (i3 == 0) {
                            openItemIncrementEvent = OpenItemIncrementEvent.ADD;
                        } else {
                            openItemIncrementEvent = OpenItemIncrementEvent.INCREMENT;
                        }
                        dVar = new in.swiggy.android.imCart.quantity.d(new in.swiggy.android.imCart.quantity.a(variation2, openItemIncrementEvent, zBooleanValue3));
                    } else {
                        List<Variation> variations = item.getVariations();
                        if (!variations.isEmpty() && ((z2 && zBooleanValue) || variations.size() > 1 || ((prebookInfo = ((Variation) CollectionsKt.U(variations)).getPrebookInfo()) != null && prebookInfo.getShowHalfCard()))) {
                            if (variation == null) {
                                aVar = null;
                            } else {
                                Variation variation3 = zBooleanValue && zBooleanValue2 ? variation : null;
                                if (variation3 != null) {
                                    aVar = new in.swiggy.android.imCart.quantity.a(variation3, i3 == 0 ? OpenItemIncrementEvent.ADD_VARIANT_SELECTOR : OpenItemIncrementEvent.INCREMENT, zBooleanValue3);
                                } else {
                                    aVar = null;
                                }
                            }
                            dVar = new in.swiggy.android.imCart.quantity.e(aVar);
                        } else {
                            if (i3 == 0) {
                                openItemIncrementEvent = OpenItemIncrementEvent.ADD;
                            } else {
                                openItemIncrementEvent = OpenItemIncrementEvent.INCREMENT;
                            }
                            dVar = new in.swiggy.android.imCart.quantity.d(new in.swiggy.android.imCart.quantity.a(variation2, openItemIncrementEvent, zBooleanValue3));
                        }
                    }
                }
                if (dVar instanceof in.swiggy.android.imCart.quantity.d) {
                    x(((in.swiggy.android.imCart.quantity.d) dVar).f52442a, false);
                    return;
                }
                if (!(dVar instanceof in.swiggy.android.imCart.quantity.e)) {
                    if (dVar.equals(cVar) || (dVar instanceof in.swiggy.android.imCart.quantity.b)) {
                        return;
                    }
                    androidx.work.impl.model.p.j();
                    return;
                }
                G(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, variation.getStoreId());
                A();
                in.swiggy.android.imCart.quantity.a aVar2 = ((in.swiggy.android.imCart.quantity.e) dVar).f52443a;
                if (aVar2 != null) {
                    x(aVar2, true);
                    return;
                }
                return;
            }
            return;
        }
        if (iVar.equals(in.swiggy.android.widget.grid.open.item.v4.compose.kit.d.f72634a)) {
            in.swiggy.android.imCart.quantity.f fVarH = in.swiggy.android.dovoucher.di.a.h(iMProductWithAnalytics.getItem(), s(), z, ItemType.SPIN_COLLECTION_ITEM);
            if (fVarH instanceof in.swiggy.android.imCart.quantity.b) {
                EventType eventType = EventType.CLICK_DEC;
                in.swiggy.android.imCart.data.l lVar2 = ((in.swiggy.android.imCart.quantity.b) fVarH).f52440a;
                String str = lVar2.f52276e;
                Variation variation4 = lVar2.f52274c;
                G(eventType, str);
                c0Var.n.o(new in.swiggy.android.imCart.operations.e(iMProductWithAnalytics.getItem().getProductId(), variation4.getItemId(), 0, 8, variation4.getSpinId(), iMProductWithAnalytics.getItem().getUniqueItemId()));
                return;
            }
            if (fVarH instanceof in.swiggy.android.imCart.quantity.e) {
                G(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, variation.getStoreId());
                A();
                return;
            } else {
                if (fVarH.equals(cVar) || (fVarH instanceof in.swiggy.android.imCart.quantity.d)) {
                    return;
                }
                androidx.work.impl.model.p.j();
                return;
            }
        }
        boolean zEquals2 = iVar.equals(in.swiggy.android.widget.grid.open.item.v4.compose.kit.f.f72636a);
        in.swiggy.android.widget.instamart.item.kit.helpers.d dVar2 = this.f72528g;
        if (zEquals2) {
            Function0 function0 = dVar2.c().f84234a.b;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (!iVar.equals(in.swiggy.android.widget.grid.open.item.v4.compose.kit.b.f72626a)) {
            if (iVar.equals(in.swiggy.android.widget.grid.open.item.v4.compose.kit.c.f72630a)) {
                b2Var.f69854a.a(new h1("deeplink", "swiggy://stores/instamart/cart", null, C(), null, null, null, null, 244));
                return;
            }
            if (iVar instanceof in.swiggy.android.widget.grid.open.item.v4.compose.kit.e) {
                String str2 = ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.e) iVar).f72635a;
                b2Var.f69854a.a(new h1(StringsKt.K(str2, Labels.Android.WEBVIEW, false) ? "OPEN_WEB_VIEW_HALF_CARD" : "deeplink", str2, p0.e(new Pair("IS_DYNAMIC_HEIGHT", Boolean.TRUE)), C(), null, null, null, null, 240));
                return;
            } else {
                if (!iVar.equals(in.swiggy.android.widget.grid.open.item.v4.compose.kit.h.f72638a)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                List<OfferCallout> offerCallout2 = variation.getOfferCallout();
                if (offerCallout2 == null || (offerCallout = (OfferCallout) CollectionsKt.firstOrNull(offerCallout2)) == null) {
                    return;
                }
                Cta cta = offerCallout.getCta();
                z(offerCallout, cta != null ? cta.getLink() : null);
                return;
            }
        }
        SharedPreferences sharedPreferences = c0Var.f72509i;
        sharedPreferences.getClass();
        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
        }
        in.swiggy.android.instamart.utils.e eVar = in.swiggy.android.instamart.utils.b.f54186a;
        in.swiggy.dls.componentkit.tabs.b bVar2 = eVar != null ? (in.swiggy.dls.componentkit.tabs.b) eVar.f54190c.getF87262a() : null;
        if (bVar2 != null) {
            zA = bVar2.a();
        } else {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - in.swiggy.android.instamart_widgets.di.a.f54522a < 1500) {
                zA = true;
            } else {
                in.swiggy.android.instamart_widgets.di.a.f54522a = jElapsedRealtime;
                zA = false;
            }
        }
        if (zA) {
            return;
        }
        iMProductWithAnalytics.setVariantsWishlistMap(dVar2.a().n);
        in.swiggy.android.widget.compose.kit.q qVar = this.f72525d;
        in.swiggy.android.widget.compose.kit.m mVar = qVar.f69942a;
        GridWidgetItem widgetItem = mVar.b.getData().getWidgetItem();
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar3 = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
        List items = aVar3 != null ? aVar3.getItems() : null;
        if (items == null) {
            items = EmptyList.f87280a;
        }
        if (!Intrinsics.e(mVar.f69926a.f69883h, "im_cross_sell_transient") || items.isEmpty()) {
            List list = mVar.f69928d;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof IMProductWithAnalytics) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                items = arrayList;
            }
            items = items;
        }
        Iterator it = items.iterator();
        int i4 = 0;
        while (true) {
            i2 = -1;
            if (!it.hasNext()) {
                i4 = -1;
                break;
            } else if (((IMProductWithAnalytics) it.next()) == iMProductWithAnalytics) {
                break;
            } else {
                i4++;
            }
        }
        Integer numValueOf = Integer.valueOf(i4);
        if (!(i4 >= 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            Iterator it2 = items.iterator();
            int i5 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i5 = -1;
                    break;
                } else if (Intrinsics.e(((IMProductWithAnalytics) it2.next()).getItem().getUniqueItemId(), iMProductWithAnalytics.getItem().getUniqueItemId()) && !StringsKt.T(iMProductWithAnalytics.getItem().getUniqueItemId())) {
                    break;
                } else {
                    i5++;
                }
            }
            numValueOf = Integer.valueOf(i5);
            if (!(i5 >= 0)) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                Iterator it3 = items.iterator();
                int i6 = 0;
                while (it3.hasNext()) {
                    if (Intrinsics.e(((IMProductWithAnalytics) it3.next()).getItem().getProductId(), iMProductWithAnalytics.getItem().getProductId())) {
                        i2 = i6;
                        break;
                    }
                    i6++;
                }
                numValueOf = Integer.valueOf(i2);
                if (!(i2 >= 0)) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = qVar.b;
                }
            }
        }
        if (Log.isLoggable("ComposeOICV4Pdp", 3)) {
            String productId2 = iMProductWithAnalytics.getItem().getProductId();
            int size = items.size();
            s0 s0Var = this.f72534m;
            StringBuilder sbR = androidx.activity.a.r(iIntValue, "click product=", productId2, " position=", " products=");
            sbR.append(size);
            sbR.append(" bounds=");
            sbR.append(s0Var);
            LogInstrumentation.d("ComposeOICV4Pdp", sbR.toString());
        }
        G(EventType.CLICK, null);
        HashMap map = new HashMap();
        map.put("INSTAMART_PRODUCT", iMProductWithAnalytics);
        map.put("INSTAMART_PRODUCT_POSITION", Integer.valueOf(iIntValue));
        map.put("compose_pdp_products", new ArrayList(items));
        map.put("INSTAMART_EXTRA_ANALYTICS_DATA", new HashMap(qVar.f69943c));
        s0 s0Var2 = this.f72534m;
        if (s0Var2 != null) {
            map.put("compose_shared_view_bounds", s0Var2);
        }
        BusinessLine businessLine = BusinessLine.Instamart;
        ArrayList arrayListC = C();
        LinkedHashMap linkedHashMapT = t();
        AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        businessLine.getClass();
        HashMap map2 = new HashMap();
        map2.putAll(linkedHashMapT);
        if (screenName != null) {
            map2.put("screenName", screenName);
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayListC != null) {
            arrayList2.addAll(arrayListC);
        }
        n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map2);
        map2.remove("storeId");
        arrayList2.add(map2);
        b2Var.f69854a.a(new h1("IM_PDP_V2", null, map, arrayList2, null, null, null, null, 242));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void d(in.swiggy.android.widget.compose.kit.w wVar) {
        wVar.getClass();
        b2 b2Var = this.f72524c.f72503c;
        b2Var.f69854a.a(new y1((c2) this.f72529h.getValue(), wVar));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void e(s0 s0Var) {
        s0Var.getClass();
        this.f72534m = s0Var;
        f1 f1Var = this.f72525d.f69942a.f69926a.u;
        if (f1Var != null) {
            f1Var.f53689d.put(this.f72523a, s0Var);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        if (this.f72531j || this.f72532k) {
            return;
        }
        this.f72531j = true;
        InstamartProduct item = this.f72523a.getItem();
        String strF = F();
        Integer numValueOf = Integer.valueOf(this.f72525d.b);
        in.swiggy.android.widget.instamart.item.kit.helpers.d dVar = this.f72528g;
        dVar.d(item, strF, numValueOf);
        TrackableObservableBoolean trackableObservableBoolean = dVar.b;
        dVar.g(this.f72530i, null);
        trackableObservableBoolean.z(this.A);
        dVar.f74389c.z(this.B);
        H(Boolean.valueOf(dVar.c().b), trackableObservableBoolean.b);
        androidx.camera.view.c cVar = this.q;
        androidx.concurrent.futures.q qVar = this.f72527f;
        if (cVar != null) {
            in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) cVar.b;
            LinkedHashSet linkedHashSet = (LinkedHashSet) cVar.f1977c;
            g gVar = this.z;
            gVar.getClass();
            i iVar = gVar.f72520a;
            if (!cVar.f1976a && linkedHashSet.add(gVar)) {
                in.swiggy.android.imCart.e0 e0Var = (in.swiggy.android.imCart.e0) yVar.F().getValue();
                e0Var.getClass();
                i(iVar, e0Var);
                o(iVar, ((Boolean) yVar.h().getValue()).booleanValue());
                if (linkedHashSet.size() == 1) {
                    androidx.concurrent.futures.q qVar2 = (androidx.concurrent.futures.q) cVar.f1978d;
                    cVar.f1979e = kotlinx.coroutines.n.w(qVar2, null, null, new OpenItemV4SectionStateCoordinator$startCollecting$1(cVar, null), 3);
                    cVar.f1980f = kotlinx.coroutines.n.w(qVar2, null, null, new OpenItemV4SectionStateCoordinator$startCollecting$2(cVar, null), 3);
                }
            }
        } else {
            kotlinx.coroutines.n.w(qVar, null, null, new BaseGridOpenItemV4ComposeViewModel$init$1(this, null), 3);
            kotlinx.coroutines.n.w(qVar, null, null, new BaseGridOpenItemV4ComposeViewModel$init$2(this, null), 3);
        }
        kotlinx.coroutines.n.w(qVar, null, null, new BaseGridOpenItemV4ComposeViewModel$init$3(this, null), 3);
        kotlinx.coroutines.n.w(qVar, null, null, new BaseGridOpenItemV4ComposeViewModel$init$4(this, null), 3);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        if (this.f72533l) {
            return;
        }
        this.f72533l = true;
        G(EventType.IMPRESSION, null);
    }

    public final List s() {
        Object value = this.f72524c.f72502a.F().getValue();
        in.swiggy.android.imCart.c0 c0Var = value instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) value : null;
        List list = c0Var != null ? c0Var.f52017a.b : null;
        return list == null ? EmptyList.f87280a : list;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:101:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x0165  */
    /* JADX WARN: Code duplicated, block: B:97:0x01be  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c1 A[DONT_INVERT] */
    /* JADX WARN: Multi-variable type inference failed */
    public final LinkedHashMap t() {
        Object[] objArr;
        String unitLevelPrice;
        Price price;
        Price price2;
        MaxSaverPrice maxSaverPrice;
        Price price3;
        FlashSalePrice flashSalePrice;
        SalePrice salePrice;
        Map<String, String> extraData;
        String str;
        String str2;
        Map<String, String> extraData2;
        in.swiggy.android.widget.compose.kit.q qVar = this.f72525d;
        Map map = qVar.f69943c;
        in.swiggy.android.widget.compose.kit.m mVar = qVar.f69942a;
        MapBuilder mapBuilder = new MapBuilder();
        IMProductWithAnalytics iMProductWithAnalytics = this.f72523a;
        AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
        if (analyticsData != null && (extraData2 = analyticsData.getExtraData()) != null) {
            mapBuilder.putAll(extraData2);
        }
        mapBuilder.putAll(map);
        LinkedHashMap linkedHashMap = new LinkedHashMap(mapBuilder.b());
        GridLayout layout = mVar.b.getData().getLayout();
        Collection collectionValues = mVar.f69926a.f69880e.values();
        int i2 = qVar.b;
        int rows = layout.getRows();
        int columns = layout.getColumns();
        GridItemOrdering itemOrdering = layout.getItemOrdering();
        Collection collection = collectionValues;
        boolean z = false;
        Object[] objArr2 = 0;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            objArr = false;
        } else {
            Iterator it = collection.iterator();
            while (true) {
                if (it.hasNext()) {
                    String str3 = (String) it.next();
                    if (Intrinsics.e(str3, "VARIANT_INSTAMART_SEARCH") || Intrinsics.e(str3, "VARIANT_SPLIT_CARD_ITEM") || Intrinsics.e(str3, "VARIANT_INSTAMART_COLLECTION")) {
                        objArr = true;
                    }
                } else {
                    objArr = false;
                }
            }
        }
        int i3 = mVar.f69926a.b;
        a aVar = new a(this, objArr2 == true ? 1 : 0);
        if (objArr == true) {
            in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap, null, BusinessLine.Instamart, i2, i3, rows, columns, aVar);
        } else {
            BusinessLine businessLine = BusinessLine.Instamart;
            if (itemOrdering == null) {
                itemOrdering = GridItemOrdering.COLUMN_WISE;
            }
            GridItemOrdering gridItemOrdering = itemOrdering;
            businessLine.getClass();
            gridItemOrdering.getClass();
            in.swiggy.android.dovoucher.di.a.C(linkedHashMap, null, businessLine, i2, columns, rows, gridItemOrdering, aVar);
        }
        if (map != null && (str = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS)) != null && (str2 = (String) map.get("vposw")) != null) {
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, str);
            linkedHashMap.put("vposw", str2);
        }
        c0 c0Var = this.f72524c;
        AnalyticsData analyticsDataA = c0Var.f72506f.a(iMProductWithAnalytics, null);
        if (analyticsDataA != null && (extraData = analyticsDataA.getExtraData()) != null) {
            String str4 = extraData.get("oos-flag");
            if (str4 != null) {
                linkedHashMap.put("oos-flag", str4);
            }
            String str5 = extraData.get("storeIDflag");
            if (str5 != null) {
                linkedHashMap.put("storeIDflag", str5);
            }
            String str6 = extraData.get("sla");
            if (str6 != null) {
                linkedHashMap.put("sla", str6);
            }
        }
        com.google.android.play.core.splitinstall.l.h(linkedHashMap, iMProductWithAnalytics.getItem());
        Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
        if (variation != null) {
            in.swiggy.android.imCart.listeners.j jVar = c0Var.n;
            ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
            jVar.getClass();
            itemType.getClass();
            FlashSalePrice flashSalePrice2 = variation.getPrice().getFlashSalePrice();
            z = flashSalePrice2 != null && jVar.W1(variation.getItemId(), variation.getSpinId(), itemType) < flashSalePrice2.getRedemptionUnits();
        }
        if (variation == null || (salePrice = variation.getPrice().getSalePrice()) == null) {
            unitLevelPrice = null;
        } else {
            if (((int) salePrice.getOfferPrice()) >= ((int) variation.getPrice().getDiscounted())) {
                salePrice = null;
            }
            if (salePrice != null) {
                unitLevelPrice = salePrice.getUnitLevelPrice();
            } else {
                unitLevelPrice = null;
            }
        }
        boolean z2 = this.p;
        String nonFlashSaleUnitLevelPrice = (variation == null || (price3 = variation.getPrice()) == null || (flashSalePrice = price3.getFlashSalePrice()) == null) ? null : flashSalePrice.getNonFlashSaleUnitLevelPrice();
        String pricePerUnit = (variation == null || (price2 = variation.getPrice()) == null || (maxSaverPrice = price2.getMaxSaverPrice()) == null) ? null : maxSaverPrice.getPricePerUnit();
        String pricePerUnit2 = (variation == null || (price = variation.getPrice()) == null) ? null : price.getPricePerUnit();
        linkedHashMap.put("msUnlocked", String.valueOf(z2));
        linkedHashMap.put("flashSale", String.valueOf(z));
        if (unitLevelPrice != null) {
            String str7 = StringsKt.T(unitLevelPrice) ? null : unitLevelPrice;
            if (str7 != null) {
                nonFlashSaleUnitLevelPrice = str7;
            } else if (!z) {
                if (z2) {
                    nonFlashSaleUnitLevelPrice = pricePerUnit;
                } else {
                    nonFlashSaleUnitLevelPrice = pricePerUnit2;
                }
            }
        } else if (!z) {
            if (z2) {
                nonFlashSaleUnitLevelPrice = pricePerUnit;
            } else {
                nonFlashSaleUnitLevelPrice = pricePerUnit2;
            }
        }
        linkedHashMap.put("ppuFlag", (nonFlashSaleUnitLevelPrice == null || StringsKt.T(nonFlashSaleUnitLevelPrice)) ? "False" : "True");
        if (nonFlashSaleUnitLevelPrice == null) {
            nonFlashSaleUnitLevelPrice = "";
        }
        linkedHashMap.put("ppu", nonFlashSaleUnitLevelPrice);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c2 v(c2 c2Var) {
        f2 f2Var = this.u;
        if (f2Var != null) {
            ((LinkedHashSet) f2Var.f1070e).clear();
        }
        c2 c2VarF = ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.d0) c2Var).f(new b(this, 0));
        f2 f2Var2 = this.u;
        if (f2Var2 != null) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) f2Var2.f1069d;
            Iterator it = z0.h(linkedHashMap.keySet(), (LinkedHashSet) f2Var2.f1070e).iterator();
            while (it.hasNext()) {
                y yVar = (y) linkedHashMap.remove((String) it.next());
                if (yVar != null) {
                    yVar.d();
                }
            }
        }
        return c2VarF;
    }

    public final OfferCallout w() {
        List<OfferCallout> offerCallout = this.f72530i.getOfferCallout();
        Object obj = null;
        if (offerCallout == null) {
            return null;
        }
        for (Object obj2 : offerCallout) {
            if (((OfferCallout) obj2).getType() == OfferCalloutType.OFFER_CALLOUT_TYPE_BXGY) {
                obj = obj2;
                break;
            }
        }
        return (OfferCallout) obj;
    }

    public final void x(in.swiggy.android.imCart.quantity.a aVar, boolean z) {
        EventType eventType;
        Object next;
        OpenItemIncrementEvent openItemIncrementEvent = aVar.b;
        Variation variation = aVar.f52438a;
        int i2 = c.f72501a[openItemIncrementEvent.ordinal()];
        if (i2 == 1) {
            eventType = EventType.CLICK_ADD;
        } else if (i2 == 2) {
            eventType = EventType.CLICK_INCR;
        } else {
            if (i2 != 3) {
                androidx.work.impl.model.p.j();
                return;
            }
            eventType = EventType.CLICK_ITEM_ADD_VARIANT_SELECTOR;
        }
        G(eventType, variation.getStoreId());
        in.swiggy.android.imCart.listeners.j jVar = this.f72524c.n;
        IMProductWithAnalytics iMProductWithAnalytics = this.f72523a;
        String productId = iMProductWithAnalytics.getItem().getProductId();
        in.swiggy.android.imCart.data.l lVarF = in.swiggy.android.imCart.utils.a.f(variation.copy(((-9) & 1) != 0 ? variation.itemId : null, ((-9) & 2) != 0 ? variation.spinId : null, ((-9) & 4) != 0 ? variation.storeId : null, ((-9) & 8) != 0 ? variation.name : iMProductWithAnalytics.getItem().getDisplayName(), ((-9) & 16) != 0 ? variation.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variation.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variation.subCategoryType : null, ((-9) & 128) != 0 ? variation.brandName : null, ((-9) & 256) != 0 ? variation.images : null, ((-9) & 512) != 0 ? variation.mediaItems : null, ((-9) & 1024) != 0 ? variation.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variation.isSuperSaver : false, ((-9) & 4096) != 0 ? variation.price : null, ((-9) & 8192) != 0 ? variation.category : null, ((-9) & 16384) != 0 ? variation.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variation.weightInfo : null, ((-9) & 262144) != 0 ? variation.inStock : false, ((-9) & 524288) != 0 ? variation.couponLessOffers : null, ((-9) & 1048576) != 0 ? variation.isStockLimited : false, ((-9) & 2097152) != 0 ? variation.shipmentId : null, ((-9) & 4194304) != 0 ? variation.shortDescription : null, ((-9) & 8388608) != 0 ? variation.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variation.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variation.isRxRequired : false, ((-9) & 67108864) != 0 ? variation.isKycRequired : false, ((-9) & 134217728) != 0 ? variation.rxTag : null, ((-9) & 268435456) != 0 ? variation.healthTag : null, ((-9) & 536870912) != 0 ? variation.defaultTag : null, ((-9) & 1073741824) != 0 ? variation.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variation.attributeTags : null, (131071 & 1) != 0 ? variation.isPrintItem : false, (131071 & 2) != 0 ? variation.printAttributes : null, (131071 & 4) != 0 ? variation.sla : null, (131071 & 8) != 0 ? variation.instamartProductRating : null, (131071 & 16) != 0 ? variation.isWishListed : false, (131071 & 32) != 0 ? variation.aiAttributeTags : null, (131071 & 64) != 0 ? variation.emiInfo : null, (131071 & 128) != 0 ? variation.offerPanels : null, (131071 & 256) != 0 ? variation.offerCallout : null, (131071 & 512) != 0 ? variation.stealDealInfo : null, (131071 & 1024) != 0 ? variation.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variation.obdCallOut : null, (131071 & 4096) != 0 ? variation.prebookInfo : null, (131071 & 8192) != 0 ? variation.quantityLeftText : null, (131071 & 16384) != 0 ? variation.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.styleAttributes : null), iMProductWithAnalytics.getItem().getProductId(), false, 0, null, null, iMProductWithAnalytics.getItem().getParentProductId(), null, null, 222);
        String strF = F();
        String uniqueItemId = iMProductWithAnalytics.getItem().getUniqueItemId();
        boolean z2 = aVar.f52439c;
        Iterator<T> it = iMProductWithAnalytics.getItem().getCallouts().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((CalloutInfo) next).getType() != CalloutType.CALLOUT_TYPE_LPG);
        CalloutInfo calloutInfo = (CalloutInfo) next;
        jVar.o(new in.swiggy.android.imCart.operations.f(productId, lVarF, 0, strF, z2, false, uniqueItemId, true, z, calloutInfo != null ? calloutInfo.getLpgCallout() : null, 292));
    }

    public final boolean y(in.swiggy.android.imCart.data.l lVar) {
        Variation variation = lVar.f52274c;
        if (!kotlin.text.x.x(variation.getItemId(), "SLASHED_", false) && !kotlin.text.x.x(variation.getSpinId(), "BXGY_", false)) {
            if (!this.x) {
                return Intrinsics.e(lVar.f52273a, this.f72523a.getItem().getProductId());
            }
            String itemId = variation.getItemId();
            Variation variation2 = this.f72530i;
            if (Intrinsics.e(itemId, variation2.getItemId()) || Intrinsics.e(variation.getSpinId(), variation2.getSpinId())) {
                return true;
            }
        }
        return false;
    }

    public final void z(OfferCallout offerCallout, String str) {
        Analytics analytics;
        String str2;
        String strM;
        if (str == null || StringsKt.T(str)) {
            return;
        }
        Cta cta = offerCallout.getCta();
        c0 c0Var = this.f72524c;
        if (cta != null && (analytics = cta.getAnalytics()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(t());
            Map<String, String> extraData = analytics.getExtraData();
            if (extraData != null) {
                linkedHashMap.putAll(extraData);
            }
            Map<String, String> extraData2 = analytics.getExtraData();
            if (extraData2 != null && (str2 = extraData2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY)) != null && (strM = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.m(str2)) != null) {
                linkedHashMap.put("l1NodeVal", strM);
            }
            linkedHashMap.remove("itemId");
            linkedHashMap.put("storeId", this.f72530i.getStoreId());
            String strValueOf = (String) linkedHashMap.get("vposw");
            if (strValueOf == null) {
                strValueOf = String.valueOf(this.f72525d.b + 1);
            }
            String str3 = strValueOf;
            in.swiggy.android.analytics.interfaces.a aVar = c0Var.f72504d;
            String screenName = analytics.getScreenName();
            String clickObjectName = analytics.getClickObjectName();
            if (clickObjectName == null) {
                clickObjectName = "-";
            }
            String value = analytics.getValue();
            if (value == null) {
                value = "-";
            }
            c0Var.f72504d.d(aVar.i(screenName, clickObjectName, value, str3, analytics.getContext(), linkedHashMap));
        }
        c0Var.f72503c.f69854a.a(new h1(StringsKt.K(str, Labels.Android.WEBVIEW, false) ? "OPEN_WEB_VIEW_HALF_CARD" : "deeplink", str, p0.e(new Pair("IS_DYNAMIC_HEIGHT", Boolean.TRUE), new Pair("CROSS_BUTTON_POSITION", PopUpWidgetCrossButtonPosition.TOP_RIGHT), new Pair("SEND_GENERIC_DYNAMIC_WIDGET_EVENTS", Boolean.FALSE)), C(), null, null, null, null, 240));
    }
}
