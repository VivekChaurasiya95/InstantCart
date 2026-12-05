package in.swiggy.android.widget.clustercard;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.IConsumeParentWidgetStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.im.userpass.UserPassWidgetEntity;
import in.swiggy.android.widget.instamart.item.grid.viewModel.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class q {
    public final o A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dynamicwidget.common.theme.b f69472a;
    public final in.swiggy.android.listingkit.widgets.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f69473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f69474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.b f69475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final GridLayout f69476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BusinessLine f69477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f69478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnalyticsData f69479i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f69480j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f69481k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f69482l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f69483m;
    public final HashMap n;
    public final in.swiggy.android.imCart.listeners.k o;
    public final in.swiggy.android.widget.clustercard.itemwidget.factory.b p;
    public final in.swiggy.android.instamart_widgets.userpasswidget.g q;
    public final Function0 r;
    public final Function2 s;
    public final int t;
    public final int u;
    public final in.swiggy.android.widget.instamart.item.dependencies.a v;
    public final IFeatureFlags w;
    public final Lazy x;
    public final Lazy y;
    public final n z;

    public q(in.swiggy.android.dynamicwidget.common.theme.b bVar, in.swiggy.android.listingkit.widgets.c cVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.listingkit.interfaces.k kVar, dagger.b bVar2, GridLayout gridLayout, ItemStyle itemStyle, BusinessLine businessLine, String str, AnalyticsData analyticsData, int i2, HashMap map, String str2, Function0 function0, HashMap map2, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar2, in.swiggy.android.imCart.listeners.k kVar2, in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar3, in.swiggy.android.instamart_widgets.userpasswidget.g gVar, Function0 function1, boolean z, Function2 function2) {
        cVar.getClass();
        bVar2.getClass();
        businessLine.getClass();
        str.getClass();
        aVar2.getClass();
        kVar2.getClass();
        bVar3.getClass();
        this.f69472a = bVar;
        this.b = cVar;
        this.f69473c = aVar;
        this.f69474d = kVar;
        this.f69475e = bVar2;
        this.f69476f = gridLayout;
        this.f69477g = businessLine;
        this.f69478h = str;
        this.f69479i = analyticsData;
        this.f69480j = i2;
        this.f69481k = map;
        this.f69482l = str2;
        this.f69483m = function0;
        this.n = map2;
        this.o = kVar2;
        this.p = bVar3;
        this.q = gVar;
        this.r = function1;
        this.s = function2;
        in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = aVar2.b;
        this.v = aVar3;
        this.w = aVar3.f74126d;
        final int i3 = 0;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.clustercard.p
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                q qVar = this.b;
                switch (i4) {
                    case 0:
                        IFeatureFlags iFeatureFlags = qVar.w;
                        return Boolean.valueOf(in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags) || in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags));
                    default:
                        IFeatureFlags iFeatureFlags2 = qVar.w;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags2 != null ? iFeatureFlags2.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                }
            }
        });
        final int i4 = 1;
        this.y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.clustercard.p
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                q qVar = this.b;
                switch (i5) {
                    case 0:
                        IFeatureFlags iFeatureFlags = qVar.w;
                        return Boolean.valueOf(in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags) || in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags));
                    default:
                        IFeatureFlags iFeatureFlags2 = qVar.w;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags2 != null ? iFeatureFlags2.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                }
            }
        });
        Pair pairZ = in.swiggy.android.accounts.utils.b.z(gridLayout, itemStyle, cVar2, z);
        this.t = ((Number) pairZ.f87263a).intValue();
        this.u = ((Number) pairZ.b).intValue();
        this.z = new n(this, 1);
        this.A = new o(this, i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(ListingCardEntity listingCardEntity) {
        if (listingCardEntity instanceof IConsumeParentWidgetStyling) {
            IConsumeParentWidgetStyling iConsumeParentWidgetStyling = (IConsumeParentWidgetStyling) listingCardEntity;
            GridLayout gridLayout = this.f69476f;
            iConsumeParentWidgetStyling.setParentStyling(new CardListStyle(null, gridLayout != null ? gridLayout.getCornerRadius() : null, this.t, this.u, 1));
        }
    }

    public final HashMap b(int i2) {
        AnalyticsData analyticsData = this.f69479i;
        Integer position = analyticsData != null ? analyticsData.getPosition() : null;
        int iIntValue = position != null ? position.intValue() : this.f69480j;
        HashMap map = this.f69481k;
        HashMap map2 = map != null ? new HashMap(map) : new HashMap();
        map2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, String.valueOf(i2 + 1));
        map2.put("vposw", String.valueOf(iIntValue));
        return map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final ArrayList c(int i2, List list) {
        Iterator it;
        int i3;
        Map<String, String> extraData;
        Object objA;
        Map<String, String> extraData2;
        Map<String, String> extraData3;
        Integer position;
        Map<String, String> extraData4;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        int i4 = 0;
        int i5 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i6 = i5 + 1;
            Object objA2 = null;
            if (i5 < 0) {
                a0.p();
                throw null;
            }
            int i7 = i2 + i5;
            in.swiggy.android.tejas.im.clustercard.data.g gVarA = ((in.swiggy.android.tejas.im.clustercard.data.h) next).a();
            if (gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.d) {
                in.swiggy.android.tejas.im.clustercard.data.d dVar = (in.swiggy.android.tejas.im.clustercard.data.d) gVarA;
                a(dVar.a());
                objA = this.b.a(i7, this.f69477g, dVar.a(), b(i7), this.n, this.f69483m);
                it = it2;
                i3 = i4;
            } else {
                boolean z = gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.b;
                in.swiggy.android.analytics.interfaces.a aVar = this.f69473c;
                AnalyticsData analyticsData = this.f69479i;
                if (z) {
                    Object objFirstOrNull = CollectionsKt.firstOrNull(((in.swiggy.android.tejas.im.clustercard.data.b) gVarA).a().getInfo());
                    if (objFirstOrNull instanceof DynamicCreativeConfig) {
                        DynamicCreativeConfig dynamicCreativeConfig = (DynamicCreativeConfig) objFirstOrNull;
                        HashMap mapB = b(i7);
                        if (analyticsData != null && (extraData4 = analyticsData.getExtraData()) != null) {
                            mapB.putAll(extraData4);
                        }
                        in.swiggy.android.dynamicwidget.common.theme.b bVar = this.f69472a;
                        it = it2;
                        in.swiggy.android.mxn.feature.dynamicwidget.e eVar = new in.swiggy.android.mxn.feature.dynamicwidget.e(dynamicCreativeConfig, this.t, this.u, "null", this.f69478h, aVar, new n(this, i4), "", this.f69480j, i7, false, "null", null, this.f69477g, 1, 1, mapB, null, this.f69483m, null, null, null, null, bVar.f47581a, bVar.b, 66323456);
                        this.f69475e.injectMembers(eVar);
                        eVar.init();
                        objA2 = eVar;
                    } else {
                        it = it2;
                    }
                } else {
                    it = it2;
                    if (gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.e) {
                        in.swiggy.android.tejas.im.topPicks.c cVarA = ((in.swiggy.android.tejas.im.clustercard.data.e) gVarA).a();
                        if (CollectionsKt.firstOrNull(cVarA.a()) != null) {
                            in.swiggy.android.tejas.im.analytics.c cVar = (in.swiggy.android.tejas.im.analytics.c) CollectionsKt.U(cVarA.a());
                            int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? this.f69480j : position.intValue();
                            HashMap mapB2 = b(i7);
                            if (analyticsData != null && (extraData3 = analyticsData.getExtraData()) != null) {
                                mapB2.putAll(extraData3);
                            }
                            AnalyticsData analyticsDataA = cVar.a();
                            if (analyticsDataA != null && (extraData2 = analyticsDataA.getExtraData()) != null) {
                                mapB2.putAll(extraData2);
                            }
                            in.swiggy.android.tejas.im.topPicks.data.d dVarB = cVar.b();
                            AnalyticsData analyticsDataA2 = cVar.a();
                            in.swiggy.android.widget.instamart.item.kit.b bVar2 = new in.swiggy.android.widget.instamart.item.kit.b(1, 1, i7 + 1, iIntValue);
                            in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = this.v;
                            m2 m2Var = new m2(dVarB, analyticsDataA2, mapB2, this.A, this.z, this.o, aVar, this.f69478h, this.f69477g, bVar2, this.f69483m, aVar2.u, this.f69474d, new o(this, 0), new ObservableInt(), ((Boolean) this.y.getF87262a()).booleanValue(), ((Boolean) this.x.getF87262a()).booleanValue(), aVar2, this.t, this.u);
                            m2Var.init();
                            objA2 = m2Var;
                        }
                    } else {
                        if (gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.c) {
                            ListingCardEntity listingCardEntityA = ((in.swiggy.android.tejas.im.clustercard.data.c) gVarA).a();
                            ItemsCollectionCardEntity itemsCollectionCardEntity = listingCardEntityA instanceof ItemsCollectionCardEntity ? (ItemsCollectionCardEntity) listingCardEntityA : null;
                            if (itemsCollectionCardEntity == null) {
                                i3 = 0;
                            } else {
                                a(itemsCollectionCardEntity);
                                i3 = 0;
                                objA2 = this.p.d(i7, this.f69478h, itemsCollectionCardEntity, b(i7), this.f69483m, this.f69477g, this.f69482l, this.r, this.s);
                            }
                        } else {
                            i3 = 0;
                            if (!(gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.f)) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            UserPassWidgetEntity userPassWidgetEntityA = ((in.swiggy.android.tejas.im.clustercard.data.f) gVarA).a();
                            in.swiggy.android.instamart_widgets.userpasswidget.g gVar = this.q;
                            if (gVar != null) {
                                if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                                }
                                objA2 = gVar.a(userPassWidgetEntityA, i7, analyticsData != null ? AnalyticsData.copy$default(analyticsData, null, null, null, null, "click-banner", null, null, null, 239, null) : null, this.f69483m, b(i7), this.t, this.u);
                            }
                        }
                        objA = objA2;
                    }
                }
                objA = objA2;
                i3 = 0;
            }
            if (objA != null) {
                arrayList.add(objA);
            }
            i4 = i3;
            i5 = i6;
            it2 = it;
        }
        return arrayList;
    }
}
