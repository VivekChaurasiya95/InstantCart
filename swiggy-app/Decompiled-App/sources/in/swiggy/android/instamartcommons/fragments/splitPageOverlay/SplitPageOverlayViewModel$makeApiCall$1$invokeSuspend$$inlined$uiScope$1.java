package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.splitpage.s;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.error.m;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.r;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.fragments.splitPageOverlay.SplitPageOverlayViewModel$makeApiCall$1$invokeSuspend$$inlined$uiScope$1", f = "SplitPageOverlayViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SplitPageOverlayViewModel$makeApiCall$1$invokeSuspend$$inlined$uiScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f55088a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f55089c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitPageOverlayViewModel$makeApiCall$1$invokeSuspend$$inlined$uiScope$1(kotlin.coroutines.d dVar, h hVar, in.swiggy.android.tejas.f fVar) {
        super(2, dVar);
        this.b = hVar;
        this.f55089c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SplitPageOverlayViewModel$makeApiCall$1$invokeSuspend$$inlined$uiScope$1 splitPageOverlayViewModel$makeApiCall$1$invokeSuspend$$inlined$uiScope$1 = new SplitPageOverlayViewModel$makeApiCall$1$invokeSuspend$$inlined$uiScope$1(dVar, this.b, this.f55089c);
        splitPageOverlayViewModel$makeApiCall$1$invokeSuspend$$inlined$uiScope$1.f55088a = obj;
        return splitPageOverlayViewModel$makeApiCall$1$invokeSuspend$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SplitPageOverlayViewModel$makeApiCall$1$invokeSuspend$$inlined$uiScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02d7  */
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
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HomeConfig homeConfig;
        int i2;
        in.swiggy.android.discovery.interfaces.g gVar;
        AnalyticsData analyticsDataCopy$default;
        String str;
        String str2;
        AnalyticsData analyticsDataB;
        Map<String, String> extraData;
        Object next;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        h hVar = this.b;
        hVar.T.f(false);
        in.swiggy.android.tejas.f fVar = this.f55089c;
        int i3 = 7;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            in.swiggy.android.tejas.h hVar2 = (in.swiggy.android.tejas.h) fVar;
            if (((in.swiggy.android.tejas.feature.listing.l) hVar2.c()).i().isEmpty()) {
                hVar.Y3(new m(), -2);
            } else {
                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar2.c();
                HashMap map = hVar.X;
                List listF = ((in.swiggy.android.tejas.feature.listing.l) hVar2.c()).f();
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
                if (aVar != null && (analyticsDataB = aVar.b()) != null && (extraData = analyticsDataB.getExtraData()) != null) {
                    in.swiggy.android.accounts.utils.b.f29711g = extraData;
                }
                if (aVar != null) {
                    ObservableField observableField = hVar.W;
                    String title = aVar.getTitle();
                    String strE = aVar.e();
                    CTA cta = aVar.getCta();
                    BusinessLine businessLine = BusinessLine.Instamart;
                    SplitPageOverlayBundle splitPageOverlayBundleR3 = hVar.R3();
                    in.swiggy.android.discovery.splitpage.i iVar = new in.swiggy.android.discovery.splitpage.i(title, strE, 1, cta, businessLine, null, false, (splitPageOverlayBundleR3 == null || (str2 = splitPageOverlayBundleR3.f55071h) == null) ? "" : str2, aVar.c(), Intrinsics.e(hVar.V3(), "view_similar_item_half_card") ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.BODY1_NEUTRAL_BOLD, Intrinsics.e(hVar.V3(), "view_similar_item_half_card") ? TextStyleV2.CAPTION_NEUTRAL_MEDIUM : TextStyleV2.BODY3_NEUTRAL_REGULAR, Intrinsics.e(hVar.V3(), "view_similar_item_half_card") ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS, hVar.V3(), 8768);
                    dagger.b bVar = hVar.y;
                    if (bVar == null) {
                        Intrinsics.l("splitCardHeaderViewModelMembersInjector");
                        throw null;
                    }
                    bVar.injectMembers(iVar);
                    observableField.f(iVar);
                }
                if (hVar.Z3()) {
                    j jVar = (j) hVar.C0.getF87262a();
                    List listI = lVar.i();
                    ObservableBoolean observableBoolean = jVar.t;
                    HashMap map2 = jVar.f55121k;
                    ArrayList arrayListS = androidx.activity.a.s(listI);
                    ObservableArrayList observableArrayList = jVar.f55123m;
                    observableArrayList.clear();
                    int i4 = 0;
                    for (Object obj2 : listI) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            a0.p();
                            throw null;
                        }
                        ListingCardEntity listingCardEntity = (ListingCardEntity) obj2;
                        AnalyticsData analyticsData = listingCardEntity.getAnalyticsData();
                        listingCardEntity.setAnalyticsData(analyticsData != null ? AnalyticsData.copy$default(analyticsData, jVar.f55114d, jVar.f55115e, null, null, null, null, null, null, 252, null) : null);
                        dagger.a aVar2 = jVar.f55118h;
                        if (aVar2 == null) {
                            Intrinsics.l("viewModelFactory");
                            throw null;
                        }
                        HashMap map3 = map2;
                        in.swiggy.android.mvvm.base.a aVarC = ((in.swiggy.android.viewmodelfactoryutils.l) aVar2.get()).c(i4, listingCardEntity, arrayListS, map3, jVar.f55122l, new i(jVar, 0), jVar.f55117g);
                        ArrayList arrayList = arrayListS;
                        if (aVarC == null) {
                            dagger.a aVar3 = jVar.f55119i;
                            if (aVar3 == null) {
                                Intrinsics.l("widgetRegistry");
                                throw null;
                            }
                            aVarC = ((in.swiggy.android.listingkit.widgets.c) aVar3.get()).a(i4, jVar.f55122l, listingCardEntity, jVar.f55117g, map3, new i(jVar, 1));
                            map3 = map3;
                        }
                        if (aVarC != null) {
                            arrayList.add(aVarC);
                            observableArrayList.add(aVarC);
                        }
                        arrayListS = arrayList;
                        i4 = i5;
                        map2 = map3;
                    }
                    i2 = r.ERROR_CODE_INTERNAL;
                    observableBoolean.f(true);
                    observableBoolean.b();
                    gVar = jVar;
                } else {
                    i2 = r.ERROR_CODE_INTERNAL;
                    if (lVar.i().size() == 1 && (CollectionsKt.U(lVar.i()) instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.b)) {
                        map.put(q.a(in.swiggy.android.tejas.feature.listing.splitcard.model.d.class), WidgetVariant.VARIANT_SPLIT_CARD_ITEM);
                        if (Intrinsics.e(hVar.V3(), "contextual_discovery")) {
                            map.put(q.a(in.swiggy.android.tejas.feature.listing.splitcard.model.f.class), WidgetVariant.VARIANT_SPLIT_CARD_TAB_WITH_BACKGROUND);
                        }
                        if (hVar.f55106g == FilterUiType.New) {
                            map.put(q.a(FilterUiType.class), WidgetVariant.VARIANT_NEW_FILTERS);
                        }
                        ListingCardEntity listingCardEntity2 = (ListingCardEntity) CollectionsKt.U(lVar.i());
                        AnalyticsData analyticsData2 = listingCardEntity2.getAnalyticsData();
                        if (analyticsData2 != null) {
                            SplitPageOverlayBundle splitPageOverlayBundleR4 = hVar.R3();
                            analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData2, (splitPageOverlayBundleR4 == null || (str = splitPageOverlayBundleR4.f55071h) == null) ? "" : str, (String) hVar.q.getF87262a(), null, null, null, null, null, null, 252, null);
                        } else {
                            analyticsDataCopy$default = null;
                        }
                        listingCardEntity2.setAnalyticsData(analyticsDataCopy$default);
                        dagger.a aVar4 = hVar.v;
                        if (aVar4 == null) {
                            Intrinsics.l("viewModelFactory");
                            throw null;
                        }
                        in.swiggy.android.mvvm.base.a aVarC2 = ((in.swiggy.android.viewmodelfactoryutils.l) aVar4.get()).c(hVar.R, listingCardEntity2, new ArrayList(), map, BusinessLine.Instamart, new d(hVar, i3), hVar.X3());
                        s sVar = aVarC2 instanceof s ? (s) aVarC2 : null;
                        if (sVar == null) {
                            gVar = null;
                        } else {
                            hVar.V.f(sVar);
                            ((in.swiggy.android.discovery.splitpage.b) sVar.g2.getF87262a()).c(false);
                            sVar.S.f(true);
                            sVar.T = hVar.Y;
                            sVar.n4(hVar.U3());
                            g gVar2 = (g) hVar.M.getF87262a();
                            sVar.d2 = gVar2 != null ? new WeakReference(gVar2) : null;
                            sVar.e4();
                            sVar.init();
                            gVar = sVar;
                        }
                    } else {
                        gVar = null;
                    }
                }
                hVar.c1 = gVar;
                if (gVar == null) {
                    hVar.Y3(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), Integer.valueOf(i2));
                }
                Map mapG = p0.g(new Pair("bl", "IM"), new Pair("storeId", hVar.W3().f(StoreType.PRIMARY)), new Pair("pageType", hVar.V3()));
                in.swiggy.android.analytics.interfaces.a aVar5 = hVar.E;
                if (aVar5 == null) {
                    Intrinsics.l("mSwiggyEventHandler");
                    throw null;
                }
                SplitPageOverlayBundle splitPageOverlayBundleR5 = hVar.R3();
                in.swiggy.android.analytics.gtm.c cVarV = aVar5.v(9999, splitPageOverlayBundleR5 != null ? splitPageOverlayBundleR5.f55071h : null, "screen-view", "-", mapG);
                in.swiggy.android.analytics.interfaces.a aVar6 = hVar.E;
                if (aVar6 == null) {
                    Intrinsics.l("mSwiggyEventHandler");
                    throw null;
                }
                aVar6.p(cVarV);
            }
        } else if (fVar instanceof in.swiggy.android.tejas.g) {
            in.swiggy.android.tejas.g gVar3 = (in.swiggy.android.tejas.g) fVar;
            hVar.Y3(gVar3.a(), gVar3.c());
        } else {
            hVar.Y3(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), new Integer(r.ERROR_CODE_INTERNAL));
        }
        return Unit.f87273a;
    }
}
