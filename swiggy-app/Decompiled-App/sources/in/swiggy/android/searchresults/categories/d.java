package in.swiggy.android.searchresults.categories;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.searchcommons.f;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.navigation.model.b f63983a;
    public final SearchEntryPoint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f63984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.orderdetails.viewmodel.account.c f63985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f63986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f63987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f63988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f63989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.feature.search.modular.provider.a f63990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f63991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f63992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AnalyticsData f63993l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f63994m;
    public final ObservableField n;
    public final ObservableBoolean o;
    public final ObservableField p;
    public Drawable q;

    public d(in.swiggy.android.tejas.feature.listing.navigation.model.b bVar, SearchEntryPoint searchEntryPoint, boolean z, in.swiggy.android.orderdetails.viewmodel.account.c cVar) {
        bVar.getClass();
        searchEntryPoint.getClass();
        this.f63983a = bVar;
        this.b = searchEntryPoint;
        this.f63984c = z;
        this.f63985d = cVar;
        final int i2 = 0;
        this.f63991j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchresults.categories.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        MarketPlace marketPlaceD = dVar.f63983a.a().d();
                        return Boolean.valueOf(x.q(marketPlaceD != null ? marketPlaceD.getBusinessLineId() : null, "Instamart", true));
                    default:
                        k kVar = dVar.f63987f;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iA = kVar.a(((Boolean) dVar.f63991j.getF87262a()).booleanValue() ? in.swiggy.android.commonsui.ui.f.primary_blue_im : in.swiggy.android.commonsui.ui.f.primary_common_color);
                        k kVar2 = dVar.f63987f;
                        if (kVar2 != null) {
                            return new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}}, new int[]{iA, kVar2.a(in.swiggy.android.commonsui.ui.f.blackGrape60)});
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                }
            }
        });
        final int i3 = 1;
        this.f63992k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchresults.categories.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        MarketPlace marketPlaceD = dVar.f63983a.a().d();
                        return Boolean.valueOf(x.q(marketPlaceD != null ? marketPlaceD.getBusinessLineId() : null, "Instamart", true));
                    default:
                        k kVar = dVar.f63987f;
                        if (kVar == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iA = kVar.a(((Boolean) dVar.f63991j.getF87262a()).booleanValue() ? in.swiggy.android.commonsui.ui.f.primary_blue_im : in.swiggy.android.commonsui.ui.f.primary_common_color);
                        k kVar2 = dVar.f63987f;
                        if (kVar2 != null) {
                            return new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}}, new int[]{iA, kVar2.a(in.swiggy.android.commonsui.ui.f.blackGrape60)});
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                }
            }
        });
        this.f63993l = bVar.getAnalyticsData();
        this.f63994m = new ObservableField();
        this.n = new ObservableField();
        this.o = new ObservableBoolean(false);
        this.p = new ObservableField();
    }

    public final void a() {
        String context;
        String context2;
        in.swiggy.android.tejas.feature.listing.navigation.model.b bVar = this.f63983a;
        this.f63985d.invoke(bVar.a());
        AnalyticsData analyticsData = this.f63993l;
        if (analyticsData == null || (context2 = analyticsData.getContext()) == null || StringsKt.K(context2, "categoryPage", false)) {
            context = analyticsData != null ? analyticsData.getContext() : null;
        } else {
            String context3 = analyticsData.getContext();
            if (context3 == null) {
                context3 = "{}";
            }
            context = context3;
            String strO = o6.o(this.b.name());
            try {
                JSONObject jSONObject = new JSONObject(context);
                jSONObject.remove("categoryPage");
                jSONObject.put("categoryPage", strO);
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                context = string;
            } catch (JSONException e2) {
                w.l("SearchUtils", e2);
            }
        }
        if (this.f63990i == null) {
            Intrinsics.l("modularSearchDataProvider");
            throw null;
        }
        String strG = in.swiggy.android.searchutils.c.g(null, context);
        in.swiggy.android.analytics.interfaces.a aVar = this.f63986e;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        f fVar = this.f63989h;
        if (fVar == null) {
            Intrinsics.l("screenNameProvider");
            throw null;
        }
        String strJ = fVar.j();
        String value = analyticsData != null ? analyticsData.getValue() : null;
        AnalyticsData analyticsData2 = bVar.getAnalyticsData();
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(strJ, "click-category-selector-pop-up", value, 9999, strG, analyticsData2 != null ? analyticsData2.getExtraData() : null);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f63986e;
        if (aVar2 != null) {
            aVar2.d(cVarS);
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.tejas.feature.listing.navigation.model.b bVar = this.f63983a;
        this.f63994m.f(l.o(bVar.a().g(), (bVar.a().c().length() <= 0 || Intrinsics.e(bVar.a().c(), "0")) ? "" : defpackage.w.D(" (", bVar.a().c(), ")")));
        this.n.f(bVar.a().f());
        this.o.f(bVar.a().e());
        k kVar = this.f63987f;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        int iN = kVar.n(g.dimen_32dp);
        k kVar2 = this.f63987f;
        if (kVar2 == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        Drawable drawableF = kVar2.f(com.bumptech.glide.d.Q());
        drawableF.getClass();
        this.q = drawableF;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f63988g;
        if (cVar != null) {
            this.p.f(in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN, iN, bVar.a().b(), null, 56));
        } else {
            Intrinsics.l("contextService");
            throw null;
        }
    }
}
