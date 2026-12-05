package in.swiggy.android.payment.utility.placeorder;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j1;
import androidx.fragment.app.Fragment;
import androidx.work.impl.model.p;
import com.airbnb.lottie.LottieAnimationView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.NewRelic;
import com.swiggy.delivery.deliverycontroller.deliveryinstructor.v1.Instruction;
import com.swiggy.gandalf.widgets.v2.ActionWidget;
import com.swiggy.gandalf.widgets.v2.ActionableInfoItem;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.StatusCard;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.mvvm.home.viewmodel.s;
import in.swiggy.android.perfkit.jankstats.internal.h;
import in.swiggy.android.perfkit.jankstats.internal.i;
import in.swiggy.android.rating.compose.screen.j;
import in.swiggy.android.rating.compose.screen.k;
import in.swiggy.android.rating.compose.screen.l;
import in.swiggy.android.rating.compose.screen.m;
import in.swiggy.android.referral.faq.ReferralFaqModel;
import in.swiggy.android.searchlanding.y;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.track.v4.deeplink.model.RatingHalfCardExtraData;
import in.swiggy.android.web.tejas.resources.n;
import in.swiggy.android.web.tejas.resources.o;
import io.reactivex.internal.operators.flowable.c0;
import io.reactivex.internal.operators.flowable.k0;
import io.reactivex.t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61807a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f61808c;

    public /* synthetic */ e(int i2, Object obj, Object obj2) {
        this.f61807a = i2;
        this.b = obj;
        this.f61808c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0205  */
    /* JADX WARN: Code duplicated, block: B:119:0x0220  */
    /* JADX WARN: Code duplicated, block: B:131:0x023d  */
    /* JADX WARN: Code duplicated, block: B:151:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:163:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:175:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:187:0x030c  */
    /* JADX WARN: Code duplicated, block: B:23:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:95:0x01eb  */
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
        in.swiggy.android.perfkit.jankstats.internal.b bVar;
        String link;
        String str;
        String str2;
        String object_value;
        String str3;
        String context;
        String click_object_name;
        String screen_name;
        String str4;
        String str5;
        String object_value2;
        String str6;
        String context2;
        String click_object_name2;
        String screen_name2;
        String str7;
        String context3;
        Object obj;
        String screenName;
        String clickObjectName;
        String context4;
        String str8;
        String context5;
        int i2 = this.f61807a;
        boolean z = false;
        z = false;
        String str9 = "";
        int i3 = 1;
        Object obj2 = this.f61808c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                f fVar = (f) obj3;
                fVar.o++;
                fVar.e((s) obj2, "", p0.c(), null, null, "", null, false);
                return Unit.f87273a;
            case 1:
                Fragment fragment = (Fragment) obj3;
                i iVar = (i) obj2;
                if (fragment.isAdded() && !fragment.isRemoving()) {
                    LinkedHashMap linkedHashMap = iVar.f61902j;
                    String strI = i.i(fragment);
                    WeakReference weakReference = iVar.f61900h;
                    if ((weakReference != null ? (Fragment) weakReference.get() : null) == fragment && linkedHashMap.containsKey(strI) && (bVar = (in.swiggy.android.perfkit.jankstats.internal.b) linkedHashMap.get(strI)) != null) {
                        h hVar = bVar.f61879c;
                        h hVarB = i.b(fragment);
                        if (!hVar.f61885a.equals(hVarB.f61885a) || !hVar.b.equals(hVarB.b) || !Intrinsics.e(hVar.f61887d, hVarB.f61887d) || !hVar.f61888e.equals(hVarB.f61888e) || !Intrinsics.e(hVar.f61889f, hVarB.f61889f) || !Intrinsics.e(hVar.f61890g, hVarB.f61890g) || !Intrinsics.e(hVar.f61891h, hVarB.f61891h) || !Intrinsics.e(hVar.f61892i, hVarB.f61892i)) {
                            iVar.D(fragment);
                            if (i.o(fragment) && i.p(fragment)) {
                                iVar.B(fragment);
                            }
                        }
                    }
                }
                return Unit.f87273a;
            case 2:
                m mVar = (m) ((y2) obj2).getValue();
                boolean zA = ((d0) obj3).f3764j.a();
                if (Intrinsics.e(mVar, k.f62409a)) {
                    return "error";
                }
                if (Intrinsics.e(mVar, l.f62410a)) {
                    return "shimmer";
                }
                if (Intrinsics.e(mVar, j.f62408a)) {
                    return zA ? "scrolling" : FirebaseAnalytics.Param.CONTENT;
                }
                p.j();
                return null;
            case 3:
                in.swiggy.android.rating.compose.screen.p pVar = (in.swiggy.android.rating.compose.screen.p) obj3;
                in.swiggy.android.analytics.interfaces.a aVar = pVar.f62416e;
                String str10 = (String) pVar.F.get(((in.swiggy.android.widget.rating.item.compose.kit.d) obj2).f76577c);
                in.swiggy.android.overlays.imRatingCrouton.util.a.g(aVar, "store-rating-instamart", str10 != null ? str10 : "", null);
                return Unit.f87273a;
            case 4:
                in.swiggy.android.reels.viewmodel.b bVar2 = (in.swiggy.android.reels.viewmodel.b) obj3;
                in.swiggy.android.tejas.commons.feature.reels.a aVar2 = (in.swiggy.android.tejas.commons.feature.reels.a) obj2;
                in.swiggy.android.mxn.feature.reels.analytics.b bVar3 = bVar2.q;
                ReelListingEntity reelListingEntity = bVar2.f62513i;
                String strE = reelListingEntity.getData().e();
                int i4 = bVar2.f62514j;
                String strQ = reelListingEntity.getData().q();
                String strB = aVar2.b();
                String strD = aVar2.d();
                String strC = aVar2.c();
                String str11 = bVar2.f62516l.f59134a;
                bVar3.getClass();
                strE.getClass();
                strQ.getClass();
                strB.getClass();
                strD.getClass();
                strC.getClass();
                str11.getClass();
                in.swiggy.android.analytics.gtm.b.c(bVar3.f59124a);
                in.swiggy.android.analytics.interfaces.a aVar3 = bVar3.b;
                aVar3.d(aVar3.s(bVar3.f59124a, "Reels_click_offer_cta", strE, i4, "-", p0.g(new Pair("reel_id", strQ), new Pair("source", str11), new Pair("offer_title", strD), new Pair("offer_deal_category", strC), new Pair("offer_id", strB))));
                in.swiggy.android.repositories.interfaces.a aVar4 = bVar2.u;
                if (aVar4 == null) {
                    Intrinsics.l(LogSubCategory.Action.USER);
                    throw null;
                }
                if (!((in.swiggy.android.repositories.saveablecontexts.f) aVar4).T() ? (link = reelListingEntity.getData().c().getLink()) != null : (link = aVar2.a().getLink()) != null) {
                    str9 = link;
                }
                in.swiggy.android.listingkit.interfaces.k.v(bVar2.n, "deeplink", in.swiggy.android.reels.viewmodel.b.j(str9, bVar2.f62517m), null, 4);
                return Unit.f87273a;
            case 5:
                kotlin.reflect.k[] kVarArr = in.swiggy.android.referral.faq.a.f62601h;
                ((in.swiggy.android.referral.faq.a) obj3).f62602d.e(((ReferralFaqModel) obj2).b);
                return Unit.f87273a;
            case 6:
                return ((in.swiggy.android.mvvm.services.k) obj3).f(((in.swiggy.android.rive.e) obj2).getPlaceHolderImageRes());
            case 7:
                ((Function1) ((h1) obj2).getValue()).invoke(new in.swiggy.android.search.navigation.tabs.compose.f(((in.swiggy.android.search.navigation.tabs.compose.c) obj3).f63397a));
                return Unit.f87273a;
            case 8:
                y yVar = (y) obj3;
                List list = (List) obj2;
                yVar.getClass();
                list.getClass();
                yVar.f63529j.clear();
                yVar.f63529j.addAll(list);
                yVar.e4();
                in.swiggy.android.pagination.d.e(yVar.T, false, null, 0, null, null, false, 0, 0, 0, 510);
                return Unit.f87273a;
            case 9:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj3;
                g1 g1Var = (g1) obj2;
                if (lottieAnimationView.isAttachedToWindow() && lottieAnimationView.getComposition() != null) {
                    g1Var.invoke();
                }
                return Unit.f87273a;
            case 10:
                Context context6 = (Context) obj2;
                Iterator it = ((ArrayList) obj3).iterator();
                while (it.hasNext()) {
                    ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(context6)).n((com.bumptech.glide.request.target.b) it.next());
                }
                return Unit.f87273a;
            case 11:
                in.swiggy.android.splashrevamped.viewmodel.a aVar5 = (in.swiggy.android.splashrevamped.viewmodel.a) obj2;
                String value = ((IFeatureFlags) obj3).getValue("enable_splash_early_animation");
                if (value == null) {
                    value = "true";
                }
                if (com.facebook.appevents.j.O(value, false) && !com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar5.c4().get())).a())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 12:
                LynxActivity lynxActivity = (LynxActivity) obj2;
                in.swiggy.android.swiggylynx.ui.h hVar2 = LynxActivity.Companion;
                String str12 = ((com.swiggy.lynx.plugin.core.showheader.i) obj3).b;
                if (str12 == null) {
                    return null;
                }
                com.swiggy.lynx.webinterface.b.a(lynxActivity, str12, null, 246);
                return Unit.f87273a;
            case 13:
                LynxActivity lynxActivity2 = (LynxActivity) obj3;
                String str13 = (String) obj2;
                in.swiggy.android.swiggylynx.ui.h hVar3 = LynxActivity.Companion;
                View viewFindViewById = lynxActivity2.findViewById(in.swiggy.android.swiggylynx.e.webContainer);
                Stack stack = lynxActivity2.p2;
                FrameLayout frameLayout = (FrameLayout) viewFindViewById;
                if (frameLayout != null && com.facebook.appevents.j.D(1, Integer.valueOf(frameLayout.getChildCount()))) {
                    lynxActivity2.v1();
                    FrameLayout frameLayout2 = (FrameLayout) lynxActivity2.findViewById(in.swiggy.android.swiggylynx.e.webContainer);
                    if (frameLayout2 != null) {
                        frameLayout2.removeView((View) stack.pop());
                    }
                    lynxActivity2.C0 = (SwiggyLynxWebView) stack.peek();
                    in.swiggy.android.swiggylynx.mixpanel.b bVarU0 = lynxActivity2.U0();
                    SwiggyLynxWebView swiggyLynxWebView = lynxActivity2.C0;
                    bVarU0.c(swiggyLynxWebView != null ? swiggyLynxWebView.getUrl() : null);
                    if (str13.length() > 0) {
                        com.swiggy.lynx.webinterface.b.a(lynxActivity2, str13, null, 246);
                    }
                }
                return Unit.f87273a;
            case 14:
                LynxFragment lynxFragment = (LynxFragment) obj2;
                in.swiggy.android.swiggylynx.ui.fragment.h hVar4 = LynxFragment.Companion;
                String str14 = ((com.swiggy.lynx.plugin.core.showheader.i) obj3).b;
                if (str14 == null) {
                    return null;
                }
                com.swiggy.lynx.webinterface.b.a(lynxFragment, str14, null, 246);
                return Unit.f87273a;
            case 15:
                LynxFragment lynxFragment2 = (LynxFragment) obj3;
                String str15 = (String) obj2;
                in.swiggy.android.swiggylynx.ui.fragment.h hVar5 = LynxFragment.Companion;
                lynxFragment2.I1().X3();
                if (str15.length() > 0) {
                    com.swiggy.lynx.webinterface.b.a(lynxFragment2, str15, null, 246);
                }
                return Unit.f87273a;
            case 16:
                f2 f2Var = (f2) obj3;
                in.swiggy.android.track.editreceiverdetails.handlers.a aVar6 = (in.swiggy.android.track.editreceiverdetails.handlers.a) obj2;
                if (f2Var != null) {
                    ((j1) f2Var).a();
                }
                in.swiggy.android.track.editreceiverdetails.viewmodel.b.Z3(aVar6.f66314a);
                return Unit.f87273a;
            case 17:
                ((Function1) obj3).invoke(((androidx.compose.runtime.snapshots.s) obj2).d().f6760c);
                return Unit.f87273a;
            case 18:
                in.swiggy.android.track.v4.data.trackactions.e eVar = (in.swiggy.android.track.v4.data.trackactions.e) obj3;
                Function0 function0 = (Function0) obj2;
                Function0 function1 = eVar.f66722i;
                if (function1 != null) {
                    function1.invoke();
                }
                Function0 function2 = eVar.f66721h;
                if (function2 != null) {
                    function2.invoke();
                } else {
                    function0.invoke();
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.track.v4.viewmodels.i iVar2 = (in.swiggy.android.track.v4.viewmodels.i) obj3;
                ActionWidget actionWidget = (ActionWidget) obj2;
                in.swiggy.android.analytics.interfaces.a aVar7 = iVar2.f67508i;
                String str16 = iVar2.v;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar8 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                Cta cta = actionWidget.getCta();
                String text = cta != null ? cta.getText() : null;
                LinkedHashMap linkedHashMapI = p0.i(new Pair("message", text != null ? text : ""));
                aVar8.getClass();
                aVar7.d(aVar7.f(9999, "order_info_and_instructions", "click-actions-page-cta", str16, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.a(linkedHashMapI)));
                in.swiggy.android.track.v4.navigation.b bVar4 = iVar2.f67504e;
                Cta cta2 = actionWidget.getCta();
                bVar4.b(cta2 != null ? cta2.getLink() : null, null, null);
                return Unit.f87273a;
            case 20:
                in.swiggy.android.track.v4.viewmodels.i iVar3 = (in.swiggy.android.track.v4.viewmodels.i) obj3;
                ActionableInfoItem actionableInfoItem = (ActionableInfoItem) obj2;
                in.swiggy.android.analytics.interfaces.a aVar9 = iVar3.f67508i;
                Analytics analytics = actionableInfoItem.getAnalytics();
                if (analytics == null || (screen_name = analytics.getScreen_name()) == null) {
                    str = "order_info_and_instructions";
                } else {
                    if (StringsKt.T(screen_name)) {
                        screen_name = null;
                    }
                    if (screen_name == null) {
                        str = "order_info_and_instructions";
                    } else {
                        str = screen_name;
                    }
                }
                Analytics analytics2 = actionableInfoItem.getAnalytics();
                if (analytics2 == null || (click_object_name = analytics2.getClick_object_name()) == null) {
                    str2 = "click-actionable-info";
                } else {
                    if (StringsKt.T(click_object_name)) {
                        click_object_name = null;
                    }
                    if (click_object_name == null) {
                        str2 = "click-actionable-info";
                    } else {
                        str2 = click_object_name;
                    }
                }
                Analytics analytics3 = actionableInfoItem.getAnalytics();
                if (analytics3 == null || (object_value = analytics3.getObject_value()) == null) {
                    object_value = iVar3.v;
                } else {
                    if (StringsKt.T(object_value)) {
                        object_value = null;
                    }
                    if (object_value == null) {
                        object_value = iVar3.v;
                    }
                }
                String str17 = object_value;
                Analytics analytics4 = actionableInfoItem.getAnalytics();
                if (analytics4 == null || (context = analytics4.getContext()) == null) {
                    str3 = "-";
                } else {
                    if (StringsKt.T(context)) {
                        context = null;
                    }
                    if (context == null) {
                        str3 = "-";
                    } else {
                        str3 = context;
                    }
                }
                aVar9.d(aVar9.f(9999, str, str2, str17, str3));
                in.swiggy.android.track.v4.navigation.b bVar5 = iVar3.f67504e;
                Cta cta3 = actionableInfoItem.getCta();
                String link2 = cta3 != null ? cta3.getLink() : null;
                Cta cta4 = actionableInfoItem.getCta();
                bVar5.b(link2, cta4 != null ? cta4.getAdditional_info() : null, null);
                return Unit.f87273a;
            case 21:
                in.swiggy.android.track.v4.viewmodels.i iVar4 = (in.swiggy.android.track.v4.viewmodels.i) obj3;
                Instruction instruction = (Instruction) obj2;
                in.swiggy.android.analytics.interfaces.a aVar10 = iVar4.f67508i;
                String str18 = iVar4.v;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar11 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                LinkedHashMap linkedHashMapI2 = p0.i(new Pair("instruction_type", instruction.getTitle()), new Pair("instruction_id", instruction.getId()));
                aVar11.getClass();
                aVar10.d(aVar10.f(9999, "order_info_and_instructions", "click-delivery-instructions", str18, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.a(linkedHashMapI2)));
                return Unit.f87273a;
            case 22:
                in.swiggy.android.track.v4.viewmodels.i iVar5 = (in.swiggy.android.track.v4.viewmodels.i) obj3;
                StatusCard.PillItems pillItems = (StatusCard.PillItems) obj2;
                in.swiggy.android.analytics.interfaces.a aVar12 = iVar5.f67508i;
                Analytics item_analytics = pillItems.getItem_analytics();
                if (item_analytics == null || (screen_name2 = item_analytics.getScreen_name()) == null) {
                    str4 = "order_info_and_instructions";
                } else {
                    if (StringsKt.T(screen_name2)) {
                        screen_name2 = null;
                    }
                    if (screen_name2 == null) {
                        str4 = "order_info_and_instructions";
                    } else {
                        str4 = screen_name2;
                    }
                }
                Analytics item_analytics2 = pillItems.getItem_analytics();
                if (item_analytics2 == null || (click_object_name2 = item_analytics2.getClick_object_name()) == null) {
                    str5 = "click-actionable-info";
                } else {
                    if (StringsKt.T(click_object_name2)) {
                        click_object_name2 = null;
                    }
                    if (click_object_name2 == null) {
                        str5 = "click-actionable-info";
                    } else {
                        str5 = click_object_name2;
                    }
                }
                Analytics item_analytics3 = pillItems.getItem_analytics();
                if (item_analytics3 == null || (object_value2 = item_analytics3.getObject_value()) == null) {
                    object_value2 = iVar5.v;
                } else {
                    if (StringsKt.T(object_value2)) {
                        object_value2 = null;
                    }
                    if (object_value2 == null) {
                        object_value2 = iVar5.v;
                    }
                }
                String str19 = object_value2;
                Analytics item_analytics4 = pillItems.getItem_analytics();
                if (item_analytics4 == null || (context2 = item_analytics4.getContext()) == null) {
                    str6 = "-";
                } else {
                    if (StringsKt.T(context2)) {
                        context2 = null;
                    }
                    if (context2 == null) {
                        str6 = "-";
                    } else {
                        str6 = context2;
                    }
                }
                aVar12.d(aVar12.f(9999, str4, str5, str19, str6));
                in.swiggy.android.track.v4.navigation.b bVar6 = iVar5.f67504e;
                Cta item_cta = pillItems.getItem_cta();
                bVar6.b(item_cta != null ? item_cta.getLink() : null, null, null);
                return Unit.f87273a;
            case 23:
                in.swiggy.android.track.v4.viewmodels.i iVar6 = (in.swiggy.android.track.v4.viewmodels.i) obj3;
                in.swiggy.android.analytics.interfaces.a aVar13 = iVar6.f67508i;
                String str20 = iVar6.v;
                Analytics analytics5 = ((in.swiggy.android.tejas.feature.listing.trackactions.model.c) obj2).a().getAnalytics();
                if (analytics5 == null || (context3 = analytics5.getContext()) == null) {
                    str7 = "-";
                } else {
                    obj = StringsKt.T(context3) ? null : context3;
                    if (obj == null) {
                        str7 = "-";
                    } else {
                        str7 = obj;
                    }
                }
                aVar13.a(aVar13.f(9999, "order_info_and_instructions", "impression-dp-section", str20, str7));
                return Unit.f87273a;
            case 24:
                in.swiggy.android.track.v4.navigation.a.b(((in.swiggy.android.track.v4.viewmodels.openboxdelivery.d) obj3).f67590e, ((in.swiggy.android.tejas.feature.superbutton.model.a) obj2).b().getLink(), null, 6);
                return Unit.f87273a;
            case 25:
                in.swiggy.android.track.v4.viewmodels.widgetvm.k kVar = (in.swiggy.android.track.v4.viewmodels.widgetvm.k) obj3;
                in.swiggy.android.tejas.feature.superbutton.model.a aVar14 = (in.swiggy.android.tejas.feature.superbutton.model.a) obj2;
                in.swiggy.android.track.v4.data.orderitemscallout.model.c cVar = kVar.f67728d;
                String str21 = kVar.f67730f;
                in.swiggy.android.track.v4.data.orderitemscallout.model.e eVar2 = cVar.f66557f;
                AnalyticsData analyticsData = eVar2 != null ? eVar2.f66563c : null;
                in.swiggy.android.analytics.interfaces.a aVar15 = kVar.f67732h;
                if ((analyticsData == null || (screenName = analyticsData.getScreenName()) == null) && (screenName = kVar.q) == null) {
                    Intrinsics.l("screenName");
                    throw null;
                }
                String str22 = screenName;
                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                    clickObjectName = "click-callout-widget";
                }
                String str23 = clickObjectName;
                String str24 = kVar.f67729e;
                String str25 = (analyticsData == null || (context4 = analyticsData.getContext()) == null) ? "-" : context4;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar16 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str26 = kVar.f67728d.f66553a;
                Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
                aVar16.getClass();
                aVar15.d(aVar15.s(str22, str23, str24, 9999, str25, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str21, str26, extraData)));
                u1 u1Var = kVar.n;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                in.swiggy.android.track.v4.navigation.a aVar17 = kVar.f67733i;
                String link3 = aVar14.b().getLink();
                aVar17.a(link3 != null ? link3 : "", aVar14.b().getCtaInfo(), new RatingHalfCardExtraData(str21));
                return Unit.f87273a;
            case 26:
                in.swiggy.android.track.v4.viewmodels.widgetvm.d0 d0Var = (in.swiggy.android.track.v4.viewmodels.widgetvm.d0) obj3;
                d0Var.X3().d(d0Var.X3().g("store-track", "click-rate-items-cta", "-", "-"));
                in.swiggy.android.track.v4.navigation.a.b(d0Var.f67673g, (String) obj2, null, 4);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.track.v4.viewmodels.widgetvm.d0 d0Var2 = (in.swiggy.android.track.v4.viewmodels.widgetvm.d0) obj3;
                AnalyticsData analyticsData2 = (AnalyticsData) obj2;
                in.swiggy.android.analytics.interfaces.a aVarX3 = d0Var2.X3();
                in.swiggy.android.analytics.interfaces.a aVarX4 = d0Var2.X3();
                String strJ = d0Var2.j();
                String str27 = d0Var2.f67676j;
                int i5 = d0Var2.f67678l;
                if (analyticsData2 == null || (context5 = analyticsData2.getContext()) == null) {
                    str8 = "-";
                } else {
                    obj = StringsKt.T(context5) ? null : context5;
                    if (obj == null) {
                        str8 = "-";
                    } else {
                        str8 = obj;
                    }
                }
                aVarX3.d(aVarX4.f(i5, strJ, "click-dismiss-order-info-tooltip", str27, str8));
                return Unit.f87273a;
            case 28:
                o oVar = (o) obj2;
                k0 k0Var = new k0(new c0(new io.reactivex.internal.operators.single.e(new io.reactivex.internal.operators.maybe.e(new com.airbnb.lottie.e(12, ((in.swiggy.android.web.utility.e) obj3).b, oVar), 2)), new in.swiggy.android.tejas.payment.manager.b(new n(new Ref$IntRef(), oVar, z ? 1 : 0), 4), i3));
                EmptyList emptyList = EmptyList.f87280a;
                Object objA = new io.reactivex.internal.operators.single.b(k0Var, new androidx.loader.content.b(t.b(new in.swiggy.android.web.tejas.resources.p(null, emptyList, emptyList)), 2), i3).a();
                objA.getClass();
                in.swiggy.android.web.tejas.resources.p pVar2 = (in.swiggy.android.web.tejas.resources.p) objA;
                int i6 = oVar.f68639g;
                if (i6 > 0) {
                    NewRelic.recordCustomEvent("swiggy_generic_event", "web_asset_download_retry", p0.e(new Pair("retry_count", Integer.valueOf(i6)), new Pair("is_count_exhausted", Boolean.valueOf(oVar.f68640h))));
                }
                return pVar2;
            default:
                Function1 function3 = (Function1) obj2;
                String str28 = ((in.swiggy.android.widget.cart.crouton.compose.kit.d) obj3).f69175c;
                if (str28 != null) {
                    function3.invoke(str28);
                }
                return Unit.f87273a;
        }
    }
}
