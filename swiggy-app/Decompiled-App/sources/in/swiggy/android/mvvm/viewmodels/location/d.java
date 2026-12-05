package in.swiggy.android.mvvm.viewmodels.location;

import android.content.SharedPreferences;
import android.location.Location;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.NewRelic;
import com.wibmo.threeds2.sdk.ui.g;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.MetaInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.SplashConfig;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.TextInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.WidgetInfo;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.oldapi.models.h;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.core.e;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.splashcommon.viewmodels.location.base.b {
    public final ObservableField A0;
    public final ObservableBoolean A1;
    public final ObservableField C0;
    public final ObservableBoolean C1;
    public final in.swiggy.koordinates.compass.core.b E;
    public final in.swiggy.android.commons.utils.contextservice.c F;
    public final in.swiggy.android.feature.splash.a G;
    public SplashConfig H;
    public boolean I;
    public boolean J;
    public g K;
    public final ObservableField L;
    public final ObservableInt M;
    public final ObservableInt N;
    public final ObservableField O;
    public final ObservableInt P;
    public final ObservableInt Q;
    public final ObservableField R;
    public final ObservableInt S;
    public final ObservableField T;
    public final ObservableBoolean T1;
    public final ObservableInt U;
    public final ObservableBoolean U1;
    public final ObservableInt V;
    public final b V1;
    public final ObservableInt W;
    public final b W1;
    public final b X;
    public final c X1;
    public long Y;
    public final c Y1;
    public final ObservableBoolean Z;
    public in.swiggy.android.cappingsdk.b Z1;
    public String c0;
    public final ObservableInt c1;
    public final ObservableBoolean e1;
    public final ObservableBoolean g1;
    public boolean p0;
    public final ObservableField p1;
    public final ObservableField x1;
    public final ObservableInt y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.feature.splash.a aVar, dagger.a aVar2, IFeatureFlags iFeatureFlags) {
        super(aVar2, iFeatureFlags);
        bVar.getClass();
        cVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.E = bVar;
        this.F = cVar;
        this.G = aVar;
        this.L = new ObservableField();
        this.M = new ObservableInt();
        this.N = new ObservableInt(8);
        this.O = new ObservableField();
        this.P = new ObservableInt();
        this.Q = new ObservableInt(8);
        this.R = new ObservableField();
        this.S = new ObservableInt(0);
        this.T = new ObservableField();
        this.U = new ObservableInt();
        this.V = new ObservableInt();
        this.W = new ObservableInt(8);
        this.X = new b(this, 0);
        this.Y = 10000L;
        this.Z = new ObservableBoolean(false);
        this.A0 = new ObservableField();
        this.C0 = new ObservableField();
        this.c1 = new ObservableInt(8);
        this.e1 = new ObservableBoolean(false);
        this.g1 = new ObservableBoolean(false);
        this.p1 = new ObservableField();
        this.x1 = new ObservableField();
        this.y1 = new ObservableInt(8);
        this.A1 = new ObservableBoolean(false);
        this.C1 = new ObservableBoolean(false);
        this.T1 = new ObservableBoolean(false);
        this.U1 = new ObservableBoolean(false);
        this.V1 = new b(this, 1);
        this.W1 = new b(this, 2);
        this.X1 = new c(this, 1);
        this.Y1 = new c(this, 0);
    }

    @Override // in.swiggy.android.splashcommon.viewmodels.location.base.b
    public final void W3() {
        this.V1.invoke();
    }

    @Override // in.swiggy.android.splashcommon.viewmodels.location.base.b
    public final void X3() {
        this.I = true;
        if (this.J) {
            Y3();
        }
    }

    public final void Y3() {
        this.C0.f("");
        this.A0.f("");
        this.c1.f(8);
        this.g1.f(true);
        this.y1.f(0);
        this.A1.f(true);
        this.T1.f(false);
        this.Z.f(true);
    }

    @Override // in.swiggy.android.splashcommon.viewmodels.location.base.b, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        SplashConfig splashConfig;
        String text;
        String ctaBgColor;
        String ctaTextColor;
        float f2;
        super.init();
        this.T1.f(true);
        e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) this.E).f85010f.getValue()).f84864a;
        Location location = new Location("");
        location.setLatitude(eVar.f85061a);
        location.setLongitude(eVar.b);
        in.swiggy.android.feature.splash.a aVar = this.G;
        SharedPreferences sharedPreferences = aVar.f50519a;
        Map mapA = aVar.a();
        Iterator it = mapA.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                splashConfig = null;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            h simpleLocation = ((in.swiggy.android.feature.splash.models.a) entry.getValue()).getSimpleLocation();
            Location locationA = simpleLocation != null ? simpleLocation.a() : null;
            if (((in.swiggy.android.feature.splash.models.a) entry.getValue()).getShownCount() < ((in.swiggy.android.feature.splash.models.a) entry.getValue()).getSplashConfig().getMaxViews() && locationA != null) {
                float fDistanceTo = location.distanceTo(locationA);
                try {
                    String string = sharedPreferences.getString("android_equitable_distance_threshold", "50000");
                    if (string == null) {
                        string = "";
                    }
                    f2 = Float.parseFloat(string);
                } catch (Exception e2) {
                    w.l("SplashDataManager", e2);
                    f2 = 50000.0f;
                }
                if (fDistanceTo <= f2) {
                    splashConfig = ((in.swiggy.android.feature.splash.models.a) entry.getValue()).getSplashConfig();
                    splashConfig.getClass();
                    if (splashConfig.getWidgetInfo() == null) {
                        continue;
                    } else {
                        WidgetInfo widgetInfo = splashConfig.getWidgetInfo();
                        if ((widgetInfo != null ? widgetInfo.getTextInfo() : null) == null) {
                            continue;
                        } else {
                            WidgetInfo widgetInfo2 = splashConfig.getWidgetInfo();
                            if ((widgetInfo2 != null ? widgetInfo2.getCtaInfo() : null) != null) {
                                String str = (String) entry.getKey();
                                in.swiggy.android.feature.splash.models.a aVar2 = (in.swiggy.android.feature.splash.models.a) entry.getValue();
                                str.getClass();
                                aVar2.getClass();
                                aVar2.d(aVar2.getShownCount() + 1);
                                mapA.put(str, aVar2);
                                com.facebook.appevents.internal.e.P(sharedPreferences, "splash_config_map", m.t().c(mapA));
                                break;
                            }
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        this.H = splashConfig;
        if (splashConfig != null) {
            this.Y = splashConfig.getScreenHoldTime();
            WidgetInfo widgetInfo3 = splashConfig.getWidgetInfo();
            if (widgetInfo3 != null) {
                TextInfo textInfo = widgetInfo3.getTextInfo();
                if (textInfo != null) {
                    String title = textInfo.getTitle();
                    if (title != null && !StringsKt.T(title)) {
                        int iA = T3().a(in.swiggy.android.commonapp.e.dark_peach);
                        this.N.f(0);
                        this.L.f(textInfo.getTitle());
                        String titleColor = textInfo.getTitleColor();
                        if (titleColor != null) {
                            iA = in.swiggy.android.instamart_widgets.di.b.V(titleColor, iA);
                        }
                        this.M.f(iA);
                    }
                    String subtitle = textInfo.getSubtitle();
                    if (subtitle != null && !StringsKt.T(subtitle)) {
                        int iA2 = T3().a(f.charcoalGrey);
                        this.Q.f(0);
                        this.O.f(textInfo.getSubtitle());
                        String subtitleColor = textInfo.getSubtitleColor();
                        if (subtitleColor != null) {
                            iA2 = in.swiggy.android.instamart_widgets.di.b.V(subtitleColor, iA2);
                        }
                        this.P.f(iA2);
                    }
                    SharedPreferences sharedPreferences2 = this.t;
                    if (sharedPreferences2 == null) {
                        Intrinsics.l("mSharedPreferences");
                        throw null;
                    }
                    String string2 = sharedPreferences2.getString("cbcc_splash_image_id", "v1687430717/HIP%20STREET/Entry_Screen_Lottie_WO_BG.png");
                    if (string2 != null) {
                        this.R.f(in.swiggy.android.commons.utils.contextservice.c.l(this.F, T3().n(in.swiggy.android.commonsui.ui.g.dimen_70dp), T3().n(in.swiggy.android.commonsui.ui.g.dimen_238dp), string2, null, 56));
                    }
                }
                CTAInfo ctaInfo = widgetInfo3.getCtaInfo();
                if (ctaInfo != null && (text = ctaInfo.getText()) != null && !StringsKt.T(text)) {
                    int iA3 = T3().a(f.white);
                    int iA4 = T3().a(in.swiggy.android.commonapp.e.dark_peach);
                    this.W.f(0);
                    this.T.f(ctaInfo.getText());
                    MetaInfo metaInfo = ctaInfo.getMetaInfo();
                    if (metaInfo != null && (ctaTextColor = metaInfo.getCtaTextColor()) != null) {
                        iA3 = in.swiggy.android.instamart_widgets.di.b.V(ctaTextColor, iA3);
                    }
                    this.U.f(iA3);
                    MetaInfo metaInfo2 = ctaInfo.getMetaInfo();
                    if (metaInfo2 != null && (ctaBgColor = metaInfo2.getCtaBgColor()) != null) {
                        iA4 = in.swiggy.android.instamart_widgets.di.b.V(ctaBgColor, iA4);
                    }
                    this.V.f(iA4);
                    this.c0 = ctaInfo.getLink();
                }
            }
        }
        this.K = new g(this, this.Y, 3);
        ObservableField observableField = this.C0;
        observableField.f("location_animation");
        this.A0.f(observableField.b + "/location_animation.json");
        ObservableField observableField2 = this.x1;
        observableField2.f("location_animation");
        this.p1.f(observableField2.b + "/loader_lottie_3sec.json");
        SharedPreferences sharedPreferences3 = this.t;
        if (sharedPreferences3 == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        if (com.facebook.appevents.j.O(sharedPreferences3.getString("should_log_events_for_splash_cbcc", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false) && in.swiggy.android.analytics.newrelic.m.a()) {
            NewRelic.setAttribute("cbcc", "true");
        }
    }
}
