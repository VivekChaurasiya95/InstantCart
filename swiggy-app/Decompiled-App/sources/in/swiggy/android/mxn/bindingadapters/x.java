package in.swiggy.android.mxn.bindingadapters;

import android.app.NotificationManager;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.logging.MessageValidator;
import com.swiggy.gandalf.widgets.v2.GradientType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftRevealFragment;
import in.swiggy.android.tejas.commons.container.model.ContainerBackground;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileV1;
import in.swiggy.android.tejas.commons.events.grid.model.TileTypeV1;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.AnimatedCarouselCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.Callout;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.DiscoverMilestone;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class x implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58365a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x(Object obj, int i2) {
        this.f58365a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        EntityTileV1 data;
        String requestSource;
        Map map;
        String string;
        Object obj;
        Map<String, String> metaData;
        Object obj2;
        String context;
        Object failure;
        ContainerBackground containerBackgroundB;
        String screenName;
        Map<String, String> mapC;
        Integer position;
        String screenName2;
        ArrayList<HashMap> arrayList;
        CTA cta;
        String link;
        String requestId;
        int i2 = this.f58365a;
        String str = "true";
        int i3 = 2;
        boolean zO = true;
        z = true;
        boolean z = true;
        int i4 = 0;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) obj3;
                if (!dLSLottieAnimationView.f13953e.l() || dLSLottieAnimationView.getProgress() >= 1.0f) {
                    dLSLottieAnimationView.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    dLSLottieAnimationView.j();
                } else {
                    dLSLottieAnimationView.m();
                }
                return Unit.f87273a;
            case 1:
                RecyclerView recyclerView = (RecyclerView) obj3;
                int width = recyclerView.getWidth();
                recyclerView.setTranslationX(width >= 1 ? width : 1);
                recyclerView.setVisibility(0);
                recyclerView.setAlpha(1.0f);
                recyclerView.animate().translationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setStartDelay(1300L).setDuration(580L).setInterpolator(new DecelerateInterpolator(1.5f)).withEndAction(new in.swiggy.android.commonsui.bindingadapters.a(recyclerView, 5)).start();
                return Unit.f87273a;
            case 2:
                in.swiggy.android.mxn.coloredChips.e eVar = (in.swiggy.android.mxn.coloredChips.e) obj3;
                in.swiggy.android.mvvm.services.k kVar = eVar.f58389f;
                return new e0(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), eVar.f58396m ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) : 0, 0);
            case 3:
                in.swiggy.android.mvvm.services.k kVar2 = ((in.swiggy.android.mxn.coloredChips.g) obj3).f58400f;
                return new e0(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_4dp), kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_7dp), 0, 0);
            case 4:
                EntityTileListingCardEntity entityTileListingCardEntity = (EntityTileListingCardEntity) CollectionsKt.firstOrNull(((in.swiggy.android.mxn.feature.dineout.entityTile.b) obj3).f58473a.getEntityTiles());
                TileTypeV1 tileType = (entityTileListingCardEntity == null || (data = entityTileListingCardEntity.getData()) == null) ? null : data.getTileType();
                int i5 = tileType == null ? -1 : in.swiggy.android.mxn.feature.dineout.entityTile.a.f58472a[tileType.ordinal()];
                if (i5 != 1 && i5 != 2) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 5:
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n nVar = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.n) obj3;
                return nVar.W == ThemeType.DARK ? nVar.U0().f(in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark) : nVar.U0().f(in.swiggy.dls.componentkit.f.dls_ck_events_placeholder);
            case 6:
                in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d dVar = (in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d) obj3;
                in.swiggy.android.analytics.interfaces.a aVar = dVar.w;
                if (aVar == null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                AnimatedCarouselCardEntity animatedCarouselCardEntity = dVar.f58597a;
                String str2 = dVar.f58598c;
                Integer numValueOf = Integer.valueOf(dVar.b);
                boolean z2 = dVar.B;
                String str3 = z2 ? "impression-meal-widget" : "impression-carousal-animation-widget";
                String widgetId = z2 ? "" : animatedCarouselCardEntity.getWidgetId();
                if (z2) {
                    AnalyticsData analyticsData = animatedCarouselCardEntity.getAnalyticsData();
                    if (analyticsData == null || (context = analyticsData.getContext()) == null) {
                        map = null;
                    } else {
                        try {
                            kotlin.k kVar3 = Result.b;
                            failure = (Map) in.swiggy.android.tejas.commons.utils.a.c().a(context, Map.class);
                        } catch (Throwable th) {
                            kotlin.k kVar4 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        map = (Map) failure;
                    }
                    if (map == null || (obj2 = map.get("category_name")) == null || (string = obj2.toString()) == null) {
                        String string2 = (map == null || (obj = map.get("collection_id")) == null) ? null : obj.toString();
                        string = string2 == null ? "" : string2;
                    }
                    in.swiggy.android.commons.utils.gson.c cVarC = in.swiggy.android.tejas.commons.utils.a.c();
                    RequestContextMetadata contextMetadata = animatedCarouselCardEntity.getContextMetadata();
                    String str4 = (contextMetadata == null || (metaData = contextMetadata.getMetaData()) == null) ? null : metaData.get("collection_id");
                    requestSource = cVarC.c(p0.g(new Pair("collection_id", str4 != null ? str4 : ""), new Pair("category_name", string)));
                    requestSource.getClass();
                    break;
                } else {
                    RequestContextMetadata contextMetadata2 = animatedCarouselCardEntity.getContextMetadata();
                    if (contextMetadata2 == null || (requestSource = contextMetadata2.getRequestSource()) == null) {
                        requestSource = "-";
                    }
                }
                return new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.f(aVar, str2, numValueOf, str3, widgetId, requestSource);
            case 7:
                in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b bVar = (in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b) obj3;
                in.swiggy.android.apputils.d0 d0Var = bVar.f58678i;
                if (d0Var != null) {
                    return d0Var.e(bVar.f58677h, null, bVar.f58676g);
                }
                Intrinsics.l("themeManager");
                throw null;
            case 8:
                in.swiggy.android.tejas.feature.search.suggestions.model.e eVarW = ((in.swiggy.android.tejas.feature.search.suggestions.model.f) obj3).a().w();
                String imageUrl = (eVarW == null || (containerBackgroundB = eVarW.b()) == null) ? null : containerBackgroundB.getImageUrl();
                return imageUrl == null ? "" : imageUrl;
            case 9:
                ((in.swiggy.android.mxn.feature.floatingwidget.a) ((com.google.android.gms.ads.internal.client.r) obj3).b).Y2();
                return Unit.f87273a;
            case 10:
                in.swiggy.android.mxn.feature.habitforming.m mVar = (in.swiggy.android.mxn.feature.habitforming.m) obj3;
                in.swiggy.android.mxn.feature.habitforming.b bVar2 = mVar.f58908c;
                Callout callout = mVar.b;
                String str5 = (callout == null || (cta = callout.getCta()) == null || (link = cta.getLink()) == null) ? "" : link;
                AnalyticsData analyticsData2 = bVar2.f58882f;
                in.swiggy.android.listingkit.interfaces.k kVar5 = bVar2.n;
                if (kVar5 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                if (bVar2.X3()) {
                    Function0 function0 = bVar2.f58884h;
                    if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null) {
                        for (HashMap map2 : arrayList) {
                        }
                    }
                    Pair pair = new Pair("milestone", String.valueOf(bVar2.f58888l));
                    if (analyticsData2 == null || (screenName2 = analyticsData2.getScreenName()) == null) {
                        screenName2 = "store-menu-instamart";
                    }
                    p0.e(pair, new Pair("screen_name", screenName2));
                }
                in.swiggy.android.listingkit.interfaces.k.q(kVar5, "deeplink", str5, null, null, 4);
                in.swiggy.android.analytics.interfaces.a aVarT3 = bVar2.T3();
                if (analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) {
                    screenName = "food-page";
                }
                int iIntValue = (analyticsData2 == null || (position = analyticsData2.getPosition()) == null) ? 9999 : position.intValue();
                String strR3 = bVar2.R3(bVar2.f58888l, (DiscoverMilestone) com.facebook.appevents.j.L(bVar2.f58888l, bVar2.f58881e.a().getDiscoverMilestones()));
                if (analyticsData2 == null || (mapC = analyticsData2.getExtraData()) == null) {
                    mapC = p0.c();
                }
                bVar2.T3().d(aVarT3.s(screenName, "habit_formation_widget_view_reward", "", iIntValue, strR3, mapC));
                return Unit.f87273a;
            case 11:
                return ((in.swiggy.android.mxn.feature.home.offer.g) obj3).b.f(com.bumptech.glide.d.Q());
            case 12:
                in.swiggy.android.mxn.feature.home.stores.a aVar2 = (in.swiggy.android.mxn.feature.home.stores.a) obj3;
                in.swiggy.android.tejas.feature.home.grid.model.stores.h hVar = aVar2.f59010k;
                AnalyticsData analyticsData3 = hVar.getAnalyticsData();
                Map<String, String> extraData = analyticsData3 != null ? analyticsData3.getExtraData() : null;
                if (extraData != null && !extraData.isEmpty()) {
                    AnalyticsData analyticsData4 = hVar.getAnalyticsData();
                    if (analyticsData4 != null) {
                        return analyticsData4.getExtraData();
                    }
                    return null;
                }
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str6 = aVar2.q;
                String str7 = aVar2.f59011l;
                aVar3.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str6, str7);
            case 13:
                in.swiggy.android.mxn.feature.home.timebound.c cVar = (in.swiggy.android.mxn.feature.home.timebound.c) obj3;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String str8 = cVar.f59059g;
                String str9 = cVar.f59054a;
                aVar4.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str8, str9);
            case 14:
                in.swiggy.android.mxn.feature.menuv2.viewmodels.a aVar5 = (in.swiggy.android.mxn.feature.menuv2.viewmodels.a) obj3;
                in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c cVar2 = aVar5.s;
                in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a aVar6 = aVar5.f59104a;
                GridEntity gridEntityC = cVar2.c();
                in.swiggy.android.mvvm.e eVar2 = aVar5.f59109g;
                if (eVar2 == null) {
                    Intrinsics.l("injectService");
                    throw null;
                }
                AnalyticsData analyticsData5 = new AnalyticsData(aVar5.b, null, null, null, null, 1, null, null, 222, null);
                RequestContextMetadata contextMetadata3 = aVar6.getContextMetadata();
                if (contextMetadata3 == null || (requestId = contextMetadata3.getRequestId()) == null) {
                    requestId = "null";
                }
                AnalyticsData analyticsDataCopyWithExtraParams = analyticsData5.copyWithExtraParams(requestId, (StringsKt.T(aVar6.getWidgetId()) || Intrinsics.e(aVar6.getWidgetId(), "null")) ? cVar2.c().getWidgetId() : aVar6.getWidgetId());
                in.swiggy.android.listingkit.interfaces.k kVar6 = aVar5.n;
                if (kVar6 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                in.swiggy.android.mndutils.interfaces.p pVar = aVar5.o;
                if (pVar == null) {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
                in.swiggy.android.commons.utils.contextservice.c cVar3 = aVar5.v;
                if (cVar3 == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                in.swiggy.android.analytics.interfaces.a aVar7 = aVar5.f59110h;
                if (aVar7 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                in.swiggy.android.mvvm.services.k kVar7 = aVar5.u;
                if (kVar7 == null) {
                    Intrinsics.l("resourceService");
                    throw null;
                }
                in.swiggy.android.commonsui.view.fonts.d dVar2 = aVar5.f59113k;
                if (dVar2 == null) {
                    Intrinsics.l("fontService");
                    throw null;
                }
                io.reactivex.internal.disposables.a aVar8 = aVar5.f59114l;
                if (aVar8 == null) {
                    Intrinsics.l("subscriptions");
                    throw null;
                }
                IFeatureFlags iFeatureFlags = aVar5.r;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                dagger.b bVar3 = aVar5.p;
                if (bVar3 == null) {
                    Intrinsics.l("gridSectionFactoryV2Injector");
                    throw null;
                }
                dagger.b bVar4 = aVar5.q;
                if (bVar4 == null) {
                    Intrinsics.l("autoscrollHelperMembersInjector");
                    throw null;
                }
                BusinessLine businessLine = aVar5.f59105c;
                in.swiggy.android.differentialapps.b bVar5 = aVar5.f59112j;
                if (bVar5 == null) {
                    Intrinsics.l("differentialAppExperienceProvider");
                    throw null;
                }
                in.swiggy.android.viewmodelfactoryutils.b bVar6 = aVar5.f59111i;
                if (bVar6 == null) {
                    Intrinsics.l("entityInstrumentor");
                    throw null;
                }
                in.swiggy.android.mxn.grid.nativemxn.o oVar = new in.swiggy.android.mxn.grid.nativemxn.o(gridEntityC, eVar2, analyticsDataCopyWithExtraParams, kVar7, dVar2, aVar7, cVar3, iFeatureFlags, bVar5, bVar3, bVar4, kVar6, pVar, aVar8, null, businessLine, aVar5.f59108f, null, bVar6, aVar5.f59107e, MessageValidator.MAX_MESSAGE_LEN);
                dagger.b bVar7 = aVar5.f59115m;
                if (bVar7 == null) {
                    Intrinsics.l("nativeGridWidgetMembersInjector");
                    throw null;
                }
                bVar7.injectMembers(oVar);
                oVar.init();
                return oVar;
            case 15:
                return p0.e(new Pair("id", ((in.swiggy.android.mxn.feature.reels.a) obj3).a().getData().e()));
            case 16:
                ((in.swiggy.android.mxn.feature.stackedwidget.cta.a) obj3).R3();
                return Unit.f87273a;
            case 17:
                GradientStyle gradientStyle = ((in.swiggy.android.mxn.grid.nativemxn.c) obj3).n;
                Integer type = gradientStyle != null ? gradientStyle.getType() : null;
                int i6 = GradientType.GRADIENT_TYPE_TOP.INSTANCE.f26736a;
                if (type != null && type.intValue() == i6) {
                    i4 = 48;
                } else {
                    int i7 = GradientType.GRADIENT_TYPE_BOTTOM.INSTANCE.f26736a;
                    if (type != null && type.intValue() == i7) {
                        i4 = 80;
                    }
                }
                return Integer.valueOf(i4);
            case 18:
                in.swiggy.android.mxn.grid.viewmodels.browsabililty.b bVar8 = (in.swiggy.android.mxn.grid.viewmodels.browsabililty.b) obj3;
                return in.swiggy.android.commons.utils.contextservice.c.l(bVar8.f59530l, bVar8.r, bVar8.q, bVar8.f59529k.f59532a, null, 56);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.mxn.grid.viewmodels.footer.a aVar9 = (in.swiggy.android.mxn.grid.viewmodels.footer.a) obj3;
                float f2 = aVar9.s;
                LabelSpacing labelSpacing = aVar9.B;
                float bottom = labelSpacing.getBottom() + labelSpacing.getTop() + f2;
                LabelSpacing labelSpacing2 = aVar9.A;
                return Float.valueOf(labelSpacing2.getBottom() + labelSpacing2.getTop() + bottom);
            case 20:
                return ((in.swiggy.android.mxn.instamart.crossitems.b) obj3).f59799l;
            case 21:
                return ((in.swiggy.android.mxn.instamart.crossitems.c) obj3).f59806g;
            case 22:
                dagger.a aVar10 = ((in.swiggy.android.mxn.instamart.shoppingList.search.a) obj3).q;
                if (aVar10 != null) {
                    return Integer.valueOf(((in.swiggy.android.mvvm.services.k) aVar10.get()).n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp));
                }
                Intrinsics.l("resourceService");
                throw null;
            case 23:
                try {
                    dagger.a aVar11 = ((in.swiggy.android.mxn.relevance.a) obj3).o;
                    if (aVar11 == null) {
                        Intrinsics.l("featureFlag");
                        throw null;
                    }
                    String value = ((IFeatureFlags) aVar11.get()).getValue("enable_cart_comparison_srw_logic");
                    if (value != null) {
                        str = value;
                    }
                    zO = com.facebook.appevents.j.O(str, true);
                    return Boolean.valueOf(zO);
                } catch (Exception unused) {
                }
                break;
            case 24:
                IFeatureFlags iFeatureFlags2 = ((in.swiggy.android.mxn.renderer.b) obj3).f60054j;
                return com.airbnb.lottie.compose.a.i("true", iFeatureFlags2 != null ? iFeatureFlags2.getValue("enable_similar_rx_scroll_improvement") : null, false);
            case 25:
                Object systemService = ((in.swiggy.android.notificationkit.chatnotification.utils.a) obj3).f60325a.getSystemService("notification");
                systemService.getClass();
                return (NotificationManager) systemService;
            case 26:
                return (in.swiggy.android.nux.databinding.l) ((GiftIntrigueFragment) ((in.swiggy.android.nux.loginsignup.giftreveal.a) obj3).f60665d).t1();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return (in.swiggy.android.nux.databinding.m) ((GiftRevealFragment) ((in.swiggy.android.nux.loginsignup.giftreveal.a) obj3).f60665d).t1();
            case 28:
                int i8 = GiftIntrigueFragment.A1;
                return new in.swiggy.android.accounts.fragment.d((GiftIntrigueFragment) obj3, i3);
            default:
                Object obj4 = ((in.swiggy.android.nux.loginsignup.notificationpermission.nuxPermissionPopup.d) obj3).f60740d.get();
                obj4.getClass();
                return new in.swiggy.android.nux.loginsignup.notificationpermission.nuxPermissionPopup.b((in.swiggy.android.analytics.interfaces.a) obj4);
        }
    }
}
