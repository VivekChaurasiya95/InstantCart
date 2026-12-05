package in.swiggy.android.track.v4.viewmodels.widgetvm;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.GradientDirection;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.track.v4.data.immersiveads.model.TrackImmersiveMapTransition;
import in.swiggy.android.track.v4.data.popups.TrackPopupState;
import in.swiggy.android.track.v4.data.statuswidget.model.StatusWidgetMetaKeys;
import in.swiggy.android.track.v4.deeplink.model.QuickActionLoaderData;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.q {
    public final int A;
    public in.swiggy.android.analytics.interfaces.a A0;
    public final in.swiggy.android.tejas.feature.tracking.a A1;
    public final int B;
    public final z C;
    public SharedPreferences C0;
    public final MutableLiveData D;
    public final ObservableBoolean E;
    public int F;
    public int G;
    public final int H;
    public Function1 I;
    public final ObservableFloat J;
    public final ObservableFloat K;
    public final ObservableInt L;
    public final ObservableInt M;
    public final ObservableBoolean N;
    public boolean O;
    public u1 P;
    public final ObservableFloat Q;
    public final ObservableField R;
    public final ObservableField S;
    public final ObservableBoolean T;
    public final com.airbnb.lottie.f U;
    public in.swiggy.android.track.v4.data.statuswidget.model.k V;
    public final MutableLiveData W;
    public com.wibmo.threeds2.sdk.ui.g X;
    public final String Y;
    public final ObservableField Z;
    public final LinkedHashSet c0;
    public dagger.a c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.track.v4.data.statuswidget.model.n f67670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f67671e;
    public kotlinx.coroutines.flow.c0 e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f67672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67673g;
    public kotlinx.coroutines.flow.c0 g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f67676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f67677k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f67678l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f67679m;
    public final IFeatureFlags n;
    public final BusinessLine o;
    public kotlinx.coroutines.flow.c0 p;
    public String p0;
    public final Lazy p1;
    public in.swiggy.android.track.v4.viewmodels.l q;
    public in.swiggy.android.track.v4.viewmodels.m r;
    public final ObservableField s;
    public final ObservableField t;
    public final ObservableBoolean u;
    public final ObservableBoolean v;
    public final in.swiggy.android.menu.adapter.g w;
    public final int x;
    public final Lazy x1;
    public final int y;
    public final in.swiggy.android.dls.imageloading.a y1;
    public final int z;

    public d0(in.swiggy.android.track.v4.data.statuswidget.model.n nVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.track.v4.navigation.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, String str, String str2, int i2, in.swiggy.android.track.v4.viewmodels.k kVar2, IFeatureFlags iFeatureFlags, BusinessLine businessLine) {
        nVar.getClass();
        iVar.getClass();
        jVar.getClass();
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        str.getClass();
        iFeatureFlags.getClass();
        businessLine.getClass();
        this.f67670d = nVar;
        this.f67671e = iVar;
        this.f67672f = jVar;
        this.f67673g = aVar;
        this.f67674h = cVar;
        this.f67675i = kVar;
        this.f67676j = str;
        this.f67677k = str2;
        this.f67678l = i2;
        this.f67679m = kVar2;
        this.n = iFeatureFlags;
        this.o = businessLine;
        Boolean bool = Boolean.FALSE;
        this.s = new ObservableField(bool);
        this.t = new ObservableField(bool);
        int i3 = 0;
        this.u = new ObservableBoolean(false);
        this.v = new ObservableBoolean(false);
        this.w = new in.swiggy.android.menu.adapter.g(this, 2);
        Padding padding = nVar.f66660g;
        float left = padding != null ? padding.getLeft() : 16.0f;
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        this.x = com.google.android.play.core.appupdate.b.Q(left, context);
        Padding padding2 = this.f67670d.f66660g;
        this.y = com.google.android.play.core.appupdate.b.Q(padding2 != null ? padding2.getRight() : 16.0f, context);
        Padding padding3 = this.f67670d.f66660g;
        int iQ = com.google.android.play.core.appupdate.b.Q(padding3 != null ? padding3.getTop() : 16.0f, context);
        this.z = iQ;
        Padding padding4 = this.f67670d.f66660g;
        int iQ2 = com.google.android.play.core.appupdate.b.Q(padding4 != null ? padding4.getBottom() : 16.0f, context);
        this.A = iQ2;
        this.B = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_161dp) + iQ + iQ2;
        this.C = new z(this, 1);
        this.D = new MutableLiveData();
        this.E = new ObservableBoolean(com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_track_blck_ui_animation"), false));
        this.F = -1;
        this.G = -1;
        this.H = 5;
        this.J = new ObservableFloat(300.0f);
        this.K = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.L = new ObservableInt(8);
        this.M = new ObservableInt(8);
        this.N = new ObservableBoolean(false);
        this.Q = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.R = new ObservableField("");
        this.S = new ObservableField("");
        this.T = new ObservableBoolean(false);
        this.U = new com.airbnb.lottie.f(1);
        this.V = this.f67670d.f66662i;
        this.W = new MutableLiveData(V3());
        this.Y = this.f67670d.f66655a;
        this.Z = new ObservableField(bool);
        this.c0 = new LinkedHashSet();
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        this.p1 = LazyKt.lazy(new b0(this, i3));
        this.x1 = LazyKt.lazy(new b0(this, 1));
        this.y1 = new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(iVar, BucketKey$BucketKeyValue.PASSIVE, null, 2));
        a4();
        this.A1 = new in.swiggy.android.tejas.feature.tracking.a(16);
    }

    public static in.swiggy.android.dls.span.e T3(in.swiggy.android.track.v4.data.statuswidget.model.e eVar, boolean z) {
        in.swiggy.android.dls.span.e eVar2 = new in.swiggy.android.dls.span.e();
        if (eVar != null) {
            String str = eVar.f66606a;
            String str2 = eVar.f66607c;
            String str3 = eVar.b;
            String str4 = eVar.f66609e;
            if (str3 == null || str3.length() == 0 || str2 == null || str2.length() == 0) {
                eVar2.i(str);
                String strF = in.swiggy.android.commons.utils.p.f(str4);
                eVar2.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF != null ? strF : "text_color_med_emphasis", "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
                if (z) {
                    eVar2.h(TextStyleV2.BODY3_NEUTRAL_MEDIUM);
                }
            } else {
                for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar : in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, str, str3, str2)) {
                    if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                        eVar2.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                        String strF2 = in.swiggy.android.commons.utils.p.f(str4);
                        if (strF2 == null) {
                            strF2 = "text_color_med_emphasis";
                        }
                        eVar2.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF2, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
                        if (z) {
                            eVar2.h(TextStyleV2.BODY2_NEUTRAL_MEDIUM);
                        }
                    } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                        eVar2.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                        String strF3 = in.swiggy.android.commons.utils.p.f(eVar.f66608d);
                        if (strF3 == null) {
                            strF3 = "text_color_high_emphasis";
                        }
                        eVar2.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF3, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
                        if (z) {
                            eVar2.h(TextStyleV2.BODY2_NEUTRAL_BOLD);
                        }
                    }
                }
            }
        }
        return eVar2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    public static String Y3(String str, AnalyticsData analyticsData) {
        String context;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        } else {
            if (StringsKt.T(context) || context.equals("-")) {
                context = null;
            }
            if (context == null) {
                context = "{}";
            }
        }
        return in.swiggy.android.feature.egregiouscart.d.f(context, "subtext", str);
    }

    public final void R3(boolean z, boolean z2) {
        if (z) {
            u1 u1Var = this.P;
            if (Intrinsics.e(u1Var != null ? Boolean.valueOf(u1Var.a()) : null, Boolean.TRUE)) {
                S3(false);
                u1 u1Var2 = this.P;
                if (u1Var2 != null) {
                    in.swiggy.android.commons.utils.p.c(u1Var2);
                }
            }
        }
        this.t.f(Boolean.valueOf(z2));
        this.s.f(Boolean.valueOf(z));
    }

    public final void S3(boolean z) {
        this.O = true;
        this.J.f(1.0f);
        this.K.f(z ? 1.0f : 0.0f);
        this.Q.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.L.f(4);
        this.M.f(0);
    }

    public final in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d U3(int i2) {
        List list;
        in.swiggy.android.track.v4.data.statuswidget.model.d dVar;
        in.swiggy.android.track.v4.data.statuswidget.model.l lVar = this.f67670d.f66661h;
        if (lVar == null || (list = lVar.f66644f) == null || (dVar = (in.swiggy.android.track.v4.data.statuswidget.model.d) CollectionsKt.W(i2, list)) == null) {
            return null;
        }
        return new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d(new in.swiggy.android.dls.imageloading.e(dVar.b, in.swiggy.android.commonsui.utils.dls.j.b(this.f67672f, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.f67671e, 0, false, null, false, 30)), new androidx.compose.foundation.text.contextmenu.provider.d(dVar.f66605d, this, dVar.f66603a, dVar.f66604c, 23));
    }

    public final in.swiggy.dls.componentkit.orderTracking.orderStatus.models.g V3() {
        String text;
        int i2 = this.H;
        try {
            in.swiggy.android.track.v4.data.statuswidget.model.k kVar = this.V;
            if (kVar != null) {
                CTA cta = kVar.f66636a;
                int i3 = this.G;
                int iCeil = (int) Math.ceil((((double) (i3 - this.F)) / ((double) i3)) * ((double) i2));
                if (kVar.b && this.G != this.F) {
                    if (cta == null || (text = cta.getText()) == null) {
                        text = "";
                    }
                    return new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.g(text, iCeil, i2 - iCeil, new in.swiggy.android.referral.y(19, this, cta, kVar.f66639e));
                }
            }
            return null;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("TrackStatusWidgetViewModel", e2);
            return null;
        }
    }

    public final in.swiggy.android.dls.imageloading.e W3(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return new in.swiggy.android.dls.imageloading.e(str, in.swiggy.android.commonsui.utils.dls.j.b(this.f67672f, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.f67671e, 0, false, null, false, 30));
    }

    public final in.swiggy.android.analytics.interfaces.a X3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.A0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final void Z3(CTA cta, AnalyticsData analyticsData) {
        String strJ;
        String clickObjectName;
        String value;
        String context;
        this.f67673g.a(cta != null ? cta.getLink() : null, cta != null ? cta.getCtaInfo() : null, new QuickActionLoaderData(this.F, this.G));
        in.swiggy.android.analytics.interfaces.a aVarX3 = X3();
        in.swiggy.android.analytics.interfaces.a aVarX4 = X3();
        if (analyticsData == null || (strJ = analyticsData.getScreenName()) == null) {
            strJ = j();
        }
        if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
            clickObjectName = "click-status-widget";
        }
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = this.f67676j;
        }
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "-";
        }
        String str = context;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        aVar.getClass();
        aVarX3.d(aVarX4.s(strJ, clickObjectName, value, this.f67678l, str, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(this.f67677k, this.Y, extraData)));
    }

    public final void a4() {
        int i2;
        int i3;
        this.V = this.f67670d.f66662i;
        com.wibmo.threeds2.sdk.ui.g gVar = this.X;
        if (gVar != null) {
            if (gVar == null) {
                Intrinsics.l("countDownTimer");
                throw null;
            }
            gVar.cancel();
        }
        in.swiggy.android.track.v4.data.statuswidget.model.k kVar = this.V;
        if (kVar == null || !kVar.b || (i2 = kVar.f66638d) == (i3 = kVar.f66637c)) {
            return;
        }
        this.F = i2;
        this.G = i3;
        com.wibmo.threeds2.sdk.ui.g gVar2 = new com.wibmo.threeds2.sdk.ui.g(this, (i3 - i2) * 1000, 4);
        this.X = gVar2;
        gVar2.start();
    }

    /* JADX WARN: Code duplicated, block: B:310:0x0564  */
    /* JADX WARN: Code duplicated, block: B:326:0x0595  */
    /* JADX WARN: Code duplicated, block: B:345:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:71:0x0127  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r24v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [in.swiggy.dls.componentkit.lottie.a] */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [in.swiggy.dls.componentkit.orderTracking.orderStatus.models.o] */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r43v0 */
    /* JADX WARN: Type inference failed for: r43v1, types: [in.swiggy.dls.componentkit.orderTracking.orderStatus.models.c] */
    /* JADX WARN: Type inference failed for: r43v2 */
    /* JADX WARN: Type inference failed for: r55v0 */
    /* JADX WARN: Type inference failed for: r55v1, types: [in.swiggy.dls.componentkit.lottie.a] */
    /* JADX WARN: Type inference failed for: r55v2 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25, types: [in.swiggy.android.track.v4.data.statuswidget.model.b] */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r6v33, types: [in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [com.swiggy.gandalf.widgets.v2.GradientDirection] */
    /* JADX WARN: Type inference failed for: r9v37 */
    public final in.swiggy.dls.componentkit.orderTracking.orderStatus.b b4() {
        in.swiggy.dls.componentkit.orderTracking.orderStatus.b bVar;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.a aVar;
        Function1 function1;
        ?? r22;
        CtaMetaInfo meta;
        ?? oVar;
        androidx.camera.core.c iVar;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.j jVar;
        in.swiggy.android.widget.list.expandable.cta.di.a mVar;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.l lVar;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.l lVar2;
        String str;
        String str2;
        String str3;
        boolean z;
        boolean z2;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.e eVar;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.e eVar2;
        List listA;
        List listC;
        ?? cVar;
        RemoteLottieItem remoteLottieItem;
        String title;
        String title2;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.e eVar3;
        List listA2;
        GradientDrawable.Orientation orientationA;
        List listA3;
        GradientDrawable.Orientation orientationA2;
        GradientDirection gradientDirectionB;
        GradientDirection gradientDirectionB2;
        List listA4;
        GradientDrawable.Orientation orientationA3;
        List listA5;
        GradientDrawable.Orientation orientationA4;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.k kVar;
        GradientDirection gradientDirectionB3;
        GradientDirection gradientDirectionB4;
        String str4;
        androidx.camera.core.c iVar2;
        List listA6;
        String str5;
        String str6;
        ObservableBoolean observableBoolean = this.E;
        boolean z3 = observableBoolean.b;
        ObservableField observableField = this.s;
        final int i2 = 0;
        in.swiggy.dls.componentkit.orderTracking.orderStatus.b bVar2 = null;
        if (z3) {
            int iN = this.f67675i.n(in.swiggy.android.commonsui.ui.g.dimen_80dp);
            in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(this.f67672f, false, null, null, false, false, 511);
            in.swiggy.android.track.v4.data.statuswidget.model.j jVar2 = this.f67670d.b;
            String str7 = jVar2 != null ? jVar2.f66635e : null;
            if (str7 == null || str7.length() == 0) {
                this.M.f(8);
                d4();
            } else {
                if (jVar2 == null || (str5 = jVar2.f66635e) == null) {
                    str5 = "";
                }
                this.S.f(str5);
                String str8 = jVar2 != null ? jVar2.f66634d : null;
                if (str8 == null || str8.length() == 0) {
                    this.L.f(8);
                } else {
                    if (jVar2 == null || (str6 = jVar2.f66634d) == null) {
                        str6 = "";
                    }
                    this.R.f(aVarB.b(iN, iN, str6));
                    if (!Intrinsics.e(observableField.b, Boolean.FALSE)) {
                        S3(false);
                    } else if (this.O) {
                        S3(true);
                    } else {
                        this.O = true;
                        this.P = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new TrackStatusWidgetViewModel$animateScaleAndOpacity$1(this, null), 3);
                    }
                }
            }
        }
        in.swiggy.android.track.v4.data.statuswidget.model.g gVar = this.f67670d.f66663j;
        List list = gVar != null ? gVar.f66615a : null;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        String str9 = "text_color_high_emphasis";
        if (list.isEmpty()) {
            bVar = null;
            aVar = null;
        } else {
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
            int i3 = 0;
            for (Object obj : list2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    ?? r24 = bVar2;
                    kotlin.collections.a0.p();
                    throw r24;
                }
                final in.swiggy.android.track.v4.data.statuswidget.model.h hVar = (in.swiggy.android.track.v4.data.statuswidget.model.h) obj;
                String str10 = hVar.f66616a;
                in.swiggy.dls.componentkit.orderTracking.orderStatus.b bVar3 = bVar2;
                CTA cta = hVar.f66620f;
                in.swiggy.android.dls.imageloading.e eVarW3 = W3(str10);
                in.swiggy.android.dls.imageloading.e eVarW4 = W3(hVar.b);
                String str11 = hVar.f66617c;
                TextColor textColorC = in.swiggy.android.dlsutils.e.c((cta == null || (meta = cta.getMeta()) == null) ? bVar3 : meta.getCtaTextColor(), "text_color_high_emphasis");
                float f2 = hVar.f66622h;
                boolean z4 = hVar.f66618d;
                if (z4) {
                    in.swiggy.android.track.v4.data.statuswidget.model.f fVar = hVar.f66619e;
                    ?? r12 = fVar != null ? fVar.f66614a : bVar3;
                    if (r12 == 0 || r12.length() == 0) {
                        r22 = bVar3;
                    } else {
                        function1 = new Function1(this) { // from class: in.swiggy.android.track.v4.viewmodels.widgetvm.a0
                            public final /* synthetic */ d0 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Code duplicated, block: B:27:0x0056  */
                            /* JADX WARN: Code restructure failed: missing block: B:67:0x00c0, code lost:
                            
                                r15 = null;
                             */
                            @Override // kotlin.jvm.functions.Function1
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object invoke(Object obj2) {
                                String str12;
                                View view;
                                String strJ;
                                String context;
                                int i5 = i2;
                                ViewGroup viewGroup = null;
                                in.swiggy.android.track.v4.data.statuswidget.model.h hVar2 = hVar;
                                d0 d0Var = this.b;
                                WeakReference weakReference = (WeakReference) obj2;
                                switch (i5) {
                                    case 0:
                                        weakReference.getClass();
                                        in.swiggy.android.track.v4.data.statuswidget.model.f fVar2 = hVar2.f66619e;
                                        AnalyticsData analyticsData = hVar2.f66621g;
                                        if (fVar2 != null && (str12 = fVar2.f66614a) != null && (view = (View) weakReference.get()) != null) {
                                            dagger.a aVar2 = d0Var.c1;
                                            if (aVar2 == null) {
                                                Intrinsics.l("trackOrderIdRepository");
                                                throw null;
                                            }
                                            TrackOrderType trackOrderType = ((in.swiggy.android.track.v4.repository.e) aVar2.get()).b;
                                            in.swiggy.android.referral.y yVar = new in.swiggy.android.referral.y(d0Var, analyticsData, str12, 18);
                                            ComposeView composeView = com.payu.otpparser.d.b;
                                            if (composeView != null) {
                                                com.payu.otpparser.d.b = null;
                                                composeView.post(new in.swiggy.android.imOverlay.ui.b(composeView, 26));
                                            }
                                            ViewParent parent = view.getParent();
                                            if (parent instanceof ViewGroup) {
                                                ViewGroup viewGroup2 = (ViewGroup) parent;
                                                while (true) {
                                                    if (viewGroup2 == null) {
                                                        ViewParent parent2 = view.getParent();
                                                        if (parent2 instanceof ViewGroup) {
                                                            viewGroup = (ViewGroup) parent2;
                                                        }
                                                    } else if (viewGroup2 instanceof ConstraintLayout) {
                                                        viewGroup = viewGroup2;
                                                    } else {
                                                        ViewParent parent3 = viewGroup2.getParent();
                                                        viewGroup2 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
                                                    }
                                                }
                                                if (viewGroup != null) {
                                                    viewGroup.setClipChildren(false);
                                                    viewGroup.setClipToPadding(false);
                                                    Context context2 = view.getContext();
                                                    context2.getClass();
                                                    ComposeView composeView2 = new ComposeView(context2, null, 0, 6, null);
                                                    composeView2.setId(View.generateViewId());
                                                    composeView2.setContent(new androidx.compose.runtime.internal.f(new androidx.compose.foundation.text.contextmenu.provider.d(trackOrderType, view, str12, yVar, 22), true, -777457076));
                                                    com.payu.otpparser.d.b = composeView2;
                                                    androidx.constraintlayout.widget.e eVar4 = new androidx.constraintlayout.widget.e(-2, -2);
                                                    eVar4.f9453i = 0;
                                                    eVar4.t = 0;
                                                    viewGroup.addView(composeView2, eVar4);
                                                    d0Var.X3().a(d0Var.X3().f(d0Var.f67678l, d0Var.j(), "impression-tooltip", d0Var.f67676j, d0.Y3(str12, analyticsData)));
                                                }
                                            }
                                        }
                                        return Unit.f87273a;
                                    default:
                                        weakReference.getClass();
                                        in.swiggy.android.track.v4.navigation.a aVar3 = d0Var.f67673g;
                                        CTA cta2 = hVar2.f66620f;
                                        in.swiggy.android.track.v4.navigation.a.b(aVar3, cta2 != null ? cta2.getLink() : null, cta2 != null ? cta2.getCtaInfo() : null, 4);
                                        AnalyticsData analyticsData2 = hVar2.f66621g;
                                        in.swiggy.android.analytics.interfaces.a aVarX3 = d0Var.X3();
                                        in.swiggy.android.analytics.interfaces.a aVarX4 = d0Var.X3();
                                        if (analyticsData2 == null || (strJ = analyticsData2.getScreenName()) == null) {
                                            strJ = d0Var.j();
                                        }
                                        String str13 = d0Var.f67676j;
                                        int i6 = d0Var.f67678l;
                                        if (analyticsData2 == null || (context = analyticsData2.getContext()) == null) {
                                            context = "-";
                                        } else {
                                            if (StringsKt.T(context)) {
                                                context = null;
                                            }
                                            if (context == null) {
                                                context = "-";
                                            }
                                        }
                                        String str14 = context;
                                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                        String str15 = d0Var.f67677k;
                                        String str16 = d0Var.Y;
                                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                                        aVar4.getClass();
                                        aVarX3.d(aVarX4.s(strJ, "click-status-widget", str13, i6, str14, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str15, str16, extraData)));
                                        return Unit.f87273a;
                                }
                            }
                        };
                        r22 = function1;
                    }
                } else {
                    ?? link = cta != null ? cta.getLink() : bVar3;
                    if (link == 0 || link.length() == 0) {
                        r22 = bVar3;
                    } else {
                        final int i5 = 1;
                        function1 = new Function1(this) { // from class: in.swiggy.android.track.v4.viewmodels.widgetvm.a0
                            public final /* synthetic */ d0 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Code duplicated, block: B:27:0x0056  */
                            /* JADX WARN: Code restructure failed: missing block: B:67:0x00c0, code lost:
                            
                                r15 = null;
                             */
                            @Override // kotlin.jvm.functions.Function1
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object invoke(Object obj2) {
                                String str12;
                                View view;
                                String strJ;
                                String context;
                                int i6 = i5;
                                ViewGroup viewGroup = null;
                                in.swiggy.android.track.v4.data.statuswidget.model.h hVar2 = hVar;
                                d0 d0Var = this.b;
                                WeakReference weakReference = (WeakReference) obj2;
                                switch (i6) {
                                    case 0:
                                        weakReference.getClass();
                                        in.swiggy.android.track.v4.data.statuswidget.model.f fVar2 = hVar2.f66619e;
                                        AnalyticsData analyticsData = hVar2.f66621g;
                                        if (fVar2 != null && (str12 = fVar2.f66614a) != null && (view = (View) weakReference.get()) != null) {
                                            dagger.a aVar2 = d0Var.c1;
                                            if (aVar2 == null) {
                                                Intrinsics.l("trackOrderIdRepository");
                                                throw null;
                                            }
                                            TrackOrderType trackOrderType = ((in.swiggy.android.track.v4.repository.e) aVar2.get()).b;
                                            in.swiggy.android.referral.y yVar = new in.swiggy.android.referral.y(d0Var, analyticsData, str12, 18);
                                            ComposeView composeView = com.payu.otpparser.d.b;
                                            if (composeView != null) {
                                                com.payu.otpparser.d.b = null;
                                                composeView.post(new in.swiggy.android.imOverlay.ui.b(composeView, 26));
                                            }
                                            ViewParent parent = view.getParent();
                                            if (parent instanceof ViewGroup) {
                                                ViewGroup viewGroup2 = (ViewGroup) parent;
                                                while (true) {
                                                    if (viewGroup2 == null) {
                                                        ViewParent parent2 = view.getParent();
                                                        if (parent2 instanceof ViewGroup) {
                                                            viewGroup = (ViewGroup) parent2;
                                                        }
                                                    } else if (viewGroup2 instanceof ConstraintLayout) {
                                                        viewGroup = viewGroup2;
                                                    } else {
                                                        ViewParent parent3 = viewGroup2.getParent();
                                                        viewGroup2 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
                                                    }
                                                }
                                                if (viewGroup != null) {
                                                    viewGroup.setClipChildren(false);
                                                    viewGroup.setClipToPadding(false);
                                                    Context context2 = view.getContext();
                                                    context2.getClass();
                                                    ComposeView composeView2 = new ComposeView(context2, null, 0, 6, null);
                                                    composeView2.setId(View.generateViewId());
                                                    composeView2.setContent(new androidx.compose.runtime.internal.f(new androidx.compose.foundation.text.contextmenu.provider.d(trackOrderType, view, str12, yVar, 22), true, -777457076));
                                                    com.payu.otpparser.d.b = composeView2;
                                                    androidx.constraintlayout.widget.e eVar4 = new androidx.constraintlayout.widget.e(-2, -2);
                                                    eVar4.f9453i = 0;
                                                    eVar4.t = 0;
                                                    viewGroup.addView(composeView2, eVar4);
                                                    d0Var.X3().a(d0Var.X3().f(d0Var.f67678l, d0Var.j(), "impression-tooltip", d0Var.f67676j, d0.Y3(str12, analyticsData)));
                                                }
                                            }
                                        }
                                        return Unit.f87273a;
                                    default:
                                        weakReference.getClass();
                                        in.swiggy.android.track.v4.navigation.a aVar3 = d0Var.f67673g;
                                        CTA cta2 = hVar2.f66620f;
                                        in.swiggy.android.track.v4.navigation.a.b(aVar3, cta2 != null ? cta2.getLink() : null, cta2 != null ? cta2.getCtaInfo() : null, 4);
                                        AnalyticsData analyticsData2 = hVar2.f66621g;
                                        in.swiggy.android.analytics.interfaces.a aVarX3 = d0Var.X3();
                                        in.swiggy.android.analytics.interfaces.a aVarX4 = d0Var.X3();
                                        if (analyticsData2 == null || (strJ = analyticsData2.getScreenName()) == null) {
                                            strJ = d0Var.j();
                                        }
                                        String str13 = d0Var.f67676j;
                                        int i7 = d0Var.f67678l;
                                        if (analyticsData2 == null || (context = analyticsData2.getContext()) == null) {
                                            context = "-";
                                        } else {
                                            if (StringsKt.T(context)) {
                                                context = null;
                                            }
                                            if (context == null) {
                                                context = "-";
                                            }
                                        }
                                        String str14 = context;
                                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                        String str15 = d0Var.f67677k;
                                        String str16 = d0Var.Y;
                                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                                        aVar4.getClass();
                                        aVarX3.d(aVarX4.s(strJ, "click-status-widget", str13, i7, str14, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str15, str16, extraData)));
                                        return Unit.f87273a;
                                }
                            }
                        };
                        r22 = function1;
                    }
                }
                arrayList.add(new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.b(eVarW3, eVarW4, str11, textColorC, f2, z4, r22, new com.moengage.pushbase.internal.r(this, i3, hVar, 16)));
                i3 = i4;
                bVar2 = bVar3;
                i2 = 0;
            }
            bVar = bVar2;
            aVar = new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.a(arrayList);
        }
        boolean z5 = aVar != null;
        RemoteLottieItem remoteLottieItem2 = this.f67670d.f66658e;
        ?? aVar2 = remoteLottieItem2 != null ? new in.swiggy.dls.componentkit.lottie.a(remoteLottieItem2.getLottieUrl(), androidx.camera.core.impl.utils.executor.i.z(remoteLottieItem2.getRemoteLottieProperties().getRepeatMode()), remoteLottieItem2.getRemoteLottieProperties().getRepeatCount()) : bVar;
        in.swiggy.android.dls.imageloading.e eVarW5 = W3(this.f67670d.f66659f);
        in.swiggy.android.track.v4.data.statuswidget.model.j jVar3 = this.f67670d.b;
        in.swiggy.android.tejas.feature.tracking.a aVar3 = this.A1;
        if (jVar3 != null) {
            final in.swiggy.android.track.v4.data.statuswidget.model.e eVar4 = jVar3.f66633c;
            final int i6 = 0;
            in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f fVar2 = new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f(T3(eVar4, true), eVar4 != null ? eVar4.f66610f : bVar, this.y1, new Function0() { // from class: in.swiggy.android.track.v4.viewmodels.widgetvm.y
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String strJ;
                    String clickObjectName;
                    String value;
                    Map<String, String> extraData;
                    String context;
                    String strJ2;
                    String clickObjectName2;
                    String value2;
                    String context2;
                    int i7 = i6;
                    d0 d0Var = this;
                    in.swiggy.android.track.v4.data.statuswidget.model.e eVar5 = eVar4;
                    switch (i7) {
                        case 0:
                            CTA cta2 = eVar5 != null ? eVar5.f66611g : null;
                            AnyMessage ctaInfo = cta2 != null ? cta2.getCtaInfo() : null;
                            AnalyticsData analyticsData = eVar5 != null ? eVar5.f66612h : null;
                            in.swiggy.android.track.v4.navigation.a.b(d0Var.f67673g, cta2 != null ? cta2.getLink() : null, ctaInfo, 4);
                            in.swiggy.android.analytics.interfaces.a aVarX3 = d0Var.X3();
                            in.swiggy.android.analytics.interfaces.a aVarX4 = d0Var.X3();
                            if (analyticsData == null || (strJ = analyticsData.getScreenName()) == null) {
                                strJ = d0Var.j();
                            }
                            String str12 = strJ;
                            if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                                clickObjectName = "click-status-widget";
                            }
                            String str13 = clickObjectName;
                            if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                                value = d0Var.f67676j;
                            }
                            String str14 = value;
                            int i8 = d0Var.f67678l;
                            String str15 = (analyticsData == null || (context = analyticsData.getContext()) == null) ? "-" : context;
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String str16 = d0Var.f67677k;
                            String str17 = d0Var.Y;
                            extraData = analyticsData != null ? analyticsData.getExtraData() : null;
                            aVar4.getClass();
                            aVarX3.d(aVarX4.s(str12, str13, str14, i8, str15, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str16, str17, extraData)));
                            break;
                        default:
                            CTA cta3 = eVar5 != null ? eVar5.f66611g : null;
                            AnyMessage ctaInfo2 = cta3 != null ? cta3.getCtaInfo() : null;
                            AnalyticsData analyticsData2 = eVar5 != null ? eVar5.f66612h : null;
                            in.swiggy.android.track.v4.navigation.a.b(d0Var.f67673g, cta3 != null ? cta3.getLink() : null, ctaInfo2, 4);
                            in.swiggy.android.analytics.interfaces.a aVarX5 = d0Var.X3();
                            in.swiggy.android.analytics.interfaces.a aVarX6 = d0Var.X3();
                            if (analyticsData2 == null || (strJ2 = analyticsData2.getScreenName()) == null) {
                                strJ2 = d0Var.j();
                            }
                            String str18 = strJ2;
                            if (analyticsData2 == null || (clickObjectName2 = analyticsData2.getClickObjectName()) == null) {
                                clickObjectName2 = "click-substatus-cta";
                            }
                            String str19 = clickObjectName2;
                            if (analyticsData2 == null || (value2 = analyticsData2.getValue()) == null) {
                                value2 = d0Var.f67676j;
                            }
                            String str20 = value2;
                            int i9 = d0Var.f67678l;
                            String str21 = (analyticsData2 == null || (context2 = analyticsData2.getContext()) == null) ? "-" : context2;
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            String str22 = d0Var.f67677k;
                            String str23 = d0Var.Y;
                            extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                            aVar5.getClass();
                            aVarX5.d(aVarX6.s(str18, str19, str20, i9, str21, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str22, str23, extraData)));
                            break;
                    }
                    return Unit.f87273a;
                }
            }, eVar4 != null ? eVar4.f66613i : bVar);
            in.swiggy.android.tejas.commons.gradient.b bVar4 = jVar3.f66632a;
            if (bVar4 == null || (listA6 = bVar4.a()) == null) {
                listA6 = EmptyList.f87280a;
            }
            oVar = new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.o(fVar2, aVar3, listA6, W3(jVar3.b));
        } else {
            oVar = bVar;
        }
        in.swiggy.android.track.v4.data.statuswidget.model.i iVar3 = this.f67670d.f66656c;
        if (iVar3 != null) {
            String str12 = iVar3.f66626e;
            String str13 = iVar3.f66625d;
            List list3 = iVar3.f66628g;
            int i7 = c0.f67668a[iVar3.f66627f.ordinal()];
            final int i8 = 1;
            if (i7 == 1) {
                String strF = in.swiggy.android.commons.utils.p.f(str12);
                if (strF == null) {
                    strF = "text_color_highest_emphasis";
                }
                iVar2 = new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.i(str13, in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS), bVar, aVar3);
            } else if (i7 == 2) {
                z5 = z5;
                final in.swiggy.android.track.v4.data.statuswidget.model.e eVar5 = (in.swiggy.android.track.v4.data.statuswidget.model.e) com.facebook.appevents.j.K(0, list3);
                in.swiggy.android.dls.span.e eVarT3 = T3(eVar5, false);
                final int i9 = 1;
                Function0 function0 = new Function0() { // from class: in.swiggy.android.track.v4.viewmodels.widgetvm.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String strJ;
                        String clickObjectName;
                        String value;
                        Map<String, String> extraData;
                        String context;
                        String strJ2;
                        String clickObjectName2;
                        String value2;
                        String context2;
                        int i10 = i9;
                        d0 d0Var = this;
                        in.swiggy.android.track.v4.data.statuswidget.model.e eVar6 = eVar5;
                        switch (i10) {
                            case 0:
                                CTA cta2 = eVar6 != null ? eVar6.f66611g : null;
                                AnyMessage ctaInfo = cta2 != null ? cta2.getCtaInfo() : null;
                                AnalyticsData analyticsData = eVar6 != null ? eVar6.f66612h : null;
                                in.swiggy.android.track.v4.navigation.a.b(d0Var.f67673g, cta2 != null ? cta2.getLink() : null, ctaInfo, 4);
                                in.swiggy.android.analytics.interfaces.a aVarX3 = d0Var.X3();
                                in.swiggy.android.analytics.interfaces.a aVarX4 = d0Var.X3();
                                if (analyticsData == null || (strJ = analyticsData.getScreenName()) == null) {
                                    strJ = d0Var.j();
                                }
                                String str14 = strJ;
                                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                                    clickObjectName = "click-status-widget";
                                }
                                String str15 = clickObjectName;
                                if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                                    value = d0Var.f67676j;
                                }
                                String str16 = value;
                                int i11 = d0Var.f67678l;
                                String str17 = (analyticsData == null || (context = analyticsData.getContext()) == null) ? "-" : context;
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                String str18 = d0Var.f67677k;
                                String str19 = d0Var.Y;
                                extraData = analyticsData != null ? analyticsData.getExtraData() : null;
                                aVar4.getClass();
                                aVarX3.d(aVarX4.s(str14, str15, str16, i11, str17, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str18, str19, extraData)));
                                break;
                            default:
                                CTA cta3 = eVar6 != null ? eVar6.f66611g : null;
                                AnyMessage ctaInfo2 = cta3 != null ? cta3.getCtaInfo() : null;
                                AnalyticsData analyticsData2 = eVar6 != null ? eVar6.f66612h : null;
                                in.swiggy.android.track.v4.navigation.a.b(d0Var.f67673g, cta3 != null ? cta3.getLink() : null, ctaInfo2, 4);
                                in.swiggy.android.analytics.interfaces.a aVarX5 = d0Var.X3();
                                in.swiggy.android.analytics.interfaces.a aVarX6 = d0Var.X3();
                                if (analyticsData2 == null || (strJ2 = analyticsData2.getScreenName()) == null) {
                                    strJ2 = d0Var.j();
                                }
                                String str110 = strJ2;
                                if (analyticsData2 == null || (clickObjectName2 = analyticsData2.getClickObjectName()) == null) {
                                    clickObjectName2 = "click-substatus-cta";
                                }
                                String str111 = clickObjectName2;
                                if (analyticsData2 == null || (value2 = analyticsData2.getValue()) == null) {
                                    value2 = d0Var.f67676j;
                                }
                                String str20 = value2;
                                int i12 = d0Var.f67678l;
                                String str21 = (analyticsData2 == null || (context2 = analyticsData2.getContext()) == null) ? "-" : context2;
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                String str22 = d0Var.f67677k;
                                String str23 = d0Var.Y;
                                extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                                aVar5.getClass();
                                aVarX5.d(aVarX6.s(str110, str111, str20, i12, str21, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str22, str23, extraData)));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                String strF2 = in.swiggy.android.commons.utils.p.f(str12);
                if (strF2 == null) {
                    strF2 = "text_color_highest_emphasis";
                }
                iVar = new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.i(str13, in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF2, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS), new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f(eVarT3, eVar5 != null ? eVar5.f66610f : bVar, this.y1, function0, eVar5 != null ? eVar5.f66613i : bVar), aVar3);
            } else {
                if (i7 != 3) {
                    androidx.work.impl.model.p.j();
                    return bVar;
                }
                final in.swiggy.android.track.v4.data.statuswidget.model.e eVar6 = (in.swiggy.android.track.v4.data.statuswidget.model.e) com.facebook.appevents.j.K(0, list3);
                final in.swiggy.android.track.v4.data.statuswidget.model.e eVar7 = (in.swiggy.android.track.v4.data.statuswidget.model.e) com.facebook.appevents.j.K(1, list3);
                iVar2 = new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.h(str13, new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f(T3(eVar6, false), eVar6 != null ? eVar6.f66610f : bVar, this.y1, new Function0() { // from class: in.swiggy.android.track.v4.viewmodels.widgetvm.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String strJ;
                        String clickObjectName;
                        String value;
                        Map<String, String> extraData;
                        String context;
                        String strJ2;
                        String clickObjectName2;
                        String value2;
                        String context2;
                        int i10 = i8;
                        d0 d0Var = this;
                        in.swiggy.android.track.v4.data.statuswidget.model.e eVar8 = eVar6;
                        switch (i10) {
                            case 0:
                                CTA cta2 = eVar8 != null ? eVar8.f66611g : null;
                                AnyMessage ctaInfo = cta2 != null ? cta2.getCtaInfo() : null;
                                AnalyticsData analyticsData = eVar8 != null ? eVar8.f66612h : null;
                                in.swiggy.android.track.v4.navigation.a.b(d0Var.f67673g, cta2 != null ? cta2.getLink() : null, ctaInfo, 4);
                                in.swiggy.android.analytics.interfaces.a aVarX3 = d0Var.X3();
                                in.swiggy.android.analytics.interfaces.a aVarX4 = d0Var.X3();
                                if (analyticsData == null || (strJ = analyticsData.getScreenName()) == null) {
                                    strJ = d0Var.j();
                                }
                                String str14 = strJ;
                                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                                    clickObjectName = "click-status-widget";
                                }
                                String str15 = clickObjectName;
                                if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                                    value = d0Var.f67676j;
                                }
                                String str16 = value;
                                int i11 = d0Var.f67678l;
                                String str17 = (analyticsData == null || (context = analyticsData.getContext()) == null) ? "-" : context;
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                String str18 = d0Var.f67677k;
                                String str19 = d0Var.Y;
                                extraData = analyticsData != null ? analyticsData.getExtraData() : null;
                                aVar4.getClass();
                                aVarX3.d(aVarX4.s(str14, str15, str16, i11, str17, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str18, str19, extraData)));
                                break;
                            default:
                                CTA cta3 = eVar8 != null ? eVar8.f66611g : null;
                                AnyMessage ctaInfo2 = cta3 != null ? cta3.getCtaInfo() : null;
                                AnalyticsData analyticsData2 = eVar8 != null ? eVar8.f66612h : null;
                                in.swiggy.android.track.v4.navigation.a.b(d0Var.f67673g, cta3 != null ? cta3.getLink() : null, ctaInfo2, 4);
                                in.swiggy.android.analytics.interfaces.a aVarX5 = d0Var.X3();
                                in.swiggy.android.analytics.interfaces.a aVarX6 = d0Var.X3();
                                if (analyticsData2 == null || (strJ2 = analyticsData2.getScreenName()) == null) {
                                    strJ2 = d0Var.j();
                                }
                                String str110 = strJ2;
                                if (analyticsData2 == null || (clickObjectName2 = analyticsData2.getClickObjectName()) == null) {
                                    clickObjectName2 = "click-substatus-cta";
                                }
                                String str111 = clickObjectName2;
                                if (analyticsData2 == null || (value2 = analyticsData2.getValue()) == null) {
                                    value2 = d0Var.f67676j;
                                }
                                String str20 = value2;
                                int i12 = d0Var.f67678l;
                                String str21 = (analyticsData2 == null || (context2 = analyticsData2.getContext()) == null) ? "-" : context2;
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                String str22 = d0Var.f67677k;
                                String str23 = d0Var.Y;
                                extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                                aVar5.getClass();
                                aVarX5.d(aVarX6.s(str110, str111, str20, i12, str21, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str22, str23, extraData)));
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, eVar6 != null ? eVar6.f66613i : bVar), new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.f(T3(eVar7, false), eVar7 != null ? eVar7.f66610f : bVar, this.y1, new Function0() { // from class: in.swiggy.android.track.v4.viewmodels.widgetvm.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String strJ;
                        String clickObjectName;
                        String value;
                        Map<String, String> extraData;
                        String context;
                        String strJ2;
                        String clickObjectName2;
                        String value2;
                        String context2;
                        int i10 = i8;
                        d0 d0Var = this;
                        in.swiggy.android.track.v4.data.statuswidget.model.e eVar8 = eVar7;
                        switch (i10) {
                            case 0:
                                CTA cta2 = eVar8 != null ? eVar8.f66611g : null;
                                AnyMessage ctaInfo = cta2 != null ? cta2.getCtaInfo() : null;
                                AnalyticsData analyticsData = eVar8 != null ? eVar8.f66612h : null;
                                in.swiggy.android.track.v4.navigation.a.b(d0Var.f67673g, cta2 != null ? cta2.getLink() : null, ctaInfo, 4);
                                in.swiggy.android.analytics.interfaces.a aVarX3 = d0Var.X3();
                                in.swiggy.android.analytics.interfaces.a aVarX4 = d0Var.X3();
                                if (analyticsData == null || (strJ = analyticsData.getScreenName()) == null) {
                                    strJ = d0Var.j();
                                }
                                String str14 = strJ;
                                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                                    clickObjectName = "click-status-widget";
                                }
                                String str15 = clickObjectName;
                                if (analyticsData == null || (value = analyticsData.getValue()) == null) {
                                    value = d0Var.f67676j;
                                }
                                String str16 = value;
                                int i11 = d0Var.f67678l;
                                String str17 = (analyticsData == null || (context = analyticsData.getContext()) == null) ? "-" : context;
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                String str18 = d0Var.f67677k;
                                String str19 = d0Var.Y;
                                extraData = analyticsData != null ? analyticsData.getExtraData() : null;
                                aVar4.getClass();
                                aVarX3.d(aVarX4.s(str14, str15, str16, i11, str17, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str18, str19, extraData)));
                                break;
                            default:
                                CTA cta3 = eVar8 != null ? eVar8.f66611g : null;
                                AnyMessage ctaInfo2 = cta3 != null ? cta3.getCtaInfo() : null;
                                AnalyticsData analyticsData2 = eVar8 != null ? eVar8.f66612h : null;
                                in.swiggy.android.track.v4.navigation.a.b(d0Var.f67673g, cta3 != null ? cta3.getLink() : null, ctaInfo2, 4);
                                in.swiggy.android.analytics.interfaces.a aVarX5 = d0Var.X3();
                                in.swiggy.android.analytics.interfaces.a aVarX6 = d0Var.X3();
                                if (analyticsData2 == null || (strJ2 = analyticsData2.getScreenName()) == null) {
                                    strJ2 = d0Var.j();
                                }
                                String str110 = strJ2;
                                if (analyticsData2 == null || (clickObjectName2 = analyticsData2.getClickObjectName()) == null) {
                                    clickObjectName2 = "click-substatus-cta";
                                }
                                String str111 = clickObjectName2;
                                if (analyticsData2 == null || (value2 = analyticsData2.getValue()) == null) {
                                    value2 = d0Var.f67676j;
                                }
                                String str20 = value2;
                                int i12 = d0Var.f67678l;
                                String str21 = (analyticsData2 == null || (context2 = analyticsData2.getContext()) == null) ? "-" : context2;
                                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                String str22 = d0Var.f67677k;
                                String str23 = d0Var.Y;
                                extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                                aVar5.getClass();
                                aVarX5.d(aVarX6.s(str110, str111, str20, i12, str21, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str22, str23, extraData)));
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, eVar7 != null ? eVar7.f66613i : bVar), aVar3);
            }
            iVar = iVar2;
        } else {
            z5 = z5;
            iVar = null;
        }
        in.swiggy.android.track.v4.data.statuswidget.model.i iVar4 = this.f67670d.f66656c;
        if (iVar4 == null || (str4 = iVar4.b) == null || str4.length() == 0) {
            jVar = null;
        } else {
            String strF3 = in.swiggy.android.commons.utils.p.f(iVar4.f66624c);
            if (strF3 == null) {
                strF3 = "color_positive";
            }
            jVar = new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.j(W3(iVar4.f66623a), in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF3, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS), str4);
        }
        in.swiggy.android.track.v4.data.statuswidget.model.m mVar2 = this.f67670d.f66657d;
        if (mVar2 != null) {
            RemoteLottieItem remoteLottieItem3 = mVar2.f66650f;
            in.swiggy.android.tejas.commons.gradient.b bVar5 = mVar2.f66649e;
            in.swiggy.android.tejas.commons.gradient.b bVar6 = mVar2.f66648d;
            String str14 = mVar2.f66653i;
            TextColor textColorC2 = (str14 == null || StringsKt.T(str14)) ? null : in.swiggy.android.dlsutils.e.c(str14, "text_color_high_emphasis");
            String str15 = mVar2.f66654j;
            TextColor textColorC3 = (str15 == null || StringsKt.T(str15)) ? null : in.swiggy.android.dlsutils.e.c(str15, "text_color_high_emphasis");
            int i10 = c0.b[mVar2.f66652h.ordinal()];
            if (i10 == 1) {
                str9 = "text_color_high_emphasis";
                String str16 = mVar2.f66646a;
                String str17 = mVar2.f66647c;
                if (bVar6 == null || (listA2 = bVar6.a()) == null) {
                    listA2 = EmptyList.f87280a;
                }
                List list4 = listA2;
                if (bVar6 == null || (gradientDirectionB2 = bVar6.b()) == null || (orientationA = in.swiggy.android.tejas.commons.gradient.c.a(gradientDirectionB2)) == null) {
                    orientationA = GradientDrawable.Orientation.TOP_BOTTOM;
                }
                GradientDrawable.Orientation orientation = orientationA;
                if (bVar5 == null || (listA3 = bVar5.a()) == null) {
                    listA3 = EmptyList.f87280a;
                }
                List list5 = listA3;
                if (bVar5 == null || (gradientDirectionB = bVar5.b()) == null || (orientationA2 = in.swiggy.android.tejas.commons.gradient.c.a(gradientDirectionB)) == null) {
                    orientationA2 = GradientDrawable.Orientation.TOP_BOTTOM;
                }
                mVar = new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.m(str16, str17, list4, orientation, list5, orientationA2, remoteLottieItem3 != null ? new in.swiggy.dls.componentkit.lottie.a(remoteLottieItem3.getLottieUrl(), androidx.camera.core.impl.utils.executor.i.z(remoteLottieItem3.getRemoteLottieProperties().getRepeatMode()), remoteLottieItem3.getRemoteLottieProperties().getRepeatCount()) : null, textColorC2, textColorC3);
            } else {
                if (i10 != 2) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                String str18 = mVar2.f66646a;
                String str19 = mVar2.b;
                String str20 = mVar2.f66647c;
                if (bVar6 == null || (listA4 = bVar6.a()) == null) {
                    listA4 = EmptyList.f87280a;
                }
                List list6 = listA4;
                if (bVar6 == null || (gradientDirectionB4 = bVar6.b()) == null || (orientationA3 = in.swiggy.android.tejas.commons.gradient.c.a(gradientDirectionB4)) == null) {
                    orientationA3 = GradientDrawable.Orientation.TOP_BOTTOM;
                }
                GradientDrawable.Orientation orientation2 = orientationA3;
                if (bVar5 == null || (listA5 = bVar5.a()) == null) {
                    listA5 = EmptyList.f87280a;
                }
                List list7 = listA5;
                if (bVar5 == null || (gradientDirectionB3 = bVar5.b()) == null || (orientationA4 = in.swiggy.android.tejas.commons.gradient.c.a(gradientDirectionB3)) == null) {
                    orientationA4 = GradientDrawable.Orientation.TOP_BOTTOM;
                }
                GradientDrawable.Orientation orientation3 = orientationA4;
                in.swiggy.dls.componentkit.lottie.a aVar4 = remoteLottieItem3 != null ? new in.swiggy.dls.componentkit.lottie.a(remoteLottieItem3.getLottieUrl(), androidx.camera.core.impl.utils.executor.i.z(remoteLottieItem3.getRemoteLottieProperties().getRepeatMode()), remoteLottieItem3.getRemoteLottieProperties().getRepeatCount()) : null;
                in.swiggy.android.track.v4.data.statuswidget.model.c cVar2 = mVar2.f66651g;
                if (cVar2 == null) {
                    kVar = null;
                } else {
                    String str21 = cVar2.b;
                    TextColor textColorC4 = (str21 == null || StringsKt.T(str21)) ? null : in.swiggy.android.dlsutils.e.c(str21, "text_color_high_emphasis");
                    if (textColorC4 == null) {
                        textColorC4 = TextColor.COLOR_BACKGROUND_OVERLAY_DARK;
                    }
                    kVar = new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.k(cVar2.f66600a, textColorC4, new in.swiggy.android.referral.y(19, this, cVar2.f66601c, cVar2.f66602d));
                }
                mVar = new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.n(str18, str19, str20, list6, orientation2, list7, orientation3, aVar4, kVar, in.swiggy.android.commonsui.utils.dls.j.b(this.f67672f, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.f67671e, 0, false, null, false, 30), textColorC2, textColorC3);
            }
        } else {
            str9 = "text_color_high_emphasis";
            mVar = null;
        }
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVarU3 = z5 ? null : U3(0);
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.d dVarU4 = z5 ? null : U3(1);
        if (z5) {
            lVar2 = null;
        } else {
            in.swiggy.android.track.v4.data.statuswidget.model.l lVar3 = this.f67670d.f66661h;
            String str22 = lVar3 != null ? lVar3.b : null;
            if (str22 == null || str22.length() == 0) {
                lVar = null;
            } else {
                in.swiggy.android.track.v4.data.statuswidget.model.l lVar4 = this.f67670d.f66661h;
                TextColor textColorG = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f((lVar4 == null || (str3 = lVar4.f66645g) == null) ? str9 : str3, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                in.swiggy.android.track.v4.data.statuswidget.model.l lVar5 = this.f67670d.f66661h;
                if (lVar5 == null || (str = lVar5.f66640a) == null) {
                    str = "";
                }
                in.swiggy.android.dls.imageloading.e eVarW6 = W3(str);
                in.swiggy.android.track.v4.data.statuswidget.model.l lVar6 = this.f67670d.f66661h;
                lVar = new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.l(eVarW6, (lVar6 == null || (str2 = lVar6.b) == null) ? "" : str2, lVar6 != null ? lVar6.f66641c : null, new b0(this, 2), textColorG, new TrackStatusWidgetViewModel$getPrimaryBottomCTAConfig$2(2, this, d0.class, "onPrimaryCtaViewAvailable", "onPrimaryCtaViewAvailable(Ljava/lang/ref/WeakReference;Z)V", 0));
            }
            lVar2 = lVar;
        }
        if (z5) {
            z = true;
        } else {
            in.swiggy.android.track.v4.data.statuswidget.model.l lVar7 = this.f67670d.f66661h;
            String str23 = lVar7 != null ? lVar7.b : null;
            if (str23 == null || str23.length() == 0) {
                z = false;
            } else {
                z = true;
            }
        }
        in.swiggy.dls.componentkit.orderTracking.orderStatus.models.g gVarV3 = V3();
        in.swiggy.android.track.v4.data.statuswidget.model.n nVar = this.f67670d;
        boolean z6 = nVar.f66664k;
        z zVar = new z(this, 0);
        in.swiggy.android.track.v4.data.statuswidget.model.i iVar5 = nVar.f66656c;
        String str24 = iVar5 != null ? iVar5.f66629h : null;
        if (observableBoolean.b) {
            in.swiggy.android.track.v4.data.statuswidget.model.j jVar4 = nVar.b;
            String str25 = jVar4 != null ? jVar4.f66635e : null;
            if (str25 == null || str25.length() == 0) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        Map map = this.f67670d.f66666m;
        boolean z7 = true;
        if (com.facebook.appevents.j.O(map != null ? (String) map.get(StatusWidgetMetaKeys.DE_CX_FTUE_ENABLED.getKey()) : null, true) && ((Boolean) this.p1.getF87262a()).booleanValue()) {
            kotlinx.coroutines.flow.c0 c0Var = this.e1;
            if (c0Var == null) {
                Intrinsics.l("trackPopupState");
                throw null;
            }
            if (((List) ((q0) c0Var).getValue()).contains(TrackPopupState.FULL_VISIBLE)) {
                eVar = null;
                z7 = false;
            } else {
                kotlinx.coroutines.flow.c0 c0Var2 = this.g1;
                if (c0Var2 == null) {
                    Intrinsics.l("trackImmersiveMapTransitionState");
                    throw null;
                }
                if (((q0) c0Var2).getValue() == TrackImmersiveMapTransition.IDLE) {
                    eVar = null;
                } else {
                    eVar = null;
                    z7 = false;
                }
            }
        } else {
            eVar = null;
            z7 = false;
        }
        in.swiggy.dls.componentkit.orderTracking.orderStatus.a aVar5 = new in.swiggy.dls.componentkit.orderTracking.orderStatus.a(str24, observableBoolean, z2, z7);
        in.swiggy.android.track.v4.viewmodels.l lVar8 = this.q;
        in.swiggy.android.track.v4.data.statuswidget.model.n nVar2 = this.f67670d;
        boolean z8 = nVar2.f66664k;
        if (z8) {
            in.swiggy.android.track.v4.data.statuswidget.model.i iVar6 = nVar2.f66656c;
            ?? r5 = iVar6 != null ? iVar6.f66630i : eVar;
            if (!z8 || r5 == 0) {
                eVar3 = eVar;
            } else {
                List<String> list8 = r5.f66599c;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list8, 10));
                for (String str26 : list8) {
                    in.swiggy.android.commons.utils.contextservice.c cVar3 = this.f67674h;
                    arrayList2.add(((in.swiggy.android.commons.utils.contextservice.b) cVar3).A(((in.swiggy.android.commons.utils.contextservice.b) cVar3).r(), str26));
                }
                eVar3 = new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.e(r5.f66598a, new in.swiggy.android.payment.utility.placeorder.e(26, this, r5.b), arrayList2);
            }
            eVar2 = eVar3;
        } else {
            eVar2 = eVar;
        }
        in.swiggy.android.track.v4.data.statuswidget.model.a aVar6 = this.f67670d.n;
        if (aVar6 == null) {
            cVar = eVar;
        } else {
            in.swiggy.android.tejas.commons.gradient.b bVar7 = aVar6.f66594a;
            if (bVar7 == null || (listA = bVar7.a()) == null) {
                listA = EmptyList.f87280a;
            }
            List list9 = listA;
            GradientDrawable.Orientation orientationA5 = in.swiggy.android.tejas.commons.gradient.c.a(bVar7 != null ? bVar7.b() : eVar);
            if (bVar7 == null || (listC = bVar7.c()) == null) {
                listC = EmptyList.f87280a;
            }
            List list10 = listC;
            String str27 = aVar6.b;
            in.swiggy.android.dls.imageloading.e eVarW7 = W3(str27);
            TextInfoV2 textInfoV2 = aVar6.f66595c;
            String str28 = (textInfoV2 == null || (title2 = textInfoV2.getTitle()) == null) ? "" : title2;
            TextInfoV2 textInfoV3 = aVar6.f66596d;
            String str29 = (textInfoV3 == null || (title = textInfoV3.getTitle()) == null) ? "" : title;
            String strF4 = in.swiggy.android.commons.utils.p.f(aVar6.f66597e);
            TextColor textColorG2 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF4 != null ? strF4 : "text_color_highest_emphasis", "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            Boolean bool = (Boolean) observableField.b;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            in.swiggy.android.track.v4.data.statuswidget.model.i iVar7 = this.f67670d.f66656c;
            cVar = new in.swiggy.dls.componentkit.orderTracking.orderStatus.models.c(list9, orientationA5, list10, str27, eVarW7, str28, str29, textColorG2, zBooleanValue, (iVar7 == null || (remoteLottieItem = iVar7.f66631j) == null) ? eVar : new in.swiggy.dls.componentkit.lottie.a(remoteLottieItem.getLottieUrl(), androidx.camera.core.impl.utils.executor.i.z(remoteLottieItem.getRemoteLottieProperties().getRepeatMode()), remoteLottieItem.getRemoteLottieProperties().getRepeatCount()));
        }
        return new in.swiggy.dls.componentkit.orderTracking.orderStatus.b(aVar2, eVarW5, oVar, iVar, lVar2, jVar, mVar, gVarV3, z, dVarU3, dVarU4, z6, zVar, new z(this, 2), aVar5, eVar2, lVar8, cVar, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c4() {
        String strJ;
        String impressionObjectName;
        String value;
        String context;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        in.swiggy.android.track.v4.data.statuswidget.model.n nVar = this.f67670d;
        String str = nVar.f66655a;
        AnalyticsData analyticsData = nVar.f66665l;
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        aVar.getClass();
        LinkedHashMap linkedHashMapE = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(this.f67677k, str, extraData);
        BusinessLine businessLine = BusinessLine.Instamart;
        BusinessLine businessLine2 = this.o;
        if (businessLine2 == businessLine) {
            linkedHashMapE.put("bl", "IM");
        }
        in.swiggy.android.analytics.interfaces.a aVarX3 = X3();
        in.swiggy.android.analytics.interfaces.a aVarX4 = X3();
        AnalyticsData analyticsData2 = this.f67670d.f66665l;
        if (analyticsData2 == null || (strJ = analyticsData2.getScreenName()) == null) {
            strJ = j();
        }
        AnalyticsData analyticsData3 = this.f67670d.f66665l;
        if (analyticsData3 == null || (impressionObjectName = analyticsData3.getImpressionObjectName()) == null) {
            impressionObjectName = "impression-status-widget";
        }
        AnalyticsData analyticsData4 = this.f67670d.f66665l;
        if (analyticsData4 == null || (value = analyticsData4.getValue()) == null) {
            value = this.f67676j;
        }
        AnalyticsData analyticsData5 = this.f67670d.f66665l;
        if (analyticsData5 == null || (context = analyticsData5.getContext()) == null) {
            context = "-";
        }
        aVarX3.a(aVarX4.s(strJ, impressionObjectName, value, this.f67678l, context, linkedHashMapE));
        in.swiggy.dls.componentkit.orderTracking.orderStatus.b bVar = (in.swiggy.dls.componentkit.orderTracking.orderStatus.b) this.D.getValue();
        if (bVar == null || bVar.p == null) {
            return;
        }
        X3().a(X3().l("store-track", "impression-rate-items", "-", "-", businessLine2 == businessLine ? androidx.compose.ui.unit.a.q("bl", "IM") : p0.c()));
    }

    public final void d4() {
        kotlinx.coroutines.flow.c0 c0Var = this.p;
        if (c0Var == null) {
            Intrinsics.l("cardHeightState");
            throw null;
        }
        if (c0Var == null) {
            Intrinsics.l("cardHeightState");
            throw null;
        }
        ((q0) c0Var).l(null, Integer.valueOf(((Number) ((q0) c0Var).getValue()).intValue() + 1));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.D.setValue(b4());
        c4();
    }

    public final String j() {
        String str = this.p0;
        if (str != null) {
            return str;
        }
        Intrinsics.l("screenName");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        u1 u1Var = this.P;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        this.P = null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.q
    public final void v2(Object obj) {
        if (obj instanceof in.swiggy.android.track.v4.data.statuswidget.model.n) {
            in.swiggy.android.track.v4.data.statuswidget.model.n nVar = (in.swiggy.android.track.v4.data.statuswidget.model.n) obj;
            if (nVar.equals(this.f67670d)) {
                return;
            }
            this.f67670d = nVar;
            a4();
            this.D.setValue(b4());
            c4();
        }
    }
}
