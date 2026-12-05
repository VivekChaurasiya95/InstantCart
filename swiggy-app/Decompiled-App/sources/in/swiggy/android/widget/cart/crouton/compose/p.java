package in.swiggy.android.widget.cart.crouton.compose;

import android.net.Uri;
import androidx.compose.foundation.lazy.d0;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.od;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.ItemCustomization;
import in.swiggy.android.instamart_base.product.StealDealInfo;
import in.swiggy.android.instamart_base.product.StealDealStatus;
import in.swiggy.android.instamart_tooltip_kit.q1;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.feature.listing.rig.model.ExploreEntity;
import in.swiggy.android.widget.dish.compose.kit.b0;
import in.swiggy.android.widget.instamart.item.component.BaseItemPassComponentPriceFirst;
import in.swiggy.android.widget.instamart.item.component.BaseItemV4Component;
import in.swiggy.android.widget.instamart.item.component.BxGyFreebieComponent;
import in.swiggy.android.widget.instamart.item.component.ItemPassComponent;
import in.swiggy.android.widget.instamart.item.component.SwitchItemAnimationOverlayView;
import in.swiggy.android.widget.instamart.item.component.x0;
import in.swiggy.android.widget.instamart.item.grid.viewModel.h2;
import in.swiggy.android.widget.instamart.item.grid.viewModel.k1;
import in.swiggy.android.widget.instamart.item.grid.viewModel.m1;
import in.swiggy.dls.im.componentkit.items.z0;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69214a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f69215c;

    public /* synthetic */ p(int i2, Object obj, Object obj2) {
        this.f69214a = i2;
        this.b = obj;
        this.f69215c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String screenName;
        String screenName2;
        int i2;
        int i3 = this.f69214a;
        Object obj = in.swiggy.android.widget.grid.open.item.v4.compose.kit.a.f72618a;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.g gVar = in.swiggy.android.widget.grid.open.item.v4.compose.kit.g.f72637a;
        int iMax = 0;
        z = false;
        z = false;
        boolean z = false;
        Object obj2 = this.f69215c;
        Object obj3 = this.b;
        switch (i3) {
            case 0:
                Function1 function1 = (Function1) obj2;
                String str = ((in.swiggy.android.widget.cart.crouton.compose.kit.g) obj3).f69181d;
                if (str != null) {
                    function1.invoke(str);
                }
                return Unit.f87273a;
            case 1:
                IFeatureFlags iFeatureFlags = (IFeatureFlags) obj2;
                in.swiggy.android.widget.instamart.item.dependencies.a aVar = ((in.swiggy.android.widget.clustercard.itemwidget.r) obj3).v;
                if (aVar != null) {
                    return new q1(aVar.f74131i, iFeatureFlags, aVar.D.g());
                }
                return null;
            case 2:
                ((in.swiggy.android.widget.compose.kit.y) obj3).f69998a.invoke(new in.swiggy.android.widget.deal.and.offer.compose.kit.h(((in.swiggy.android.widget.deal.and.offer.compose.kit.p) obj2).o));
                return Unit.f87273a;
            case 3:
                return Integer.valueOf(kotlin.ranges.r.e(((d0) obj3).f3759e.a(), a0.h((List) obj2)));
            case 4:
                ((in.swiggy.android.widget.compose.kit.y) obj3).f69998a.invoke(((b0) obj2).f70858h.p <= 0 ? in.swiggy.android.widget.dish.compose.kit.e.f70884a : in.swiggy.android.widget.dish.compose.kit.l.f70922a);
                return Unit.f87273a;
            case 5:
                in.swiggy.android.widget.entity.masthead.compose.kit.n nVar = (in.swiggy.android.widget.entity.masthead.compose.kit.n) obj3;
                ((Function1) obj2).invoke(new in.swiggy.android.widget.entity.masthead.compose.kit.g(!(nVar != null ? nVar.f71353d : true)));
                return Unit.f87273a;
            case 6:
                ((Function1) obj2).invoke(new in.swiggy.android.widget.grid.compose.p(((in.swiggy.android.widget.grid.compose.g) obj3).f71604j));
                return Unit.f87273a;
            case 7:
                Function1 function2 = (Function1) obj2;
                in.swiggy.android.widget.grid.compose.a0 a0Var = ((in.swiggy.android.widget.grid.compose.b0) obj3).f71510m;
                if (a0Var != null) {
                    function2.invoke(new in.swiggy.android.widget.grid.compose.o(a0Var));
                }
                return Unit.f87273a;
            case 8:
                ((androidx.compose.ui.hapticfeedback.c) ((androidx.compose.ui.hapticfeedback.a) obj3)).a(0);
                ((Function1) obj2).invoke(in.swiggy.android.widget.grid.compose.r.f71731a);
                return Unit.f87273a;
            case 9:
                ((Function1) obj2).invoke(new in.swiggy.android.widget.grid.compose.q((in.swiggy.android.widget.grid.compose.a0) obj3));
                return Unit.f87273a;
            case 10:
                in.swiggy.android.widget.grid.compose.factory.a aVar2 = (in.swiggy.android.widget.grid.compose.factory.a) obj3;
                if (aVar2.f71585l == ((od) obj2)) {
                    ConsumerSingleObserver consumerSingleObserver = aVar2.n;
                    if (consumerSingleObserver != null) {
                        DisposableHelper.dispose(consumerSingleObserver);
                    }
                    aVar2.n = null;
                    ((HashSet) aVar2.f71575a.b).remove(aVar2);
                }
                return Unit.f87273a;
            case 11:
                Function1 function3 = (Function1) obj2;
                if (((in.swiggy.android.widget.grid.open.item.v4.compose.kit.o) obj3).f72673a > 0) {
                    obj = gVar;
                }
                function3.invoke(obj);
                return Unit.f87273a;
            case 12:
                Function1 function4 = (Function1) obj2;
                String str2 = ((in.swiggy.android.widget.grid.open.item.v4.compose.kit.p) obj3).f72679c;
                if (str2 != null) {
                    function4.invoke(new in.swiggy.android.widget.grid.open.item.v4.compose.kit.e(str2));
                }
                return Unit.f87273a;
            case 13:
                Function1 function5 = (Function1) obj2;
                if (((in.swiggy.android.widget.grid.open.item.v4.compose.kit.j) obj3).f72644h.f72673a > 0) {
                    obj = gVar;
                }
                function5.invoke(obj);
                return Unit.f87273a;
            case 14:
                in.swiggy.android.widget.grid.open.item.v4.compose.kit.w wVar = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.w) obj3;
                Function1 function6 = (Function1) obj2;
                if (wVar.f72705e) {
                    function6.invoke(in.swiggy.android.widget.grid.open.item.v4.compose.kit.h.f72638a);
                } else {
                    String str3 = wVar.f72704d;
                    if (str3 != null) {
                        function6.invoke(new in.swiggy.android.widget.grid.open.item.v4.compose.kit.e(str3));
                    }
                }
                return Unit.f87273a;
            case 15:
                in.swiggy.android.widget.grid.rxcards.favourite.c cVar = (in.swiggy.android.widget.grid.rxcards.favourite.c) obj2;
                CTA ctaA = ((ExploreEntity) obj3).getCta();
                if (ctaA != null) {
                    cVar.b().c(null, ctaA.getType(), ctaA.getLink());
                }
                return Unit.f87273a;
            case 16:
                in.swiggy.android.widget.grid.rxcards.favourite.d dVar = (in.swiggy.android.widget.grid.rxcards.favourite.d) obj2;
                CTA ctaA2 = ((ExploreEntity) obj3).getCta();
                if (ctaA2 != null) {
                    in.swiggy.android.listingkit.interfaces.k kVar = dVar.s;
                    if (kVar == null) {
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    }
                    kVar.c(null, ctaA2.getType(), ctaA2.getLink());
                }
                return Unit.f87273a;
            case 17:
                in.swiggy.android.widget.instamart.item.kit.model.a aVar3 = (in.swiggy.android.widget.instamart.item.kit.model.a) obj2;
                for (in.swiggy.android.widget.commons.d dVar2 : ((in.swiggy.android.widget.instamart.grid.viewModel.section.h) obj3).f73689l) {
                    if (dVar2 instanceof in.swiggy.android.widget.instamart.item.kit.c) {
                        iMax = Math.max(iMax, ((in.swiggy.android.widget.instamart.item.kit.c) dVar2).b());
                    }
                }
                int i4 = aVar3.f74440e;
                if (iMax != i4 && i4 != iMax) {
                    aVar3.f74440e = iMax;
                    aVar3.f74442g.f(iMax);
                }
                return Unit.f87273a;
            case 18:
                BaseItemPassComponentPriceFirst baseItemPassComponentPriceFirst = (BaseItemPassComponentPriceFirst) obj2;
                int i5 = BaseItemPassComponentPriceFirst.z;
                Function1 function7 = ((in.swiggy.dls.im.componentkit.items.w) obj3).f84184d;
                if (function7 != null) {
                    function7.invoke(Boolean.valueOf(!baseItemPassComponentPriceFirst.y));
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar2 = (in.swiggy.android.widget.instamart.item.kit.interfaces.c) obj3;
                BaseItemV4Component baseItemV4Component = (BaseItemV4Component) obj2;
                int i6 = BaseItemV4Component.v;
                cVar2.a();
                if (baseItemV4Component.q == cVar2) {
                    baseItemV4Component.q = null;
                    baseItemV4Component.r = null;
                }
                return Unit.f87273a;
            case 20:
                int i7 = BxGyFreebieComponent.y;
                ((in.swiggy.dls.im.componentkit.items.b) obj3).f83762c.invoke(Boolean.valueOf(!((BxGyFreebieComponent) obj2).x));
                return Unit.f87273a;
            case 21:
                ItemPassComponent itemPassComponent = (ItemPassComponent) obj2;
                int i8 = ItemPassComponent.x;
                Function1 function8 = ((in.swiggy.dls.im.componentkit.items.w) obj3).f84184d;
                if (function8 != null) {
                    function8.invoke(Boolean.valueOf(!itemPassComponent.w));
                }
                return Unit.f87273a;
            case 22:
                SwitchItemAnimationOverlayView switchItemAnimationOverlayView = (SwitchItemAnimationOverlayView) obj2;
                int i9 = SwitchItemAnimationOverlayView.z;
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar3 = ((x0) obj3).f74117c;
                if (cVar3 != null) {
                    cVar3.a();
                }
                if (switchItemAnimationOverlayView.r == cVar3) {
                    switchItemAnimationOverlayView.r = null;
                    switchItemAnimationOverlayView.q = null;
                }
                return Unit.f87273a;
            case 23:
                com.google.android.exoplayer2.util.r rVar = (com.google.android.exoplayer2.util.r) obj3;
                String str4 = (String) obj2;
                com.google.android.exoplayer2.upstream.a0 a0Var2 = (com.google.android.exoplayer2.upstream.a0) rVar.f19748d;
                new com.google.android.exoplayer2.upstream.cache.f(rVar.e(a0Var2 != null ? a0Var2.createDataSource() : null, rVar.f19746a | 1), new com.google.android.exoplayer2.upstream.m(Uri.parse(str4), 0L, FileUtils.ONE_MB)).a();
                return Unit.f87273a;
            case 24:
                in.swiggy.android.widget.instamart.item.grid.viewModel.d dVar3 = (in.swiggy.android.widget.instamart.item.grid.viewModel.d) obj3;
                Cta cta = (Cta) obj2;
                in.swiggy.android.widget.instamart.item.kit.b bVar = dVar3.f74183i;
                AnalyticsData analyticsData = dVar3.b;
                if (analyticsData != null && (screenName2 = analyticsData.getScreenName()) != null) {
                    String str5 = dVar3.x;
                    if (str5 == null || StringsKt.T(str5)) {
                        str5 = null;
                    }
                    if (str5 == null) {
                        str5 = "-";
                    }
                    String str6 = str5;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Map<String, String> extraData = analyticsData.getExtraData();
                    if (extraData != null) {
                        linkedHashMap.putAll(extraData);
                    }
                    boolean zL1 = dVar3.l1();
                    Map map = dVar3.f74181g;
                    if (zL1) {
                        in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap, map, BusinessLine.Instamart, bVar.f74366c, bVar.f74367d, bVar.f74365a, bVar.b, dVar3.f74184j);
                    } else {
                        BusinessLine businessLine = BusinessLine.Instamart;
                        int i10 = bVar.f74366c;
                        int i11 = bVar.b;
                        int i12 = bVar.f74365a;
                        GridItemOrdering gridItemOrdering = bVar.f74368e;
                        Function0 function0 = dVar3.f74184j;
                        businessLine.getClass();
                        gridItemOrdering.getClass();
                        in.swiggy.android.dovoucher.di.a.C(linkedHashMap, map, businessLine, i10, i11, i12, gridItemOrdering, function0);
                    }
                    in.swiggy.android.analytics.gtm.c cVarI = dVar3.f74182h.i(screenName2, "click-show-similar-items", str6, String.valueOf(bVar.f74366c), analyticsData.getContext(), linkedHashMap);
                    if (cVarI != null) {
                        dVar3.f74182h.d(cVarI);
                    }
                }
                in.swiggy.android.listingkit.interfaces.k kVar2 = dVar3.f74185k;
                String link = cta.getLink();
                if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                    screenName = "";
                }
                HashMap mapE = p0.e(new Pair("screen_name", screenName));
                Function0 function9 = dVar3.f74184j;
                kVar2.h("deeplink", link, function9 != null ? (ArrayList) function9.invoke() : null, mapE);
                return Unit.f87273a;
            case 25:
                k1 k1Var = (k1) obj3;
                ItemCustomization itemCustomization = (ItemCustomization) obj2;
                k1Var.V2(EventType.CLICK);
                String ctaLink = itemCustomization != null ? itemCustomization.getCtaLink() : null;
                if (ctaLink == null || StringsKt.T(ctaLink)) {
                    k1Var.k1(null);
                } else {
                    in.swiggy.android.listingkit.interfaces.k.v(k1Var.f74185k, "deeplink", ctaLink, null, 4);
                }
                return Unit.f87273a;
            case 26:
                in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = (in.swiggy.android.widget.instamart.item.dependencies.a) obj2;
                Object[] objArr = ((m1) obj3).l2 == ThemeType.THEME_TYPE_DARK ? 1 : 0;
                in.swiggy.android.mvvm.services.k kVar3 = aVar4.f74130h;
                int iA = kVar3.a(in.swiggy.android.widget_instamart_item.b.light_blue_30);
                int iA2 = kVar3.a(in.swiggy.android.widget_instamart_item.b.color_1A02060C);
                int iA3 = kVar3.a(in.swiggy.android.widget_instamart_item.b.color_B21660FF);
                if (objArr == 0) {
                    return new Pair(Integer.valueOf(iA), Integer.valueOf(iA2));
                }
                int i13 = in.swiggy.android.dls.f.colorBorderTertiaryInverse;
                in.swiggy.android.dls.theme.ThemeType themeType = in.swiggy.android.dls.theme.ThemeType.INSTAMART_DARK;
                int i14 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
                if (i14 == 1) {
                    i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                } else if (i14 != 2) {
                    i2 = i14 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                } else {
                    i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                }
                return new Pair(Integer.valueOf(iA3), Integer.valueOf(kVar3.t(i13, i2)));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                h2 h2Var = (h2) obj3;
                in.swiggy.android.dls.addbutton.g gVar2 = (in.swiggy.android.dls.addbutton.g) obj2;
                z0 z0Var = (z0) h2Var.k2.b;
                if (z0Var != null) {
                    z = z0Var.f84206d;
                } else {
                    StealDealInfo stealDealInfo = h2Var.m2;
                    StealDealStatus status = stealDealInfo != null ? stealDealInfo.getStatus() : null;
                    boolean zG2 = h2Var.G2();
                    if (status == StealDealStatus.STEAL_DEAL_STATUS_CLAIMABLE && ((!zG2 || !h2Var.n2) && (!h2Var.s2 || !h2Var.o2))) {
                        z = true;
                    }
                }
                if (z) {
                    gVar2.b.invoke();
                    h2Var.p2 = true;
                } else {
                    h2Var.I2();
                }
                return Unit.f87273a;
            case 28:
                in.swiggy.android.widget.instamart.item.kit.helpers.d dVar4 = (in.swiggy.android.widget.instamart.item.kit.helpers.d) obj2;
                return new in.swiggy.android.widget.instamart.item.kit.helpers.a(dVar4.f74391e, dVar4.f74392f, (in.swiggy.android.mvvm.services.k) obj3);
            default:
                ((in.swiggy.android.widget.compose.kit.y) obj3).f69998a.invoke(new in.swiggy.android.widget.lottie.compose.d(((in.swiggy.android.widget.lottie.compose.a) obj2).f74742c));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ p(int i2, Object obj, Function1 function1) {
        this.f69214a = i2;
        this.f69215c = function1;
        this.b = obj;
    }
}
