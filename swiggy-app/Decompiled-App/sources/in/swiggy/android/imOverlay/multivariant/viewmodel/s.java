package in.swiggy.android.imOverlay.multivariant.viewmodel;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.BadgeType;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.im.componentkit.items.a0;
import in.swiggy.dls.im.componentkit.items.o0;
import in.swiggy.dls.im.componentkit.items.p0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class s implements in.swiggy.android.mvvm.base.a, in.swiggy.android.instamart_overlay_kit.minimxn.a, in.swiggy.android.imCart.listeners.b {
    public final ObservableField A;
    public final ObservableField B;
    public final ObservableField C;
    public final ObservableField D;
    public final ObservableField E;
    public final ObservableBoolean F;
    public final ObservableField G;
    public final ObservableInt H;
    public final ObservableBoolean I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f52643a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f52644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f52645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f52646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f52647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f52648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.analytics.a f52649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.imOverlay.multivariant.util.a f52650i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f52651j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f52652k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f52653l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Variation f52654m;
    public boolean n;
    public boolean o;
    public IMProductWithAnalytics p;
    public final ObservableField q;
    public final ObservableBoolean r;
    public final ObservableField s;
    public final ObservableInt t;
    public final ObservableField u;
    public final ObservableField v;
    public final ObservableBoolean w;
    public final ObservableField x;
    public final ObservableField y;
    public final ObservableField z;

    public s(y yVar, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.instamart.repository.k kVar2, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar3, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.widget.instamart.item.kit.analytics.a aVar2, in.swiggy.android.imOverlay.multivariant.util.a aVar3, in.swiggy.android.imOverlay.viewmodels.b bVar, HashMap map) {
        yVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        kVar3.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f52643a = yVar;
        this.b = kVar;
        this.f52644c = kVar2;
        this.f52645d = sharedPreferences;
        this.f52646e = iFeatureFlags;
        this.f52647f = kVar3;
        this.f52648g = aVar;
        this.f52649h = aVar2;
        this.f52650i = aVar3;
        this.f52651j = bVar;
        this.f52652k = map;
        final int i2 = 1;
        this.o = true;
        this.q = new ObservableField("");
        this.r = new ObservableBoolean();
        this.s = new ObservableField("");
        this.t = new ObservableInt();
        this.u = new ObservableField(new a0(0, 0, "", false, true, false, null, null, null, 2016));
        this.v = new ObservableField(p0.f83954a);
        this.w = new ObservableBoolean();
        this.x = new ObservableField("");
        this.y = new ObservableField();
        this.z = new ObservableField("");
        this.A = new ObservableField();
        this.B = new ObservableField("");
        this.C = new ObservableField();
        this.D = new ObservableField(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        this.E = new ObservableField(Float.valueOf(1.0f));
        this.F = new ObservableBoolean();
        this.G = new ObservableField();
        this.H = new ObservableInt();
        this.I = new ObservableBoolean(true);
        final int i3 = 0;
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imOverlay.multivariant.viewmodel.q
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                s sVar = this.b;
                switch (i4) {
                    case 0:
                        return new ObservableField(sVar.f52647f.getString(in.swiggy.dls.im.componentkit.g.im_ck_sold_out));
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar4 = sVar.f52647f;
                        c cVar = new c(kVar4.n(in.swiggy.android.dls.h.dimen_32dp), kVar4.n(in.swiggy.android.dls.h.dimen_32dp), kVar4.s(in.swiggy.android.dls.h.dimen_8dp), "", true, TextStyleV2.BODY3_NEUTRAL_BOLD, 1, sVar.b, sVar.f52648g, null, sVar.f52651j, sVar.f52652k);
                        dagger.a aVar4 = sVar.f52653l;
                        if (aVar4 != null) {
                            ((dagger.b) aVar4.get()).injectMembers(cVar);
                            return cVar;
                        }
                        Intrinsics.l("itemDetailStripViewModelMembersInjector");
                        throw null;
                    case 2:
                        return Boolean.valueOf(org.slf4j.helpers.g.p(sVar.f52646e));
                    case 3:
                        y yVar2 = sVar.f52643a;
                        in.swiggy.android.listingkit.interfaces.k kVar5 = sVar.b;
                        SharedPreferences sharedPreferences2 = sVar.f52645d;
                        yVar2.getClass();
                        sharedPreferences2.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar2, kVar5, sharedPreferences2);
                    default:
                        return new in.swiggy.android.instamart_widgets.multivariant.viewmodel.h(sVar.q, sVar.r, sVar.s, sVar.t, sVar.v, sVar.u, sVar.w, sVar.x, sVar.y, sVar.z, sVar.A, sVar.B, sVar.C, sVar.D, sVar.E, sVar.F, sVar.G, sVar.H, (ObservableField) sVar.J.getF87262a(), sVar.I, new ObservableBoolean(false), new ObservableField());
                }
            }
        });
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imOverlay.multivariant.viewmodel.q
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                s sVar = this.b;
                switch (i4) {
                    case 0:
                        return new ObservableField(sVar.f52647f.getString(in.swiggy.dls.im.componentkit.g.im_ck_sold_out));
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar4 = sVar.f52647f;
                        c cVar = new c(kVar4.n(in.swiggy.android.dls.h.dimen_32dp), kVar4.n(in.swiggy.android.dls.h.dimen_32dp), kVar4.s(in.swiggy.android.dls.h.dimen_8dp), "", true, TextStyleV2.BODY3_NEUTRAL_BOLD, 1, sVar.b, sVar.f52648g, null, sVar.f52651j, sVar.f52652k);
                        dagger.a aVar4 = sVar.f52653l;
                        if (aVar4 != null) {
                            ((dagger.b) aVar4.get()).injectMembers(cVar);
                            return cVar;
                        }
                        Intrinsics.l("itemDetailStripViewModelMembersInjector");
                        throw null;
                    case 2:
                        return Boolean.valueOf(org.slf4j.helpers.g.p(sVar.f52646e));
                    case 3:
                        y yVar2 = sVar.f52643a;
                        in.swiggy.android.listingkit.interfaces.k kVar5 = sVar.b;
                        SharedPreferences sharedPreferences2 = sVar.f52645d;
                        yVar2.getClass();
                        sharedPreferences2.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar2, kVar5, sharedPreferences2);
                    default:
                        return new in.swiggy.android.instamart_widgets.multivariant.viewmodel.h(sVar.q, sVar.r, sVar.s, sVar.t, sVar.v, sVar.u, sVar.w, sVar.x, sVar.y, sVar.z, sVar.A, sVar.B, sVar.C, sVar.D, sVar.E, sVar.F, sVar.G, sVar.H, (ObservableField) sVar.J.getF87262a(), sVar.I, new ObservableBoolean(false), new ObservableField());
                }
            }
        });
        final int i4 = 2;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imOverlay.multivariant.viewmodel.q
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                s sVar = this.b;
                switch (i5) {
                    case 0:
                        return new ObservableField(sVar.f52647f.getString(in.swiggy.dls.im.componentkit.g.im_ck_sold_out));
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar4 = sVar.f52647f;
                        c cVar = new c(kVar4.n(in.swiggy.android.dls.h.dimen_32dp), kVar4.n(in.swiggy.android.dls.h.dimen_32dp), kVar4.s(in.swiggy.android.dls.h.dimen_8dp), "", true, TextStyleV2.BODY3_NEUTRAL_BOLD, 1, sVar.b, sVar.f52648g, null, sVar.f52651j, sVar.f52652k);
                        dagger.a aVar4 = sVar.f52653l;
                        if (aVar4 != null) {
                            ((dagger.b) aVar4.get()).injectMembers(cVar);
                            return cVar;
                        }
                        Intrinsics.l("itemDetailStripViewModelMembersInjector");
                        throw null;
                    case 2:
                        return Boolean.valueOf(org.slf4j.helpers.g.p(sVar.f52646e));
                    case 3:
                        y yVar2 = sVar.f52643a;
                        in.swiggy.android.listingkit.interfaces.k kVar5 = sVar.b;
                        SharedPreferences sharedPreferences2 = sVar.f52645d;
                        yVar2.getClass();
                        sharedPreferences2.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar2, kVar5, sharedPreferences2);
                    default:
                        return new in.swiggy.android.instamart_widgets.multivariant.viewmodel.h(sVar.q, sVar.r, sVar.s, sVar.t, sVar.v, sVar.u, sVar.w, sVar.x, sVar.y, sVar.z, sVar.A, sVar.B, sVar.C, sVar.D, sVar.E, sVar.F, sVar.G, sVar.H, (ObservableField) sVar.J.getF87262a(), sVar.I, new ObservableBoolean(false), new ObservableField());
                }
            }
        });
        final int i5 = 3;
        this.M = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imOverlay.multivariant.viewmodel.q
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                s sVar = this.b;
                switch (i6) {
                    case 0:
                        return new ObservableField(sVar.f52647f.getString(in.swiggy.dls.im.componentkit.g.im_ck_sold_out));
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar4 = sVar.f52647f;
                        c cVar = new c(kVar4.n(in.swiggy.android.dls.h.dimen_32dp), kVar4.n(in.swiggy.android.dls.h.dimen_32dp), kVar4.s(in.swiggy.android.dls.h.dimen_8dp), "", true, TextStyleV2.BODY3_NEUTRAL_BOLD, 1, sVar.b, sVar.f52648g, null, sVar.f52651j, sVar.f52652k);
                        dagger.a aVar4 = sVar.f52653l;
                        if (aVar4 != null) {
                            ((dagger.b) aVar4.get()).injectMembers(cVar);
                            return cVar;
                        }
                        Intrinsics.l("itemDetailStripViewModelMembersInjector");
                        throw null;
                    case 2:
                        return Boolean.valueOf(org.slf4j.helpers.g.p(sVar.f52646e));
                    case 3:
                        y yVar2 = sVar.f52643a;
                        in.swiggy.android.listingkit.interfaces.k kVar5 = sVar.b;
                        SharedPreferences sharedPreferences2 = sVar.f52645d;
                        yVar2.getClass();
                        sharedPreferences2.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar2, kVar5, sharedPreferences2);
                    default:
                        return new in.swiggy.android.instamart_widgets.multivariant.viewmodel.h(sVar.q, sVar.r, sVar.s, sVar.t, sVar.v, sVar.u, sVar.w, sVar.x, sVar.y, sVar.z, sVar.A, sVar.B, sVar.C, sVar.D, sVar.E, sVar.F, sVar.G, sVar.H, (ObservableField) sVar.J.getF87262a(), sVar.I, new ObservableBoolean(false), new ObservableField());
                }
            }
        });
        final int i6 = 4;
        this.N = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imOverlay.multivariant.viewmodel.q
            public final /* synthetic */ s b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                s sVar = this.b;
                switch (i7) {
                    case 0:
                        return new ObservableField(sVar.f52647f.getString(in.swiggy.dls.im.componentkit.g.im_ck_sold_out));
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar4 = sVar.f52647f;
                        c cVar = new c(kVar4.n(in.swiggy.android.dls.h.dimen_32dp), kVar4.n(in.swiggy.android.dls.h.dimen_32dp), kVar4.s(in.swiggy.android.dls.h.dimen_8dp), "", true, TextStyleV2.BODY3_NEUTRAL_BOLD, 1, sVar.b, sVar.f52648g, null, sVar.f52651j, sVar.f52652k);
                        dagger.a aVar4 = sVar.f52653l;
                        if (aVar4 != null) {
                            ((dagger.b) aVar4.get()).injectMembers(cVar);
                            return cVar;
                        }
                        Intrinsics.l("itemDetailStripViewModelMembersInjector");
                        throw null;
                    case 2:
                        return Boolean.valueOf(org.slf4j.helpers.g.p(sVar.f52646e));
                    case 3:
                        y yVar2 = sVar.f52643a;
                        in.swiggy.android.listingkit.interfaces.k kVar5 = sVar.b;
                        SharedPreferences sharedPreferences2 = sVar.f52645d;
                        yVar2.getClass();
                        sharedPreferences2.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar2, kVar5, sharedPreferences2);
                    default:
                        return new in.swiggy.android.instamart_widgets.multivariant.viewmodel.h(sVar.q, sVar.r, sVar.s, sVar.t, sVar.v, sVar.u, sVar.w, sVar.x, sVar.y, sVar.z, sVar.A, sVar.B, sVar.C, sVar.D, sVar.E, sVar.F, sVar.G, sVar.H, (ObservableField) sVar.J.getF87262a(), sVar.I, new ObservableBoolean(false), new ObservableField());
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0187  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.a
    public final void a(List list, in.swiggy.android.tejas.commons.feature.c cVar) {
        final int i2;
        in.swiggy.android.dls.addbutton.g gVar;
        ?? inStock;
        final InstamartProduct item;
        in.swiggy.android.dls.addbutton.a aVar;
        Price price;
        Variation variation;
        AnalyticsData analyticsDataCopy$default;
        Map<String, String> extraData;
        InstamartProduct item2;
        List<Variation> variations;
        IMProductWithAnalytics iMProductWithAnalytics = list != null ? (IMProductWithAnalytics) CollectionsKt.firstOrNull(list) : null;
        this.p = iMProductWithAnalytics;
        Variation variation2 = (iMProductWithAnalytics == null || (item2 = iMProductWithAnalytics.getItem()) == null || (variations = item2.getVariations()) == null) ? null : (Variation) CollectionsKt.firstOrNull(variations);
        IMProductWithAnalytics iMProductWithAnalytics2 = this.p;
        if (iMProductWithAnalytics2 != null && (variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics2.getItem().getVariations())) != null) {
            c cVar2 = (c) this.K.getF87262a();
            String productId = iMProductWithAnalytics2.getItem().getProductId();
            String parentProductId = iMProductWithAnalytics2.getItem().getParentProductId();
            String spinId = variation.getSpinId();
            String name = variation.getName();
            String strF = in.swiggy.android.instamart.utils.b.f(variation);
            List<String> attributeTags = variation.getAttributeTags();
            String str = attributeTags != null ? (String) CollectionsKt.firstOrNull(attributeTags) : null;
            List<String> attributeTags2 = variation.getAttributeTags();
            String str2 = attributeTags2 != null ? (String) CollectionsKt.W(1, attributeTags2) : null;
            boolean zIsRxRequired = variation.isRxRequired();
            AnalyticsData analyticsData = iMProductWithAnalytics2.getAnalyticsData();
            if (analyticsData != null) {
                HashMap mapE = kotlin.collections.p0.e(new Pair("storeId", String.valueOf(this.f52644c.f(StoreType.PRIMARY))), new Pair("bl", "IM"));
                AnalyticsData analyticsData2 = iMProductWithAnalytics2.getAnalyticsData();
                if (analyticsData2 != null && (extraData = analyticsData2.getExtraData()) != null) {
                    mapE.putAll(extraData);
                }
                analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, mapE, 127, null);
            } else {
                analyticsDataCopy$default = null;
            }
            cVar2.S3(productId, parentProductId, spinId, name, strF, str, str2, zIsRxRequired, analyticsDataCopy$default);
        }
        final int i3 = 0;
        this.r.f(cVar != null);
        this.f52654m = variation2;
        i(variation2);
        g(variation2);
        e(variation2);
        d(variation2);
        if (variation2 != null) {
            Price price2 = variation2.getPrice();
            Integer numValueOf = price2 != null ? Integer.valueOf((int) price2.getActual()) : null;
            Price price3 = variation2.getPrice();
            boolean zE = Intrinsics.e(numValueOf, price3 != null ? Integer.valueOf((int) price3.getDiscounted()) : null);
            String strI = "";
            if (!zE && (price = variation2.getPrice()) != null) {
                strI = androidx.camera.camera2.internal.l.i((int) price.getActual(), "₹");
            }
            this.z.f(strI);
        }
        h(variation2);
        IMProductWithAnalytics iMProductWithAnalytics3 = this.p;
        if (iMProductWithAnalytics3 == null || (item = iMProductWithAnalytics3.getItem()) == null) {
            i2 = 1;
            gVar = null;
        } else {
            int i4 = this.H.b;
            in.swiggy.android.dls.addbutton.q qVar = in.swiggy.android.dls.addbutton.q.f43981c;
            if (item.getVariations().size() != 1) {
                aVar = null;
            } else {
                Badge badge = (Badge) CollectionsKt.firstOrNull(item.getBadges());
                if (badge == null || badge.getBadgeType() != BadgeType.BADGE_TYPE_HANDPICKED) {
                    badge = null;
                }
                if (badge != null) {
                    aVar = new in.swiggy.android.dls.addbutton.a(new in.swiggy.android.dls.addbutton.b(in.swiggy.dls.im.componentkit.f.handpicked_white_thumbs_up), Integer.valueOf(k.a.z(badge.getBackgroundColor(), "#9E1E62")));
                } else {
                    aVar = null;
                }
            }
            i2 = 1;
            gVar = new in.swiggy.android.dls.addbutton.g(qVar, new Function0() { // from class: in.swiggy.android.imOverlay.multivariant.viewmodel.p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean zBooleanValue;
                    InstamartProduct item3;
                    AnalyticsData analyticsData3;
                    int i5 = i3;
                    boolean z = false;
                    s sVar = this;
                    InstamartProduct instamartProduct = item;
                    switch (i5) {
                        case 0:
                            Variation variation3 = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
                            ObservableInt observableInt = sVar.H;
                            in.swiggy.android.imOverlay.multivariant.util.a aVar2 = sVar.f52650i;
                            if (observableInt.b == 0) {
                                sVar.c(EventType.CLICK_ITEM_ADD_VARIANT_SELECTOR, variation3 != null ? variation3.getStoreId() : null);
                            } else {
                                sVar.c(EventType.CLICK_INCR, variation3 != null ? variation3.getStoreId() : null);
                            }
                            if (variation3 != null) {
                                in.swiggy.android.imCart.listeners.k kVarB = sVar.b();
                                String productId2 = instamartProduct.getProductId();
                                in.swiggy.android.imCart.data.l lVarF = in.swiggy.android.imCart.utils.a.f(variation3.copy(((-9) & 1) != 0 ? variation3.itemId : null, ((-9) & 2) != 0 ? variation3.spinId : null, ((-9) & 4) != 0 ? variation3.storeId : null, ((-9) & 8) != 0 ? variation3.name : instamartProduct.getDisplayName(), ((-9) & 16) != 0 ? variation3.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variation3.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variation3.subCategoryType : null, ((-9) & 128) != 0 ? variation3.brandName : null, ((-9) & 256) != 0 ? variation3.images : null, ((-9) & 512) != 0 ? variation3.mediaItems : null, ((-9) & 1024) != 0 ? variation3.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variation3.isSuperSaver : false, ((-9) & 4096) != 0 ? variation3.price : null, ((-9) & 8192) != 0 ? variation3.category : null, ((-9) & 16384) != 0 ? variation3.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation3.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation3.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variation3.weightInfo : null, ((-9) & 262144) != 0 ? variation3.inStock : false, ((-9) & 524288) != 0 ? variation3.couponLessOffers : null, ((-9) & 1048576) != 0 ? variation3.isStockLimited : false, ((-9) & 2097152) != 0 ? variation3.shipmentId : null, ((-9) & 4194304) != 0 ? variation3.shortDescription : null, ((-9) & 8388608) != 0 ? variation3.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variation3.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variation3.isRxRequired : false, ((-9) & 67108864) != 0 ? variation3.isKycRequired : false, ((-9) & 134217728) != 0 ? variation3.rxTag : null, ((-9) & 268435456) != 0 ? variation3.healthTag : null, ((-9) & 536870912) != 0 ? variation3.defaultTag : null, ((-9) & 1073741824) != 0 ? variation3.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variation3.attributeTags : null, (131071 & 1) != 0 ? variation3.isPrintItem : false, (131071 & 2) != 0 ? variation3.printAttributes : null, (131071 & 4) != 0 ? variation3.sla : null, (131071 & 8) != 0 ? variation3.instamartProductRating : null, (131071 & 16) != 0 ? variation3.isWishListed : false, (131071 & 32) != 0 ? variation3.aiAttributeTags : null, (131071 & 64) != 0 ? variation3.emiInfo : null, (131071 & 128) != 0 ? variation3.offerPanels : null, (131071 & 256) != 0 ? variation3.offerCallout : null, (131071 & 512) != 0 ? variation3.stealDealInfo : null, (131071 & 1024) != 0 ? variation3.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variation3.obdCallOut : null, (131071 & 4096) != 0 ? variation3.prebookInfo : null, (131071 & 8192) != 0 ? variation3.quantityLeftText : null, (131071 & 16384) != 0 ? variation3.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation3.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation3.styleAttributes : null), instamartProduct.getProductId(), false, 0, null, null, instamartProduct.getParentProductId(), null, null, 222);
                                IMProductWithAnalytics iMProductWithAnalytics4 = sVar.p;
                                String screenName = (iMProductWithAnalytics4 == null || (analyticsData3 = iMProductWithAnalytics4.getAnalyticsData()) == null) ? null : analyticsData3.getScreenName();
                                Boolean bool = aVar2.f52548h;
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                } else {
                                    Bundle bundle = aVar2.f52542a;
                                    z = bundle != null ? bundle.getBoolean("SHOW_CROSS_SELL") : false;
                                    aVar2.f52548h = Boolean.valueOf(z);
                                    zBooleanValue = z;
                                }
                                IMProductWithAnalytics iMProductWithAnalyticsA = aVar2.a();
                                kVarB.o(new in.swiggy.android.imCart.operations.f(productId2, lVarF, 0, screenName, zBooleanValue, false, (iMProductWithAnalyticsA == null || (item3 = iMProductWithAnalyticsA.getItem()) == null) ? null : item3.getUniqueItemId(), true, false, null, 1828));
                            }
                            break;
                        default:
                            Variation variation4 = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
                            String itemId = variation4 != null ? variation4.getItemId() : null;
                            Variation variation5 = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
                            String spinId2 = variation5 != null ? variation5.getSpinId() : null;
                            if (itemId != null && spinId2 != null && sVar.b().W1(itemId, spinId2, ItemType.SPIN_COLLECTION_ITEM) > 0) {
                                z = true;
                            }
                            if (itemId != null && !StringsKt.T(itemId) && spinId2 != null && !StringsKt.T(spinId2) && z) {
                                EventType eventType = EventType.CLICK_DEC;
                                Variation variation6 = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
                                sVar.c(eventType, variation6 != null ? variation6.getStoreId() : null);
                                sVar.b().o(new in.swiggy.android.imCart.operations.e(instamartProduct.getProductId(), itemId, 0, 8, spinId2, null));
                            }
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new Function0() { // from class: in.swiggy.android.imOverlay.multivariant.viewmodel.p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    boolean zBooleanValue;
                    InstamartProduct item3;
                    AnalyticsData analyticsData3;
                    int i5 = i2;
                    boolean z = false;
                    s sVar = this;
                    InstamartProduct instamartProduct = item;
                    switch (i5) {
                        case 0:
                            Variation variation3 = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
                            ObservableInt observableInt = sVar.H;
                            in.swiggy.android.imOverlay.multivariant.util.a aVar2 = sVar.f52650i;
                            if (observableInt.b == 0) {
                                sVar.c(EventType.CLICK_ITEM_ADD_VARIANT_SELECTOR, variation3 != null ? variation3.getStoreId() : null);
                            } else {
                                sVar.c(EventType.CLICK_INCR, variation3 != null ? variation3.getStoreId() : null);
                            }
                            if (variation3 != null) {
                                in.swiggy.android.imCart.listeners.k kVarB = sVar.b();
                                String productId2 = instamartProduct.getProductId();
                                in.swiggy.android.imCart.data.l lVarF = in.swiggy.android.imCart.utils.a.f(variation3.copy(((-9) & 1) != 0 ? variation3.itemId : null, ((-9) & 2) != 0 ? variation3.spinId : null, ((-9) & 4) != 0 ? variation3.storeId : null, ((-9) & 8) != 0 ? variation3.name : instamartProduct.getDisplayName(), ((-9) & 16) != 0 ? variation3.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variation3.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variation3.subCategoryType : null, ((-9) & 128) != 0 ? variation3.brandName : null, ((-9) & 256) != 0 ? variation3.images : null, ((-9) & 512) != 0 ? variation3.mediaItems : null, ((-9) & 1024) != 0 ? variation3.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variation3.isSuperSaver : false, ((-9) & 4096) != 0 ? variation3.price : null, ((-9) & 8192) != 0 ? variation3.category : null, ((-9) & 16384) != 0 ? variation3.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation3.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation3.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variation3.weightInfo : null, ((-9) & 262144) != 0 ? variation3.inStock : false, ((-9) & 524288) != 0 ? variation3.couponLessOffers : null, ((-9) & 1048576) != 0 ? variation3.isStockLimited : false, ((-9) & 2097152) != 0 ? variation3.shipmentId : null, ((-9) & 4194304) != 0 ? variation3.shortDescription : null, ((-9) & 8388608) != 0 ? variation3.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variation3.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variation3.isRxRequired : false, ((-9) & 67108864) != 0 ? variation3.isKycRequired : false, ((-9) & 134217728) != 0 ? variation3.rxTag : null, ((-9) & 268435456) != 0 ? variation3.healthTag : null, ((-9) & 536870912) != 0 ? variation3.defaultTag : null, ((-9) & 1073741824) != 0 ? variation3.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variation3.attributeTags : null, (131071 & 1) != 0 ? variation3.isPrintItem : false, (131071 & 2) != 0 ? variation3.printAttributes : null, (131071 & 4) != 0 ? variation3.sla : null, (131071 & 8) != 0 ? variation3.instamartProductRating : null, (131071 & 16) != 0 ? variation3.isWishListed : false, (131071 & 32) != 0 ? variation3.aiAttributeTags : null, (131071 & 64) != 0 ? variation3.emiInfo : null, (131071 & 128) != 0 ? variation3.offerPanels : null, (131071 & 256) != 0 ? variation3.offerCallout : null, (131071 & 512) != 0 ? variation3.stealDealInfo : null, (131071 & 1024) != 0 ? variation3.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variation3.obdCallOut : null, (131071 & 4096) != 0 ? variation3.prebookInfo : null, (131071 & 8192) != 0 ? variation3.quantityLeftText : null, (131071 & 16384) != 0 ? variation3.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation3.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation3.styleAttributes : null), instamartProduct.getProductId(), false, 0, null, null, instamartProduct.getParentProductId(), null, null, 222);
                                IMProductWithAnalytics iMProductWithAnalytics4 = sVar.p;
                                String screenName = (iMProductWithAnalytics4 == null || (analyticsData3 = iMProductWithAnalytics4.getAnalyticsData()) == null) ? null : analyticsData3.getScreenName();
                                Boolean bool = aVar2.f52548h;
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                } else {
                                    Bundle bundle = aVar2.f52542a;
                                    z = bundle != null ? bundle.getBoolean("SHOW_CROSS_SELL") : false;
                                    aVar2.f52548h = Boolean.valueOf(z);
                                    zBooleanValue = z;
                                }
                                IMProductWithAnalytics iMProductWithAnalyticsA = aVar2.a();
                                kVarB.o(new in.swiggy.android.imCart.operations.f(productId2, lVarF, 0, screenName, zBooleanValue, false, (iMProductWithAnalyticsA == null || (item3 = iMProductWithAnalyticsA.getItem()) == null) ? null : item3.getUniqueItemId(), true, false, null, 1828));
                            }
                            break;
                        default:
                            Variation variation4 = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
                            String itemId = variation4 != null ? variation4.getItemId() : null;
                            Variation variation5 = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
                            String spinId2 = variation5 != null ? variation5.getSpinId() : null;
                            if (itemId != null && spinId2 != null && sVar.b().W1(itemId, spinId2, ItemType.SPIN_COLLECTION_ITEM) > 0) {
                                z = true;
                            }
                            if (itemId != null && !StringsKt.T(itemId) && spinId2 != null && !StringsKt.T(spinId2) && z) {
                                EventType eventType = EventType.CLICK_DEC;
                                Variation variation6 = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
                                sVar.c(eventType, variation6 != null ? variation6.getStoreId() : null);
                                sVar.b().o(new in.swiggy.android.imCart.operations.e(instamartProduct.getProductId(), itemId, 0, 8, spinId2, null));
                            }
                            break;
                    }
                    return Unit.f87273a;
                }
            }, null, null, i4, null, ItemEmphasis.LOW, aVar, AddItemButtonV2Variant.PRIMARY_BACKGROUND, null, null, null, null, null, null, null, 260352);
        }
        if (gVar != null) {
            this.G.f(gVar);
        }
        IMProductWithAnalytics iMProductWithAnalytics4 = this.p;
        if (iMProductWithAnalytics4 != null) {
            Variation variation3 = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics4.getItem().getVariations());
            if (variation3 != null) {
                inStock = (variation3.getInStock() && variation3.getSlotInfo().isAvailable()) ? i2 : 0;
            } else {
                inStock = iMProductWithAnalytics4.getItem().getInStock();
            }
            this.F.f((inStock == 0 || !iMProductWithAnalytics4.getItem().isAvailable()) ? 0 : i2);
        }
        if (this.o) {
            f(this.n);
            this.o = false;
        }
    }

    public final in.swiggy.android.imCart.listeners.k b() {
        return (in.swiggy.android.imCart.listeners.k) this.M.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:114:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x018d  */
    /* JADX WARN: Code duplicated, block: B:118:0x019b  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b9 A[PHI: r14
  0x01b9: PHI (r14v1 in.swiggy.android.listingkit.model.im.EventType) = 
  (r14v0 in.swiggy.android.listingkit.model.im.EventType)
  (r14v0 in.swiggy.android.listingkit.model.im.EventType)
  (r14v0 in.swiggy.android.listingkit.model.im.EventType)
  (r14v4 in.swiggy.android.listingkit.model.im.EventType)
  (r14v4 in.swiggy.android.listingkit.model.im.EventType)
  (r14v4 in.swiggy.android.listingkit.model.im.EventType)
 binds: [B:129:0x01c0, B:131:0x01c6, B:133:0x01cc, B:122:0x01ab, B:124:0x01b1, B:126:0x01b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:155:0x023e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0240  */
    /* JADX WARN: Code duplicated, block: B:158:0x0246  */
    /* JADX WARN: Code duplicated, block: B:164:0x0259  */
    public final void c(EventType eventType, String str) {
        EventType eventType2;
        AnalyticsData analyticsData;
        String impressionObjectName;
        String str2;
        String str3;
        String itemId;
        Price price;
        String pricePerUnit;
        Price price2;
        MaxSaverPrice maxSaverPrice;
        AnalyticsData analyticsData2;
        String screenName;
        AnalyticsData analyticsData3;
        String value;
        AnalyticsData analyticsData4;
        InstamartProduct item;
        List<Variation> variations;
        String string;
        AnalyticsData analyticsData5;
        InstamartProduct item2;
        List<Variation> variations2;
        Variation variation;
        AnalyticsData analyticsData6;
        String context;
        AnalyticsData analyticsData7;
        InstamartProduct item3;
        InstamartProduct item4;
        IMProductWithAnalytics iMProductWithAnalytics;
        InstamartProduct item5;
        AnalyticsData analyticsData8;
        Map<String, String> extraData;
        InstamartProduct item6;
        List<Variation> variations3;
        IMProductWithAnalytics iMProductWithAnalytics2 = this.p;
        Variation variation2 = (iMProductWithAnalytics2 == null || (item6 = iMProductWithAnalytics2.getItem()) == null || (variations3 = item6.getVariations()) == null) ? null : (Variation) CollectionsKt.firstOrNull(variations3);
        IMProductWithAnalytics iMProductWithAnalytics3 = this.p;
        if ((iMProductWithAnalytics3 != null ? iMProductWithAnalytics3.getAnalyticsData() : null) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IMProductWithAnalytics iMProductWithAnalytics4 = this.p;
            if (iMProductWithAnalytics4 != null && (analyticsData8 = iMProductWithAnalytics4.getAnalyticsData()) != null && (extraData = analyticsData8.getExtraData()) != null) {
                linkedHashMap.putAll(extraData);
            }
            in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap, this.f52652k, BusinessLine.Instamart, 1, 1, 1, 1, this.f52651j);
            IMProductWithAnalytics iMProductWithAnalytics5 = this.p;
            linkedHashMap.put("oos-flag", String.valueOf(iMProductWithAnalytics5 == null || (item4 = iMProductWithAnalytics5.getItem()) == null || !item4.isAvailable() || (iMProductWithAnalytics = this.p) == null || (item5 = iMProductWithAnalytics.getItem()) == null || !item5.getInStock()));
            linkedHashMap.put("flashSale", String.valueOf(Intrinsics.e(this.A.b, Boolean.TRUE)));
            IMProductWithAnalytics iMProductWithAnalytics6 = this.p;
            if (iMProductWithAnalytics6 != null && (item3 = iMProductWithAnalytics6.getItem()) != null) {
                com.google.android.play.core.splitinstall.l.h(linkedHashMap, item3);
            }
            IMProductWithAnalytics iMProductWithAnalytics7 = this.p;
            String context2 = (iMProductWithAnalytics7 == null || (analyticsData7 = iMProductWithAnalytics7.getAnalyticsData()) == null) ? null : analyticsData7.getContext();
            int i2 = r.f52642a[eventType.ordinal()];
            String str4 = "-";
            if (i2 != 1) {
                if (i2 != 2) {
                    in.swiggy.android.imOverlay.multivariant.util.a aVar = this.f52650i;
                    IMProductWithAnalytics iMProductWithAnalyticsA = aVar.a();
                    boolean z = (iMProductWithAnalyticsA == null || (analyticsData6 = iMProductWithAnalyticsA.getAnalyticsData()) == null || (context = analyticsData6.getContext()) == null || !StringsKt.K(context, "adTrackingId", false)) ? false : true;
                    IMProductWithAnalytics iMProductWithAnalyticsA2 = aVar.a();
                    if (iMProductWithAnalyticsA2 == null || (item = iMProductWithAnalyticsA2.getItem()) == null || (variations = item.getVariations()) == null) {
                        eventType2 = eventType;
                        impressionObjectName = eventType2.getObjName();
                    } else {
                        List<Variation> list = variations;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            eventType2 = eventType;
                            impressionObjectName = eventType2.getObjName();
                        } else {
                            Iterator<T> it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String spinId = ((Variation) it.next()).getSpinId();
                                    IMProductWithAnalytics iMProductWithAnalytics8 = this.p;
                                    if (Intrinsics.e(spinId, (iMProductWithAnalytics8 == null || (item2 = iMProductWithAnalytics8.getItem()) == null || (variations2 = item2.getVariations()) == null || (variation = (Variation) CollectionsKt.firstOrNull(variations2)) == null) ? null : variation.getSpinId())) {
                                        if (z) {
                                            eventType2 = eventType;
                                            if (eventType2 != EventType.CLICK_DEC) {
                                                IMProductWithAnalytics iMProductWithAnalyticsA3 = aVar.a();
                                                String context3 = (iMProductWithAnalyticsA3 == null || (analyticsData5 = iMProductWithAnalyticsA3.getAnalyticsData()) == null) ? null : analyticsData5.getContext();
                                                if (context3 != null) {
                                                    try {
                                                        JSONObject jSONObject = new JSONObject(context3);
                                                        string = jSONObject.has("adTrackingId") ? jSONObject.getString("adTrackingId") : null;
                                                    } catch (JSONException e2) {
                                                        w.l("SearchUtils", e2);
                                                    }
                                                    if (string != null) {
                                                        if (context2 == null) {
                                                            context2 = "{}";
                                                        }
                                                        try {
                                                            JSONObject jSONObject2 = new JSONObject(context2);
                                                            jSONObject2.put("adTrackingId", string);
                                                            String string2 = JSONObjectInstrumentation.toString(jSONObject2);
                                                            string2.getClass();
                                                            context2 = string2;
                                                        } catch (JSONException e3) {
                                                            w.l("SearchUtils", e3);
                                                        }
                                                    } else if (context2 == null) {
                                                        context2 = "{}";
                                                    }
                                                } else if (context2 == null) {
                                                    context2 = "{}";
                                                }
                                                impressionObjectName = androidx.camera.camera2.internal.l.o(eventType2.getObjName(), "-ad");
                                            }
                                        }
                                        impressionObjectName = eventType2.getObjName();
                                    }
                                }
                                eventType2 = eventType;
                                impressionObjectName = eventType2.getObjName();
                            }
                        }
                    }
                } else {
                    eventType2 = eventType;
                    IMProductWithAnalytics iMProductWithAnalytics9 = this.p;
                    if (iMProductWithAnalytics9 == null || (analyticsData4 = iMProductWithAnalytics9.getAnalyticsData()) == null || (impressionObjectName = analyticsData4.getClickObjectName()) == null) {
                        str2 = context2;
                        str3 = "-";
                    }
                }
                str2 = context2;
                str3 = impressionObjectName;
            } else {
                eventType2 = eventType;
                IMProductWithAnalytics iMProductWithAnalytics10 = this.p;
                if (iMProductWithAnalytics10 == null || (analyticsData = iMProductWithAnalytics10.getAnalyticsData()) == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
                    str2 = context2;
                    str3 = "-";
                } else {
                    str2 = context2;
                    str3 = impressionObjectName;
                }
            }
            if (str != null) {
                linkedHashMap.put("storeId", str);
            }
            linkedHashMap.put("hc", "true");
            if (variation2 == null || (itemId = variation2.getItemId()) == null) {
                itemId = "";
            }
            linkedHashMap.put("variantId", itemId);
            String strG = this.f52649h.f74363a.g(str);
            if (strG == null) {
                strG = "";
            }
            linkedHashMap.put("storeIDflag", strG);
            linkedHashMap.put("bl", "IM");
            if (variation2 != null) {
                in.swiggy.android.imCart.listeners.k kVarB = b();
                ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
                kVarB.getClass();
                itemType.getClass();
                FlashSalePrice flashSalePrice = variation2.getPrice().getFlashSalePrice();
                if (flashSalePrice != null && kVarB.W1(variation2.getItemId(), variation2.getSpinId(), itemType) < flashSalePrice.getRedemptionUnits()) {
                    FlashSalePrice flashSalePrice2 = variation2.getPrice().getFlashSalePrice();
                    if (flashSalePrice2 != null) {
                        pricePerUnit = flashSalePrice2.getNonFlashSaleUnitLevelPrice();
                    } else {
                        pricePerUnit = null;
                    }
                } else if (this.w.b) {
                    if (variation2 != null || (price2 = variation2.getPrice()) == null || (maxSaverPrice = price2.getMaxSaverPrice()) == null) {
                        pricePerUnit = null;
                    } else {
                        pricePerUnit = maxSaverPrice.getPricePerUnit();
                    }
                } else if (variation2 != null || (price = variation2.getPrice()) == null) {
                    pricePerUnit = null;
                } else {
                    pricePerUnit = price.getPricePerUnit();
                }
            } else if (this.w.b) {
                if (variation2 != null) {
                    pricePerUnit = null;
                } else {
                    pricePerUnit = null;
                }
            } else if (variation2 != null) {
                pricePerUnit = null;
            } else {
                pricePerUnit = null;
            }
            linkedHashMap.put("ppuFlag", !(pricePerUnit == null || StringsKt.T(pricePerUnit)) ? "True" : "False");
            linkedHashMap.put("ppu", pricePerUnit != null ? pricePerUnit : "");
            IMProductWithAnalytics iMProductWithAnalytics11 = this.p;
            if (iMProductWithAnalytics11 == null || (analyticsData2 = iMProductWithAnalytics11.getAnalyticsData()) == null || (screenName = analyticsData2.getScreenName()) == null) {
                return;
            }
            String str5 = screenName.length() > 0 ? screenName : null;
            if (str5 != null) {
                IMProductWithAnalytics iMProductWithAnalytics12 = this.p;
                if (iMProductWithAnalytics12 != null && (analyticsData3 = iMProductWithAnalytics12.getAnalyticsData()) != null && (value = analyticsData3.getValue()) != null) {
                    str4 = value;
                }
                in.swiggy.android.analytics.gtm.c cVarS = this.f52648g.s(str5, str3, str4, 9999, str2, linkedHashMap);
                int i3 = r.f52642a[eventType2.ordinal()];
                in.swiggy.android.analytics.interfaces.a aVar2 = this.f52648g;
                if (i3 == 1) {
                    aVar2.a(cVarS);
                } else {
                    aVar2.d(cVarS);
                }
            }
        }
    }

    public final void d(Variation variation) {
        ObservableBoolean observableBoolean = this.I;
        if (variation == null) {
            observableBoolean.f(false);
            return;
        }
        in.swiggy.android.imCart.listeners.k kVarB = b();
        ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
        kVarB.getClass();
        itemType.getClass();
        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
        Boolean boolValueOf = Boolean.valueOf(flashSalePrice != null && kVarB.W1(variation.getItemId(), variation.getSpinId(), itemType) <= flashSalePrice.getRedemptionUnits());
        ObservableField observableField = this.A;
        observableField.f(boolValueOf);
        observableBoolean.f(in.swiggy.android.imCart.utils.a.d(variation, b()) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        boolean zE = Intrinsics.e(observableField.b, Boolean.TRUE);
        ObservableField observableField2 = this.x;
        if (zE) {
            observableField2.f("");
            return;
        }
        observableField2.f("₹" + ((int) in.swiggy.android.imCart.utils.a.d(variation, b())));
        this.y.f((!this.w.b || variation.getPrice().getMaxSaverPrice() == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_DISABLED);
    }

    public final void e(Variation variation) {
        ObservableField observableField = this.v;
        ObservableInt observableInt = this.t;
        if (variation == null) {
            observableInt.f(8);
            observableField.f(p0.f83954a);
            return;
        }
        a0 a0VarB = in.swiggy.android.imCart.utils.a.b(variation, this.w.b, false);
        if (a0VarB != null) {
            this.u.f(a0VarB);
            observableInt.f(0);
            observableField.f(p0.f83954a);
        } else {
            observableInt.f(8);
            SalePrice salePrice = variation.getPrice().getSalePrice();
            observableField.f(salePrice != null ? new o0(Integer.valueOf((int) salePrice.getOfferPrice()), variation.getInStock(), 2) : p0.f83954a);
        }
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.a
    public final void f(boolean z) {
        this.n = z;
        Variation variation = this.f52654m;
        if (variation == null) {
            return;
        }
        if (variation.getPrice().getFlashSalePrice() == null) {
            this.w.f(z);
        }
        i(variation);
        e(variation);
        d(variation);
        g(variation);
        h(variation);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae  */
    public final void g(Variation variation) {
        String description;
        String discount;
        List<OfferHighlights> offerHighlights;
        List<OfferHighlights> offerHighlights2;
        if (variation != null) {
            FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
            if (flashSalePrice != null) {
                in.swiggy.android.imCart.listeners.k kVarB = b();
                ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
                kVarB.getClass();
                itemType.getClass();
                FlashSalePrice flashSalePrice2 = variation.getPrice().getFlashSalePrice();
                if (flashSalePrice2 != null && kVarB.W1(variation.getItemId(), variation.getSpinId(), itemType) <= flashSalePrice2.getRedemptionUnits()) {
                    description = variation.getPrice().getOffer().getDescription();
                } else {
                    description = flashSalePrice.getListingDescription();
                    if (description == null) {
                        description = "";
                    }
                }
            } else {
                description = variation.getPrice().getOffer().getDescription();
            }
            FlashSalePrice flashSalePrice3 = variation.getPrice().getFlashSalePrice();
            ArrayList arrayList = null;
            String listingDescription = flashSalePrice3 != null ? flashSalePrice3.getListingDescription() : null;
            MaxSaverPrice maxSaverPrice = variation.getPrice().getMaxSaverPrice();
            if (maxSaverPrice == null || (discount = maxSaverPrice.getDiscount()) == null) {
                discount = "";
            }
            ObservableBoolean observableBoolean = this.w;
            if (observableBoolean.b && variation.getPrice().getMaxSaverPrice() != null) {
                description = discount;
            } else if (StringsKt.T(description)) {
                description = listingDescription;
            }
            this.s.f(description != null ? description : "");
            if (!observableBoolean.b || variation.getPrice().getMaxSaverPrice() == null) {
                Price price = variation.getPrice();
                if (price != null) {
                    SalePrice salePrice = price.getSalePrice();
                    offerHighlights = (salePrice == null || (offerHighlights2 = salePrice.getOfferHighlights()) == null) ? price.getOffer().getOfferHighlights() : offerHighlights2;
                } else {
                    offerHighlights = null;
                }
            } else {
                MaxSaverPrice maxSaverPrice2 = variation.getPrice().getMaxSaverPrice();
                if (maxSaverPrice2 != null) {
                    offerHighlights = maxSaverPrice2.getOfferHighlights();
                } else {
                    offerHighlights = null;
                }
            }
            if (offerHighlights != null) {
                List<OfferHighlights> list = offerHighlights;
                arrayList = new ArrayList(b0.q(list, 10));
                for (OfferHighlights offerHighlights3 : list) {
                    arrayList.add(new in.swiggy.dls.im.componentkit.items.o(8, in.swiggy.android.dlsutils.e.c(offerHighlights3.getTextColor(), "text_color_high_emphasis"), TextStyleV2.BODY3_NEUTRAL_BOLD, offerHighlights3.getText()));
                }
            }
            ((in.swiggy.android.instamart_widgets.multivariant.viewmodel.h) this.N.getF87262a()).R3(arrayList);
        }
    }

    public final void h(Variation variation) {
        Price price;
        Price price2;
        boolean z = false;
        ObservableBoolean observableBoolean = this.w;
        String pricePerUnit = null;
        a0 a0VarB = variation != null ? in.swiggy.android.imCart.utils.a.b(variation, observableBoolean.b, false) : null;
        if (observableBoolean.b && a0VarB != null) {
            z = true;
        }
        if ((a0VarB != null && a0VarB.f83756h && Intrinsics.e(this.A.b, Boolean.TRUE)) || z) {
            pricePerUnit = a0VarB.f83759k;
        } else {
            if (((variation == null || (price2 = variation.getPrice()) == null) ? null : price2.getSalePrice()) != null) {
                SalePrice salePrice = variation.getPrice().getSalePrice();
                if (salePrice != null) {
                    pricePerUnit = salePrice.getUnitLevelPrice();
                }
            } else if (variation != null && (price = variation.getPrice()) != null) {
                pricePerUnit = price.getPricePerUnit();
            }
        }
        ObservableField observableField = this.C;
        if (pricePerUnit == null || StringsKt.T(pricePerUnit) || !((Boolean) this.L.getF87262a()).booleanValue()) {
            observableField.f(Boolean.FALSE);
            return;
        }
        observableField.f(Boolean.TRUE);
        this.E.f(Float.valueOf(z ? 0.6f : 1.0f));
        this.B.f(this.f52647f.d(in.swiggy.dls.im.componentkit.g.im_ck_ppu_price, pricePerUnit));
        this.D.f(z ? TextColor.MAX_SAVER_PRIMARY : TextColor.TEXT_COLOR_LOW_EMPHASIS);
    }

    public final void i(Variation variation) {
        if (variation != null) {
            this.q.f(variation.getQuantitySecondaryDescription().length() == 0 ? variation.getQuantityPrimaryDescription() : androidx.camera.camera2.internal.l.p(variation.getQuantityPrimaryDescription(), " (", variation.getQuantitySecondaryDescription(), ")"));
        }
        IMProductWithAnalytics iMProductWithAnalytics = this.p;
        if (iMProductWithAnalytics == null || iMProductWithAnalytics.getItem() == null || variation == null) {
            return;
        }
        this.H.f(b().W1(variation.getItemId(), variation.getSpinId(), ItemType.SPIN_COLLECTION_ITEM));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        ((c) this.K.getF87262a()).getClass();
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        InstamartProduct item;
        List<Variation> variations;
        iVar.getClass();
        IMProductWithAnalytics iMProductWithAnalytics = this.p;
        Variation variation = (iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null || (variations = item.getVariations()) == null) ? null : (Variation) CollectionsKt.firstOrNull(variations);
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.d;
        ObservableInt observableInt = this.H;
        if (z) {
            observableInt.f(0);
            Variation variation2 = this.f52654m;
            d(variation2);
            g(variation2);
            return;
        }
        if (iVar instanceof in.swiggy.android.imCart.operations.e) {
            in.swiggy.android.imCart.operations.e eVar = (in.swiggy.android.imCart.operations.e) iVar;
            if (!Intrinsics.e(eVar.f52418c, variation != null ? variation.getSpinId() : null)) {
                if (!Intrinsics.e(eVar.b, variation != null ? variation.getItemId() : null)) {
                    return;
                }
            }
            observableInt.f(observableInt.b - eVar.f52419d);
            Variation variation3 = this.f52654m;
            d(variation3);
            g(variation3);
            return;
        }
        if (iVar instanceof in.swiggy.android.imCart.operations.f) {
            in.swiggy.android.imCart.data.l lVar = ((in.swiggy.android.imCart.operations.f) iVar).b;
            Variation variation4 = lVar.f52274c;
            Variation variation5 = lVar.f52274c;
            if (!Intrinsics.e(variation4.getSpinId(), variation != null ? variation.getSpinId() : null)) {
                if (!Intrinsics.e(variation5.getItemId(), variation != null ? variation.getItemId() : null)) {
                    return;
                }
            }
            observableInt.f(b().W1(variation5.getItemId(), variation5.getSpinId(), variation5.getStealDealInfo() != null ? ItemType.STEAL_DEAL : ItemType.SPIN_COLLECTION_ITEM));
            Variation variation6 = this.f52654m;
            d(variation6);
            g(variation6);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        ((c) this.K.getF87262a()).onCleared();
        ((in.swiggy.android.instamart_widgets.multivariant.viewmodel.h) this.N.getF87262a()).onCleared();
    }
}
