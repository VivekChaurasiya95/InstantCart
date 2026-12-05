package in.swiggy.android.feature.listing.factories;

import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.compose.ui.text.android.style.l;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.work.impl.model.p;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.gandalf.widgets.v2.Label;
import defpackage.w;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.discovery.viewmodels.y;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.search.collections.g;
import in.swiggy.android.feature.search.facets.h;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mxn.grid.nativemxn.j;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.searchsuggestion.j0;
import in.swiggy.android.searchsuggestion.m0;
import in.swiggy.android.searchsuggestion.o;
import in.swiggy.android.searchsuggestion.utils.IMAutoSuggestionVariant;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.PageSectionNavigatorData;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.PageSectionNavigatorEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.AnimatedCarouselCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BalanceSummaryWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextInfoWidgetData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextInfoWidgetEntity;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.feature.events.grid.model.ContainerWithElementsV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabsEntity;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.ReminderWidgetV2Entity;
import in.swiggy.android.tejas.feature.listing.collection.model.RestaurantCollectionCtaEntity;
import in.swiggy.android.tejas.feature.listing.facets.model.CardFacetType;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import in.swiggy.android.tejas.feature.listing.removefilter.model.i;
import in.swiggy.android.tejas.feature.restaurant.model.ActionType;
import in.swiggy.android.tejas.feature.restaurant.model.m;
import in.swiggy.android.tejas.feature.restaurant.model.r;
import in.swiggy.android.tejas.feature.restaurant.model.t;
import in.swiggy.android.tejas.feature.restaurant.model.u;
import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;
import in.swiggy.android.tejas.im.retryfeedback.data.RetryFeedbackWidgetEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.viewmodelfactoryutils.e {
    public final dagger.b A;
    public final dagger.b B;
    public final dagger.b C;
    public final dagger.b D;
    public final dagger.b E;
    public final dagger.b F;
    public final dagger.b G;
    public final dagger.b H;
    public final dagger.b I;
    public final dagger.b J;
    public final dagger.b K;
    public final dagger.b L;
    public final dagger.b M;
    public final dagger.b N;
    public final dagger.b O;
    public final dagger.b P;
    public final dagger.b Q;
    public final dagger.b R;
    public final dagger.b S;
    public final dagger.b T;
    public final dagger.b U;
    public final dagger.b V;
    public final dagger.b W;
    public final dagger.a X;
    public final d0 Y;
    public final dagger.b Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f49508a;
    public final dagger.b a0;
    public final in.swiggy.android.listingkit.interfaces.e b;
    public final dagger.b b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f49509c;
    public final dagger.b c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f49510d;
    public in.swiggy.android.listingkit.handlers.a d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f49511e;
    public in.swiggy.android.listingkit.handlers.c e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f49512f;
    public j f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f49513g;
    public in.swiggy.android.cartkit.interfaces.a g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f49514h;
    public in.swiggy.android.mxn.feature.reels.analytics.b h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f49515i;
    public in.swiggy.android.discovery.dagger.a i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f49516j;
    public Function0 j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.b f49517k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.b f49518l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.b f49519m;
    public final dagger.b n;
    public final dagger.b o;
    public final dagger.b p;
    public final dagger.b q;
    public final dagger.b r;
    public final dagger.b s;
    public final dagger.b t;
    public final dagger.b u;
    public final dagger.b v;
    public final dagger.b w;
    public final dagger.b x;
    public final dagger.b y;
    public final dagger.b z;

    public f(in.swiggy.android.listingkit.interfaces.e eVar, in.swiggy.android.listingkit.interfaces.e eVar2, k kVar, in.swiggy.android.mvvm.e eVar3, dagger.a aVar, dagger.a aVar2, String str, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.commons.utils.contextservice.c cVar, IFeatureFlags iFeatureFlags, dagger.b bVar, dagger.b bVar2, dagger.b bVar3, dagger.b bVar4, dagger.b bVar5, dagger.b bVar6, dagger.b bVar7, dagger.b bVar8, dagger.b bVar9, dagger.b bVar10, dagger.b bVar11, dagger.b bVar12, dagger.b bVar13, dagger.b bVar14, dagger.b bVar15, dagger.b bVar16, dagger.b bVar17, dagger.b bVar18, dagger.b bVar19, dagger.b bVar20, dagger.b bVar21, dagger.b bVar22, dagger.b bVar23, dagger.b bVar24, dagger.b bVar25, dagger.b bVar26, dagger.b bVar27, dagger.b bVar28, dagger.b bVar29, dagger.b bVar30, dagger.b bVar31, dagger.b bVar32, dagger.b bVar33, dagger.b bVar34, dagger.b bVar35, dagger.b bVar36, dagger.b bVar37, dagger.b bVar38, dagger.b bVar39, dagger.a aVar3, d0 d0Var, dagger.b bVar40, dagger.b bVar41, dagger.b bVar42, dagger.b bVar43) {
        eVar2.getClass();
        kVar.getClass();
        eVar3.getClass();
        aVar.getClass();
        aVar2.getClass();
        str.getClass();
        kVar2.getClass();
        cVar.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        bVar5.getClass();
        bVar6.getClass();
        bVar7.getClass();
        bVar8.getClass();
        bVar9.getClass();
        bVar10.getClass();
        bVar11.getClass();
        bVar12.getClass();
        bVar13.getClass();
        bVar14.getClass();
        bVar15.getClass();
        bVar16.getClass();
        bVar17.getClass();
        bVar18.getClass();
        bVar19.getClass();
        bVar20.getClass();
        bVar21.getClass();
        bVar22.getClass();
        bVar23.getClass();
        bVar24.getClass();
        bVar25.getClass();
        bVar26.getClass();
        bVar27.getClass();
        bVar28.getClass();
        bVar29.getClass();
        bVar30.getClass();
        bVar31.getClass();
        bVar32.getClass();
        bVar33.getClass();
        bVar34.getClass();
        bVar35.getClass();
        bVar36.getClass();
        bVar37.getClass();
        bVar38.getClass();
        bVar39.getClass();
        aVar3.getClass();
        d0Var.getClass();
        bVar40.getClass();
        bVar41.getClass();
        bVar42.getClass();
        bVar43.getClass();
        this.f49508a = eVar;
        this.b = eVar2;
        this.f49509c = kVar;
        this.f49510d = eVar3;
        this.f49511e = aVar;
        this.f49512f = aVar2;
        this.f49513g = str;
        this.f49514h = kVar2;
        this.f49515i = cVar;
        this.f49516j = iFeatureFlags;
        this.f49517k = bVar;
        this.f49518l = bVar2;
        this.f49519m = bVar3;
        this.n = bVar4;
        this.o = bVar5;
        this.p = bVar6;
        this.q = bVar7;
        this.r = bVar8;
        this.s = bVar9;
        this.t = bVar10;
        this.u = bVar11;
        this.v = bVar12;
        this.w = bVar13;
        this.x = bVar14;
        this.y = bVar15;
        this.z = bVar16;
        this.A = bVar17;
        this.B = bVar18;
        this.C = bVar19;
        this.D = bVar20;
        this.E = bVar21;
        this.F = bVar22;
        this.G = bVar23;
        this.H = bVar24;
        this.I = bVar25;
        this.J = bVar26;
        this.K = bVar27;
        this.L = bVar28;
        this.M = bVar29;
        this.N = bVar30;
        this.O = bVar31;
        this.P = bVar32;
        this.Q = bVar33;
        this.R = bVar34;
        this.S = bVar35;
        this.T = bVar36;
        this.U = bVar37;
        this.V = bVar38;
        this.W = bVar39;
        this.X = aVar3;
        this.Y = d0Var;
        this.Z = bVar40;
        this.a0 = bVar41;
        this.b0 = bVar42;
        this.c0 = bVar43;
        this.j0 = new in.swiggy.android.feature.collection.compose.a(19);
    }

    public static AnalyticsData d(String str, String str2, AnalyticsData analyticsData, Map map) {
        LinkedHashMap linkedHashMap;
        Map<String, String> extraData;
        Map<String, String> extraData2 = analyticsData != null ? analyticsData.getExtraData() : null;
        if ((extraData2 == null || extraData2.isEmpty()) && analyticsData != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            analyticsData.setExtraData(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, str2));
        }
        if (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) {
            linkedHashMap = null;
        } else {
            linkedHashMap = new LinkedHashMap(extraData);
            if (map != null) {
                linkedHashMap.putAll(map);
            }
        }
        if (analyticsData != null) {
            return analyticsData.copyWithExtraParams(linkedHashMap);
        }
        return null;
    }

    public static /* synthetic */ AnalyticsData e(String str, String str2, AnalyticsData analyticsData) {
        return d(str, str2, analyticsData, null);
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(in.swiggy.android.tejas.feature.listing.collection.model.f.class), q.a(in.swiggy.android.tejas.feature.listing.collection.model.b.class), q.a(in.swiggy.android.tejas.feature.listing.spellcorrection.model.a.class), q.a(RestaurantCollectionCtaEntity.class), q.a(in.swiggy.android.tejas.feature.listing.facets.model.b.class), q.a(in.swiggy.android.tejas.feature.listing.pageheader.model.a.class), q.a(in.swiggy.android.tejas.feature.restaurant.model.b.class), q.a(SearchBarEntity.class), q.a(in.swiggy.android.tejas.feature.listing.sharebutton.model.a.class), q.a(in.swiggy.android.tejas.feature.restaurant.model.q.class), q.a(m.class), q.a(i.class), q.a(in.swiggy.android.tejas.feature.listing.redirect.model.a.class), q.a(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class), q.a(in.swiggy.android.tejas.feature.listing.fliptext.model.a.class), q.a(u.class), q.a(in.swiggy.android.tejas.feature.listing.timernudge.model.b.class), q.a(ReminderWidgetV2Entity.class), q.a(in.swiggy.android.tejas.feature.fyibanner.model.b.class), q.a(in.swiggy.android.tejas.feature.search.suggestions.model.f.class), q.a(in.swiggy.android.tejas.feature.search.suggestionnudge.model.b.class), q.a(in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b.class), q.a(in.swiggy.android.tejas.feature.listing.cta.model.a.class), q.a(in.swiggy.android.tejas.feature.listing.habitforming.models.a.class), q.a(in.swiggy.android.tejas.feature.restaurant.model.j.class), q.a(in.swiggy.android.tejas.feature.irctc.model.d.class), q.a(in.swiggy.android.tejas.feature.discovery.c.class), q.a(ContainerWithElementsV2Entity.class), q.a(RetryFeedbackWidgetEntity.class), q.a(TextInfoWidgetEntity.class), q.a(BalanceSummaryWidgetEntity.class), q.a(TabsEntity.class), q.a(AnimatedCarouselCardEntity.class), q.a(in.swiggy.android.tejas.feature.listing.toolbaritem.model.b.class), q.a(in.swiggy.android.tejas.feature.listing.toolbaritem.model.d.class), q.a(PageSectionNavigatorEntity.class)});
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [in.swiggy.android.feature.listing.factories.f] */
    /* JADX WARN: Type inference failed for: r0v135 */
    /* JADX WARN: Type inference failed for: r0v136 */
    /* JADX WARN: Type inference failed for: r0v137, types: [in.swiggy.android.feature.listing.factories.f] */
    /* JADX WARN: Type inference failed for: r0v142 */
    /* JADX WARN: Type inference failed for: r0v145 */
    /* JADX WARN: Type inference failed for: r0v146, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v148, types: [in.swiggy.android.apputils.d0] */
    /* JADX WARN: Type inference failed for: r0v167 */
    /* JADX WARN: Type inference failed for: r0v168 */
    /* JADX WARN: Type inference failed for: r0v169 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5, types: [int] */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r1v182, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v183 */
    /* JADX WARN: Type inference failed for: r1v185 */
    /* JADX WARN: Type inference failed for: r1v186, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v190, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v191, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v200 */
    /* JADX WARN: Type inference failed for: r1v201, types: [int] */
    /* JADX WARN: Type inference failed for: r1v202 */
    /* JADX WARN: Type inference failed for: r1v203, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v204 */
    /* JADX WARN: Type inference failed for: r1v205 */
    /* JADX WARN: Type inference failed for: r1v222 */
    /* JADX WARN: Type inference failed for: r1v223, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v225 */
    /* JADX WARN: Type inference failed for: r2v126 */
    /* JADX WARN: Type inference failed for: r2v127, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v172 */
    /* JADX WARN: Type inference failed for: r36v0, types: [in.swiggy.android.feature.listing.factories.f] */
    /* JADX WARN: Type inference failed for: r38v5 */
    /* JADX WARN: Type inference failed for: r3v108, types: [in.swiggy.android.searchutils.SearchEntryPoint] */
    /* JADX WARN: Type inference failed for: r3v110 */
    /* JADX WARN: Type inference failed for: r3v111, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v112 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v35 */
    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) throws Throwable {
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        String screenName;
        String requestId;
        String strA;
        String strB;
        List<r> listB;
        int i3;
        String strT;
        WidgetVariant widgetVariant;
        WidgetVariant widgetVariant2;
        boolean z;
        Throwable th;
        dagger.b bVar;
        WidgetVariant widgetVariant3;
        d0 d0Var;
        String str;
        ?? arrayList;
        boolean z2;
        AnalyticsData analyticsDataD;
        AnalyticsData analyticsData3;
        ?? r0 = this;
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        AnalyticsData analyticsData4 = listingCardEntity.getAnalyticsData();
        in.swiggy.android.listingkit.interfaces.e eVar = r0.f49508a;
        Throwable th2 = null;
        th2 = null;
        if (analyticsData4 != null) {
            analyticsData = analyticsData4;
        } else if (eVar != null) {
            analyticsData4 = (AnalyticsData) eVar.a(i2, listingCardEntity);
            analyticsData = analyticsData4;
        } else {
            analyticsData = null;
        }
        boolean zE = Intrinsics.e((eVar == null || (analyticsData3 = (AnalyticsData) eVar.a(i2, listingCardEntity)) == null) ? null : analyticsData3.getScreenName(), "irctc_food_screen");
        if (analyticsData != null) {
            analyticsData.setPosition(Integer.valueOf(i2));
        }
        boolean z3 = false;
        boolean z4 = true;
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.collection.model.f) {
            if (analyticsData != null) {
                Set setB = x0.b(q.a(in.swiggy.android.pagination.viewmodels.a.class));
                setB.getClass();
                int iMin = Math.min(list.size(), i2);
                int i4 = 1;
                for (int i5 = 0; i5 < iMin; i5++) {
                    if (!setB.contains(q.a(list.get(i5).getClass()))) {
                        i4++;
                    }
                }
                analyticsData.setPosition(Integer.valueOf(i4));
            }
            if ((map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.listing.collection.model.f.class)) : null) != WidgetVariant.VARIANT_V2) {
                in.swiggy.android.tejas.feature.listing.collection.model.f fVar = (in.swiggy.android.tejas.feature.listing.collection.model.f) listingCardEntity;
                RequestContextMetadata contextMetadata = fVar.getContextMetadata();
                in.swiggy.android.feature.search.collections.f fVar2 = new in.swiggy.android.feature.search.collections.f(fVar, d(contextMetadata != null ? contextMetadata.getRequestId() : null, fVar.getWidgetId(), analyticsData, null));
                r0.f49517k.injectMembers(fVar2);
                return fVar2;
            }
            in.swiggy.android.tejas.feature.listing.collection.model.f fVar3 = (in.swiggy.android.tejas.feature.listing.collection.model.f) listingCardEntity;
            RequestContextMetadata contextMetadata2 = fVar3.getContextMetadata();
            g gVar = new g(fVar3, d(contextMetadata2 != null ? contextMetadata2.getRequestId() : null, fVar3.getWidgetId(), analyticsData, null));
            int i6 = i2 - 1;
            if (i6 < 0 || i6 >= list.size() || !(list.get(i6) instanceof in.swiggy.android.mxn.grid.nativemxn.u)) {
                Object objW = CollectionsKt.W(i6, list);
                in.swiggy.android.widget.rxcards.kit.contracts.c cVar = objW instanceof in.swiggy.android.widget.rxcards.kit.contracts.c ? (in.swiggy.android.widget.rxcards.kit.contracts.c) objW : null;
                if (cVar != null && ((in.swiggy.android.widget.rxcards.viewmodels.rig.r) cVar).f78101a.getIsPartOfRdgCollection()) {
                    z3 = true;
                }
            } else {
                z3 = true;
            }
            gVar.f50226g = z3;
            r0.o.injectMembers(gVar);
            return gVar;
        }
        boolean z5 = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.collection.model.b;
        in.swiggy.android.mvvm.e eVar2 = r0.f49510d;
        if (z5) {
            in.swiggy.android.tejas.feature.listing.collection.model.b bVar2 = (in.swiggy.android.tejas.feature.listing.collection.model.b) listingCardEntity;
            RequestContextMetadata contextMetadata3 = bVar2.getContextMetadata();
            in.swiggy.android.feature.search.collections.b bVar3 = new in.swiggy.android.feature.search.collections.b(bVar2, d(contextMetadata3 != null ? contextMetadata3.getRequestId() : null, bVar2.getWidgetId(), analyticsData, null));
            w1 w1Var = (w1) eVar2.f57536a;
            bVar3.f50190c = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
            bVar3.f50191d = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
            bVar3.f50192e = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
            bVar3.f50193f = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
            return bVar3;
        }
        if (listingCardEntity instanceof TextInfoWidgetEntity) {
            TextInfoWidgetEntity textInfoWidgetEntity = (TextInfoWidgetEntity) listingCardEntity;
            TextInfoWidgetData data = textInfoWidgetEntity.getData();
            RequestContextMetadata contextMetadata4 = textInfoWidgetEntity.getContextMetadata();
            in.swiggy.android.dodineoutwidgets.viewmodels.rdp.e eVar3 = new in.swiggy.android.dodineoutwidgets.viewmodels.rdp.e(data, d(contextMetadata4 != null ? contextMetadata4.getRequestId() : null, textInfoWidgetEntity.getWidgetId(), analyticsData, null), i2, businessLine, r0.f49513g);
            r0.p.injectMembers(eVar3);
            return eVar3;
        }
        if (listingCardEntity instanceof BalanceSummaryWidgetEntity) {
            BalanceSummaryWidgetEntity balanceSummaryWidgetEntity = (BalanceSummaryWidgetEntity) listingCardEntity;
            RequestContextMetadata contextMetadata5 = balanceSummaryWidgetEntity.getContextMetadata();
            in.swiggy.android.dodineoutwidgets.viewmodels.a aVar = new in.swiggy.android.dodineoutwidgets.viewmodels.a(balanceSummaryWidgetEntity, d(contextMetadata5 != null ? contextMetadata5.getRequestId() : null, balanceSummaryWidgetEntity.getWidgetId(), analyticsData, null), businessLine);
            r0.q.injectMembers(aVar);
            aVar.n();
            return aVar;
        }
        if (listingCardEntity instanceof TabsEntity) {
            TabsEntity tabsEntity = (TabsEntity) listingCardEntity;
            List<? extends Tab> data2 = tabsEntity.getData();
            if (data2 != null) {
                if (data2.isEmpty()) {
                    data2 = null;
                }
                if (data2 != null) {
                    RequestContextMetadata contextMetadata6 = tabsEntity.getContextMetadata();
                    in.swiggy.android.dodineoutwidgets.viewmodels.listing.a aVar2 = new in.swiggy.android.dodineoutwidgets.viewmodels.listing.a(d(contextMetadata6 != null ? contextMetadata6.getRequestId() : null, tabsEntity.getWidgetId(), analyticsData, null), data2);
                    r0.r.injectMembers(aVar2);
                    return aVar2;
                }
            }
            return null;
        }
        boolean z6 = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b;
        d0 d0Var2 = r0.Y;
        String str2 = r0.f49513g;
        if (z6) {
            if ((map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.listing.facets.model.b.class)) : null) == WidgetVariant.VARIANT_SEARCH) {
                WidgetVariant widgetVariant4 = (WidgetVariant) map.get(q.a(FilterUiType.class));
                if (widgetVariant4 == null) {
                    widgetVariant4 = WidgetVariant.DEFAULT;
                }
                FilterUiType filterUiType = widgetVariant4 == WidgetVariant.VARIANT_NEW_FILTERS ? FilterUiType.New : FilterUiType.Old;
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar4 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
                AnalyticsData analyticsDataK = bVar4.a().k();
                if (analyticsDataK == null) {
                    analyticsDataK = bVar4.getAnalyticsData();
                }
                h hVar = new h(filterUiType, analyticsDataK, false);
                in.swiggy.android.searchresults.analytics.b bVar5 = eVar instanceof in.swiggy.android.searchresults.analytics.b ? (in.swiggy.android.searchresults.analytics.b) eVar : null;
                if (bVar5 != null) {
                    bVar5.b(bVar4);
                }
                r0.w.injectMembers(hVar);
                hVar.y1(bVar4, null);
                return hVar;
            }
            WidgetVariant widgetVariant5 = map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.listing.facets.model.b.class)) : null;
            WidgetVariant widgetVariant6 = WidgetVariant.VARIANT_DO_SCENES_CATEGORY_FILTERS;
            dagger.b bVar6 = r0.s;
            if (widgetVariant5 == widgetVariant6) {
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar7 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
                if (bVar7.a().b() == CardFacetType.FACET_WIDGET_TYPE_FLATTENED_CIRCLE) {
                    y yVar = new y(bVar7, r0.e0, str2, r0.d0);
                    r0.u.injectMembers(yVar);
                    bVar6.injectMembers(yVar);
                    yVar.b2();
                    yVar.init();
                    return yVar;
                }
                in.swiggy.android.discovery.viewmodels.r rVar = new in.swiggy.android.discovery.viewmodels.r(bVar7, r0.e0, str2, r0.d0);
                r0.t.injectMembers(rVar);
                bVar6.injectMembers(rVar);
                rVar.b2();
                rVar.init();
                return rVar;
            }
            if (map == null || (widgetVariant = (WidgetVariant) map.get(q.a(FilterUiType.class))) == null) {
                widgetVariant = WidgetVariant.DEFAULT;
            }
            z4 = widgetVariant == WidgetVariant.VARIANT_NEW_FILTERS;
            if (map == null || (widgetVariant2 = (WidgetVariant) map.get(q.a(in.swiggy.android.discovery.viewmodels.e.class))) == null) {
                widgetVariant2 = WidgetVariant.DEFAULT;
            }
            if (businessLine == BusinessLine.DigitalMenu) {
                widgetVariant2 = WidgetVariant.VARIANT_DO_DIGITAL_MENU;
            }
            WidgetVariant widgetVariant7 = widgetVariant2;
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar8 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
            if (businessLine != BusinessLine.Instamart) {
                z = z4;
                th = null;
                bVar = bVar6;
                widgetVariant3 = widgetVariant7;
                d0Var = d0Var2;
                str = str2;
            } else {
                List<in.swiggy.android.tejas.feature.listing.facets.model.e> listD = bVar8.a().d();
                String str3 = "hPosPill";
                String str4 = "dropdown";
                String str5 = "filterType";
                String str6 = "filterName";
                String str7 = "{}";
                if (listD != null) {
                    ?? r1 = r0;
                    bVar6 = bVar6;
                    for (in.swiggy.android.tejas.feature.listing.facets.model.e eVar4 : listD) {
                        if (eVar4.m()) {
                            z2 = z3;
                            if (eVar4.e().size() < 5) {
                                Iterator it = eVar4.e().iterator();
                                ?? r2 = z2;
                                ?? r3 = r1;
                                bVar6 = bVar6;
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    String str8 = str5;
                                    int i7 = r2 + 1;
                                    Throwable th3 = th2;
                                    if (r2 < 0) {
                                        a0.p();
                                        throw th3;
                                    }
                                    in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) next;
                                    RequestContextMetadata contextMetadata7 = bVar8.getContextMetadata();
                                    String str9 = str3;
                                    String str10 = str4;
                                    String str11 = str2;
                                    String str12 = str7;
                                    d0 d0Var3 = d0Var2;
                                    String str13 = str6;
                                    dVar.setAnalyticsData(AnalyticsData.copy$default(r3.f(contextMetadata7 != null ? contextMetadata7.getRequestId() : th3, bVar8.getWidgetId(), null, i7, map2, function0), null, null, in.swiggy.android.searchutils.c.c(r2 == true ? 1 : 0, in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(str12, str13, eVar4.k()), str8, str10), str9), "impression-filter-dropdown-element", "click-filter-dropdown-apply", null, null, null, 227, null));
                                    r3 = this;
                                    it = it;
                                    r2 = i7;
                                    str3 = str9;
                                    str5 = str8;
                                    str4 = str10;
                                    str6 = str13;
                                    str7 = str12;
                                    bVar6 = bVar6;
                                    d0Var2 = d0Var3;
                                    th2 = th3;
                                    str2 = str11;
                                    z4 = z4;
                                    widgetVariant7 = widgetVariant7;
                                }
                            }
                        } else {
                            z2 = z3;
                        }
                        r1 = this;
                        str3 = str3;
                        str5 = str5;
                        str4 = str4;
                        str6 = str6;
                        str7 = str7;
                        z3 = z2;
                        bVar6 = bVar6;
                        d0Var2 = d0Var2;
                        th2 = th2;
                        str2 = str2;
                        z4 = z4;
                        widgetVariant7 = widgetVariant7;
                    }
                }
                ?? r19 = z3;
                z = z4;
                th = th2;
                bVar = bVar6;
                widgetVariant3 = widgetVariant7;
                d0Var = d0Var2;
                str = str2;
                String str14 = str3;
                String str15 = str4;
                String str16 = str5;
                String str17 = str6;
                String str18 = str7;
                List listL = bVar8.a().l();
                if (listL != null) {
                    List list2 = listL;
                    arrayList = new ArrayList(b0.q(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((n) it2.next()).i());
                    }
                } else {
                    arrayList = EmptyList.f87280a;
                }
                ?? r8 = arrayList;
                List listL2 = bVar8.a().l();
                if (listL2 != null) {
                    for (Object obj : listL2) {
                        int i8 = r19 + 1;
                        if (r19 < 0) {
                            a0.p();
                            throw th;
                        }
                        n nVar = (n) obj;
                        RequestContextMetadata contextMetadata8 = bVar8.getContextMetadata();
                        ?? r38 = r8;
                        nVar.j(AnalyticsData.copy$default(f(contextMetadata8 != null ? contextMetadata8.getRequestId() : th, bVar8.getWidgetId(), null, i8, map2, function0), null, null, in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.c(r19 == true ? 1 : 0, in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(str18, str17, nVar.i()), str16, str15), str14), "filterElementArray", CollectionsKt.E0((Iterable) r38).toString()), "impression-filter-dropdown-element", "click-filter-dropdown-apply", null, null, null, 227, null));
                        r8 = r38;
                        r19 = i8;
                    }
                }
            }
            if (businessLine == BusinessLine.Instamart) {
                RequestContextMetadata contextMetadata9 = bVar8.getContextMetadata();
                ?? requestId2 = contextMetadata9 != null ? contextMetadata9.getRequestId() : th;
                String widgetId = bVar8.getWidgetId();
                RequestContextMetadata contextMetadata10 = bVar8.getContextMetadata();
                analyticsDataD = f(requestId2, widgetId, contextMetadata10 != null ? contextMetadata10.getMetaData() : th, i2, map2, function0);
            } else {
                RequestContextMetadata contextMetadata11 = bVar8.getContextMetadata();
                ?? requestId3 = contextMetadata11 != null ? contextMetadata11.getRequestId() : th;
                String widgetId2 = bVar8.getWidgetId();
                RequestContextMetadata contextMetadata12 = bVar8.getContextMetadata();
                analyticsDataD = d(requestId3, widgetId2, analyticsData, contextMetadata12 != null ? contextMetadata12.getMetaData() : th);
            }
            in.swiggy.android.discovery.viewmodels.e eVar5 = new in.swiggy.android.discovery.viewmodels.e(bVar8, analyticsDataD, widgetVariant3, businessLine, (z || s.w(d0Var.e(businessLine, th, str))) ? FilterUiType.New : FilterUiType.Old, this.f49513g, this.d0, function0, (ThemeCategories) this.j0.invoke());
            bVar.injectMembers(eVar5);
            if (bVar8.a().o() == UIType.SWIGGY_AI) {
                in.swiggy.android.discovery.dagger.a aVar3 = this.i0;
                eVar5.o = aVar3 != null ? (in.swiggy.android.smart_filters.j) aVar3.invoke() : null;
            }
            eVar5.b2();
            return eVar5;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.pageheader.model.a) {
            in.swiggy.android.feature.menuv2.viewmodel.k kVar = new in.swiggy.android.feature.menuv2.viewmodel.k((in.swiggy.android.tejas.feature.listing.pageheader.model.a) listingCardEntity);
            r0.x.injectMembers(kVar);
            return kVar;
        }
        if (listingCardEntity instanceof SearchBarEntity) {
            SearchBarEntity searchBarEntity = (SearchBarEntity) listingCardEntity;
            RequestContextMetadata contextMetadata13 = searchBarEntity.getContextMetadata();
            in.swiggy.android.feature.search.searchbar.a aVar4 = new in.swiggy.android.feature.search.searchbar.a(searchBarEntity, d(contextMetadata13 != null ? contextMetadata13.getRequestId() : null, searchBarEntity.getWidgetId(), analyticsData, null));
            r0.y.injectMembers(aVar4);
            return aVar4;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.sharebutton.model.a) {
            in.swiggy.android.tejas.feature.listing.sharebutton.model.a aVar5 = (in.swiggy.android.tejas.feature.listing.sharebutton.model.a) listingCardEntity;
            RequestContextMetadata contextMetadata14 = aVar5.getContextMetadata();
            in.swiggy.android.feature.share.a aVar6 = new in.swiggy.android.feature.share.a(aVar5, d(contextMetadata14 != null ? contextMetadata14.getRequestId() : null, aVar5.getWidgetId(), analyticsData, null));
            r0.z.injectMembers(aVar6);
            return aVar6;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.toolbaritem.model.b) {
            in.swiggy.android.tejas.feature.listing.toolbaritem.model.b bVar9 = (in.swiggy.android.tejas.feature.listing.toolbaritem.model.b) listingCardEntity;
            RequestContextMetadata contextMetadata15 = bVar9.getContextMetadata();
            in.swiggy.android.feature.toolBarItem.b bVar10 = new in.swiggy.android.feature.toolBarItem.b(bVar9, d(contextMetadata15 != null ? contextMetadata15.getRequestId() : null, bVar9.getWidgetId(), analyticsData, null));
            r0.a0.injectMembers(bVar10);
            return bVar10;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.toolbaritem.model.d) {
            in.swiggy.android.tejas.feature.listing.toolbaritem.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.toolbaritem.model.d) listingCardEntity;
            RequestContextMetadata contextMetadata16 = dVar2.getContextMetadata();
            in.swiggy.android.feature.toolBarItem.a aVar7 = new in.swiggy.android.feature.toolBarItem.a(dVar2, d(contextMetadata16 != null ? contextMetadata16.getRequestId() : null, dVar2.getWidgetId(), analyticsData, null));
            r0.b0.injectMembers(aVar7);
            return aVar7;
        }
        if (listingCardEntity instanceof i) {
            i iVar = (i) listingCardEntity;
            int i9 = e.f49506a[iVar.a().c().ordinal()];
            if (i9 == 1) {
                in.swiggy.android.feature.search.clearfilter.a aVar8 = new in.swiggy.android.feature.search.clearfilter.a(iVar, eVar != null ? (AnalyticsData) eVar.a(i2, listingCardEntity) : null);
                r0.A.injectMembers(aVar8);
                return aVar8;
            }
            if (i9 != 2) {
                p.j();
                return null;
            }
            RequestContextMetadata contextMetadata17 = iVar.getContextMetadata();
            in.swiggy.android.searchresults.removefilter.b bVar11 = new in.swiggy.android.searchresults.removefilter.b(iVar, d(contextMetadata17 != null ? contextMetadata17.getRequestId() : null, iVar.getWidgetId(), analyticsData, null));
            r0.B.injectMembers(bVar11);
            return bVar11;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.restaurant.model.b) {
            in.swiggy.android.feature.collection.viewmodel.b bVar12 = new in.swiggy.android.feature.collection.viewmodel.b((in.swiggy.android.tejas.feature.restaurant.model.b) listingCardEntity, businessLine);
            r0.v.injectMembers(bVar12);
            return bVar12;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.discovery.c) {
            in.swiggy.android.tejas.feature.discovery.c cVar2 = (in.swiggy.android.tejas.feature.discovery.c) listingCardEntity;
            if (e.b[cVar2.getWidgetType().ordinal()] == 1) {
                ItemCollectionModel itemCollectionModelA = cVar2.a();
                RequestContextMetadata contextMetadata18 = cVar2.getContextMetadata();
                in.swiggy.android.mxn.grid.viewmodels.itemcollection.f fVar4 = new in.swiggy.android.mxn.grid.viewmodels.itemcollection.f(itemCollectionModelA, i2, contextMetadata18 != null ? contextMetadata18.getRequestId() : null, -1, -2, false, 16, null);
                r0.U.injectMembers(fVar4);
                return fVar4;
            }
        } else {
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.redirect.model.a) {
                return new in.swiggy.android.searchresults.redirect.a((in.swiggy.android.tejas.feature.listing.redirect.model.a) listingCardEntity);
            }
            if (listingCardEntity instanceof m) {
                m mVar = (m) listingCardEntity;
                RequestContextMetadata contextMetadata19 = mVar.getContextMetadata();
                AnalyticsData analyticsDataD2 = d(contextMetadata19 != null ? contextMetadata19.getRequestId() : null, mVar.getWidgetId(), analyticsData, null);
                in.swiggy.android.feature.landing.viewmodel.x xVar = new in.swiggy.android.feature.landing.viewmodel.x(mVar, i2, analyticsDataD2);
                r0.D.injectMembers(xVar);
                in.swiggy.android.analytics.interfaces.a aVar9 = xVar.f49449a;
                if (aVar9 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                String screenName2 = analyticsDataD2 != null ? analyticsDataD2.getScreenName() : null;
                String impressionObjectName = analyticsDataD2 != 0 ? analyticsDataD2.getImpressionObjectName() : null;
                JSONObject jSONObject = new JSONObject();
                in.swiggy.android.tejas.feature.restaurant.model.n nVar2 = xVar.f49450c;
                jSONObject.put("state", nVar2.c());
                jSONObject.put(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, nVar2.g());
                in.swiggy.android.analytics.gtm.c cVarS = aVar9.s(screenName2, impressionObjectName, v.q(jSONObject), i2, "-", analyticsDataD2 != 0 ? analyticsDataD2.getExtraData() : null);
                in.swiggy.android.analytics.interfaces.a aVar10 = xVar.f49449a;
                if (aVar10 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                aVar10.a(cVarS);
                String strC = nVar2.c();
                if (strC != null && !StringsKt.T(strC)) {
                    z4 = false;
                }
                boolean zC = com.facebook.appevents.j.C(Boolean.valueOf(z4));
                ObservableField observableField = xVar.f49452e;
                if (zC) {
                    xVar.f49451d = nVar2.c();
                    xVar.f49460m = Integer.valueOf(com.facebook.appevents.internal.e.Q(nVar2.d(), xVar.a().a(in.swiggy.android.dls.g.green2)));
                    xVar.n = Integer.valueOf(com.facebook.appevents.internal.e.Q(nVar2.e(), xVar.a().a(in.swiggy.android.dls.g.green2)));
                    boolean zE2 = Intrinsics.e(nVar2.c(), "ACTIVE");
                    ObservableInt observableInt = xVar.f49459l;
                    ObservableInt observableInt2 = xVar.f49458k;
                    if (zE2) {
                        observableInt2.f(in.swiggy.android.commonapp.g.active_rounded_rectangle_transparent_radius_12dp);
                        observableInt.f(xVar.a().a(in.swiggy.android.dls.g.green2));
                    } else {
                        observableInt2.f(in.swiggy.android.commonapp.g.non_active_rounded_rectangle_transparent_radius_12dp);
                        observableInt.f(xVar.a().a(in.swiggy.android.mxn.h.swiggy_one_status_text_color));
                    }
                    observableField.f(0);
                } else {
                    observableField.f(8);
                }
                String strG = nVar2.g();
                if (strG != null) {
                    i3 = 0;
                    strT = kotlin.text.x.t(kotlin.text.x.t(strG, "<del>", "<strike>", false), "</del>", "</strike>", false);
                } else {
                    i3 = 0;
                    strT = null;
                }
                xVar.f49454g = strT;
                xVar.f49453f.f(xVar.a().getString(in.swiggy.android.track.n.your_swiggy) + ((CharSequence) Html.fromHtml(xVar.f49454g, i3)));
                xVar.f49455h = Integer.valueOf(com.facebook.appevents.internal.e.Q(nVar2.b(), xVar.a().a(in.swiggy.android.commonapp.e.super_masthead_bg_color)));
                xVar.f49456i = Integer.valueOf(com.facebook.appevents.internal.e.Q(nVar2.f(), xVar.a().a(in.swiggy.android.viewutils.c.white_80_percent)));
                xVar.f49457j = nVar2.a().getF26884a() == Label.Alignment.ALIGNMENT_LEFT.INSTANCE.f26753a ? 8388611 : 17;
                return xVar;
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.restaurant.model.q) {
                in.swiggy.android.tejas.feature.restaurant.model.q qVar = (in.swiggy.android.tejas.feature.restaurant.model.q) listingCardEntity;
                RequestContextMetadata contextMetadata20 = qVar.getContextMetadata();
                AnalyticsData analyticsDataD3 = d(contextMetadata20 != null ? contextMetadata20.getRequestId() : null, qVar.getWidgetId(), analyticsData, null);
                in.swiggy.android.feature.landing.viewmodel.a0 a0Var = new in.swiggy.android.feature.landing.viewmodel.a0(qVar, i2, analyticsDataD3);
                r0.C.injectMembers(a0Var);
                JSONObject jSONObject2 = new JSONObject();
                t tVar = a0Var.f49356e;
                in.swiggy.android.tejas.feature.restaurant.model.s sVarC = tVar.c();
                if (sVarC != null && (listB = sVarC.b()) != null) {
                    for (r rVar2 : listB) {
                        jSONObject2.put("Savings_Breakup", kotlin.jvm.internal.m.t().c(p0.g(new Pair("Title", rVar2.c()), new Pair("SubTitle", rVar2.a()))));
                    }
                }
                String impressionObjectName2 = analyticsDataD3 != null ? analyticsDataD3.getImpressionObjectName() : null;
                String strM = w.m(tVar.h(), "  ", tVar.f());
                String strQ = v.q(jSONObject2);
                in.swiggy.android.analytics.interfaces.a aVar11 = a0Var.f49354c;
                if (aVar11 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                in.swiggy.android.analytics.gtm.c cVarS2 = aVar11.s(analyticsDataD3 != null ? analyticsDataD3.getScreenName() : null, impressionObjectName2, strM, a0Var.f49353a, strQ, analyticsDataD3 != null ? analyticsDataD3.getExtraData() : null);
                in.swiggy.android.analytics.interfaces.a aVar12 = a0Var.f49354c;
                if (aVar12 != null) {
                    aVar12.a(cVarS2);
                    return a0Var;
                }
                Intrinsics.l("eventHandler");
                throw null;
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.fliptext.model.a) {
                in.swiggy.android.tejas.feature.listing.fliptext.model.a aVar13 = (in.swiggy.android.tejas.feature.listing.fliptext.model.a) listingCardEntity;
                RequestContextMetadata contextMetadata21 = aVar13.getContextMetadata();
                in.swiggy.android.discovery.viewmodels.v vVar = new in.swiggy.android.discovery.viewmodels.v(aVar13, d(contextMetadata21 != null ? contextMetadata21.getRequestId() : null, aVar13.getWidgetId(), analyticsData, null));
                r0.E.injectMembers(vVar);
                vVar.init();
                return vVar;
            }
            if (listingCardEntity instanceof u) {
                u uVar = (u) listingCardEntity;
                RequestContextMetadata contextMetadata22 = uVar.getContextMetadata();
                in.swiggy.android.feature.landing.viewmodel.v vVar2 = new in.swiggy.android.feature.landing.viewmodel.v(uVar, i2, d(contextMetadata22 != null ? contextMetadata22.getRequestId() : null, uVar.getWidgetId(), analyticsData, null));
                r0.F.injectMembers(vVar2);
                in.swiggy.android.analytics.interfaces.a aVar14 = vVar2.f49435c;
                if (aVar14 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                AnalyticsData analyticsData5 = vVar2.b;
                String screenName3 = analyticsData5 != null ? analyticsData5.getScreenName() : null;
                String impressionObjectName3 = analyticsData5 != null ? analyticsData5.getImpressionObjectName() : null;
                in.swiggy.android.tejas.feature.restaurant.model.v vVar3 = vVar2.f49439g;
                in.swiggy.android.analytics.gtm.c cVarS3 = aVar14.s(screenName3, impressionObjectName3, vVar3.d(), vVar2.f49434a, "-", analyticsData5 != null ? analyticsData5.getExtraData() : null);
                in.swiggy.android.analytics.interfaces.a aVar15 = vVar2.f49435c;
                if (aVar15 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                aVar15.a(cVarS3);
                String strC2 = vVar3.c();
                if (strC2 != null && !StringsKt.T(strC2)) {
                    z4 = false;
                }
                boolean zC2 = com.facebook.appevents.j.C(Boolean.valueOf(z4));
                ObservableField observableField2 = vVar2.f49440h;
                if (zC2) {
                    observableField2.f(0);
                } else {
                    observableField2.f(8);
                }
                vVar2.f49442j = Integer.valueOf(com.facebook.appevents.internal.e.Q(vVar3.a(), vVar2.a().a(in.swiggy.android.commonapp.e.super_masthead_bg_color)));
                vVar2.f49443k = Integer.valueOf(com.facebook.appevents.internal.e.Q(vVar3.e(), vVar2.a().a(in.swiggy.android.viewutils.c.white_80_percent)));
                vVar2.f49444l = Integer.valueOf(com.facebook.appevents.internal.e.Q(vVar3.b(), vVar2.a().a(in.swiggy.android.viewutils.c.white_80_percent)));
                String strC3 = vVar3.c();
                strC3.getClass();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = vVar2.f49438f;
                if (cVar3 == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                vVar2.f49445m = in.swiggy.android.commons.utils.contextservice.c.i(vVar2.a().n(in.swiggy.android.commonapp.f.dimen_37dp), vVar2.a().n(in.swiggy.android.commonapp.f.dimen_37dp), 224, cVar3, null, strC3, false, false);
                String strD = vVar3.d();
                Integer num = vVar2.f49444l;
                Integer num2 = vVar2.f49443k;
                ArrayList arrayListC = in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, strD, "{{", "}}");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                Iterator it3 = arrayListC.iterator();
                it3.getClass();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    next2.getClass();
                    in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar2 = (in.swiggy.android.tejas.feature.listing.removefilter.model.h) next2;
                    int length = spannableStringBuilder.length();
                    if (hVar2 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                        spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar2).a());
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(num != null ? num.intValue() : in.swiggy.android.commonapp.e.black), length, spannableStringBuilder.length(), 33);
                        in.swiggy.android.commonsui.view.fonts.d dVar3 = vVar2.f49436d;
                        if (dVar3 == null) {
                            Intrinsics.l("fontService");
                            throw null;
                        }
                        spannableStringBuilder.setSpan(new l(dVar3.a(Font.Bold), 2), length, spannableStringBuilder.length(), 33);
                    } else {
                        spannableStringBuilder.append((CharSequence) hVar2.a());
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(num2 != null ? num2.intValue() : in.swiggy.android.commonapp.e.black), length, spannableStringBuilder.length(), 33);
                    }
                }
                vVar2.n = spannableStringBuilder;
                return vVar2;
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.timernudge.model.b) {
                BusinessLine businessLine2 = BusinessLine.Instamart;
                if (businessLine == businessLine2) {
                    in.swiggy.android.tejas.feature.listing.timernudge.model.b bVar13 = (in.swiggy.android.tejas.feature.listing.timernudge.model.b) listingCardEntity;
                    in.swiggy.android.tejas.feature.listing.timernudge.model.a aVarA = bVar13.a();
                    RequestContextMetadata contextMetadata23 = bVar13.getContextMetadata();
                    in.swiggy.android.feature.listing.reminderbanner.b bVar14 = new in.swiggy.android.feature.listing.reminderbanner.b(aVarA, businessLine2, r0.f49514h, r0.f49515i, d(contextMetadata23 != null ? contextMetadata23.getRequestId() : null, bVar13.getWidgetId(), analyticsData, null), r0.X, r0.f49516j, function0);
                    r0.W.injectMembers(bVar14);
                    return bVar14;
                }
                in.swiggy.android.tejas.feature.listing.timernudge.model.b bVar15 = (in.swiggy.android.tejas.feature.listing.timernudge.model.b) listingCardEntity;
                in.swiggy.android.tejas.feature.listing.timernudge.model.a aVarA2 = bVar15.a();
                BusinessLine businessLine3 = BusinessLine.Food;
                RequestContextMetadata contextMetadata24 = bVar15.getContextMetadata();
                in.swiggy.android.feature.listing.reminderbanner.a aVar16 = new in.swiggy.android.feature.listing.reminderbanner.a(aVarA2, businessLine3, r0.f49514h, r0.f49515i, d(contextMetadata24 != null ? contextMetadata24.getRequestId() : null, bVar15.getWidgetId(), analyticsData, null), r0.X, function0);
                r0.P.injectMembers(aVar16);
                return aVar16;
            }
            if (listingCardEntity instanceof ReminderWidgetV2Entity) {
                ReminderWidgetV2Entity reminderWidgetV2Entity = (ReminderWidgetV2Entity) listingCardEntity;
                RequestContextMetadata contextMetadata25 = reminderWidgetV2Entity.getContextMetadata();
                String str19 = "null";
                if (contextMetadata25 == null || (requestId = contextMetadata25.getRequestId()) == null) {
                    requestId = "null";
                }
                in.swiggy.android.tejas.commons.reminderWidgetV2.models.b bVarA = reminderWidgetV2Entity.getData().a().a();
                if (bVarA == null || (strA = bVarA.a()) == null) {
                    strA = "null";
                }
                in.swiggy.android.tejas.commons.reminderWidgetV2.models.b bVarA2 = reminderWidgetV2Entity.getData().a().a();
                if (bVarA2 != null && (strB = bVarA2.b()) != null) {
                    str19 = strB;
                }
                AnalyticsData analyticsData6 = new AnalyticsData(r0.f49513g, null, null, "impression-nba-v2-widget", "click-nba-v2-widget", null, null, p0.g(new Pair("requestId", requestId), new Pair("widgetId", reminderWidgetV2Entity.getWidgetId()), new Pair("booking_id", strA), new Pair("bookingType", str19)), 36, null);
                in.swiggy.android.tejas.commons.reminderWidgetV2.models.f data3 = reminderWidgetV2Entity.getData();
                RequestContextMetadata contextMetadata26 = reminderWidgetV2Entity.getContextMetadata();
                in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b bVar16 = new in.swiggy.android.mxn.feature.dineout.viewModels.remindernudge.b(data3, -1, d(contextMetadata26 != null ? contextMetadata26.getRequestId() : null, reminderWidgetV2Entity.getWidgetId(), analyticsData6, null), r0.f49509c, reminderWidgetV2Entity.getWidgetId(), false, r0.f49513g, businessLine);
                r0.Q.injectMembers(bVar16);
                return bVar16;
            }
            if (listingCardEntity instanceof ContainerWithElementsV2Entity) {
                ContainerWithElementsV2Entity containerWithElementsV2Entity = (ContainerWithElementsV2Entity) listingCardEntity;
                j jVar = r0.f0;
                if (jVar == null) {
                    Intrinsics.l("gridWidgetViewProviderV2");
                    throw null;
                }
                in.swiggy.android.feature.scenes.viewmodel.b bVar17 = new in.swiggy.android.feature.scenes.viewmodel.b(containerWithElementsV2Entity, r0.f49513g, businessLine, r0.f49510d, r0.f49518l, r0.f49519m, r0.n, r0.f49515i, r0.f49514h, jVar);
                w1 w1Var2 = (w1) eVar2.f57536a;
                bVar17.n = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
                bVar17.o = new in.swiggy.android.doutils.viewmodels.a();
                bVar17.p = (d0) w1Var2.l3.get();
                bVar17.init();
                return bVar17;
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.fyibanner.model.b) {
                in.swiggy.android.tejas.feature.fyibanner.model.b bVar18 = (in.swiggy.android.tejas.feature.fyibanner.model.b) listingCardEntity;
                RequestContextMetadata contextMetadata27 = bVar18.getContextMetadata();
                in.swiggy.android.mxn.feature.discovery.viewmodels.d dVar4 = new in.swiggy.android.mxn.feature.discovery.viewmodels.d(bVar18, d(contextMetadata27 != null ? contextMetadata27.getRequestId() : null, null, analyticsData, null), null);
                r0.G.injectMembers(dVar4);
                dVar4.init();
                return dVar4;
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.search.suggestions.model.f) {
                boolean z7 = (map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.search.suggestions.model.f.class)) : null) == WidgetVariant.VARIANT_DINEOUT_SEARCH;
                in.swiggy.android.tejas.feature.search.suggestions.model.f fVar5 = (in.swiggy.android.tejas.feature.search.suggestions.model.f) listingCardEntity;
                boolean z8 = fVar5.a().T() == SuggestionsType.SUGGESTION_TYPE_DINEOUT_OUTLETS || fVar5.a().T() == SuggestionsType.SUGGESTION_TYPE_DINEOUT_RESTAURANT || fVar5.a().T() == SuggestionsType.SUGGESTION_TYPE_DINEOUT_OTHER;
                boolean z9 = (map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.search.suggestions.model.f.class)) : null) == WidgetVariant.VARIANT_EVENTS_SEARCH;
                z4 = (map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.search.suggestions.model.f.class)) : null) == WidgetVariant.VARIANT_INSTAMART_SEARCH;
                if (z7 || z8 || z9) {
                    in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f fVar6 = new in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.f(fVar5, -1, com.google.android.play.core.appupdate.b.Q(12.0f, ((in.swiggy.android.commons.utils.contextservice.b) r0.f49515i).f31949a), i2, businessLine, (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? str2 : screenName);
                    r0.I.injectMembers(fVar6);
                    return fVar6;
                }
                IFeatureFlags iFeatureFlags = r0.f49516j;
                if (z4 && in.swiggy.android.widgetlist.menufooter.di.a.r(iFeatureFlags, fVar5.a().U()) == IMAutoSuggestionVariant.STANDARD) {
                    o oVar = new o(fVar5, i2, businessLine, analyticsData != null ? analyticsData.getScreenName() : null, function0);
                    r0.J.injectMembers(oVar);
                    return oVar;
                }
                if (z4) {
                    in.swiggy.android.searchsuggestion.t tVar2 = new in.swiggy.android.searchsuggestion.t(fVar5, i2, businessLine, analyticsData != null ? analyticsData.getScreenName() : null, function0, in.swiggy.android.widgetlist.menufooter.di.a.r(iFeatureFlags, fVar5.a().U()));
                    r0.K.injectMembers(tVar2);
                    return tVar2;
                }
                in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i iVar2 = new in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i(fVar5, i2, businessLine, r0.f49513g, function0, zE);
                r0.H.injectMembers(iVar2);
                return iVar2;
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.search.suggestionnudge.model.b) {
                in.swiggy.android.searchsuggestion.y yVar2 = new in.swiggy.android.searchsuggestion.y((in.swiggy.android.tejas.feature.search.suggestionnudge.model.b) listingCardEntity, i2, businessLine);
                r0.L.injectMembers(yVar2);
                return yVar2;
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b) {
                m0 m0Var = new m0((in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b) listingCardEntity, d0Var2.e(businessLine, null, str2));
                int i10 = e.f49507c[businessLine.ordinal()];
                SearchEntryPoint searchEntryPoint = i10 != 1 ? i10 != 2 ? SearchEntryPoint.FOOD : SearchEntryPoint.EVENTS : SearchEntryPoint.DINEOUT;
                searchEntryPoint.getClass();
                m0Var.f64203g = searchEntryPoint;
                r0.M.injectMembers(m0Var);
                return m0Var;
            }
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.cta.model.a) {
                ThemeType themeTypeE = d0Var2.e(businessLine, null, str2);
                if ((map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.listing.cta.model.a.class)) : null) == WidgetVariant.VARIANT_SEARCH) {
                    j0 j0Var = new j0((in.swiggy.android.tejas.feature.listing.cta.model.a) listingCardEntity, themeTypeE);
                    int i11 = e.f49507c[businessLine.ordinal()];
                    SearchEntryPoint searchEntryPoint2 = i11 != 1 ? i11 != 2 ? SearchEntryPoint.FOOD : SearchEntryPoint.EVENTS : SearchEntryPoint.DINEOUT;
                    searchEntryPoint2.getClass();
                    j0Var.f64191h = searchEntryPoint2;
                    r0.N.injectMembers(j0Var);
                    return j0Var;
                }
                in.swiggy.android.tejas.feature.listing.cta.model.a aVar17 = (in.swiggy.android.tejas.feature.listing.cta.model.a) listingCardEntity;
                if (aVar17.a().e() == ActionType.ACTION_TYPE_VOUCHER_CHECKOUT) {
                    aVar17.getAnalyticsData();
                    in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k kVar2 = new in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k(aVar17, str2);
                    r0.O.injectMembers(kVar2);
                    return kVar2;
                }
            } else {
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.habitforming.models.a) {
                    in.swiggy.android.tejas.feature.listing.habitforming.models.a aVar18 = (in.swiggy.android.tejas.feature.listing.habitforming.models.a) listingCardEntity;
                    if (businessLine == BusinessLine.Instamart) {
                        Object obj2 = r0.f49512f.get();
                        obj2.getClass();
                        String strF = ((in.swiggy.android.instamart.repository.k) obj2).f(StoreType.PRIMARY);
                        if (strF == null) {
                            strF = "";
                        }
                        analyticsData2 = new AnalyticsData(r0.f49513g, null, null, null, null, Integer.valueOf(i2), null, p0.e(new Pair("storeId", strF), new Pair("bl", "IM")), 94, null);
                    } else {
                        analyticsData2 = null;
                    }
                    in.swiggy.android.mxn.feature.habitforming.b bVar19 = new in.swiggy.android.mxn.feature.habitforming.b(aVar18, analyticsData2, businessLine, function0);
                    r0.R.injectMembers(bVar19);
                    bVar19.W3();
                    return bVar19;
                }
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.restaurant.model.j) {
                    in.swiggy.android.tejas.feature.restaurant.model.j jVar2 = (in.swiggy.android.tejas.feature.restaurant.model.j) listingCardEntity;
                    RequestContextMetadata contextMetadata28 = jVar2.getContextMetadata();
                    in.swiggy.android.feature.landing.viewmodel.w wVar = new in.swiggy.android.feature.landing.viewmodel.w(jVar2, i2, e(contextMetadata28 != null ? contextMetadata28.getRequestId() : null, jVar2.getWidgetId(), analyticsData));
                    r0.S.injectMembers(wVar);
                    wVar.a();
                    return wVar;
                }
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.irctc.model.d) {
                    in.swiggy.android.irctc.header.b bVar20 = new in.swiggy.android.irctc.header.b((in.swiggy.android.tejas.feature.irctc.model.d) listingCardEntity);
                    r0.T.injectMembers(bVar20);
                    return bVar20;
                }
                if (listingCardEntity instanceof RetryFeedbackWidgetEntity) {
                    in.swiggy.android.mxn.coloredChips.g gVar2 = new in.swiggy.android.mxn.coloredChips.g((RetryFeedbackWidgetEntity) listingCardEntity, r0.f49509c, r0.f49514h, r0.f49513g, businessLine);
                    r0.V.injectMembers(gVar2);
                    return gVar2;
                }
                if (listingCardEntity instanceof AnimatedCarouselCardEntity) {
                    in.swiggy.android.cartkit.interfaces.a aVar19 = r0.g0;
                    in.swiggy.android.listingkit.handlers.a aVar20 = r0.d0;
                    str2.getClass();
                    in.swiggy.android.mxn.feature.reels.usecase.a aVar21 = new in.swiggy.android.mxn.feature.reels.usecase.a();
                    aVar21.f59134a = str2;
                    in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d dVar5 = new in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d((AnimatedCarouselCardEntity) listingCardEntity, i2, str2, r0.f49515i, businessLine, aVar19, aVar20, r0.f49514h, aVar21, r0.h0, map2, map);
                    r0.Z.injectMembers(dVar5);
                    return dVar5;
                }
                if (listingCardEntity instanceof PageSectionNavigatorEntity) {
                    PageSectionNavigatorEntity pageSectionNavigatorEntity = (PageSectionNavigatorEntity) listingCardEntity;
                    PageSectionNavigatorData data4 = pageSectionNavigatorEntity.getData();
                    RequestContextMetadata contextMetadata29 = pageSectionNavigatorEntity.getContextMetadata();
                    in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar22 = new in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a(data4, i2, "", e(contextMetadata29 != null ? contextMetadata29.getRequestId() : null, null, analyticsData), r0.f49513g);
                    r0.c0.injectMembers(aVar22);
                    return aVar22;
                }
            }
        }
        return null;
    }

    public final AnalyticsData f(String str, String str2, Map map, int i2, HashMap map2, Function0 function0) {
        String strX;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, str2);
        mapC.put("vposW", String.valueOf(i2));
        mapC.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(function0 != null ? (ArrayList) function0.invoke() : null));
        if (map != null) {
            mapC.putAll(map);
        }
        if (map2 != null) {
            mapC.putAll(map2);
        }
        String str3 = (String) mapC.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        if (str3 != null && (strX = org.slf4j.helpers.g.x(str3)) != null) {
        }
        mapC.put("bl", "IM");
        String str4 = ((in.swiggy.android.instamart.repository.g) this.f49511e.get()).a().f53999a;
        if (str4 == null) {
            str4 = "";
        }
        return new AnalyticsData(this.f49513g, str4, null, "impression-filters-widget", "", null, null, mapC, 100, null);
    }
}
