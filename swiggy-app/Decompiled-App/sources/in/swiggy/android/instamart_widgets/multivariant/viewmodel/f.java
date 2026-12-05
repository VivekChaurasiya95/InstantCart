package in.swiggy.android.instamart_widgets.multivariant.viewmodel;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import com.google.gson.JsonObject;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.imCart.listeners.n;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.CustomizationItemType;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.ItemCustomization;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.DisplayStyle;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.im.feature.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.mvvm.lifecycle.a implements in.swiggy.android.imCart.listeners.b, in.swiggy.swiggy.mxn_kit.multivariant.a, n {
    public final Lazy A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.c f54698a;
    public final in.swiggy.android.instamart_widgets_kit.multivariant.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f54699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f54700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f54701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f54702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f54703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function2 f54704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f54705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f54706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f54707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HeaderStyling f54708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.decorations.d f54709m;
    public final in.swiggy.android.instamart_widgets.colorvariant.c n;
    public final in.swiggy.android.instamart_widgets.imagevariant.c o;
    public final in.swiggy.android.instamart_widgets.quantityvariant.c p;
    public final in.swiggy.android.instamart_widgets.sizevariant.c q;
    public String r;
    public dagger.a s;
    public dagger.a t;
    public dagger.a u;
    public dagger.a v;
    public final Lazy w;
    public final Lazy x;
    public final ObservableArrayList y;
    public final Lazy z;

    public f(in.swiggy.android.tejas.commons.feature.c cVar, in.swiggy.android.instamart_widgets_kit.multivariant.a aVar, j jVar, boolean z, boolean z2, i iVar, k kVar, Function2 function2, Function1 function1, boolean z3, String str, HeaderStyling headerStyling, in.swiggy.android.commonsui.view.decorations.d dVar, in.swiggy.android.instamart_widgets.colorvariant.c cVar2, in.swiggy.android.instamart_widgets.imagevariant.c cVar3, in.swiggy.android.instamart_widgets.quantityvariant.c cVar4, in.swiggy.android.instamart_widgets.sizevariant.c cVar5) {
        cVar.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        this.f54698a = cVar;
        this.b = aVar;
        this.f54699c = jVar;
        this.f54700d = z;
        this.f54701e = z2;
        this.f54702f = iVar;
        this.f54703g = kVar;
        this.f54704h = function2;
        this.f54705i = function1;
        this.f54706j = z3;
        this.f54707k = str;
        this.f54708l = headerStyling;
        this.f54709m = dVar;
        this.n = cVar2;
        this.o = cVar3;
        this.p = cVar4;
        this.q = cVar5;
        this.r = "";
        this.w = LazyKt.lazy(new in.swiggy.android.instamart_base.product.a(23));
        final int i2 = 0;
        this.x = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0(this) { // from class: in.swiggy.android.instamart_widgets.multivariant.viewmodel.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                f fVar = this.b;
                switch (i3) {
                    case 0:
                        dagger.a aVar2 = fVar.v;
                        if (aVar2 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar2.get()).f51724a);
                        }
                        Intrinsics.l("gridWidgetViewMappingRegistry");
                        throw null;
                    default:
                        dagger.a aVar3 = fVar.t;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar3.get();
                        obj.getClass();
                        y yVar = (y) obj;
                        dagger.a aVar4 = fVar.s;
                        if (aVar4 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar4.get();
                        dagger.a aVar5 = fVar.u;
                        if (aVar5 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj2 = aVar5.get();
                        obj2.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj2);
                }
            }
        });
        this.y = new ObservableArrayList();
        this.z = LazyKt.lazy(new in.swiggy.android.instamart_base.product.a(24));
        final int i3 = 1;
        this.A = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.multivariant.viewmodel.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                f fVar = this.b;
                switch (i4) {
                    case 0:
                        dagger.a aVar2 = fVar.v;
                        if (aVar2 != null) {
                            return new HashMap(((in.swiggy.android.gridsectionfactory.view.a) aVar2.get()).f51724a);
                        }
                        Intrinsics.l("gridWidgetViewMappingRegistry");
                        throw null;
                    default:
                        dagger.a aVar3 = fVar.t;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar3.get();
                        obj.getClass();
                        y yVar = (y) obj;
                        dagger.a aVar4 = fVar.s;
                        if (aVar4 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) aVar4.get();
                        dagger.a aVar5 = fVar.u;
                        if (aVar5 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj2 = aVar5.get();
                        obj2.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, (SharedPreferences) obj2);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    public final void F0(String str, String str2) {
        in.swiggy.android.tejas.commons.feature.e eVar;
        in.swiggy.android.tejas.commons.feature.g gVar;
        InstamartProduct item;
        List options;
        List options2;
        Object next;
        Object next2;
        InstamartProduct item2;
        InstamartProduct item3;
        InstamartProduct item4;
        List options3;
        in.swiggy.android.tejas.commons.feature.g gVar2;
        Iterator it;
        Object next3;
        Object next4;
        in.swiggy.android.instamart_widgets_kit.multivariant.a aVar = this.b;
        IMProductWithAnalytics iMProductWithAnalytics = aVar.f55026a;
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.tejas.commons.feature.c cVar = this.f54698a;
        List<in.swiggy.android.tejas.commons.feature.e> presentationInfo = cVar.getPresentationInfo();
        String parentProductId = null;
        if (presentationInfo != null) {
            for (in.swiggy.android.tejas.commons.feature.e eVar2 : presentationInfo) {
                List options4 = eVar2.getOptions();
                if (options4 != null) {
                    Iterator it2 = options4.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next4 = null;
                            break;
                        }
                        next4 = it2.next();
                    } while (!Intrinsics.e(((in.swiggy.android.tejas.commons.feature.g) next4).getId(), str2));
                    gVar2 = (in.swiggy.android.tejas.commons.feature.g) next4;
                    if (gVar2 == null) {
                        options3 = eVar2.getOptions();
                        if (options3 != null) {
                            it = options3.iterator();
                            do {
                                if (it.hasNext()) {
                                    next3 = null;
                                    break;
                                }
                                next3 = it.next();
                            } while (!Intrinsics.e(((in.swiggy.android.tejas.commons.feature.g) next3).getId(), eVar2.getSelectedVariantId()));
                            gVar2 = (in.swiggy.android.tejas.commons.feature.g) next3;
                        } else {
                            gVar2 = null;
                        }
                    }
                } else {
                    options3 = eVar2.getOptions();
                    if (options3 != null) {
                        it = options3.iterator();
                        do {
                            if (it.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it.next();
                        } while (!Intrinsics.e(((in.swiggy.android.tejas.commons.feature.g) next3).getId(), eVar2.getSelectedVariantId()));
                        gVar2 = (in.swiggy.android.tejas.commons.feature.g) next3;
                    } else {
                        gVar2 = null;
                    }
                }
                arrayList.add(new in.swiggy.android.tejas.im.feature.a(eVar2.getId(), gVar2 != null ? gVar2.getId() : null));
            }
        }
        String productId = (iMProductWithAnalytics == null || (item4 = iMProductWithAnalytics.getItem()) == null) ? null : item4.getProductId();
        String parentProductId2 = (iMProductWithAnalytics == null || (item3 = iMProductWithAnalytics.getItem()) == null) ? null : item3.getParentProductId();
        String frontSpinId = iMProductWithAnalytics != null ? iMProductWithAnalytics.getFrontSpinId() : null;
        String str3 = aVar.f55032h;
        in.swiggy.android.tejas.im.feature.k kVar = new in.swiggy.android.tejas.im.feature.k(productId, parentProductId2, null, null, null, arrayList, new l(frontSpinId, (iMProductWithAnalytics == null || (item2 = iMProductWithAnalytics.getItem()) == null) ? null : String.valueOf(item2.getInStock()), str3 != null ? StringsKt.toIntOrNull(str3) : null), 28);
        List presentationInfo2 = cVar.getPresentationInfo();
        if (presentationInfo2 != null) {
            Iterator it3 = presentationInfo2.iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
            } while (!Intrinsics.e(((in.swiggy.android.tejas.commons.feature.e) next2).getId(), str));
            eVar = (in.swiggy.android.tejas.commons.feature.e) next2;
        } else {
            eVar = null;
        }
        List presentationInfo3 = cVar.getPresentationInfo();
        int iIndexOf = -1;
        int iIndexOf2 = presentationInfo3 != null ? presentationInfo3.indexOf(eVar) : -1;
        if (eVar == null || (options2 = eVar.getOptions()) == null) {
            gVar = null;
        } else {
            Iterator it4 = options2.iterator();
            do {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
            } while (!Intrinsics.e(((in.swiggy.android.tejas.commons.feature.g) next).getId(), str2));
            gVar = (in.swiggy.android.tejas.commons.feature.g) next;
        }
        if (eVar != null && (options = eVar.getOptions()) != null) {
            iIndexOf = options.indexOf(gVar);
        }
        d dVar = (eVar == null || gVar == null) ? null : new d(iIndexOf2, iIndexOf, eVar, gVar);
        if (dVar != null) {
            in.swiggy.android.tejas.commons.feature.g gVar3 = dVar.f54695c;
            LinkedHashMap linkedHashMapI = p0.i(new Pair("variant_attribute_array", s.v(dVar.b, dVar.f54696d, dVar.f54694a, gVar3)));
            if (iMProductWithAnalytics != null && (item = iMProductWithAnalytics.getItem()) != null) {
                parentProductId = item.getParentProductId();
            }
            s.m(linkedHashMapI, parentProductId, gVar3);
            I0(EventType.CLICK_ITEM_VARIATE_ATTRIBUTE, linkedHashMapI);
        }
        this.f54704h.invoke(kVar, (String) this.w.getF87262a());
    }

    public final void I0(EventType eventType, LinkedHashMap linkedHashMap) {
        Map<String, String> extraData;
        String str;
        String context;
        String str2;
        String screenName;
        String value;
        InstamartProduct item;
        List<Variation> variations;
        Variation variation;
        String storeId;
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        String context2;
        InstamartProduct item2;
        InstamartProduct item3;
        InstamartProduct item4;
        AnalyticsData analyticsData3;
        Map<String, String> extraData2;
        HashMap map = new HashMap();
        in.swiggy.android.instamart_widgets_kit.multivariant.a aVar = this.b;
        Map map2 = aVar.f55033i;
        if (map2 != null) {
            map.putAll(map2);
        }
        map.putAll(linkedHashMap);
        IMProductWithAnalytics iMProductWithAnalytics = aVar.f55026a;
        boolean z = aVar.b;
        ArrayList arrayList = aVar.f55027c;
        ObservableField observableField = aVar.f55028d;
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f55029e;
        HashMap map3 = aVar.f55030f;
        String str3 = aVar.f55032h;
        observableField.getClass();
        aVar2.getClass();
        in.swiggy.android.instamart_widgets_kit.multivariant.a aVar3 = new in.swiggy.android.instamart_widgets_kit.multivariant.a(iMProductWithAnalytics, z, arrayList, observableField, aVar2, map3, eventType, str3, map);
        String objName = null;
        if ((iMProductWithAnalytics != null ? iMProductWithAnalytics.getAnalyticsData() : null) != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (iMProductWithAnalytics != null && (analyticsData3 = iMProductWithAnalytics.getAnalyticsData()) != null && (extraData2 = analyticsData3.getExtraData()) != null) {
                linkedHashMap2.putAll(extraData2);
            }
            in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap2, map3, BusinessLine.Instamart, 1, 1, 1, 1, new in.swiggy.android.instamart_widgets.pdp.infocard.d(aVar3, 6));
            linkedHashMap2.put("fullScreen", String.valueOf(z));
            linkedHashMap2.put("oos-flag", String.valueOf(iMProductWithAnalytics == null || (item3 = iMProductWithAnalytics.getItem()) == null || !item3.isAvailable() || (item4 = iMProductWithAnalytics.getItem()) == null || !item4.getInStock()));
            linkedHashMap2.put("flashSale", String.valueOf(Intrinsics.e(observableField.e(), Boolean.TRUE)));
            if (iMProductWithAnalytics != null && (item2 = iMProductWithAnalytics.getItem()) != null) {
                com.google.android.play.core.splitinstall.l.h(linkedHashMap2, item2);
            }
            int i2 = eventType == null ? -1 : in.swiggy.android.instamart_widgets_kit.multivariant.b.f55034a[eventType.ordinal()];
            if (i2 == 1) {
                objName = EventType.ATTRIBUTE_GUIDE_CLICK.getObjName();
            } else if (i2 == 2) {
                objName = EventType.ATTRIBUTE_GUIDE_IMPRESSION.getObjName();
            } else if (iMProductWithAnalytics != null && (analyticsData2 = iMProductWithAnalytics.getAnalyticsData()) != null && (context2 = analyticsData2.getContext()) != null && StringsKt.K(context2, "adTrackingId", false) && eventType != EventType.CLICK_DEC) {
                objName = androidx.camera.camera2.internal.l.o(eventType != null ? eventType.getObjName() : null, "-ad");
            } else if (eventType != null) {
                objName = eventType.getObjName();
            }
            String str4 = objName;
            if (str3 != null) {
                linkedHashMap2.put("storeId", str3);
            }
            if (eventType == EventType.ATTRIBUTE_GUIDE_IMPRESSION || eventType == EventType.ATTRIBUTE_GUIDE_CLICK || eventType == EventType.IMPRESSION_ITEM_VARIATE_ATTRIBUTE || eventType == EventType.CLICK_ITEM_VARIATE_ATTRIBUTE) {
                linkedHashMap2.clear();
                linkedHashMap2.putAll(map);
                AnalyticsData analyticsData4 = iMProductWithAnalytics.getAnalyticsData();
                if (analyticsData4 != null && (extraData = analyticsData4.getExtraData()) != null && (str = extraData.get("hc")) != null) {
                }
            }
            linkedHashMap2.put("bl", "IM");
            String str5 = "";
            if (iMProductWithAnalytics == null || (analyticsData = iMProductWithAnalytics.getAnalyticsData()) == null || (context = analyticsData.getContext()) == null) {
                context = "";
            }
            try {
                JsonObject jsonObject = (JsonObject) in.swiggy.android.tejas.commons.utils.a.a().a(context, JsonObject.class);
                if (!jsonObject.has("store_id")) {
                    if (iMProductWithAnalytics != null && (item = iMProductWithAnalytics.getItem()) != null && (variations = item.getVariations()) != null && (variation = (Variation) CollectionsKt.firstOrNull(variations)) != null && (storeId = variation.getStoreId()) != null) {
                        str5 = storeId;
                    }
                    jsonObject.addProperty("store_id", str5);
                }
                String strC = in.swiggy.android.tejas.commons.utils.a.a().c(jsonObject);
                strC.getClass();
                str2 = strC;
            } catch (Exception unused) {
                str2 = context;
            }
            AnalyticsData analyticsData5 = iMProductWithAnalytics.getAnalyticsData();
            if (analyticsData5 == null || (screenName = analyticsData5.getScreenName()) == null) {
                screenName = "store-item-view-instamart";
            }
            AnalyticsData analyticsData6 = iMProductWithAnalytics.getAnalyticsData();
            if (analyticsData6 == null || (value = analyticsData6.getValue()) == null) {
                value = "-";
            }
            in.swiggy.android.analytics.gtm.c cVarS = aVar3.f55029e.s(screenName, str4, value, 0, str2, linkedHashMap2);
            int i3 = eventType != null ? in.swiggy.android.instamart_widgets_kit.multivariant.b.f55034a[eventType.ordinal()] : -1;
            if (i3 == 2 || i3 == 3) {
                aVar2.a(cVarS);
            } else {
                aVar2.d(cVarS);
            }
        }
    }

    public final void K0(in.swiggy.android.tejas.commons.feature.e eVar) {
        InstamartProduct item;
        LinkedHashMap linkedHashMapI = p0.i(new Pair("variant_attribute_array", s.u(this.f54698a, eVar)));
        in.swiggy.android.tejas.commons.feature.g gVarT = s.t(eVar);
        IMProductWithAnalytics iMProductWithAnalytics = this.b.f55026a;
        s.m(linkedHashMapI, (iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null) ? null : item.getParentProductId(), gVarT);
        I0(EventType.ATTRIBUTE_GUIDE_CLICK, linkedHashMapI);
        this.f54705i.invoke(eVar);
    }

    @Override // in.swiggy.swiggy.mxn_kit.multivariant.a
    public final String V() {
        return this.r;
    }

    @Override // in.swiggy.swiggy.mxn_kit.multivariant.a
    public final void Y(String str) {
        str.getClass();
        this.r = str;
    }

    @Override // in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList;
        for (in.swiggy.android.mvvm.base.a aVar : this.y) {
            in.swiggy.android.instamart_widgets.quantityvariant.b bVar = aVar instanceof in.swiggy.android.instamart_widgets.quantityvariant.b ? (in.swiggy.android.instamart_widgets.quantityvariant.b) aVar : null;
            if (bVar != null && (observableArrayList = bVar.f54868m) != null) {
                for (in.swiggy.android.mvvm.base.a aVar2 : observableArrayList) {
                    if (aVar2 instanceof n) {
                        ((n) aVar2).f(z);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:122:0x021e  */
    /* JADX WARN: Code duplicated, block: B:135:0x023a  */
    /* JADX WARN: Code duplicated, block: B:221:0x0355  */
    /* JADX WARN: Code duplicated, block: B:357:0x0602  */
    /* JADX WARN: Code duplicated, block: B:81:0x01aa  */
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
    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        InstamartProduct item;
        InstamartProduct item2;
        List<in.swiggy.android.tejas.commons.feature.e> presentationInfo;
        IMProductWithAnalytics iMProductWithAnalytics;
        boolean z;
        Object next;
        in.swiggy.android.instamart_widgets.sizevariant.e eVar;
        in.swiggy.android.tejas.commons.feature.g gVar;
        InstamartProduct item3;
        ItemCustomization itemCustomization;
        Object next2;
        in.swiggy.android.instamart_widgets.imagevariant.e eVar2;
        in.swiggy.android.tejas.commons.feature.g gVar2;
        Object next3;
        in.swiggy.android.instamart_widgets.quantityvariant.e eVar3;
        in.swiggy.android.tejas.commons.feature.g gVar3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        in.swiggy.android.tejas.commons.feature.d offerApplied;
        String listingDescription;
        in.swiggy.android.tejas.commons.feature.b offerPrice;
        String units;
        in.swiggy.android.tejas.commons.feature.b mrp;
        String units2;
        in.swiggy.android.tejas.commons.feature.d offerApplied2;
        String listingDescription2;
        SalePrice salePrice;
        in.swiggy.android.instamart_widgets.colorvariant.c cVar;
        Object next4;
        in.swiggy.android.instamart_widgets.colorvariant.e eVar4;
        in.swiggy.android.tejas.commons.feature.g gVar4;
        IMProductWithAnalytics iMProductWithAnalytics2 = this.b.f55026a;
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.tejas.commons.feature.c cVar2 = this.f54698a;
        boolean z7 = false;
        z7 = false;
        z7 = false;
        if (cVar2 != null && (presentationInfo = cVar2.getPresentationInfo()) != null) {
            for (in.swiggy.android.tejas.commons.feature.e eVar5 : presentationInfo) {
                DisplayStyle displayStyle = eVar5.getDisplayStyle();
                int i2 = displayStyle == null ? -1 : e.f54697a[displayStyle.ordinal()];
                Lazy lazy = this.A;
                Lazy lazy2 = this.z;
                if (i2 != 1) {
                    k kVar = this.f54703g;
                    i iVar = this.f54702f;
                    j jVar = this.f54699c;
                    if (i2 != 2) {
                        if (i2 == 3 || i2 == 4) {
                            in.swiggy.android.instamart_widgets.quantityvariant.c cVar3 = this.p;
                            if (cVar3 != null) {
                                a aVar = new a(this, 3);
                                b bVar = new b(this, 3);
                                in.swiggy.dls.componentkit.util.d dVar = (in.swiggy.dls.componentkit.util.d) lazy2.getF87262a();
                                jVar.getClass();
                                iVar.getClass();
                                kVar.getClass();
                                iMProductWithAnalytics = iMProductWithAnalytics2;
                                in.swiggy.android.instamart_widgets.quantityvariant.b bVar2 = new in.swiggy.android.instamart_widgets.quantityvariant.b(eVar5, jVar, iVar, this.f54701e, this.f54700d, kVar, aVar, bVar, this.f54706j, this.f54707k, dVar, this.f54708l);
                                cVar3.f54869a.injectMembers(bVar2);
                                ObservableArrayList observableArrayList = bVar2.f54868m;
                                observableArrayList.clear();
                                in.swiggy.android.instamart_widgets_kit.multivariant.c cVar4 = new in.swiggy.android.instamart_widgets_kit.multivariant.c();
                                List<in.swiggy.android.tejas.commons.feature.g> options = eVar5.getOptions();
                                if (options != null) {
                                    for (in.swiggy.android.tejas.commons.feature.g gVar5 : options) {
                                        if (cVar4.f55035a) {
                                            z3 = true;
                                        } else {
                                            in.swiggy.android.tejas.commons.feature.f price = gVar5.getPrice();
                                            if ((price != null ? price.getMaxSaverPrice() : null) != null) {
                                                z3 = true;
                                            } else {
                                                in.swiggy.android.tejas.commons.feature.f price2 = gVar5.getPrice();
                                                if ((price2 != null ? price2.getFlashSalePriceDetails() : null) != null) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                            }
                                        }
                                        cVar4.f55035a = z3;
                                        if (!cVar4.b) {
                                            in.swiggy.android.tejas.commons.feature.f price3 = gVar5.getPrice();
                                            if (((price3 == null || (salePrice = price3.getSalePrice()) == null) ? null : Double.valueOf(salePrice.getOfferPrice())) != null) {
                                                in.swiggy.android.tejas.commons.feature.f price4 = gVar5.getPrice();
                                                if ((price4 != null ? price4.getMaxSaverPrice() : null) == null) {
                                                    in.swiggy.android.tejas.commons.feature.f price5 = gVar5.getPrice();
                                                    z4 = (price5 != null ? price5.getFlashSalePriceDetails() : null) == null;
                                                }
                                            }
                                        }
                                        cVar4.b = z4;
                                        if (!cVar4.f55036c) {
                                            in.swiggy.android.tejas.commons.feature.f price6 = gVar5.getPrice();
                                            if ((price6 != null ? price6.getOfferApplied() : null) != null) {
                                                in.swiggy.android.tejas.commons.feature.f price7 = gVar5.getPrice();
                                                z5 = ((price7 == null || (offerApplied2 = price7.getOfferApplied()) == null || (listingDescription2 = offerApplied2.getListingDescription()) == null) ? 0 : listingDescription2.length()) > 0;
                                            }
                                        }
                                        cVar4.f55036c = z5;
                                        if (cVar4.f55038e) {
                                            z6 = true;
                                        } else {
                                            String subtext = gVar5.getSubtext();
                                            if (subtext == null || StringsKt.T(subtext)) {
                                                z6 = false;
                                            } else {
                                                z6 = true;
                                            }
                                        }
                                        cVar4.f55038e = z6;
                                        int i3 = cVar4.f55039f;
                                        String text = gVar5.getText();
                                        cVar4.f55039f = Math.max(i3, text != null ? text.length() : 0);
                                        int i4 = cVar4.f55040g;
                                        in.swiggy.android.tejas.commons.feature.f price8 = gVar5.getPrice();
                                        int length = ((price8 == null || (mrp = price8.getMrp()) == null || (units2 = mrp.getUnits()) == null) ? 0 : units2.length()) + 1;
                                        in.swiggy.android.tejas.commons.feature.f price9 = gVar5.getPrice();
                                        cVar4.f55040g = Math.max(i4, ((price9 == null || (offerPrice = price9.getOfferPrice()) == null || (units = offerPrice.getUnits()) == null) ? 0 : units.length()) + 1 + length + 1);
                                        int i5 = cVar4.f55041h;
                                        in.swiggy.android.tejas.commons.feature.f price10 = gVar5.getPrice();
                                        cVar4.f55041h = Math.max(i5, (price10 == null || (offerApplied = price10.getOfferApplied()) == null || (listingDescription = offerApplied.getListingDescription()) == null) ? 0 : listingDescription.length());
                                        cVar4.f55042i = Math.max(Math.max(cVar4.f55039f, cVar4.f55040g), cVar4.f55041h);
                                    }
                                }
                                if (cVar4.f55035a) {
                                    cVar4.b = false;
                                }
                                List<in.swiggy.android.tejas.commons.feature.g> options2 = eVar5.getOptions();
                                if (options2 != null) {
                                    for (in.swiggy.android.tejas.commons.feature.g gVar6 : options2) {
                                        if (bVar2.f54864i) {
                                            if (!cVar4.f55037d) {
                                                in.swiggy.android.tejas.commons.feature.f price11 = gVar6.getPrice();
                                                FlashSalePrice flashSalePriceDetails = price11 != null ? price11.getFlashSalePriceDetails() : null;
                                                if (!(bVar2.f54860e && (flashSalePriceDetails != null && !StringsKt.T(flashSalePriceDetails.getNonFlashSaleUnitLevelPrice())))) {
                                                    in.swiggy.android.tejas.commons.feature.f price12 = gVar6.getPrice();
                                                    MaxSaverPrice maxSaverPrice = price12 != null ? price12.getMaxSaverPrice() : null;
                                                    if (!(bVar2.f54859d && (maxSaverPrice != null && !StringsKt.T(maxSaverPrice.getPricePerUnit())))) {
                                                        in.swiggy.android.tejas.commons.feature.f price13 = gVar6.getPrice();
                                                        String unitLevelPrice = price13 != null ? price13.getUnitLevelPrice() : null;
                                                        if (!((unitLevelPrice == null || StringsKt.T(unitLevelPrice) || cVar4.f55035a) ? false : true)) {
                                                            z2 = false;
                                                        }
                                                    }
                                                }
                                            }
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        cVar4.f55037d = z2;
                                    }
                                }
                                List<in.swiggy.android.tejas.commons.feature.g> options3 = eVar5.getOptions();
                                if (options3 != null) {
                                    for (in.swiggy.android.tejas.commons.feature.g gVar7 : options3) {
                                        DisplayStyle displayStyle2 = eVar5.getDisplayStyle();
                                        if (displayStyle2 == null) {
                                            displayStyle2 = DisplayStyle.DISPLAY_STYLE_WITH_IMAGE_TEXT_AND_PRICE;
                                        }
                                        in.swiggy.android.instamart_widgets_kit.multivariant.c cVar5 = cVar4;
                                        in.swiggy.android.instamart_widgets.quantityvariant.e eVar6 = new in.swiggy.android.instamart_widgets.quantityvariant.e(gVar7, displayStyle2, bVar2.b, bVar2.f54858c, bVar2.f54859d, bVar2.f54860e, bVar2.f54861f, cVar5, bVar2.f54864i, new in.swiggy.android.food.feature.offers.bottomsheet.a(bVar2, 21));
                                        eVar6.init();
                                        observableArrayList.add(eVar6);
                                        cVar4 = cVar5;
                                    }
                                }
                                String selectedVariantId = eVar5.getSelectedVariantId();
                                if (selectedVariantId != null) {
                                    Iterator it = observableArrayList.iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            next3 = null;
                                            break;
                                        } else {
                                            next3 = it.next();
                                            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) next3;
                                            eVar3 = aVar2 instanceof in.swiggy.android.instamart_widgets.quantityvariant.e ? (in.swiggy.android.instamart_widgets.quantityvariant.e) aVar2 : null;
                                        }
                                    } while (!Intrinsics.e((eVar3 == null || (gVar3 = eVar3.f54871a) == null) ? null : gVar3.getId(), selectedVariantId));
                                    in.swiggy.android.instamart_widgets.quantityvariant.e eVar7 = next3 instanceof in.swiggy.android.instamart_widgets.quantityvariant.e ? (in.swiggy.android.instamart_widgets.quantityvariant.e) next3 : null;
                                    int iIndexOf = observableArrayList.indexOf(eVar7);
                                    if (iIndexOf > 0) {
                                        bVar2.q.f(Integer.valueOf(iIndexOf));
                                    }
                                    if (eVar7 != null) {
                                        bVar2.a(eVar7, false);
                                    }
                                }
                                arrayList.add(bVar2);
                            }
                        } else if (i2 == 5 && (cVar = this.n) != null) {
                            in.swiggy.android.imCart.listeners.k kVar2 = (in.swiggy.android.imCart.listeners.k) lazy.getF87262a();
                            a aVar3 = new a(this, z7 ? 1 : 0);
                            b bVar3 = new b(this, z7 ? 1 : 0);
                            in.swiggy.dls.componentkit.util.d dVar2 = (in.swiggy.dls.componentkit.util.d) lazy2.getF87262a();
                            jVar.getClass();
                            iVar.getClass();
                            kVar2.getClass();
                            kVar.getClass();
                            in.swiggy.android.instamart_widgets.colorvariant.b bVar4 = new in.swiggy.android.instamart_widgets.colorvariant.b(iVar, jVar, kVar2, aVar3, bVar3, kVar, eVar5, this.f54708l, dVar2);
                            cVar.f54494a.injectMembers(bVar4);
                            ObservableArrayList observableArrayList2 = bVar4.f54488h;
                            observableArrayList2.clear();
                            List options4 = eVar5.getOptions();
                            if (options4 != null) {
                                Iterator it2 = options4.iterator();
                                while (it2.hasNext()) {
                                    in.swiggy.android.instamart_widgets.colorvariant.e eVar8 = new in.swiggy.android.instamart_widgets.colorvariant.e((in.swiggy.android.tejas.commons.feature.g) it2.next(), bVar4.b, bVar4.f54483c, new in.swiggy.android.food.feature.offers.bottomsheet.a(bVar4, 19));
                                    eVar8.init();
                                    observableArrayList2.add(eVar8);
                                }
                            }
                            String selectedVariantId2 = eVar5.getSelectedVariantId();
                            if (selectedVariantId2 != null) {
                                Iterator it3 = observableArrayList2.iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        next4 = null;
                                        break;
                                    } else {
                                        next4 = it3.next();
                                        in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) next4;
                                        eVar4 = aVar4 instanceof in.swiggy.android.instamart_widgets.colorvariant.e ? (in.swiggy.android.instamart_widgets.colorvariant.e) aVar4 : null;
                                    }
                                } while (!Intrinsics.e((eVar4 == null || (gVar4 = eVar4.f54496a) == null) ? null : gVar4.getId(), selectedVariantId2));
                                in.swiggy.android.instamart_widgets.colorvariant.e eVar9 = next4 instanceof in.swiggy.android.instamart_widgets.colorvariant.e ? (in.swiggy.android.instamart_widgets.colorvariant.e) next4 : null;
                                int iIndexOf2 = observableArrayList2.indexOf(eVar9);
                                if (iIndexOf2 > 0) {
                                    bVar4.f54492l.f(Integer.valueOf(iIndexOf2));
                                }
                                if (eVar9 != null) {
                                    bVar4.a(eVar9, z7);
                                }
                            }
                            arrayList.add(bVar4);
                        }
                        iMProductWithAnalytics = iMProductWithAnalytics2;
                        z = z7 ? 1 : 0;
                    } else {
                        iMProductWithAnalytics = iMProductWithAnalytics2;
                        in.swiggy.android.instamart_widgets.imagevariant.c cVar6 = this.o;
                        if (cVar6 != null) {
                            in.swiggy.android.imCart.listeners.k kVar3 = (in.swiggy.android.imCart.listeners.k) lazy.getF87262a();
                            a aVar5 = new a(this, 2);
                            b bVar5 = new b(this, 2);
                            in.swiggy.dls.componentkit.util.d dVar3 = (in.swiggy.dls.componentkit.util.d) lazy2.getF87262a();
                            jVar.getClass();
                            iVar.getClass();
                            kVar.getClass();
                            kVar3.getClass();
                            in.swiggy.android.instamart_widgets.imagevariant.b bVar6 = new in.swiggy.android.instamart_widgets.imagevariant.b(iVar, jVar, kVar3, aVar5, bVar5, kVar, eVar5, this.f54708l, dVar3);
                            cVar6.f54605a.injectMembers(bVar6);
                            ObservableArrayList observableArrayList3 = bVar6.f54600i;
                            observableArrayList3.clear();
                            int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                            List options5 = eVar5.getOptions();
                            if (options5 != null) {
                                Iterator it4 = options5.iterator();
                                while (it4.hasNext()) {
                                    in.swiggy.android.instamart_widgets.imagevariant.e eVar10 = new in.swiggy.android.instamart_widgets.imagevariant.e((in.swiggy.android.tejas.commons.feature.g) it4.next(), bVar6.b, bVar6.f54594c, iN, bVar6.f54595d, new in.swiggy.android.food.feature.offers.bottomsheet.a(bVar6, 20));
                                    eVar10.init();
                                    observableArrayList3.add(eVar10);
                                }
                            }
                            String selectedVariantId3 = eVar5.getSelectedVariantId();
                            if (selectedVariantId3 != null) {
                                Iterator it5 = observableArrayList3.iterator();
                                do {
                                    if (!it5.hasNext()) {
                                        next2 = null;
                                        break;
                                    } else {
                                        next2 = it5.next();
                                        in.swiggy.android.mvvm.base.a aVar6 = (in.swiggy.android.mvvm.base.a) next2;
                                        eVar2 = aVar6 instanceof in.swiggy.android.instamart_widgets.imagevariant.e ? (in.swiggy.android.instamart_widgets.imagevariant.e) aVar6 : null;
                                    }
                                } while (!Intrinsics.e((eVar2 == null || (gVar2 = eVar2.f54607a) == null) ? null : gVar2.getId(), selectedVariantId3));
                                in.swiggy.android.instamart_widgets.imagevariant.e eVar11 = next2 instanceof in.swiggy.android.instamart_widgets.imagevariant.e ? (in.swiggy.android.instamart_widgets.imagevariant.e) next2 : null;
                                int iIndexOf3 = observableArrayList3.indexOf(eVar11);
                                if (iIndexOf3 > 0) {
                                    bVar6.f54604m.f(Integer.valueOf(iIndexOf3));
                                }
                                if (eVar11 != null) {
                                    bVar6.a(eVar11, false);
                                }
                            }
                            arrayList.add(bVar6);
                        }
                    }
                    z = false;
                } else {
                    iMProductWithAnalytics = iMProductWithAnalytics2;
                    in.swiggy.android.instamart_widgets.sizevariant.c cVar7 = this.q;
                    if (cVar7 != null) {
                        in.swiggy.android.imCart.listeners.k kVar4 = (in.swiggy.android.imCart.listeners.k) lazy.getF87262a();
                        a aVar7 = new a(this, 1);
                        b bVar7 = new b(this, 1);
                        in.swiggy.dls.componentkit.util.d dVar4 = (in.swiggy.dls.componentkit.util.d) lazy2.getF87262a();
                        boolean z8 = ((iMProductWithAnalytics == null || (item3 = iMProductWithAnalytics.getItem()) == null || (itemCustomization = item3.getItemCustomization()) == null) ? null : itemCustomization.getItemType()) == CustomizationItemType.DIGITAL_GIFT_CARD;
                        kVar4.getClass();
                        in.swiggy.android.instamart_widgets.sizevariant.b bVar8 = new in.swiggy.android.instamart_widgets.sizevariant.b(eVar5, kVar4, aVar7, bVar7, dVar4, this.f54708l, z8);
                        cVar7.f54919a.injectMembers(bVar8);
                        ObservableArrayList observableArrayList4 = bVar8.f54913h;
                        observableArrayList4.clear();
                        in.swiggy.android.instamart_widgets_kit.multivariant.c cVar8 = new in.swiggy.android.instamart_widgets_kit.multivariant.c();
                        ArrayList arrayList2 = new ArrayList();
                        List<in.swiggy.android.tejas.commons.feature.g> options6 = eVar5.getOptions();
                        if (options6 != null) {
                            for (in.swiggy.android.tejas.commons.feature.g gVar8 : options6) {
                                String text2 = gVar8.getText();
                                if (text2 == null) {
                                    text2 = "";
                                }
                                arrayList2.add(text2);
                                String text3 = gVar8.getText();
                                cVar8.f55042i = Math.max(text3 != null ? text3.length() : 0, cVar8.f55042i);
                            }
                        }
                        cVar8.f55043j = arrayList2;
                        List options7 = eVar5.getOptions();
                        if (options7 != null) {
                            Iterator it6 = options7.iterator();
                            while (it6.hasNext()) {
                                in.swiggy.android.instamart_widgets.sizevariant.e eVar12 = new in.swiggy.android.instamart_widgets.sizevariant.e((in.swiggy.android.tejas.commons.feature.g) it6.next(), cVar8, bVar8.b, new in.swiggy.android.food.feature.offers.bottomsheet.a(bVar8, 22));
                                eVar12.b();
                                observableArrayList4.add(eVar12);
                            }
                        }
                        String selectedVariantId4 = eVar5.getSelectedVariantId();
                        if (selectedVariantId4 != null) {
                            Iterator it7 = observableArrayList4.iterator();
                            do {
                                if (!it7.hasNext()) {
                                    next = null;
                                    break;
                                } else {
                                    next = it7.next();
                                    in.swiggy.android.mvvm.base.a aVar8 = (in.swiggy.android.mvvm.base.a) next;
                                    eVar = aVar8 instanceof in.swiggy.android.instamart_widgets.sizevariant.e ? (in.swiggy.android.instamart_widgets.sizevariant.e) aVar8 : null;
                                }
                            } while (!Intrinsics.e((eVar == null || (gVar = eVar.f54921a) == null) ? null : gVar.getId(), selectedVariantId4));
                            in.swiggy.android.instamart_widgets.sizevariant.e eVar13 = next instanceof in.swiggy.android.instamart_widgets.sizevariant.e ? (in.swiggy.android.instamart_widgets.sizevariant.e) next : null;
                            int iIndexOf4 = observableArrayList4.indexOf(eVar13);
                            if (iIndexOf4 > 0) {
                                bVar8.f54917l.f(Integer.valueOf(iIndexOf4));
                            }
                            if (eVar13 != null) {
                                z = false;
                                bVar8.a(eVar13, false);
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        arrayList.add(bVar8);
                    } else {
                        z = false;
                    }
                }
                z7 = z;
                iMProductWithAnalytics2 = iMProductWithAnalytics;
            }
        }
        IMProductWithAnalytics iMProductWithAnalytics3 = iMProductWithAnalytics2;
        boolean z9 = z7;
        this.y.addAll(arrayList);
        List presentationInfo2 = cVar2.getPresentationInfo();
        if (presentationInfo2 == null) {
            presentationInfo2 = EmptyList.f87280a;
        }
        int i6 = z9 ? 1 : 0;
        for (Object obj : presentationInfo2) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.commons.feature.e eVar14 = (in.swiggy.android.tejas.commons.feature.e) obj;
            List options8 = eVar14.getOptions();
            if (options8 != null) {
                int i8 = z9 ? 1 : 0;
                for (Object obj2 : options8) {
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.tejas.commons.feature.g gVar9 = (in.swiggy.android.tejas.commons.feature.g) obj2;
                    LinkedHashMap linkedHashMapI = p0.i(new Pair("variant_attribute_array", s.v(i6, i8, eVar14, gVar9)));
                    s.m(linkedHashMapI, (iMProductWithAnalytics3 == null || (item2 = iMProductWithAnalytics3.getItem()) == null) ? null : item2.getParentProductId(), gVar9);
                    I0(EventType.IMPRESSION_ITEM_VARIATE_ATTRIBUTE, linkedHashMapI);
                    i8 = i9;
                }
            }
            i6 = i7;
        }
        List<in.swiggy.android.tejas.commons.feature.e> presentationInfo3 = cVar2.getPresentationInfo();
        if (presentationInfo3 != null) {
            for (in.swiggy.android.tejas.commons.feature.e eVar15 : presentationInfo3) {
                if (eVar15.getCta() != null) {
                    in.swiggy.android.tejas.commons.feature.a cta = eVar15.getCta();
                    String text4 = cta != null ? cta.getText() : null;
                    if (text4 != null && text4.length() != 0) {
                        in.swiggy.android.tejas.commons.feature.a cta2 = eVar15.getCta();
                        String uri = cta2 != null ? cta2.getUri() : null;
                        if (uri != null && uri.length() != 0) {
                            LinkedHashMap linkedHashMapI2 = p0.i(new Pair("variant_attribute_array", s.u(cVar2, eVar15)));
                            s.m(linkedHashMapI2, (iMProductWithAnalytics3 == null || (item = iMProductWithAnalytics3.getItem()) == null) ? null : item.getParentProductId(), s.t(eVar15));
                            I0(EventType.ATTRIBUTE_GUIDE_IMPRESSION, linkedHashMapI2);
                        }
                    }
                }
            }
        }
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.y) {
            if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        ObservableArrayList observableArrayList = this.y;
        Iterator<T> it = observableArrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
        observableArrayList.clear();
    }
}
