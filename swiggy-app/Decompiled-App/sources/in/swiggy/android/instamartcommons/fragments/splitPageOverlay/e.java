package in.swiggy.android.instamartcommons.fragments.splitPageOverlay;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.ads.internal.client.r;
import com.google.android.material.shape.m;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.mxn.feature.stackedwidget.n;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.mxn.grid.viewmodels.c0;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.nux.onboarding.v;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileV1;
import in.swiggy.android.tejas.commons.events.grid.model.TextContainerV2;
import in.swiggy.android.tejas.commons.events.grid.model.TileCaptionSectionV1;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.AdditionalInfoData;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SectionIntro;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.feature.order.legacy.model.Order;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55099a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f55100c;

    public /* synthetic */ e(AppCompatActivity appCompatActivity, in.swiggy.android.apps.swiggy.a aVar, in.swiggy.android.payment.dagger.a aVar2) {
        this.f55099a = 28;
        this.b = appCompatActivity;
        this.f55100c = aVar2;
    }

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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strK;
        String link;
        String type;
        String strK2;
        String link2;
        String type2;
        String clickObjectName;
        String strK3;
        String link3;
        CTA cta;
        CTA cta2;
        String type3;
        List listA;
        ContainerStyleV2 containerStyleV2;
        BackgroundDetailsV2 background;
        in.swiggy.android.tejas.commons.gradient.b linearGradient;
        EntityTileTextContainer textContainersV2;
        TextContainerV2 date;
        EntityTileTextContainer textContainersV3;
        TextContainerV2 area;
        EntityTileTextContainer textContainersV4;
        TextContainerV2 restaurantName;
        EntityTileTextContainer textContainersV5;
        TextContainerV2 eventName;
        EntityTileTextContainer textContainersV6;
        TextContainerV2 price;
        String type4;
        String link4;
        Map<String, String> extraData;
        String link5;
        String clickObjectName2;
        int i2;
        String str;
        Map<String, String> extraData2;
        int i3 = this.f55099a;
        String str2 = "deeplink";
        String str3 = "";
        int i4 = 0;
        int i5 = 1;
        in.swiggy.android.dls.imageloading.e eVar = null;
        Object obj = this.f55100c;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                h hVar = (h) obj2;
                Object obj3 = hVar.f55105f.get();
                obj3.getClass();
                ((p) obj3).q((String) obj, false);
                io.reactivex.disposables.a aVar = hVar.K;
                if (aVar != null) {
                    aVar.dispose();
                }
                io.reactivex.disposables.a aVar2 = new io.reactivex.disposables.a();
                hVar.K = aVar2;
                dagger.a aVar3 = hVar.H;
                if (aVar3 != null) {
                    aVar2.b(((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar3.get())).O.i(io.reactivex.schedulers.f.f86927c).p(io.reactivex.android.schedulers.b.a()).k(new in.swiggy.android.feature.collection.compose.d(new f(hVar, 1), 26)));
                    return Unit.f87273a;
                }
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            case 1:
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                in.swiggy.android.menu.impl.a aVar4 = ((in.swiggy.android.menupage.provider.e) obj2).f56525j;
                listingCardEntity.getClass();
                aVar4.f56022a.setValue(new l(new in.swiggy.android.menucommons.datamodel.b(listingCardEntity)));
                return Unit.f87273a;
            case 2:
                in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) obj;
                in.swiggy.android.discovery.datamanager.c cVar = (in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) ((w) obj2).h5().get());
                cVar.getClass();
                eVar2.getClass();
                cVar.x = eVar2;
                return Unit.f87273a;
            case 3:
                ((in.swiggy.android.mvvm.viewmodels.c) obj2).d((in.swiggy.android.notificationkit.models.a) obj);
                return Unit.f87273a;
            case 4:
                in.swiggy.android.mxn.coloredChips.e eVar3 = (in.swiggy.android.mxn.coloredChips.e) obj2;
                k kVar = eVar3.f58388e;
                PreSearchQueryItem preSearchQueryItem = (PreSearchQueryItem) obj;
                LinkedHashMap linkedHashMapI = p0.i(new Pair("storeId", String.valueOf(eVar3.f58393j.f(StoreType.PRIMARY))), new Pair("bl", "IM"));
                in.swiggy.android.analytics.interfaces.a aVar5 = eVar3.f58394k;
                String str4 = eVar3.f58390g;
                String query = preSearchQueryItem.getQuery();
                int i6 = eVar3.f58392i;
                AnalyticsData analyticsDataB = eVar3.f58387d.a().b();
                eVar3.f58394k.d(aVar5.s(str4, "click-pre-search-suggest-pill", query, i6, analyticsDataB != null ? analyticsDataB.getContext() : null, linkedHashMapI));
                CTA cta3 = preSearchQueryItem.getCta();
                if (cta3 == null || (link = cta3.getLink()) == null || link.length() <= 0 || (type = cta3.getType()) == null || type.length() <= 0) {
                    if (in.swiggy.android.mxn.coloredChips.d.f58386a[eVar3.f58391h.ordinal()] == 1) {
                        String query2 = preSearchQueryItem.getQuery();
                        query2.getClass();
                        strK = defpackage.w.k("swiggy://stores/instamart/search?query=", URLEncoder.encode(query2, "UTF-8"));
                    } else {
                        String query3 = preSearchQueryItem.getQuery();
                        query3.getClass();
                        strK = defpackage.w.k("swiggy://search?query=", URLEncoder.encode(query3));
                    }
                    k.v(kVar, "deeplink", strK, null, 4);
                } else {
                    k.v(kVar, cta3.getType(), cta3.getLink(), null, 4);
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.mxn.coloredChips.g gVar = (in.swiggy.android.mxn.coloredChips.g) obj2;
                k kVar2 = gVar.f58399e;
                PreSearchQueryItem preSearchQueryItem2 = (PreSearchQueryItem) obj;
                String query4 = preSearchQueryItem2.getQuery();
                in.swiggy.android.instamart.repository.k kVar3 = gVar.f58404j;
                if (kVar3 == null) {
                    Intrinsics.l("storeIdRepository");
                    throw null;
                }
                LinkedHashMap linkedHashMapI2 = p0.i(new Pair("storeId", String.valueOf(kVar3.f(StoreType.PRIMARY))), new Pair("bl", "IM"));
                in.swiggy.android.analytics.interfaces.a aVar6 = gVar.f58403i;
                if (aVar6 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                in.swiggy.android.analytics.gtm.c cVarS = aVar6.s(gVar.f58401g, "click-ai-search-no-result-fallback-suggestion", query4 == null ? "" : query4, 9999, "", linkedHashMapI2);
                in.swiggy.android.analytics.interfaces.a aVar7 = gVar.f58403i;
                if (aVar7 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                aVar7.d(cVarS);
                CTA cta4 = preSearchQueryItem2.getCta();
                if (cta4 == null || (link2 = cta4.getLink()) == null || link2.length() <= 0 || (type2 = cta4.getType()) == null || type2.length() <= 0) {
                    if (in.swiggy.android.mxn.coloredChips.f.f58397a[gVar.f58402h.ordinal()] == 1) {
                        String query5 = preSearchQueryItem2.getQuery();
                        query5.getClass();
                        strK2 = defpackage.w.k("swiggy://stores/instamart/search?query=", URLEncoder.encode(query5, "UTF-8"));
                    } else {
                        String query6 = preSearchQueryItem2.getQuery();
                        query6.getClass();
                        strK2 = defpackage.w.k("swiggy://search?query=", URLEncoder.encode(query6));
                    }
                    k.v(kVar2, "deeplink", strK2, null, 4);
                } else {
                    k.v(kVar2, cta4.getType(), cta4.getLink(), null, 4);
                }
                return Unit.f87273a;
            case 6:
                in.swiggy.android.mxn.coloredChips.i iVar = (in.swiggy.android.mxn.coloredChips.i) obj2;
                PreSearchQueryItem preSearchQueryItem3 = (PreSearchQueryItem) obj;
                k kVar4 = iVar.f58410e;
                LinkedHashMap linkedHashMapI3 = p0.i(new Pair("storeId", String.valueOf(iVar.f58414i.f(StoreType.PRIMARY))), new Pair("bl", "IM"));
                in.swiggy.android.analytics.interfaces.a aVar8 = iVar.f58415j;
                String str5 = iVar.f58411f;
                in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar = iVar.f58409d;
                AnalyticsData analyticsDataB2 = bVar.a().b();
                if (analyticsDataB2 == null || (clickObjectName = analyticsDataB2.getClickObjectName()) == null) {
                    clickObjectName = "click-cta";
                }
                String str6 = clickObjectName;
                AnalyticsData analyticsDataB3 = bVar.a().b();
                String value = analyticsDataB3 != null ? analyticsDataB3.getValue() : null;
                int i7 = iVar.f58413h;
                AnalyticsData analyticsDataB4 = bVar.a().b();
                iVar.f58415j.d(aVar8.s(str5, str6, value, i7, analyticsDataB4 != null ? analyticsDataB4.getContext() : null, linkedHashMapI3));
                ArrayList arrayListE = a0.e(p0.e(new Pair("widget_identifier", "ai-mode-nudge")));
                CTA cta5 = preSearchQueryItem3.getCta();
                if (cta5 == null || (link3 = cta5.getLink()) == null || link3.length() <= 0) {
                    if (in.swiggy.android.mxn.coloredChips.h.f58408a[iVar.f58412g.ordinal()] == 1) {
                        String query7 = preSearchQueryItem3.getQuery();
                        query7.getClass();
                        strK3 = defpackage.w.k("swiggy://stores/instamart/search?query=", URLEncoder.encode(query7, "UTF-8"));
                    } else {
                        String query8 = preSearchQueryItem3.getQuery();
                        query8.getClass();
                        strK3 = defpackage.w.k("swiggy://search?query=", URLEncoder.encode(query8));
                    }
                    kVar4.h("deeplink", strK3, arrayListE, new HashMap());
                } else {
                    kVar4.h("deeplink", cta5.getLink(), arrayListE, new HashMap());
                }
                return Unit.f87273a;
            case 7:
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g gVar2 = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.g) obj2;
                AdditionalInfoData additionalInfoData = (AdditionalInfoData) obj;
                k kVar5 = gVar2.f58535k;
                if (kVar5 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                if (additionalInfoData != null && (cta2 = additionalInfoData.getCta()) != null && (type3 = cta2.getType()) != null && type3.length() != 0) {
                    str2 = type3;
                }
                k.v(kVar5, str2, (additionalInfoData == null || (cta = additionalInfoData.getCta()) == null) ? null : cta.getLink(), null, 4);
                gVar2.Q0().d(gVar2.X0());
                return Unit.f87273a;
            case 8:
                in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k kVar6 = (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.k) obj2;
                ThemeType themeType = (ThemeType) obj;
                EntityTileV1 entityTileV1 = kVar6.X;
                TileCaptionSectionV1 captionSection = entityTileV1.getCaptionSection();
                DoTextInfoV2 doTextInfoV2D = in.swiggy.android.mxn.utils.a.d((captionSection == null || (textContainersV6 = captionSection.getTextContainersV2()) == null || (price = textContainersV6.getPrice()) == null) ? null : price.getTextInfoOption());
                TileCaptionSectionV1 captionSection2 = entityTileV1.getCaptionSection();
                DoTextInfoV2 doTextInfoV2D2 = in.swiggy.android.mxn.utils.a.d((captionSection2 == null || (textContainersV5 = captionSection2.getTextContainersV2()) == null || (eventName = textContainersV5.getEventName()) == null) ? null : eventName.getTextInfoOption());
                TileCaptionSectionV1 captionSection3 = entityTileV1.getCaptionSection();
                DoTextInfoV2 doTextInfoV2D3 = in.swiggy.android.mxn.utils.a.d((captionSection3 == null || (textContainersV4 = captionSection3.getTextContainersV2()) == null || (restaurantName = textContainersV4.getRestaurantName()) == null) ? null : restaurantName.getTextInfoOption());
                DoTextInfoV2 doTextInfoV2A = DoTextInfoV2.a(doTextInfoV2D3, androidx.camera.camera2.internal.l.o(doTextInfoV2D3.f79601a, ", "), null, null, 14);
                TileCaptionSectionV1 captionSection4 = entityTileV1.getCaptionSection();
                DoTextInfoV2 doTextInfoV2D4 = in.swiggy.android.mxn.utils.a.d((captionSection4 == null || (textContainersV3 = captionSection4.getTextContainersV2()) == null || (area = textContainersV3.getArea()) == null) ? null : area.getTextInfoOption());
                TileCaptionSectionV1 captionSection5 = entityTileV1.getCaptionSection();
                DoTextInfoV2 doTextInfoV2D5 = in.swiggy.android.mxn.utils.a.d((captionSection5 == null || (textContainersV2 = captionSection5.getTextContainersV2()) == null || (date = textContainersV2.getDate()) == null) ? null : date.getTextInfoOption());
                String str7 = doTextInfoV2D.f79601a;
                if (str7 != null && !StringsKt.T(str7)) {
                    doTextInfoV2D5 = DoTextInfoV2.a(doTextInfoV2D5, defpackage.w.k(" • ", doTextInfoV2D5.f79601a), null, null, 14);
                }
                DoTextInfoV2 doTextInfoV2 = doTextInfoV2D5;
                TileCaptionSectionV1 captionSection6 = entityTileV1.getCaptionSection();
                if (captionSection6 == null || (containerStyleV2 = captionSection6.getContainerStyleV2()) == null || (background = containerStyleV2.getBackground()) == null || (linearGradient = background.getLinearGradient()) == null || (listA = linearGradient.a()) == null) {
                    listA = EmptyList.f87280a;
                }
                List list = listA;
                if (!kVar6.Q) {
                    String str8 = kVar6.S;
                    in.swiggy.android.commonsui.utils.dls.j jVar = kVar6.s;
                    if (jVar == null) {
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    }
                    in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(jVar, kVar6.W, null, null, false, false, 958);
                    in.swiggy.android.commonsui.utils.dls.i iVar2 = kVar6.t;
                    if (iVar2 == null) {
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    }
                    in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(iVar2, ((Number) kVar6.P.getF87262a()).intValue(), false, null, false, 30);
                    str8.getClass();
                    try {
                        if (StringsKt.K(str8, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                            str8 = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(x.t(str8, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                        }
                    } catch (Exception unused) {
                    }
                    eVar = new in.swiggy.android.dls.imageloading.e(str8, aVarA, gVarC);
                }
                return new in.swiggy.android.mxn.feature.dineout.entityTile.model.a(doTextInfoV2D2, doTextInfoV2A, doTextInfoV2D4, doTextInfoV2D, doTextInfoV2, list, eVar, themeType);
            case 9:
                CTAInfo cTAInfoB = ((in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b) obj).b();
                in.swiggy.android.instamartcommons.fragments.b bVar2 = (in.swiggy.android.instamartcommons.fragments.b) ((r) obj2).f20126f;
                if (cTAInfoB == null || (type4 = cTAInfoB.getType()) == null) {
                    type4 = "";
                }
                if (cTAInfoB != null && (link4 = cTAInfoB.getLink()) != null) {
                    str3 = link4;
                }
                bVar2.invoke(type4, str3);
                return Unit.f87273a;
            case 10:
                in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.c cVar2 = (in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.c) obj2;
                in.swiggy.android.mxn.feature.home.timebound.d dVar = (in.swiggy.android.mxn.feature.home.timebound.d) obj;
                AnalyticsData analyticsData = cVar2.getAnalyticsData();
                if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
                    return extraData;
                }
                Map map = dVar.q;
                if (map != null) {
                    return map;
                }
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar9 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = cVar2.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId = cVar2.getWidgetId();
                aVar9.getClass();
                return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            case 11:
                in.swiggy.android.mxn.feature.stackedwidget.g gVar3 = (in.swiggy.android.mxn.feature.stackedwidget.g) obj;
                CTA action = ((GridHeaderData) obj2).getAction();
                if (action != null) {
                    gVar3.f59164l.h(action.getType(), action.getLink(), null, null);
                }
                return Unit.f87273a;
            case 12:
                n nVar = (n) obj2;
                CTA cta6 = (CTA) obj;
                if (nVar.W && (link5 = cta6.getLink()) != null) {
                    AnalyticsData analytics = cta6.getAnalytics();
                    if (analytics != null && (clickObjectName2 = analytics.getClickObjectName()) != null && !StringsKt.T(clickObjectName2)) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        AnalyticsData analyticsData2 = nVar.f59208l;
                        if (analyticsData2 != null && (extraData2 = analyticsData2.getExtraData()) != null) {
                            linkedHashMap.putAll(extraData2);
                        }
                        Map<String, String> extraData3 = analytics.getExtraData();
                        if (extraData3 != null) {
                            linkedHashMap.putAll(extraData3);
                        }
                        in.swiggy.android.analytics.interfaces.a aVar10 = nVar.f59202f;
                        String screenName = analytics.getScreenName();
                        if (StringsKt.T(screenName)) {
                            screenName = null;
                        }
                        if (screenName == null) {
                            screenName = nVar.f59201e;
                        }
                        String value2 = analytics.getValue();
                        if (value2 == null) {
                            value2 = "-";
                        }
                        Integer position = analytics.getPosition();
                        int iIntValue = position != null ? position.intValue() : 9999;
                        String context = analytics.getContext();
                        if (context == null) {
                            int i8 = iIntValue;
                            str = "-";
                            i2 = i8;
                        } else {
                            i2 = iIntValue;
                            str = context;
                        }
                        nVar.f59202f.d(aVar10.s(screenName, clickObjectName2, value2, i2, str, linkedHashMap));
                    }
                    String strT = x.t(link5, "swiggy://stores/instamart/contextual_discovery_listing", "/api/v1/instamart/contextual_discovery", false);
                    in.swiggy.android.listingkit.handlers.c cVar3 = nVar.I;
                    if (cVar3 != null) {
                        String str9 = nVar.f59201e;
                        Function0 function0 = nVar.n;
                        in.swiggy.android.listingkit.handlers.c.o0(cVar3, "contextual_discovery_half_card", str9, strT, null, function0 != null ? (ArrayList) function0.invoke() : null, 92);
                    }
                }
                return Unit.f87273a;
            case 13:
                n nVar2 = (n) obj2;
                in.swiggy.android.commonsui.view.fonts.d dVar2 = (in.swiggy.android.commonsui.view.fonts.d) obj;
                in.swiggy.android.tejas.feature.home.model.f fVar = (in.swiggy.android.tejas.feature.home.model.f) nVar2.O.getF87262a();
                in.swiggy.android.commons.utils.contextservice.c cVar4 = nVar2.f59203g;
                in.swiggy.android.mvvm.services.k kVar7 = nVar2.f59204h;
                Padding padding = nVar2.P;
                int iQ = com.google.android.play.core.appupdate.b.Q(padding.getBottom(), ((in.swiggy.android.commons.utils.contextservice.b) cVar4).f31949a);
                in.swiggy.android.commons.utils.contextservice.b bVar3 = (in.swiggy.android.commons.utils.contextservice.b) nVar2.f59203g;
                int iQ2 = com.google.android.play.core.appupdate.b.Q(padding.getLeft(), bVar3.f31949a);
                float top = padding.getTop();
                Context context2 = bVar3.f31949a;
                int iQ3 = com.google.android.play.core.appupdate.b.Q(top, context2);
                int iQ4 = com.google.android.play.core.appupdate.b.Q(padding.getRight(), context2);
                BusinessLine businessLine = nVar2.f59209m;
                IFeatureFlags iFeatureFlags = nVar2.x;
                if (iFeatureFlags != null) {
                    ThemeType themeType2 = nVar2.p;
                    return new in.swiggy.android.widget.commons.cardheader.g(fVar, cVar4, kVar7, dVar2, iQ, iQ2, iQ3, iQ4, businessLine, iFeatureFlags, (businessLine == BusinessLine.Dineout && in.swiggy.android.foodcartcommons.services.c.F(themeType2)) ? themeType2 : null);
                }
                Intrinsics.l("featureFlags");
                throw null;
            case 14:
                u uVar = (u) obj2;
                return new in.swiggy.android.instamart_widgets.featuredproducts.k((BusinessLine) obj, uVar, ((Boolean) uVar.g4.getF87262a()).booleanValue(), uVar.J3);
            case 15:
                CornerRadius cornerRadius = (CornerRadius) obj2;
                in.swiggy.android.mxn.grid.viewmodels.k kVar8 = (in.swiggy.android.mxn.grid.viewmodels.k) obj;
                m mVar = new m();
                if (cornerRadius != null) {
                    mVar.d(kVar8.P0(Float.valueOf(cornerRadius.getBottomLeft())));
                    mVar.f(kVar8.P0(Float.valueOf(cornerRadius.getBottomRight())));
                    mVar.h(kVar8.P0(Float.valueOf(cornerRadius.getTopLeft())));
                    mVar.j(kVar8.P0(Float.valueOf(cornerRadius.getTopRight())), 0);
                }
                return mVar.a();
            case 16:
                WidgetBorder widgetBorder = (WidgetBorder) obj;
                return Integer.valueOf((int) ((in.swiggy.android.mxn.grid.viewmodels.k) obj2).P0(widgetBorder != null ? Float.valueOf(widgetBorder.getHeight()) : null));
            case 17:
                c0 c0Var = (c0) obj2;
                SectionIntro sectionIntro = (SectionIntro) obj;
                if (!c0Var.s) {
                    return "";
                }
                in.swiggy.android.commons.utils.contextservice.c cVar5 = c0Var.f59540a;
                int i9 = c0Var.r;
                int i10 = c0Var.q;
                String imageId = sectionIntro.getImageId();
                BusinessLine businessLine2 = c0Var.b;
                boolean z = c0Var.t;
                return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).x(i9, i10, imageId, businessLine2, z, z && ((Boolean) c0Var.f59541c.invoke()).booleanValue());
            case 18:
                Object obj4 = ((dagger.a) obj2).get();
                obj4.getClass();
                return in.swiggy.android.commons.utils.contextservice.c.k((in.swiggy.android.commons.utils.contextservice.c) obj4, (String) ((in.swiggy.android.mxn.instamart.imageCard.b) obj).f59881f.getF87262a(), false);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.android.mxn.instamart.shoppingList.a) obj2).V0((Variation) obj);
                return Unit.f87273a;
            case 20:
                return new in.swiggy.android.mxn.instamart.shoppingList.listing.e(kotlinx.coroutines.flow.i.c(((in.swiggy.android.mxn.instamart.shoppingList.state.a) ((in.swiggy.android.mxn.instamart.shoppingList.listing.f) obj2).h1().get()).f59994d), (IMProductWithAnalytics) obj, i4);
            case 21:
                IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
                dagger.a aVar11 = ((in.swiggy.android.mxn.instamart.shoppingList.search.a) obj2).p;
                if (aVar11 != null) {
                    return new in.swiggy.android.mxn.instamart.shoppingList.listing.e(kotlinx.coroutines.flow.i.c(((in.swiggy.android.mxn.instamart.shoppingList.state.a) aVar11.get()).f59993c), iMProductWithAnalytics, i5);
                }
                Intrinsics.l("searchState");
                throw null;
            case 22:
                ((in.swiggy.dls.common_component_kit.model.k) obj2).u.invoke((String) obj);
                return Unit.f87273a;
            case 23:
                in.swiggy.android.nux.login.h hVar2 = (in.swiggy.android.nux.login.h) obj2;
                in.swiggy.android.commoninterfaces.i iVar3 = hVar2.D;
                ((in.swiggy.android.logincommon.service.a) iVar3).J((in.swiggy.android.tejas.commons.api.models.a) obj, hVar2.d4());
                ((in.swiggy.android.repositories.saveablecontexts.f) hVar2.d4()).q0();
                Activity activity = ((in.swiggy.android.mvvm.services.m) ((in.swiggy.android.logincommon.service.a) iVar3).f12629a).getActivity();
                if (activity != null) {
                    activity.setResult(-1);
                    activity.finish();
                }
                ((in.swiggy.android.repositories.saveablecontexts.f) hVar2.d4()).q0();
                hVar2.p4();
                return Unit.f87273a;
            case 24:
                in.swiggy.android.nux.onboarding.viewmodel.f fVar2 = (in.swiggy.android.nux.onboarding.viewmodel.f) obj2;
                in.swiggy.android.tejas.commons.api.models.a aVar12 = (in.swiggy.android.tejas.commons.api.models.a) obj;
                MutableLiveData mutableLiveData = fVar2.U;
                in.swiggy.android.repositories.interfaces.a aVar13 = fVar2.f60981l;
                if (aVar13 == null) {
                    Intrinsics.l("mUser");
                    throw null;
                }
                String str10 = fVar2.r;
                boolean z2 = fVar2.z;
                mutableLiveData.setValue(new l(new v(aVar12, aVar13, str10, null, null, true, false, !z2, z2)));
                return Unit.f87273a;
            case 25:
                in.swiggy.android.tejas.commons.api.models.a aVar14 = (in.swiggy.android.tejas.commons.api.models.a) obj2;
                in.swiggy.android.nux.onboarding.viewmodel.j jVar2 = (in.swiggy.android.nux.onboarding.viewmodel.j) obj;
                if (((m0) aVar14.getData()) != null) {
                    if (jVar2.x == null) {
                        Intrinsics.l("mDifferentialAppExperienceProvider");
                        throw null;
                    }
                    MutableLiveData mutableLiveData2 = jVar2.Z;
                    in.swiggy.android.repositories.interfaces.a aVarB4 = jVar2.b4();
                    String str11 = jVar2.z;
                    String str12 = jVar2.B;
                    String str13 = jVar2.A;
                    boolean z3 = jVar2.k2;
                    boolean z4 = jVar2.i2;
                    mutableLiveData2.postValue(new l(new v(aVar14, aVarB4, str11, str12, str13, false, z3, !z4, z4)));
                }
                return Unit.f87273a;
            case 26:
                LoginSignupServices loginSignupServices = (LoginSignupServices) obj;
                in.swiggy.android.nux.onboarding.utility.a aVar15 = (in.swiggy.android.nux.onboarding.utility.a) obj2;
                aVar15.Z(((in.swiggy.android.mvvm.services.m) obj2).a0());
                aVar15.C0(new in.swiggy.android.nux.services.b(loginSignupServices, 1));
                aVar15.v0(new in.swiggy.android.nux.services.a(loginSignupServices, 2));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Function1) obj2).invoke(Integer.valueOf(((in.swiggy.android.overlays.trackCrouton.ui.a) obj).f61567l));
                return Unit.f87273a;
            case 28:
                AppCompatActivity appCompatActivity = (AppCompatActivity) obj2;
                in.swiggy.android.payment.dagger.a aVar16 = (in.swiggy.android.payment.dagger.a) obj;
                appCompatActivity.startActivity(new Intent(appCompatActivity, (Class<?>) LoginActivity.class));
                try {
                    FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    com.google.android.play.core.appupdate.b.P(supportFragmentManager);
                    break;
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.e("SwiggyTejasSubscriberModule", "dismissLocationHalfCardIfVisible: Exception found : " + e2.getMessage());
                    in.swiggy.android.commons.utils.w.l("SwiggyTejasSubscriberModule", e2);
                }
                aVar16.f61745a = false;
                return Unit.f87273a;
            default:
                in.swiggy.android.tejas.payment.model.placeorder.e eVar4 = (in.swiggy.android.tejas.payment.model.placeorder.e) obj;
                in.swiggy.android.analytics.interfaces.a aVar17 = ((in.swiggy.android.payment.utility.placeorder.f) obj2).f61816i;
                Order orderB = eVar4.getOrder();
                String orderId = orderB != null ? orderB.getOrderId() : null;
                Order orderB2 = eVar4.getOrder();
                aVar17.a(aVar17.t("payment", "order-confirmed", orderId, (int) (orderB2 != null ? orderB2.getTotalAmount() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ e(int i2, Object obj, Object obj2) {
        this.f55099a = i2;
        this.b = obj;
        this.f55100c = obj2;
    }
}
