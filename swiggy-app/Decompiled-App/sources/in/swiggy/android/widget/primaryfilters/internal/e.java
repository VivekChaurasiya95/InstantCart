package in.swiggy.android.widget.primaryfilters.internal;

import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextDecoration;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.textview.o;
import in.swiggy.android.dls.textview.q;
import in.swiggy.android.dls.textview.y;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetBehaviour;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.PrimaryFacetTextInfoTag;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public class e implements a, s, in.swiggy.android.listingkit.interfaces.d {
    public final ObservableInt A;
    public final HashMap B;
    public final ObservableInt C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final String H;
    public final ObservableField I;
    public final ObservableInt J;
    public final ObservableField K;
    public final ObservableBoolean L;
    public final ObservableBoolean M;
    public final ObservableBoolean N;
    public final ObservableField O;
    public final ObservableField P;
    public final ObservableInt Q;
    public final ObservableBoolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public final ObservableBoolean V;
    public final ObservableField W;
    public final ObservableInt X;
    public final Lazy Y;
    public final Lazy Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.primaryfilter.e f76427a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f76428c;
    public final Lazy c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f76430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.c f76431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f76432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f76433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f76434i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f76435j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f76436k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f76437l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f76438m;
    public final String n;
    public final in.swiggy.android.commons.utils.a o;
    public final int p;
    public final Drawable p0;
    public final WidgetTheme q;
    public final boolean r;
    public final ObservableField s;
    public final MediaItem t;
    public in.swiggy.android.tejas.feature.home.model.primaryfilter.c u;
    public final int v;
    public final int w;
    public final ObservableField x;
    public final ObservableField y;
    public final ObservableField z;

    public e(in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, int i2, int i3, in.swiggy.android.listingkit.handlers.c cVar2, AnalyticsData analyticsData, boolean z, boolean z2, boolean z3, boolean z4, int i4, String str, String str2, in.swiggy.android.commons.utils.a aVar2, int i5, WidgetTheme widgetTheme, boolean z5) {
        ThemeInfo defaultMode;
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        str.getClass();
        str2.getClass();
        aVar2.getClass();
        this.f76427a = eVar;
        this.b = cVar;
        this.f76428c = kVar;
        this.f76429d = aVar;
        this.f76430e = i3;
        this.f76431f = cVar2;
        this.f76432g = analyticsData;
        this.f76433h = z;
        this.f76434i = z2;
        this.f76435j = z3;
        this.f76436k = z4;
        this.f76437l = i4;
        this.f76438m = str;
        this.n = str2;
        this.o = aVar2;
        this.p = i5;
        this.q = widgetTheme;
        this.r = z5;
        this.s = new ObservableField(Float.valueOf(-1.0f));
        this.t = eVar.h();
        int iS = i2 <= 0 ? (int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_58dp) : i2;
        this.v = iS;
        this.w = i3 <= 0 ? (int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_58dp) : i3;
        this.x = new ObservableField(Integer.valueOf(p()));
        this.y = new ObservableField(Integer.valueOf(i()));
        this.z = new ObservableField();
        this.A = new ObservableInt(z3 ? i2 + 12 : i2);
        this.B = p0.e(new Pair("id", eVar.g()));
        final int i6 = 2;
        this.C = i5 == 2 ? new ObservableInt(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_40dp)) : new ObservableInt(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_21dp));
        this.D = (int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_20dp);
        this.E = (int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_20dp);
        double d2 = iS;
        this.F = (int) (0.0179d * d2);
        this.G = (int) (d2 * 0.0219d);
        String str3 = eVar.p() ? "This is a selected filter" : "";
        this.H = StringsKt.u0(eVar.n() + " " + str3).toString();
        this.I = new ObservableField(d());
        this.J = new ObservableInt(i5);
        this.K = new ObservableField(f());
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar2;
        AppType appTypeA = dVar.a();
        final int i7 = 1;
        final int i8 = 0;
        boolean z6 = eVar.p() && !z4;
        appTypeA.getClass();
        AppType appType = AppType.Toing;
        this.L = new ObservableBoolean(appTypeA == appType ? false : z6);
        this.M = new ObservableBoolean(false);
        this.N = new ObservableBoolean(false);
        this.O = new ObservableField(e());
        AppType appTypeA2 = dVar.a();
        appTypeA2.getClass();
        this.P = new ObservableField(Integer.valueOf((int) kVar.s(appTypeA2 == appType ? in.swiggy.android.commonsui.ui.g.dimen_8dp : in.swiggy.android.commonsui.ui.g.dimen_6dp)));
        this.Q = new ObservableInt(o(eVar.p()));
        this.R = new ObservableBoolean(eVar.p());
        this.U = true;
        this.V = new ObservableBoolean(false);
        this.W = new ObservableField(eVar.o());
        this.X = new ObservableInt(-1);
        this.Y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.primaryfilters.internal.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                e eVar2 = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVar3 = eVar2.f76429d;
                        AnalyticsData analyticsData2 = eVar2.f76432g;
                        return new b(aVar3, analyticsData2.getScreenName(), analyticsData2.getPosition(), analyticsData2.getImpressionObjectName(), analyticsData2.getValue(), analyticsData2.getContext());
                    case 1:
                        in.swiggy.android.analytics.interfaces.a aVar4 = eVar2.f76429d;
                        AnalyticsData analyticsData3 = eVar2.f76432g;
                        String screenName = analyticsData3.getScreenName();
                        Integer position = analyticsData3.getPosition();
                        String clickObjectName = analyticsData3.getClickObjectName();
                        String value = analyticsData3.getValue();
                        String context = analyticsData3.getContext();
                        String str4 = eVar2.n;
                        Integer position2 = analyticsData3.getPosition();
                        Integer numValueOf = Integer.valueOf(position2 != null ? position2.intValue() : 9999);
                        Integer position3 = analyticsData3.getPosition();
                        return new in.swiggy.android.listingkit.analytics.c(aVar4, screenName, position, clickObjectName, value, context, "image_card", str4, null, numValueOf, Integer.valueOf(position3 != null ? position3.intValue() : 9999), "collection");
                    default:
                        MediaItem mediaItem = eVar2.t;
                        return mediaItem instanceof MediaItem.ImageMediaItem ? in.swiggy.android.commons.utils.contextservice.c.f(eVar2.b, eVar2.w, eVar2.v, ((MediaItem.ImageMediaItem) mediaItem).getAssetId(), null, eVar2.B, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE) : "";
                }
            }
        });
        this.Z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.primaryfilters.internal.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i7;
                e eVar2 = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVar3 = eVar2.f76429d;
                        AnalyticsData analyticsData2 = eVar2.f76432g;
                        return new b(aVar3, analyticsData2.getScreenName(), analyticsData2.getPosition(), analyticsData2.getImpressionObjectName(), analyticsData2.getValue(), analyticsData2.getContext());
                    case 1:
                        in.swiggy.android.analytics.interfaces.a aVar4 = eVar2.f76429d;
                        AnalyticsData analyticsData3 = eVar2.f76432g;
                        String screenName = analyticsData3.getScreenName();
                        Integer position = analyticsData3.getPosition();
                        String clickObjectName = analyticsData3.getClickObjectName();
                        String value = analyticsData3.getValue();
                        String context = analyticsData3.getContext();
                        String str4 = eVar2.n;
                        Integer position2 = analyticsData3.getPosition();
                        Integer numValueOf = Integer.valueOf(position2 != null ? position2.intValue() : 9999);
                        Integer position3 = analyticsData3.getPosition();
                        return new in.swiggy.android.listingkit.analytics.c(aVar4, screenName, position, clickObjectName, value, context, "image_card", str4, null, numValueOf, Integer.valueOf(position3 != null ? position3.intValue() : 9999), "collection");
                    default:
                        MediaItem mediaItem = eVar2.t;
                        return mediaItem instanceof MediaItem.ImageMediaItem ? in.swiggy.android.commons.utils.contextservice.c.f(eVar2.b, eVar2.w, eVar2.v, ((MediaItem.ImageMediaItem) mediaItem).getAssetId(), null, eVar2.B, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE) : "";
                }
            }
        });
        this.c0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.primaryfilters.internal.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i6;
                e eVar2 = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVar3 = eVar2.f76429d;
                        AnalyticsData analyticsData2 = eVar2.f76432g;
                        return new b(aVar3, analyticsData2.getScreenName(), analyticsData2.getPosition(), analyticsData2.getImpressionObjectName(), analyticsData2.getValue(), analyticsData2.getContext());
                    case 1:
                        in.swiggy.android.analytics.interfaces.a aVar4 = eVar2.f76429d;
                        AnalyticsData analyticsData3 = eVar2.f76432g;
                        String screenName = analyticsData3.getScreenName();
                        Integer position = analyticsData3.getPosition();
                        String clickObjectName = analyticsData3.getClickObjectName();
                        String value = analyticsData3.getValue();
                        String context = analyticsData3.getContext();
                        String str4 = eVar2.n;
                        Integer position2 = analyticsData3.getPosition();
                        Integer numValueOf = Integer.valueOf(position2 != null ? position2.intValue() : 9999);
                        Integer position3 = analyticsData3.getPosition();
                        return new in.swiggy.android.listingkit.analytics.c(aVar4, screenName, position, clickObjectName, value, context, "image_card", str4, null, numValueOf, Integer.valueOf(position3 != null ? position3.intValue() : 9999), "collection");
                    default:
                        MediaItem mediaItem = eVar2.t;
                        return mediaItem instanceof MediaItem.ImageMediaItem ? in.swiggy.android.commons.utils.contextservice.c.f(eVar2.b, eVar2.w, eVar2.v, ((MediaItem.ImageMediaItem) mediaItem).getAssetId(), null, eVar2.B, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE) : "";
                }
            }
        });
        this.p0 = ((widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? null : defaultMode.getThemeType()) == ThemeType.THEME_TYPE_DARK ? kVar.f(in.swiggy.android.mxn_common.b.gourmet_dark_placeholder) : kVar.f(com.bumptech.glide.d.Q());
    }

    @Override // in.swiggy.android.widget.primaryfilters.internal.a
    public void J0(float f2) {
        this.s.f(Float.valueOf(f2));
    }

    public void a() {
        m().f(o(true));
        this.I.f(d());
        this.K.f(f());
        this.O.f(e());
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.o;
        AppType appTypeA = dVar.a();
        appTypeA.getClass();
        AppType appType = AppType.Toing;
        this.L.f(appTypeA != appType);
        AppType appTypeA2 = dVar.a();
        appTypeA2.getClass();
        this.M.f(appTypeA2 != appType);
        this.N.f(false);
        this.R.f(true);
        u();
        this.U = false;
    }

    public final LinkedHashMap b(Map map) {
        String text;
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar = this.f76427a;
        if (eVar.d() == FacetBehaviour.FACET_BEHAVIOUR_INVALID) {
            linkedHashMap.put("chicklet_type", "filter");
        } else if (eVar.d() == FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD) {
            linkedHashMap.put("chicklet_type", "halfcard");
        } else {
            linkedHashMap.put("chicklet_type", "new-page");
        }
        PrimaryFacetTextInfoTag primaryFacetTextInfoTagM = eVar.m();
        if (primaryFacetTextInfoTagM != null && (text = primaryFacetTextInfoTagM.getText()) != null) {
            String str = StringsKt.T(text) ? null : text;
            if (str != null) {
                linkedHashMap.put("badge_title", str);
            }
        }
        return linkedHashMap;
    }

    public final in.swiggy.android.listingkit.analytics.c c() {
        return (in.swiggy.android.listingkit.analytics.c) this.Z.getF87262a();
    }

    public q d() {
        String strO;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar = this.f76427a;
        if (eVar.n().length() <= 15 || this.p != 1) {
            strO = androidx.camera.camera2.internal.l.o(eVar.n(), eVar.d() == FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD ? " " : "");
        } else {
            strO = eVar.n().substring(0, 12).concat("...");
        }
        return new q(a0.l(new o(strO, new y(TextStyleV2.BODY2_NEUTRAL_BOLD, f(), TextDecoration.NONE, false))), 6);
    }

    public TextColor e() {
        ThemeInfo defaultMode;
        WidgetTheme widgetTheme = this.q;
        return this.f76427a.p() ? TextColor.COLOR_PRIMARY : ((widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? null : defaultMode.getThemeType()) == ThemeType.THEME_TYPE_DARK ? TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_MED_EMPHASIS;
    }

    public TextColor f() {
        if (this.f76435j) {
            return TextColor.COLOR_PRIMARY;
        }
        return this.f76427a.p() ? TextColor.COLOR_PRIMARY : TextColor.TEXT_COLOR_MED_EMPHASIS;
    }

    public ObservableInt g() {
        return this.C;
    }

    public ObservableInt h() {
        return this.A;
    }

    public int i() {
        boolean zP = this.f76427a.p();
        int i2 = this.w;
        return zP ? (int) (((double) i2) * 0.7d) : i2;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.f76435j) {
            this.X.f(in.swiggy.android.dls.i.dls_ic_chevron_down_12dp);
        }
        Integer num = (Integer) this.P.b;
        this.z.f(Integer.valueOf(((num != null ? num.intValue() : 0) * 2) + h().b));
    }

    public Drawable j() {
        return this.p0;
    }

    public ObservableInt m() {
        return this.Q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        ((b) this.Y.getF87262a()).m(b(this.f76432g.getExtraData()));
    }

    public int o(boolean z) {
        if (z) {
            return in.swiggy.android.widgets.primaryfilters.c.solid_circle_primary;
        }
        return 0;
    }

    @Override // in.swiggy.android.listingkit.interfaces.d
    public void onClick() {
        in.swiggy.android.listingkit.handlers.c cVar = this.f76431f;
        if (cVar != null) {
            cVar.I2(new g(this.f76427a), this);
        }
        in.swiggy.android.listingkit.analytics.c cVarC = c();
        AnalyticsData analyticsData = this.f76432g;
        cVarC.Z0(b(analyticsData.getExtraData()));
        in.swiggy.android.listingkit.interfaces.c.d0(c(), this.f76438m, null, analyticsData.getExtraData(), 6);
    }

    public int p() {
        boolean zP = this.f76427a.p();
        int i2 = this.v;
        return zP ? (int) (((double) i2) * 0.7d) : i2;
    }

    public void r(TextColor textColor) {
        textColor.getClass();
        m().f(o(false));
        this.I.f(d());
        this.K.f(f());
        this.L.f(false);
        this.M.f(false);
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) this.o).a();
        appTypeA.getClass();
        this.N.f(appTypeA != AppType.Toing);
        this.O.f(textColor);
        this.R.f(false);
        u();
        this.S = false;
    }

    public void s() {
        this.f76427a.q(true);
        u();
        this.R.f(true);
        m().f(o(true));
        this.I.f(d());
    }

    public void t() {
        this.f76427a.q(false);
        u();
        this.R.f(false);
        m().f(o(false));
        this.I.f(d());
    }

    public final void u() {
        this.x.f(Integer.valueOf(p()));
        this.y.f(Integer.valueOf(i()));
    }

    public /* synthetic */ e(in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, int i2, int i3, in.swiggy.android.listingkit.handlers.c cVar2, AnalyticsData analyticsData, boolean z, boolean z2, boolean z3, int i4, String str, String str2, in.swiggy.android.commons.utils.a aVar2, int i5, WidgetTheme widgetTheme, int i6) {
        this(eVar, cVar, kVar, aVar, i2, i3, cVar2, analyticsData, z, z2, (i6 & 1024) != 0 ? false : z3, (i6 & Barcode.FORMAT_PDF417) == 0, i4, str, str2, aVar2, i5, widgetTheme, false);
    }
}
