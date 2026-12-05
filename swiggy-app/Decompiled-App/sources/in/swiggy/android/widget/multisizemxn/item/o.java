package in.swiggy.android.widget.multisizemxn.item;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.CropType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.listingkit.interfaces.v;
import in.swiggy.android.referral.y;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements in.swiggy.android.widget.multisizemxn.view.b, s, in.swiggy.android.listingkit.interfaces.d, in.swiggy.android.listingkit.interfaces.f, in.swiggy.android.mvvm.recyclerview.adapter.f {
    public static final String c1 = n.class.getSimpleName();
    public final boolean A;
    public final Lazy A0;
    public final boolean B;
    public final int C;
    public final Lazy C0;
    public final int D;
    public final Lazy E;
    public final String F;
    public final ObservableBoolean G;
    public final ObservableField H;
    public final LabelFont I;
    public final ObservableBoolean J;
    public final ObservableFloat K;
    public final ObservableInt L;
    public final ObservableInt M;
    public final Lazy N;
    public final HashMap O;
    public final Lazy P;
    public final float Q;
    public final float R;
    public final float S;
    public final float T;
    public final Lazy U;
    public final long V;
    public final String W;
    public final Uri X;
    public final Lazy Y;
    public final Lazy Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridImageItem f75966a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f75967c;
    public final String c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.jvm.functions.d f75968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f75970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f75971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f75972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f75973i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f75974j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f75975k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f75976l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.multisizemxn.view.f f75977m;
    public final SharedPreferences n;
    public final in.swiggy.android.tejas.feature.home.model.staggeredgrid.g o;
    public final in.swiggy.android.listingkit.handlers.c p;
    public final Lazy p0;
    public final in.swiggy.android.mndutils.h q;
    public final in.swiggy.android.mndutils.n r;
    public final IFeatureFlags s;
    public final v t;
    public final HashMap u;
    public final BusinessLine v;
    public final ThemeType w;
    public final String x;
    public final in.swiggy.android.tejas.feature.home.model.staggeredgrid.a y;
    public final CropType z;

    public o(GridImageItem gridImageItem, String str, in.swiggy.android.commons.utils.contextservice.c cVar, kotlin.jvm.functions.d dVar, in.swiggy.android.analytics.interfaces.a aVar, int i2, in.swiggy.android.mvvm.services.k kVar, String str2, String str3, int i3, LinkedHashMap linkedHashMap, in.swiggy.android.cappingsdk.b bVar, in.swiggy.android.widget.multisizemxn.view.f fVar, in.swiggy.android.analytics.newrelic.b bVar2, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar3, in.swiggy.android.tejas.feature.home.model.staggeredgrid.g gVar, in.swiggy.android.listingkit.handlers.c cVar2, in.swiggy.android.mndutils.h hVar, in.swiggy.android.mndutils.n nVar, IFeatureFlags iFeatureFlags, v vVar, HashMap map, BusinessLine businessLine, ThemeType themeType, TextInfoV2 textInfoV2, String str4, String str5, in.swiggy.android.tejas.feature.home.model.staggeredgrid.a aVar2, CornerRadius cornerRadius, CropType cropType, boolean z, boolean z2) {
        int iF;
        LabelFont font;
        cVar.getClass();
        aVar.getClass();
        kVar.getClass();
        str2.getClass();
        bVar.getClass();
        bVar2.getClass();
        sharedPreferences.getClass();
        bVar3.getClass();
        hVar.getClass();
        nVar.getClass();
        iFeatureFlags.getClass();
        themeType.getClass();
        cropType.getClass();
        this.f75966a = gridImageItem;
        this.b = str;
        this.f75967c = cVar;
        this.f75968d = dVar;
        this.f75969e = aVar;
        this.f75970f = i2;
        this.f75971g = kVar;
        this.f75972h = str2;
        this.f75973i = str3;
        this.f75974j = i3;
        this.f75975k = linkedHashMap;
        this.f75976l = bVar;
        this.f75977m = fVar;
        this.n = sharedPreferences;
        this.o = gVar;
        this.p = cVar2;
        this.q = hVar;
        this.r = nVar;
        this.s = iFeatureFlags;
        this.t = vVar;
        this.u = map;
        this.v = businessLine;
        this.w = themeType;
        this.x = str5;
        this.y = aVar2;
        this.z = cropType;
        this.A = z2;
        int i4 = 0;
        this.B = businessLine == BusinessLine.Dineout && z;
        int i5 = (int) fVar.f76010a;
        this.C = i5;
        int i6 = (int) fVar.b;
        this.D = i6;
        this.E = LazyKt.lazy(new k(this, i4));
        this.F = gridImageItem.getAltCTAText();
        this.G = new ObservableBoolean(true);
        this.H = new ObservableField(textInfoV2 != null ? textInfoV2.getTitle() : null);
        this.I = (textInfoV2 == null || (font = textInfoV2.getFont()) == null) ? LabelFont.DlsSubHeader1Bold : font;
        this.J = new ObservableBoolean(false);
        this.K = new ObservableFloat(1.0f);
        ObservableInt observableInt = new ObservableInt();
        observableInt.f(com.facebook.appevents.internal.e.Q(str4, 0));
        this.L = observableInt;
        if (Intrinsics.e(gridImageItem.getAction().getType(), "SELECTION")) {
            iF = 0;
        } else {
            iF = in.swiggy.android.dlsutils.e.f(aVar2 != null ? aVar2.a() : null, "background_secondary_alpha");
        }
        this.M = new ObservableInt(iF);
        this.N = LazyKt.lazy(new k(this, 2));
        this.O = p0.e(new Pair("bannerId", gridImageItem.getId()), new Pair("widgetId", str));
        this.P = LazyKt.lazy(new k(this, 3));
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.Q = in.swiggy.android.utils.k.d(cornerRadius != null ? cornerRadius.getTopLeft() : 0.0f, cVar);
        this.R = in.swiggy.android.utils.k.d(cornerRadius != null ? cornerRadius.getTopRight() : 0.0f, cVar);
        this.S = in.swiggy.android.utils.k.d(cornerRadius != null ? cornerRadius.getBottomRight() : 0.0f, cVar);
        this.T = in.swiggy.android.utils.k.d(cornerRadius != null ? cornerRadius.getBottomLeft() : f2, cVar);
        this.U = LazyKt.lazy(new k(this, 4));
        String value = iFeatureFlags.getValue("backup_asset_timer");
        this.V = Long.parseLong(value == null ? "6000" : value);
        String strQ = in.swiggy.android.restaurantlistingpage.repeatitems.e.q(String.valueOf(gridImageItem.getAction().getLink()), String.valueOf(i5), String.valueOf(i6));
        this.W = strQ;
        this.X = (com.facebook.appevents.j.O(iFeatureFlags.getValue("show_backup_asset_kill_switch"), false) || StringsKt.T(strQ)) ? Uri.parse("") : ((in.swiggy.android.commons.utils.contextservice.b) cVar).G(strQ);
        this.Y = LazyKt.lazy(new k(this, 5));
        this.Z = LazyKt.lazy(new y(26, this, bVar2, bVar3));
        this.c0 = androidx.compose.ui.unit.a.g();
        this.p0 = LazyKt.lazy(new k(this, 6));
        this.A0 = LazyKt.lazy(new k(this, 7));
        this.C0 = LazyKt.lazy(new k(this, 8));
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final Haptic P2() {
        return Haptic.Weak;
    }

    @Override // in.swiggy.android.listingkit.interfaces.f
    public final void a(boolean z) {
        ((g) this.Z.getF87262a()).a(z);
    }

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
    public final void b() {
        String link;
        String link2;
        String strM;
        in.swiggy.android.listingkit.handlers.c cVar;
        String str = this.f75972h;
        boolean zE = Intrinsics.e(str, "ux4-home-page");
        int i2 = this.f75974j;
        if (zE) {
            i2++;
        }
        GridImageItem gridImageItem = this.f75966a;
        String link3 = gridImageItem.getAction().getLink();
        CTA action = gridImageItem.getAction();
        str.getClass();
        action.getClass();
        String str2 = "&";
        if ((str.equals("explore") || str.equals("presearch")) && (((link = action.getLink()) != null && StringsKt.K(link, "swiggy://search", false)) || ((link2 = action.getLink()) != null && StringsKt.K(link2, "swiggy://explore", false)))) {
            if (link3 != null && !StringsKt.K(link3, "?", false)) {
                str2 = "?";
            }
            strM = w.m(androidx.camera.camera2.internal.l.o(link3, str2), "randomTrackingId=", this.c0);
        } else {
            strM = gridImageItem.getAction().getLink();
            if (strM == null) {
                strM = "";
            }
            if (StringsKt.K(strM, "SWIGGY_ONE", false)) {
                strM = com.airbnb.lottie.compose.a.n(strM.concat(StringsKt.K(strM, "?", false) ? "&" : "?"), "source_widget_type=", this.b, "&source_banner_id=", gridImageItem.getId());
            }
        }
        ArrayList arrayListX = null;
        if (!Intrinsics.e(gridImageItem.getAction().getType(), "SELECTION")) {
            if (this.v == BusinessLine.Instamart) {
                HashMap map = new HashMap();
                map.putAll(this.f75975k);
                map.put("screenName", str);
                arrayListX = n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
                map.remove("storeId");
                arrayListX.add(map);
            }
            this.f75968d.invoke(gridImageItem.getAction().getType(), in.swiggy.android.widget.grid.rxcards.view.di.b.K(i2, this.f75970f + 1, strM), p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.TRUE)), arrayListX);
            return;
        }
        ObservableBoolean observableBoolean = this.J;
        boolean z = observableBoolean.b;
        observableBoolean.f(!z);
        Lazy lazy = this.N;
        ObservableFloat observableFloat = this.K;
        ObservableInt observableInt = this.M;
        if (z) {
            observableInt.f(0);
            ((ObservableFloat) lazy.getF87262a()).f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            observableFloat.f(1.0f);
        } else {
            in.swiggy.android.tejas.feature.home.model.staggeredgrid.a aVar = this.y;
            observableInt.f(in.swiggy.android.dlsutils.e.f(aVar != null ? aVar.a() : null, "color_primary"));
            ((ObservableFloat) lazy.getF87262a()).f(aVar != null ? in.swiggy.android.utils.k.d(aVar.b(), this.f75967c) : 2.0f);
            observableFloat.f(0.9f);
        }
        String link4 = gridImageItem.getAction().getLink();
        if (link4 == null || (cVar = this.p) == null) {
            return;
        }
        cVar.l2(gridImageItem.getId(), link4, observableBoolean.b);
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final boolean g2() {
        return true;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        g gVar = (g) this.Z.getF87262a();
        boolean zBooleanValue = ((Boolean) gVar.A.getF87262a()).booleanValue();
        Handler handler = gVar.f75940l;
        if (!zBooleanValue) {
            handler.removeCallbacksAndMessages(null);
            return;
        }
        handler.removeCallbacksAndMessages(null);
        e eVar = gVar.o;
        in.swiggy.android.tejas.feature.home.model.staggeredgrid.g gVar2 = gVar.f75930a;
        handler.postDelayed(eVar, (gVar2 != null ? gVar2.a() : 0L) * 1000);
    }

    @Override // in.swiggy.android.widget.multisizemxn.view.b
    public final in.swiggy.android.widget.multisizemxn.view.f k2() {
        return this.f75977m;
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        Lazy lazy = this.p0;
        if (!((in.swiggy.android.widget.multisizemxn.item.analytics.b) lazy.getF87262a()).f55415c) {
            CappingMode cappingMode = CappingMode.VIEW;
            GridImageItem gridImageItem = this.f75966a;
            String id = gridImageItem.getId();
            String entityType = gridImageItem.getEntityType();
            if (entityType == null) {
                entityType = "";
            }
            this.f75976l.c(cappingMode, new in.swiggy.android.cappingsdk.a(id, entityType, gridImageItem.getFrequencyCapping(), false));
        }
        ((in.swiggy.android.widget.multisizemxn.item.analytics.b) lazy.getF87262a()).m(this.f75975k);
    }

    @Override // in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        String queryParameter;
        GridImageItem gridImageItem = this.f75966a;
        if (Intrinsics.e(gridImageItem.getAction().getType(), "SELECTION")) {
            String link = gridImageItem.getAction().getLink();
            if (link == null) {
                link = "";
            }
            try {
                queryParameter = Uri.parse(link).getQueryParameter("interest_tag");
                if (queryParameter == null) {
                    queryParameter = "";
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.h(c1, e2.getMessage());
            }
            this.f75969e.d(this.f75969e.f(9999, this.f75972h, "vibe_selection", "-", in.swiggy.android.tejas.commons.utils.a.a().c(p0.e(new Pair("interests_selected", queryParameter)))));
        }
        Lazy lazy = this.A0;
        in.swiggy.android.widget.multisizemxn.item.analytics.a aVar = (in.swiggy.android.widget.multisizemxn.item.analytics.a) lazy.getF87262a();
        LinkedHashMap linkedHashMap = this.f75975k;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        HashMap map = this.u;
        if (map != null) {
            linkedHashMap2.putAll(map);
        }
        aVar.Z0(linkedHashMap2);
        in.swiggy.android.listingkit.interfaces.c.d0((in.swiggy.android.widget.multisizemxn.item.analytics.a) lazy.getF87262a(), this.b, null, linkedHashMap, 6);
        b();
        CappingMode cappingMode = CappingMode.CLICK;
        String id = gridImageItem.getId();
        String entityType = gridImageItem.getEntityType();
        this.f75976l.c(cappingMode, new in.swiggy.android.cappingsdk.a(id, entityType != null ? entityType : "", gridImageItem.getFrequencyCapping(), false));
    }
}
