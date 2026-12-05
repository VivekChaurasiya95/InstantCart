package in.swiggy.android.feature.search.presearchquery;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.android.gms.ads.y;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.q;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mxn.bindingadapters.e0;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.presearchquery.model.PreSearchQueryWidgetType;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class d extends in.swiggy.android.commonsui.ui.base.b implements in.swiggy.android.listingkit.interfaces.a {
    public boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final Lazy E;
    public final boolean F;
    public List G;
    public boolean H;
    public final Lazy I;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.presearchquery.model.b f50474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f50475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f50476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f50477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b f50478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f50479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final BusinessLine f50480k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AnalyticsData f50481l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ThemeType f50482m;
    public final IFeatureFlags n;
    public final in.swiggy.android.analytics.interfaces.a o;
    public final Function0 p;
    public final Lazy q;
    public final ObservableBoolean r;
    public final ObservableArrayList s;
    public final String t;
    public final ObservableField u;
    public final ObservableInt v;
    public final ObservableBoolean w;
    public final Lazy x;
    public final float y;
    public BusinessLineType z;

    public d(in.swiggy.android.analytics.interfaces.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.contextservice.c cVar, BusinessLine businessLine, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, ThemeType themeType, k kVar, in.swiggy.android.mvvm.e eVar, in.swiggy.android.mvvm.services.k kVar2, AnalyticsData analyticsData, in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar2, String str, Function0 function0) {
        bVar2.getClass();
        kVar.getClass();
        cVar.getClass();
        kVar2.getClass();
        eVar.getClass();
        bVar.getClass();
        str.getClass();
        businessLine.getClass();
        themeType.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        this.f50474e = bVar2;
        this.f50475f = kVar;
        this.f50476g = kVar2;
        this.f50477h = eVar;
        this.f50478i = bVar;
        this.f50479j = str;
        this.f50480k = businessLine;
        this.f50481l = analyticsData;
        this.f50482m = themeType;
        this.n = iFeatureFlags;
        this.o = aVar;
        this.p = function0;
        final int i2 = 0;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.presearchquery.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3;
                int i4 = i2;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar3 = dVar.f50476g;
                        return new e0(kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp), kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar4 = dVar.f50476g;
                        int i5 = dVar.B ? in.swiggy.android.dls.f.canvasSecondary : in.swiggy.android.dls.f.colorBackgroundPrimary;
                        ThemeType themeType2 = dVar.f50482m;
                        int i6 = themeType2 == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType2.ordinal()];
                        if (i6 == 1) {
                            i3 = q.Theme_Swiggy_Storefront_Dark;
                        } else if (i6 != 2) {
                            i3 = i6 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
                        } else {
                            i3 = q.Theme_Swiggy_Dineout_Light;
                        }
                        return Integer.valueOf(kVar4.t(i5, i3));
                    case 2:
                        return Boolean.valueOf(dVar.D && com.facebook.appevents.j.O(dVar.n.getValue("im_past_searches_clear_action_enabled"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar3 = dVar.f50474e;
                        RequestContextMetadata contextMetadata = bVar3.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = bVar3.getWidgetId();
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        final int i3 = 1;
        ObservableBoolean observableBoolean = new ObservableBoolean(true);
        this.r = observableBoolean;
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.s = observableArrayList;
        this.t = bVar2.a().k();
        this.u = new ObservableField();
        this.v = new ObservableInt(1);
        ObservableBoolean observableBoolean2 = new ObservableBoolean(true);
        this.w = observableBoolean2;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.presearchquery.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4;
                int i5 = i3;
                d dVar = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar3 = dVar.f50476g;
                        return new e0(kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp), kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar4 = dVar.f50476g;
                        int i6 = dVar.B ? in.swiggy.android.dls.f.canvasSecondary : in.swiggy.android.dls.f.colorBackgroundPrimary;
                        ThemeType themeType2 = dVar.f50482m;
                        int i7 = themeType2 == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType2.ordinal()];
                        if (i7 == 1) {
                            i4 = q.Theme_Swiggy_Storefront_Dark;
                        } else if (i7 != 2) {
                            i4 = i7 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
                        } else {
                            i4 = q.Theme_Swiggy_Dineout_Light;
                        }
                        return Integer.valueOf(kVar4.t(i6, i4));
                    case 2:
                        return Boolean.valueOf(dVar.D && com.facebook.appevents.j.O(dVar.n.getValue("im_past_searches_clear_action_enabled"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar3 = dVar.f50474e;
                        RequestContextMetadata contextMetadata = bVar3.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = bVar3.getWidgetId();
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        this.A = true;
        this.B = str.equals("DO-presearch");
        this.C = str.equals("DO-Event-presearch");
        this.D = str.equals("store-menu-pre-search-instamart");
        final int i4 = 2;
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.presearchquery.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5;
                int i6 = i4;
                d dVar = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar3 = dVar.f50476g;
                        return new e0(kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp), kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar4 = dVar.f50476g;
                        int i7 = dVar.B ? in.swiggy.android.dls.f.canvasSecondary : in.swiggy.android.dls.f.colorBackgroundPrimary;
                        ThemeType themeType2 = dVar.f50482m;
                        int i8 = themeType2 == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType2.ordinal()];
                        if (i8 == 1) {
                            i5 = q.Theme_Swiggy_Storefront_Dark;
                        } else if (i8 != 2) {
                            i5 = i8 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
                        } else {
                            i5 = q.Theme_Swiggy_Dineout_Light;
                        }
                        return Integer.valueOf(kVar4.t(i7, i5));
                    case 2:
                        return Boolean.valueOf(dVar.D && com.facebook.appevents.j.O(dVar.n.getValue("im_past_searches_clear_action_enabled"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar3 = dVar.f50474e;
                        RequestContextMetadata contextMetadata = bVar3.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = bVar3.getWidgetId();
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        this.F = str.equals("presearch-gifting");
        this.G = EmptyList.f87280a;
        final int i5 = 3;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.presearchquery.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6;
                int i7 = i5;
                d dVar = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.mvvm.services.k kVar3 = dVar.f50476g;
                        return new e0(kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_8dp), kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_16dp), kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                    case 1:
                        in.swiggy.android.mvvm.services.k kVar4 = dVar.f50476g;
                        int i8 = dVar.B ? in.swiggy.android.dls.f.canvasSecondary : in.swiggy.android.dls.f.colorBackgroundPrimary;
                        ThemeType themeType2 = dVar.f50482m;
                        int i9 = themeType2 == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType2.ordinal()];
                        if (i9 == 1) {
                            i6 = q.Theme_Swiggy_Storefront_Dark;
                        } else if (i9 != 2) {
                            i6 = i9 != 3 ? q.Theme_Swiggy_Storefront_Light : q.Theme_Swiggy_Dineout_Dark;
                        } else {
                            i6 = q.Theme_Swiggy_Dineout_Light;
                        }
                        return Integer.valueOf(kVar4.t(i8, i6));
                    case 2:
                        return Boolean.valueOf(dVar.D && com.facebook.appevents.j.O(dVar.n.getValue("im_past_searches_clear_action_enabled"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar3 = dVar.f50474e;
                        RequestContextMetadata contextMetadata = bVar3.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = bVar3.getWidgetId();
                        aVar2.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        in.swiggy.android.commons.utils.contextservice.b bVar3 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        this.y = (bVar3.v().a().b / bVar3.t()) - 32.0f;
        observableArrayList.clear();
        this.t = bVar2.a().k();
        if (bVar2.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_TRENDING_SEARCHES) {
            U3(true);
            observableBoolean2.f(false);
            return;
        }
        if (bVar2.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_FREQUENT_SEARCHES) {
            U3(false);
            observableBoolean2.f(true);
        } else if (bVar2.a().l() != PreSearchQueryWidgetType.WIDGET_TYPE_RECENT_SEARCHES && bVar2.a().l() != PreSearchQueryWidgetType.WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES) {
            observableBoolean.f(false);
        } else if (bVar2.a().e().isEmpty()) {
            V3(null, null);
        } else {
            U3(false);
        }
    }

    public final void U3(boolean z) {
        String context;
        String string;
        AnalyticsData analyticsDataCopyWithExtraParams;
        AnalyticsData analyticsDataCopyWithExtraParams2;
        AnalyticsData analyticsDataCopyWithModifiedScreenName;
        String requestId;
        String requestId2;
        if (X3(null)) {
            ArrayList arrayList = new ArrayList();
            in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar = this.f50474e;
            int i2 = 0;
            for (Object obj : bVar.a().e()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                PreSearchQueryItem preSearchQueryItem = (PreSearchQueryItem) obj;
                AnalyticsData analytics = preSearchQueryItem.getAnalytics();
                if (analytics == null || (context = analytics.getContext()) == null) {
                    context = "";
                }
                try {
                    JSONObject jSONObject = new JSONObject(context);
                    string = jSONObject.has("trackingId") ? jSONObject.getString("trackingId") : null;
                } catch (JSONException e2) {
                    w.l("SearchUtils", e2);
                }
                if (string == null) {
                    string = androidx.compose.ui.unit.a.g();
                }
                String str = string;
                AnalyticsData analytics2 = preSearchQueryItem.getAnalytics();
                if (analytics2 != null) {
                    AnalyticsData analyticsData = new AnalyticsData(analytics2.getScreenName(), analytics2.getValue(), analytics2.getContext(), analytics2.getImpressionObjectName(), analytics2.getClickObjectName(), Integer.valueOf(i2), analytics2.getAttributionContext(), null, 128, null);
                    RequestContextMetadata contextMetadata = bVar.getContextMetadata();
                    if (contextMetadata == null || (requestId2 = contextMetadata.getRequestId()) == null) {
                        requestId2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID;
                    }
                    analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams(requestId2, bVar.getWidgetId());
                } else {
                    analyticsDataCopyWithExtraParams = null;
                }
                if (analyticsDataCopyWithExtraParams == null || (analyticsDataCopyWithModifiedScreenName = analyticsDataCopyWithExtraParams.copyWithModifiedScreenName("presearch")) == null) {
                    analyticsDataCopyWithExtraParams2 = null;
                } else {
                    RequestContextMetadata contextMetadata2 = bVar.getContextMetadata();
                    if (contextMetadata2 == null || (requestId = contextMetadata2.getRequestId()) == null) {
                        requestId = "null";
                    }
                    analyticsDataCopyWithExtraParams2 = analyticsDataCopyWithModifiedScreenName.copyWithExtraParams(requestId, bVar.getWidgetId());
                }
                in.swiggy.android.widgetviewmodels.search.presearchquery.b bVarW3 = c4(preSearchQueryItem, i2, str, analyticsDataCopyWithExtraParams2, this.A);
                this.f50477h.f(bVarW3);
                bVarW3.init();
                arrayList.add(bVarW3);
                i2 = i3;
            }
            if (z) {
                arrayList = in.swiggy.android.feature.home.bookinghud.f.y((int) this.y, arrayList);
            }
            ObservableArrayList observableArrayList = this.s;
            observableArrayList.addAll(arrayList);
            this.r.f(!observableArrayList.isEmpty());
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v7 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem, still in use, count: 5, list:
          (r2v7 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) from 0x0153: MOVE (r46v1 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) = (r2v7 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) (LINE:340)
          (r2v7 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) from 0x015f: MOVE (r46v3 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) = (r2v7 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) (LINE:352)
          (r2v7 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) from 0x01cd: MOVE (r46v4 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) = (r2v7 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) (LINE:462)
          (r2v7 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) from 0x01a2: MOVE (r46v5 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) = (r2v7 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) (LINE:419)
          (r2v7 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) from 0x017c: MOVE (r46v8 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) = (r2v7 in.swiggy.android.tejas.commons.feature.listing.presearchquery.model.PreSearchQueryItem) (LINE:381)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public final void V3(java.lang.String r46, kotlin.jvm.functions.Function1 r47) {
        /*
            Method dump skipped, instruction units count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.feature.search.presearchquery.d.V3(java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    /* JADX INFO: renamed from: W3 */
    public in.swiggy.android.widgetviewmodels.search.presearchquery.b c4(PreSearchQueryItem preSearchQueryItem, int i2, String str, AnalyticsData analyticsData, boolean z) {
        str.getClass();
        in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar = new in.swiggy.android.widgetviewmodels.search.presearchquery.b(preSearchQueryItem, this.f50475f, this.f50474e.a().l(), i2, str, analyticsData, null, z, this.p, this.f50479j, this.f50480k, 64);
        this.f50477h.f(bVar);
        bVar.init();
        return bVar;
    }

    public final boolean X3(Function1 function1) {
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar = this.f50474e;
        boolean z = true;
        if (bVar.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES) {
            z = this.G.size() >= bVar.a().h();
            this.r.f(z);
            if (z && function1 != null) {
                function1.invoke(0);
            }
        }
        return z;
    }

    public final boolean Y3() {
        return this.f50474e.a().m();
    }

    public final int Z3() {
        int i2 = this.G.size() < this.f50474e.a().g() / 2 ? 1 : 2;
        ObservableInt observableInt = this.v;
        if (observableInt.b != i2) {
            observableInt.f(i2);
        }
        return i2;
    }

    public void a4(List list, BusinessLineType businessLineType, boolean z, String str, Function1 function1) {
        list.getClass();
        this.G = CollectionsKt.E0(list);
        this.A = z;
        this.z = businessLineType;
        in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar = this.f50474e;
        if ((bVar.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_RECENT_SEARCHES || bVar.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_SCROLLABLE_RECENT_SEARCHES) && bVar.a().e().isEmpty()) {
            V3(str, function1);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.s;
        Object objFirstOrNull = CollectionsKt.firstOrNull(observableArrayList);
        in.swiggy.android.widgetviewmodels.search.presearchquery.b bVar = objFirstOrNull instanceof in.swiggy.android.widgetviewmodels.search.presearchquery.b ? (in.swiggy.android.widgetviewmodels.search.presearchquery.b) objFirstOrNull : null;
        AnalyticsData analyticsData = bVar != null ? bVar.f79579f : null;
        ArrayList arrayList = new ArrayList(b0.q(observableArrayList, 10));
        for (in.swiggy.android.mvvm.base.a aVar : observableArrayList) {
            arrayList.add(aVar instanceof in.swiggy.android.widgetviewmodels.search.presearchquery.b ? (in.swiggy.android.widgetviewmodels.search.presearchquery.b) aVar : null);
        }
        String strB0 = CollectionsKt.b0(CollectionsKt.S(arrayList), "~", null, null, new in.swiggy.android.feature.menuv2.viewmodel.c(11), 30);
        String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
        if (analyticsData != null && impressionObjectName != null) {
            this.o.a(this.o.s(this.f50479j, impressionObjectName, strB0, 9999, analyticsData.getContext(), (Map) this.I.getF87262a()));
        }
        if (this.f50474e.a().l() == PreSearchQueryWidgetType.WIDGET_TYPE_RECENT_SEARCHES && Y3()) {
            this.w.f(false);
        }
        this.u.f(Integer.valueOf(this.F ? 3 : y.H(this.n).f63803a));
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.o;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f50481l;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (!this.D || this.H) {
            return;
        }
        super.n();
        this.H = true;
    }

    public /* synthetic */ d(in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.mvvm.e eVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2, String str, BusinessLine businessLine, AnalyticsData analyticsData, ThemeType themeType, IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.feature.search.y yVar, int i2) {
        this(aVar, iFeatureFlags, cVar, businessLine, bVar2, themeType, kVar, eVar, kVar2, (i2 & 256) != 0 ? null : analyticsData, bVar, str, (i2 & 4096) != 0 ? null : yVar);
    }
}
