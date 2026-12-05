package in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions;

import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import defpackage.w;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.n;
import in.swiggy.android.searchsuggestion.commons.enums.ASViewSimilarRxVariants;
import in.swiggy.android.searchutils.SRPSourceScreen;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.feature.search.suggestions.model.SuggestionsType;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class i extends in.swiggy.android.widget.commons.d implements in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.mvvm.recyclerview.adapter.f {
    public final Lazy A;
    public final ObservableBoolean A0;
    public final ObservableField A1;
    public final Lazy B;
    public final Lazy C;
    public final ObservableField C0;
    public final ObservableBoolean C1;
    public final ObservableField D;
    public final ObservableField E;
    public final ObservableBoolean F;
    public final ObservableField G;
    public final ObservableBoolean H;
    public final ObservableField I;
    public final String J;
    public final boolean K;
    public final TextColor L;
    public final ObservableBoolean M;
    public final ObservableField N;
    public final ObservableBoolean O;
    public final ObservableBoolean P;
    public final ObservableField Q;
    public final ObservableField R;
    public final ObservableField S;
    public final ObservableBoolean T;
    public final ObservableBoolean T1;
    public final ObservableBoolean U;
    public final ObservableField U1;
    public final ObservableField V;
    public final ObservableBoolean V1;
    public final ObservableField W;
    public final ObservableBoolean W1;
    public final ObservableField X;
    public final ObservableField X1;
    public final ObservableField Y;
    public final ObservableBoolean Y1;
    public final ObservableField Z;
    public final TextColor Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.search.suggestions.model.f f58703a;
    public final TextStyle a2;
    public final int b;
    public final IconColor b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f58704c;
    public final ObservableInt c0;
    public final ObservableBoolean c1;
    public final ObservableField c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f58705d;
    public final ObservableBoolean d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f58706e;
    public final ObservableBoolean e1;
    public final ObservableField e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f58707f;
    public final ObservableBoolean f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f58708g;
    public final ObservableBoolean g1;
    public final ObservableField g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d0 f58709h;
    public final ObservableBoolean h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f58710i;
    public final ObservableBoolean i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f58711j;
    public final Lazy j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f58712k;
    public final StringBuilder k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public IFeatureFlags f58713l;
    public kotlin.jvm.functions.d l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.apputils.configurablerating.b f58714m;
    public String m2;
    public in.swiggy.android.listingkit.handlers.a n;
    public String n2;
    public final ObservableInt o;
    public SearchEntryPoint o2;
    public final ObservableInt p;
    public final ObservableBoolean p0;
    public final ObservableField p1;
    public final ObservableField p2;
    public final ObservableField q;
    public String q2;
    public final ObservableField r;
    public final ObservableField r2;
    public final in.swiggy.android.tejas.feature.search.suggestions.model.b s;
    public final ObservableField s2;
    public final String t;
    public final ObservableBoolean t2;
    public int u;
    public final Lazy u2;
    public in.swiggy.android.dls.span.e v;
    public final Lazy v2;
    public final Lazy w;
    public final AnalyticsData w2;
    public final LinkedHashMap x;
    public final ObservableBoolean x1;
    public final ObservableInt y;
    public final ObservableBoolean y1;
    public final ObservableInt z;

    /* JADX WARN: Code duplicated, block: B:53:0x02bb  */
    public i(in.swiggy.android.tejas.feature.search.suggestions.model.f fVar, int i2, BusinessLine businessLine, String str, Function0 function0, boolean z) {
        TextStyle textStyle;
        String strB;
        fVar.getClass();
        businessLine.getClass();
        str.getClass();
        this.f58703a = fVar;
        this.b = i2;
        this.f58704c = businessLine;
        this.f58705d = str;
        this.f58706e = function0;
        this.f58707f = z;
        this.f58708g = new ObservableInt();
        this.o = new ObservableInt(-16777216);
        this.p = new ObservableInt(-16777216);
        this.q = new ObservableField(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        this.r = new ObservableField(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        in.swiggy.android.tejas.feature.search.suggestions.model.b bVarA = fVar.a();
        this.s = bVarA;
        this.t = bVarA.S();
        this.v = new in.swiggy.android.dls.span.e("");
        final int i3 = 0;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                RatingAssetBracket ratingAssetBracket;
                int i4 = i3;
                i iVar = this.b;
                switch (i4) {
                    case 0:
                        int iQ = s.w(iVar.d1()) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        k kVarU0 = iVar.U0();
                        if (iVar.f58704c != BusinessLine.Events) {
                            iQ = com.bumptech.glide.d.Q();
                        }
                        return new ObservableField(kVarU0.f(iQ));
                    case 1:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 2:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 3:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_0_5dp));
                    case 4:
                        String str2 = iVar.J;
                        return str2.length() > 0 ? w.m(str2, ", ", iVar.U0().getString(in.swiggy.android.searchsuggestion.commons.c.view_similar_restaurants)) : "";
                    case 5:
                        in.swiggy.android.apputils.configurablerating.b bVarM0 = iVar.M0();
                        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = iVar.s;
                        RatingAssetBracket ratingAssetBracketA = bVarM0.a(bVar.F());
                        if (iVar.f58704c == BusinessLine.Dineout) {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.NEW;
                        } else {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
                        }
                        RatingAssetBracket ratingAssetBracket2 = ratingAssetBracket;
                        iVar.M0();
                        ConfigurableRatingType configurableRatingType = ConfigurableRatingType.FILLED;
                        iVar.M0();
                        String strF = bVar.F();
                        if (strF == null) {
                            strF = "--";
                        }
                        return new in.swiggy.dls.componentkit.rating.b(ratingAssetBracketA, ratingAssetBracket2, configurableRatingType, strF.concat(iVar.T0()), in.swiggy.android.commonsui.ui.g.dimen_12dp);
                    default:
                        return iVar.a1().e(iVar.f58704c, null, iVar.j());
                }
            }
        });
        HashMap mapE = p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, bVarA.H()), new Pair("id", bVarA.s()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapE.entrySet()) {
            if (((String) entry.getValue()) != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.x = linkedHashMap;
        this.y = new ObservableInt();
        this.z = new ObservableInt();
        final int i4 = 1;
        this.A = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                RatingAssetBracket ratingAssetBracket;
                int i5 = i4;
                i iVar = this.b;
                switch (i5) {
                    case 0:
                        int iQ = s.w(iVar.d1()) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        k kVarU0 = iVar.U0();
                        if (iVar.f58704c != BusinessLine.Events) {
                            iQ = com.bumptech.glide.d.Q();
                        }
                        return new ObservableField(kVarU0.f(iQ));
                    case 1:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 2:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 3:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_0_5dp));
                    case 4:
                        String str2 = iVar.J;
                        return str2.length() > 0 ? w.m(str2, ", ", iVar.U0().getString(in.swiggy.android.searchsuggestion.commons.c.view_similar_restaurants)) : "";
                    case 5:
                        in.swiggy.android.apputils.configurablerating.b bVarM0 = iVar.M0();
                        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = iVar.s;
                        RatingAssetBracket ratingAssetBracketA = bVarM0.a(bVar.F());
                        if (iVar.f58704c == BusinessLine.Dineout) {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.NEW;
                        } else {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
                        }
                        RatingAssetBracket ratingAssetBracket2 = ratingAssetBracket;
                        iVar.M0();
                        ConfigurableRatingType configurableRatingType = ConfigurableRatingType.FILLED;
                        iVar.M0();
                        String strF = bVar.F();
                        if (strF == null) {
                            strF = "--";
                        }
                        return new in.swiggy.dls.componentkit.rating.b(ratingAssetBracketA, ratingAssetBracket2, configurableRatingType, strF.concat(iVar.T0()), in.swiggy.android.commonsui.ui.g.dimen_12dp);
                    default:
                        return iVar.a1().e(iVar.f58704c, null, iVar.j());
                }
            }
        });
        final int i5 = 2;
        this.B = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                RatingAssetBracket ratingAssetBracket;
                int i6 = i5;
                i iVar = this.b;
                switch (i6) {
                    case 0:
                        int iQ = s.w(iVar.d1()) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        k kVarU0 = iVar.U0();
                        if (iVar.f58704c != BusinessLine.Events) {
                            iQ = com.bumptech.glide.d.Q();
                        }
                        return new ObservableField(kVarU0.f(iQ));
                    case 1:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 2:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 3:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_0_5dp));
                    case 4:
                        String str2 = iVar.J;
                        return str2.length() > 0 ? w.m(str2, ", ", iVar.U0().getString(in.swiggy.android.searchsuggestion.commons.c.view_similar_restaurants)) : "";
                    case 5:
                        in.swiggy.android.apputils.configurablerating.b bVarM0 = iVar.M0();
                        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = iVar.s;
                        RatingAssetBracket ratingAssetBracketA = bVarM0.a(bVar.F());
                        if (iVar.f58704c == BusinessLine.Dineout) {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.NEW;
                        } else {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
                        }
                        RatingAssetBracket ratingAssetBracket2 = ratingAssetBracket;
                        iVar.M0();
                        ConfigurableRatingType configurableRatingType = ConfigurableRatingType.FILLED;
                        iVar.M0();
                        String strF = bVar.F();
                        if (strF == null) {
                            strF = "--";
                        }
                        return new in.swiggy.dls.componentkit.rating.b(ratingAssetBracketA, ratingAssetBracket2, configurableRatingType, strF.concat(iVar.T0()), in.swiggy.android.commonsui.ui.g.dimen_12dp);
                    default:
                        return iVar.a1().e(iVar.f58704c, null, iVar.j());
                }
            }
        });
        final int i6 = 3;
        this.C = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                RatingAssetBracket ratingAssetBracket;
                int i7 = i6;
                i iVar = this.b;
                switch (i7) {
                    case 0:
                        int iQ = s.w(iVar.d1()) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        k kVarU0 = iVar.U0();
                        if (iVar.f58704c != BusinessLine.Events) {
                            iQ = com.bumptech.glide.d.Q();
                        }
                        return new ObservableField(kVarU0.f(iQ));
                    case 1:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 2:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 3:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_0_5dp));
                    case 4:
                        String str2 = iVar.J;
                        return str2.length() > 0 ? w.m(str2, ", ", iVar.U0().getString(in.swiggy.android.searchsuggestion.commons.c.view_similar_restaurants)) : "";
                    case 5:
                        in.swiggy.android.apputils.configurablerating.b bVarM0 = iVar.M0();
                        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = iVar.s;
                        RatingAssetBracket ratingAssetBracketA = bVarM0.a(bVar.F());
                        if (iVar.f58704c == BusinessLine.Dineout) {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.NEW;
                        } else {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
                        }
                        RatingAssetBracket ratingAssetBracket2 = ratingAssetBracket;
                        iVar.M0();
                        ConfigurableRatingType configurableRatingType = ConfigurableRatingType.FILLED;
                        iVar.M0();
                        String strF = bVar.F();
                        if (strF == null) {
                            strF = "--";
                        }
                        return new in.swiggy.dls.componentkit.rating.b(ratingAssetBracketA, ratingAssetBracket2, configurableRatingType, strF.concat(iVar.T0()), in.swiggy.android.commonsui.ui.g.dimen_12dp);
                    default:
                        return iVar.a1().e(iVar.f58704c, null, iVar.j());
                }
            }
        });
        this.D = new ObservableField();
        this.E = new ObservableField();
        this.F = new ObservableBoolean(false);
        this.G = new ObservableField();
        this.H = new ObservableBoolean(false);
        this.I = new ObservableField();
        in.swiggy.android.tejas.feature.search.suggestions.model.g gVarL = this.s.l();
        this.J = (gVarL == null || (strB = gVarL.b()) == null) ? "" : strB;
        in.swiggy.android.tejas.feature.search.suggestions.model.g gVarL2 = this.s.l();
        String strB2 = gVarL2 != null ? gVarL2.b() : null;
        this.K = !(strB2 == null || strB2.length() == 0);
        in.swiggy.android.tejas.feature.search.suggestions.model.g gVarL3 = this.s.l();
        String strF = p.f(gVarL3 != null ? gVarL3.c() : null);
        this.L = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF == null ? "negative" : strF, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        this.M = new ObservableBoolean(false);
        this.N = new ObservableField();
        this.O = new ObservableBoolean(false);
        this.P = new ObservableBoolean(false);
        this.Q = new ObservableField();
        this.R = new ObservableField(TextStyle.BODY2_BOLD);
        TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        this.S = new ObservableField(textColor);
        this.T = new ObservableBoolean(false);
        this.U = new ObservableBoolean(false);
        this.V = new ObservableField();
        this.W = new ObservableField(LabelFont.DlsBody2Regular);
        this.X = new ObservableField(textColor);
        IconColor iconColor = IconColor.TEXT_COLOR_MED_EMPHASIS;
        this.Y = new ObservableField(iconColor);
        this.Z = new ObservableField(Boolean.FALSE);
        this.c0 = new ObservableInt();
        this.p0 = new ObservableBoolean(false);
        this.A0 = new ObservableBoolean(false);
        this.C0 = new ObservableField();
        this.c1 = new ObservableBoolean(false);
        this.e1 = new ObservableBoolean(false);
        this.g1 = new ObservableBoolean(false);
        this.p1 = new ObservableField();
        this.x1 = new ObservableBoolean(false);
        this.y1 = new ObservableBoolean(false);
        this.A1 = new ObservableField();
        this.C1 = new ObservableBoolean(false);
        this.T1 = new ObservableBoolean(false);
        this.U1 = new ObservableField();
        this.V1 = new ObservableBoolean(false);
        this.W1 = new ObservableBoolean(false);
        this.X1 = new ObservableField();
        this.Y1 = new ObservableBoolean(false);
        in.swiggy.android.tejas.feature.search.suggestions.model.i iVarC = this.s.C();
        IconType iconTypeC = iVarC != null ? iVarC.c() : null;
        IconType iconType = IconType.ICON_TYPE_EXPRESS;
        if (iconTypeC == iconType) {
            String strD = this.s.D();
            strD = strD == null ? "" : strD;
            Locale locale = Locale.getDefault();
            locale.getClass();
            String upperCase = strD.toUpperCase(locale);
            upperCase.getClass();
            if (upperCase.equals("BLACK")) {
                textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
            }
        }
        this.Z1 = textColor;
        in.swiggy.android.tejas.feature.search.suggestions.model.i iVarC2 = this.s.C();
        if ((iVarC2 != null ? iVarC2.c() : null) != iconType) {
            textStyle = TextStyle.BODY2_REGULAR;
        } else {
            String strD2 = this.s.D();
            strD2 = strD2 == null ? "" : strD2;
            Locale locale2 = Locale.getDefault();
            locale2.getClass();
            String upperCase2 = strD2.toUpperCase(locale2);
            upperCase2.getClass();
            if (upperCase2.equals("BLACK")) {
                textStyle = TextStyle.BODY2_MEDIUM;
            } else {
                textStyle = TextStyle.BODY2_REGULAR;
            }
        }
        this.a2 = textStyle;
        in.swiggy.android.tejas.feature.search.suggestions.model.i iVarC3 = this.s.C();
        if ((iVarC3 != null ? iVarC3.c() : null) == iconType) {
            String strD3 = this.s.D();
            strD3 = strD3 == null ? "" : strD3;
            Locale locale3 = Locale.getDefault();
            locale3.getClass();
            String upperCase3 = strD3.toUpperCase(locale3);
            upperCase3.getClass();
            if (upperCase3.equals("BLACK")) {
                iconColor = IconColor.COLOR_SECONDARY_ONE_BLCK;
            }
        }
        this.b2 = iconColor;
        this.c2 = new ObservableField();
        this.d2 = new ObservableBoolean(false);
        this.e2 = new ObservableField();
        this.f2 = new ObservableBoolean(false);
        this.g2 = new ObservableField();
        this.h2 = new ObservableBoolean(false);
        this.i2 = new ObservableBoolean(false);
        final int i7 = 4;
        this.j2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                RatingAssetBracket ratingAssetBracket;
                int i8 = i7;
                i iVar = this.b;
                switch (i8) {
                    case 0:
                        int iQ = s.w(iVar.d1()) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        k kVarU0 = iVar.U0();
                        if (iVar.f58704c != BusinessLine.Events) {
                            iQ = com.bumptech.glide.d.Q();
                        }
                        return new ObservableField(kVarU0.f(iQ));
                    case 1:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 2:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 3:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_0_5dp));
                    case 4:
                        String str2 = iVar.J;
                        return str2.length() > 0 ? w.m(str2, ", ", iVar.U0().getString(in.swiggy.android.searchsuggestion.commons.c.view_similar_restaurants)) : "";
                    case 5:
                        in.swiggy.android.apputils.configurablerating.b bVarM0 = iVar.M0();
                        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = iVar.s;
                        RatingAssetBracket ratingAssetBracketA = bVarM0.a(bVar.F());
                        if (iVar.f58704c == BusinessLine.Dineout) {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.NEW;
                        } else {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
                        }
                        RatingAssetBracket ratingAssetBracket2 = ratingAssetBracket;
                        iVar.M0();
                        ConfigurableRatingType configurableRatingType = ConfigurableRatingType.FILLED;
                        iVar.M0();
                        String strF2 = bVar.F();
                        if (strF2 == null) {
                            strF2 = "--";
                        }
                        return new in.swiggy.dls.componentkit.rating.b(ratingAssetBracketA, ratingAssetBracket2, configurableRatingType, strF2.concat(iVar.T0()), in.swiggy.android.commonsui.ui.g.dimen_12dp);
                    default:
                        return iVar.a1().e(iVar.f58704c, null, iVar.j());
                }
            }
        });
        this.k2 = new StringBuilder();
        this.l2 = new androidx.compose.animation.graphics.res.e(9);
        this.m2 = "";
        this.n2 = "";
        this.o2 = SearchEntryPoint.FOOD;
        this.p2 = new ObservableField("");
        this.q2 = "";
        this.r2 = new ObservableField();
        this.s2 = new ObservableField(ASViewSimilarRxVariants.DEFAULT.getTextColor());
        this.t2 = new ObservableBoolean(false);
        final int i8 = 5;
        this.u2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                RatingAssetBracket ratingAssetBracket;
                int i9 = i8;
                i iVar = this.b;
                switch (i9) {
                    case 0:
                        int iQ = s.w(iVar.d1()) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        k kVarU0 = iVar.U0();
                        if (iVar.f58704c != BusinessLine.Events) {
                            iQ = com.bumptech.glide.d.Q();
                        }
                        return new ObservableField(kVarU0.f(iQ));
                    case 1:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 2:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 3:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_0_5dp));
                    case 4:
                        String str2 = iVar.J;
                        return str2.length() > 0 ? w.m(str2, ", ", iVar.U0().getString(in.swiggy.android.searchsuggestion.commons.c.view_similar_restaurants)) : "";
                    case 5:
                        in.swiggy.android.apputils.configurablerating.b bVarM0 = iVar.M0();
                        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = iVar.s;
                        RatingAssetBracket ratingAssetBracketA = bVarM0.a(bVar.F());
                        if (iVar.f58704c == BusinessLine.Dineout) {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.NEW;
                        } else {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
                        }
                        RatingAssetBracket ratingAssetBracket2 = ratingAssetBracket;
                        iVar.M0();
                        ConfigurableRatingType configurableRatingType = ConfigurableRatingType.FILLED;
                        iVar.M0();
                        String strF2 = bVar.F();
                        if (strF2 == null) {
                            strF2 = "--";
                        }
                        return new in.swiggy.dls.componentkit.rating.b(ratingAssetBracketA, ratingAssetBracket2, configurableRatingType, strF2.concat(iVar.T0()), in.swiggy.android.commonsui.ui.g.dimen_12dp);
                    default:
                        return iVar.a1().e(iVar.f58704c, null, iVar.j());
                }
            }
        });
        final int i9 = 6;
        this.v2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.g
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                RatingAssetBracket ratingAssetBracket;
                int i10 = i9;
                i iVar = this.b;
                switch (i10) {
                    case 0:
                        int iQ = s.w(iVar.d1()) ? in.swiggy.dls.componentkit.f.dls_ck_events_placeholder_dark : in.swiggy.dls.componentkit.f.dls_ck_events_placeholder;
                        k kVarU0 = iVar.U0();
                        if (iVar.f58704c != BusinessLine.Events) {
                            iQ = com.bumptech.glide.d.Q();
                        }
                        return new ObservableField(kVarU0.f(iQ));
                    case 1:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 2:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_56dp));
                    case 3:
                        return new ObservableInt((int) iVar.U0().s(in.swiggy.android.commonsui.ui.g.dimen_0_5dp));
                    case 4:
                        String str2 = iVar.J;
                        return str2.length() > 0 ? w.m(str2, ", ", iVar.U0().getString(in.swiggy.android.searchsuggestion.commons.c.view_similar_restaurants)) : "";
                    case 5:
                        in.swiggy.android.apputils.configurablerating.b bVarM0 = iVar.M0();
                        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = iVar.s;
                        RatingAssetBracket ratingAssetBracketA = bVarM0.a(bVar.F());
                        if (iVar.f58704c == BusinessLine.Dineout) {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.NEW;
                        } else {
                            iVar.M0();
                            ratingAssetBracket = RatingAssetBracket.EXPERIMENT_OFF;
                        }
                        RatingAssetBracket ratingAssetBracket2 = ratingAssetBracket;
                        iVar.M0();
                        ConfigurableRatingType configurableRatingType = ConfigurableRatingType.FILLED;
                        iVar.M0();
                        String strF2 = bVar.F();
                        if (strF2 == null) {
                            strF2 = "--";
                        }
                        return new in.swiggy.dls.componentkit.rating.b(ratingAssetBracketA, ratingAssetBracket2, configurableRatingType, strF2.concat(iVar.T0()), in.swiggy.android.commonsui.ui.g.dimen_12dp);
                    default:
                        return iVar.a1().e(iVar.f58704c, null, iVar.j());
                }
            }
        });
        new in.swiggy.android.analytics.attribution.b("presearch", this.s.M(), this.n2, "auto_suggest", new in.swiggy.android.analytics.attribution.a(null, null, Integer.valueOf(this.b), null, null, this.m2, null, null, null, null, null, null, null, null, 16347), 32);
        this.w2 = new AnalyticsData(this.f58707f ? "presearch_irctc" : this.f58704c == BusinessLine.Gifting ? "presearch-gifting" : "presearch", this.s.S(), K0(this.f58703a), null, "click-auto-suggest-result", Integer.valueOf(this.b), null, null, 128, null);
    }

    public static String F0(String str, String str2) {
        Object failure;
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = new JSONObject(str).optString(str2);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        String str3 = (String) failure;
        if (str3 == null || StringsKt.T(str3)) {
            return null;
        }
        return str3;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        if (this.f58704c == BusinessLine.Instamart) {
            Map map = cVar.o;
            map.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            Function0 function0 = this.f58706e;
            ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
            if (arrayList != null) {
            }
            in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = this.s;
            String strS = bVar.T() == SuggestionsType.SUGGESTION_TYPE_OTHERS ? this.m2 : bVar.S();
            if (strS == null) {
                strS = "-";
            }
            linkedHashMap.put("suggestionText", strS);
            cVar.o = linkedHashMap;
            cVar.f30022h = this.m2;
        }
        return cVar;
    }

    public final ObservableInt I0() {
        return this.o;
    }

    public final String K0(in.swiggy.android.tejas.feature.search.suggestions.model.f fVar) {
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        AnalyticsData analyticsData3;
        AnalyticsData analyticsData4;
        in.swiggy.android.tejas.feature.search.suggestions.model.b bVarA;
        CTA ctaI;
        String context = null;
        String link = (fVar == null || (bVarA = fVar.a()) == null || (ctaI = bVarA.I()) == null) ? null : ctaI.getLink();
        boolean z = false;
        if (link != null && !StringsKt.T(link)) {
            try {
                String queryParameter = Uri.parse(link).getQueryParameter("subPage");
                if (queryParameter != null && queryParameter.equalsIgnoreCase("DINEOUT_RESTAURANT_SCAN_PAYMENT")) {
                    z = true;
                }
            } catch (Exception unused) {
            }
        }
        SearchEntryPoint searchEntryPoint = this.o2;
        String entryPointName = this.f58707f ? searchEntryPoint.getEntryPointName() : searchEntryPoint.name();
        if (this.o2 == SearchEntryPoint.EVENTS) {
            String context2 = (fVar == null || (analyticsData4 = fVar.getAnalyticsData()) == null) ? null : analyticsData4.getContext();
            if (context2 != null && context2.length() != 0) {
                if (fVar == null || (analyticsData3 = fVar.getAnalyticsData()) == null) {
                    return null;
                }
                return analyticsData3.getContext();
            }
        }
        String str = this.n2;
        String str2 = this.m2;
        ObservableField observableField = this.p2;
        String str3 = (String) observableField.b;
        String str4 = str3 == null ? "" : str3;
        String strValueOf = String.valueOf(this.s.T());
        String str5 = (String) observableField.b;
        String str6 = str5 == null ? "" : str5;
        String str7 = z ? "Scan QR" : null;
        String strQ = h0.q(new in.swiggy.android.searchsuggestion.commons.e(str, str2, str4, entryPointName, strValueOf, str6, null, str7 == null ? "" : str7, null, this.q2, 320));
        if (this.o2 == SearchEntryPoint.INSTAMART) {
            String strF0 = F0((fVar == null || (analyticsData2 = fVar.getAnalyticsData()) == null) ? null : analyticsData2.getContext(), "adTrackingId");
            if (strF0 != null && !StringsKt.T(strF0)) {
                String strB = in.swiggy.android.searchutils.c.b(strQ, "adTrackingId", strF0);
                if (fVar != null && (analyticsData = fVar.getAnalyticsData()) != null) {
                    context = analyticsData.getContext();
                }
                String strF1 = F0(context, "assid");
                if (strF1 == null) {
                    strF1 = "";
                }
                return in.swiggy.android.searchutils.c.d(strB, "assid", strF1);
            }
        }
        return strQ;
    }

    public final in.swiggy.android.apputils.configurablerating.b M0() {
        in.swiggy.android.apputils.configurablerating.b bVar = this.f58714m;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("configurableRatingUtil");
        throw null;
    }

    public final in.swiggy.android.commons.utils.contextservice.c P0() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f58711j;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final Haptic P2() {
        return Haptic.Weak;
    }

    public final in.swiggy.android.tejas.feature.search.suggestions.model.f Q0() {
        return this.f58703a;
    }

    public final ObservableField R0() {
        return this.r;
    }

    public final String T0() {
        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = this.s;
        String strG = bVar.G();
        return (strG == null || StringsKt.T(strG)) ? "" : w.k(" ", U0().d(n.enclosing_brackets, bVar.G()));
    }

    public final k U0() {
        k kVar = this.f58710i;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final ObservableInt V0() {
        return this.p;
    }

    public final ObservableInt X0() {
        return this.z;
    }

    public final ObservableField Y0() {
        return this.q;
    }

    public final d0 a1() {
        d0 d0Var = this.f58709h;
        if (d0Var != null) {
            return d0Var;
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    public final ThemeType d1() {
        return (ThemeType) this.v2.getF87262a();
    }

    public final int f1() {
        return this.u;
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final boolean g2() {
        return true;
    }

    /* JADX WARN: Failed to calculate best type for var: r10v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v3 ??, new type: in.swiggy.android.searchsuggestion.commons.enums.ASViewSimilarRxVariants
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: in.swiggy.android.searchsuggestion.commons.enums.ASViewSimilarRxVariants
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v5 ??, new type: in.swiggy.android.searchsuggestion.commons.enums.ASViewSimilarRxVariants
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: in.swiggy.android.searchsuggestion.commons.enums.ASViewSimilarRxVariants
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v7 ??, new type: in.swiggy.android.searchsuggestion.commons.enums.ASViewSimilarRxVariants
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v0 ??, new type: in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v0 ??, new type: in.swiggy.android.tejas.feature.search.suggestions.model.b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v0 ??, new type: in.swiggy.android.tejas.feature.search.suggestions.model.b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v126 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v126 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v129 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v129 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v132 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v132 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v185 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v185 ??, new type: in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v39 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v39 ??, new type: in.swiggy.android.tejas.feature.search.suggestions.model.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v39 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v39 ??, new type: in.swiggy.android.tejas.feature.search.suggestions.model.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v40 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v40 ??, new type: in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v40 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v40 ??, new type: in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v63 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v63 ??, new type: in.swiggy.android.tejas.feature.search.suggestions.model.g
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v64 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v64 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v65 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v65 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v68 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v68 ??, new type: in.swiggy.android.tejas.feature.search.suggestions.model.g
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v69 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v69 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v70 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v70 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v75 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v75 ??, new type: in.swiggy.android.tejas.feature.search.suggestions.model.g
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v76 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v76 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v77 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v77 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r34v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v4 ??, new type: in.swiggy.android.commons.utils.contextservice.b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r37v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r37v2 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r37v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r37v3 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r37v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r37v4 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v22 ??, new type: in.swiggy.android.tejas.feature.search.suggestions.model.g
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v24 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v37 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v37 ??, new type: in.swiggy.android.searchsuggestion.commons.enums.ASViewSimilarRxVariants[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v21 ??, new type: in.swiggy.android.tejas.feature.search.suggestions.model.h
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v22 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v22 ??, new type: in.swiggy.android.tejas.feature.search.suggestions.model.h
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v24 ??, new type: in.swiggy.android.tejas.feature.search.suggestions.model.h
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v40 ??, new type: java.lang.Enum
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderAllow(TypeUpdate.java:66)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryWiderObjects(FixTypesVisitor.java:795)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:249)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public void init() {
        /*
            Method dump skipped, instruction units count: 2034
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.mxn.feature.dineout.viewModels.searchsuggestions.i.init():void");
    }

    public String j() {
        return this.f58705d;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f58712k;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public AnalyticsData l() {
        return this.w2;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        in.swiggy.android.listingkit.handlers.a aVar;
        Map<String, String> extraData;
        String str;
        String strValueOf;
        String str2;
        Map<String, String> extraData2;
        Map<String, String> extraData3;
        in.swiggy.android.listingkit.handlers.a aVar2;
        HashMap mapE = null;
        if (this.o2 == SearchEntryPoint.DINEOUT && in.swiggy.android.mndutils.litemode.a.b) {
            CTA ctaP = this.s.p();
            String link = ctaP != null ? ctaP.getLink() : null;
            if (link == null || StringsKt.T(link)) {
                return;
            }
        }
        l().setContext(K0(this.f58703a));
        super.onClick();
        int i2 = h.f58702c[this.o2.ordinal()];
        if (i2 == 1) {
            in.swiggy.android.tejas.feature.search.suggestions.model.f fVar = this.f58703a;
            if ((fVar.a().T() == SuggestionsType.SUGGESTION_TYPE_INSTAMART_BRAND || fVar.a().T() == SuggestionsType.SUGGESTION_TYPE_INSTAMART_HYBRID || fVar.a().T() == SuggestionsType.SUGGESTION_TYPE_INSTAMART_CATEGORY || fVar.a().T() == SuggestionsType.SUGGESTION_TYPE_INSTAMART_PRODUCT || fVar.a().T() == SuggestionsType.SUGGESTION_TYPE_INSTAMART) && (aVar = this.n) != null) {
                aVar.Q0(fVar);
            }
        } else if (i2 == 2 || i2 == 3) {
            in.swiggy.android.tejas.feature.search.suggestions.model.f fVar2 = this.f58703a;
            if ((fVar2.a().T() == SuggestionsType.SUGGESTION_TYPE_EVENT_CATEGORY || fVar2.a().T() == SuggestionsType.SUGGESTION_TYPE_DINEOUT_RESTAURANT || fVar2.a().T() == SuggestionsType.SUGGESTION_TYPE_EVENT) && (aVar2 = this.n) != null) {
                aVar2.Q0(fVar2);
            }
        }
        if (this.o2 == SearchEntryPoint.INSTAMART) {
            Pair pair = new Pair("screenName", "store-menu-search-suggestion-instamart");
            in.swiggy.android.tejas.feature.search.suggestions.model.b bVarA = this.f58703a.a();
            bVarA.getClass();
            SuggestionsType suggestionsTypeT = bVarA.T();
            int i3 = suggestionsTypeT == null ? -1 : in.swiggy.android.searchutils.b.f64236c[suggestionsTypeT.ordinal()];
            Pair pair2 = new Pair("tag", i3 != 1 ? i3 != 2 ? "suggestion" : "show_all" : "collection");
            String strS = this.f58703a.a().S();
            if (strS == null) {
                strS = "-";
            }
            Pair pair3 = new Pair("destinationId", strS);
            AnalyticsData analyticsData = this.f58703a.getAnalyticsData();
            if (analyticsData == null || (extraData3 = analyticsData.getExtraData()) == null || (strValueOf = extraData3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION)) == null) {
                strValueOf = Integer.valueOf(this.b);
            }
            Pair pair4 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, strValueOf.toString());
            AnalyticsData analyticsDataC = this.f58703a.a().c();
            if (analyticsDataC == null || (extraData2 = analyticsDataC.getExtraData()) == null || (str2 = extraData2.get("personalized")) == null) {
                str2 = "F";
            }
            mapE = p0.e(pair, pair2, pair3, pair4, new Pair("personalized", str2));
        }
        for (String str3 : a0.j("l1NodeVal", "l2NodeVal", "searchType")) {
            AnalyticsData analyticsData2 = this.f58703a.getAnalyticsData();
            if (analyticsData2 != null && (extraData = analyticsData2.getExtraData()) != null && (str = extraData.get(str3)) != null && mapE != null) {
            }
        }
        this.l2.invoke(this.s, this.n2, mapE, SRPSourceScreen.SUGGESTION);
    }

    public /* synthetic */ i(in.swiggy.android.tejas.feature.search.suggestions.model.f fVar, int i2, BusinessLine businessLine, String str, Function0 function0, int i3) {
        this(fVar, i2, businessLine, str, (i3 & 16) != 0 ? null : function0, false);
    }
}
