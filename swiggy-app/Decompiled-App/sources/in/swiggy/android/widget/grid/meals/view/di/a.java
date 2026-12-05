package in.swiggy.android.widget.grid.meals.view.di;

import android.R;
import android.content.Context;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.c0;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.gestures.v;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.h;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.o1;
import androidx.compose.material.v1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.navigation3.runtime.i;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.model.p;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.cappingsdk.data.CappingSDKDatabase;
import in.swiggy.android.commoninterfaces.d;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.deeplinks.resolver.DiscoveryScreenLinkResolver;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dodigitalmenu.liveupdate.c;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.feature.fingerprint.e;
import in.swiggy.android.feature.kycDownloader.g;
import in.swiggy.android.feature.moengage.b;
import in.swiggy.android.imCart.t0;
import in.swiggy.android.mxn.grid.model.GridScrollEffectConfig$EffectType;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$PermissionEvent;
import in.swiggy.android.notificationkit.utils.j;
import in.swiggy.android.swiggylynx.model.PaymentType;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.commons.container.model.AnimationType;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.widget.compose.kit.h0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f72392a;
    public static Method b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f72393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static CappingSDKDatabase f72394d;

    public static j A(DoDigitalMenuActivity doDigitalMenuActivity) {
        return new j(doDigitalMenuActivity, new c(doDigitalMenuActivity, 0));
    }

    public static final void B(Bundle bundle) {
        com.moengage.core.listeners.a aVar;
        bundle.getClass();
        String string = bundle.getString("moe_app_id", null);
        if (string == null) {
            string = null;
        } else if (x.p(string, "_DEBUG", false)) {
            string = string.substring(0, StringsKt.R(string, "_DEBUG", 0, false, 6));
        }
        if (string == null || com.facebook.appevents.cloudbridge.c.E(string) || (aVar = (com.moengage.core.listeners.a) com.moengage.core.internal.global.a.b.get(string)) == null) {
            return;
        }
        CommonAppApplication commonAppApplication = (CommonAppApplication) aVar;
        commonAppApplication.r();
        dagger.a aVar2 = commonAppApplication.u;
        if (aVar2 == null) {
            Intrinsics.l("analyticsFeatureGate");
            throw null;
        }
        Object obj = commonAppApplication.o().get();
        obj.getClass();
        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) obj;
        IFeatureFlags iFeatureFlags = (IFeatureFlags) commonAppApplication.n().get();
        dagger.a aVar4 = commonAppApplication.M;
        if (aVar4 == null) {
            Intrinsics.l("buildConfigDataProvider");
            throw null;
        }
        Object obj2 = aVar4.get();
        obj2.getClass();
        b.c(commonAppApplication, aVar2, aVar3, iFeatureFlags, (d) obj2);
        String str = in.swiggy.android.analytics.gtm.b.b;
        in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) commonAppApplication.o().get();
        if (!com.bumptech.glide.d.e0(str) || str.equals("-")) {
            str = "ux4-home-page";
        }
        ((in.swiggy.android.analytics.interfaces.a) commonAppApplication.o().get()).a(aVar5.t(str, "moe_init_on_main_thread", "-", 9999));
    }

    public static final void C(View view, Haptic haptic) {
        Integer numValueOf;
        view.getClass();
        haptic.getClass();
        Haptic.Companion.getClass();
        if (Haptic.isHapticsEnabled) {
            switch (in.swiggy.android.dls.haptics.b.f45155a[haptic.ordinal()]) {
                case 1:
                    numValueOf = 4;
                    break;
                case 2:
                    numValueOf = 6;
                    break;
                case 3:
                    numValueOf = 1;
                    break;
                case 4:
                    numValueOf = 0;
                    break;
                case 5:
                    numValueOf = Integer.valueOf(Build.VERSION.SDK_INT >= 30 ? 17 : 1);
                    break;
                case 6:
                    numValueOf = 10;
                    break;
                case 7:
                    numValueOf = Integer.valueOf(Build.VERSION.SDK_INT >= 30 ? 16 : 6);
                    break;
                case 8:
                    numValueOf = 15;
                    break;
                case 9:
                    numValueOf = null;
                    break;
                default:
                    p.j();
                    return;
            }
            if (numValueOf != null) {
                view.performHapticFeedback(numValueOf.intValue());
            }
        }
    }

    public static void D(DoDigitalMenuActivity doDigitalMenuActivity) {
        doDigitalMenuActivity.getSharedPreferences("dm_live_permission", 0).edit().putLong("last_prompt_ms", System.currentTimeMillis()).apply();
    }

    public static final i E(m mVar) {
        androidx.compose.runtime.saveable.d dVarI = in.swiggy.android.instamart_widgets.di.a.I(mVar);
        i0 i0Var = (i0) mVar;
        boolean zG = i0Var.g(dVarI);
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            objU = new i(new o1(dVarI, 26), new f(new v(dVarI, 4), true, -1320822745));
            i0Var.t0(objU);
        }
        return (i) objU;
    }

    public static in.swiggy.android.mxn.grid.model.b F(in.swiggy.android.widget.commons.grid.a aVar) {
        if (!(aVar instanceof in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.a)) {
            return new in.swiggy.android.mxn.grid.model.b(GridScrollEffectConfig$EffectType.NONE, 0);
        }
        ContainerAnimation animationConfig = ((in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.a) aVar).f58627a.getAnimationConfig();
        if (animationConfig == null || animationConfig.getType() != AnimationType.ANIMATION_TYPE_EASE_IN) {
            return new in.swiggy.android.mxn.grid.model.b(GridScrollEffectConfig$EffectType.NONE, 0);
        }
        GridScrollEffectConfig$EffectType gridScrollEffectConfig$EffectType = GridScrollEffectConfig$EffectType.CENTER_FADE_SCALE;
        Long duration = animationConfig.getDuration();
        int iLongValue = (int) (duration != null ? duration.longValue() : 0L);
        return new in.swiggy.android.mxn.grid.model.b(gridScrollEffectConfig$EffectType, iLongValue >= 0 ? iLongValue : 0);
    }

    public static final void G(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int next = xmlResourceParser.next();
        while (next != 2 && next != 1) {
            next = xmlResourceParser.next();
        }
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
    }

    public static void H(in.swiggy.android.analytics.interfaces.a aVar, String str) {
        aVar.d(aVar.t("home-screen-widget", "click-on-home-screen-business-line-widget", str, 9999));
    }

    public static void I(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.a(aVar.t("home-screen-widget", "impression-on-home-screen-business-line-widget", "-", 9999));
    }

    public static final void J(RecyclerView recyclerView, in.swiggy.dls.componentkit.util.d dVar) {
        recyclerView.getClass();
        if (recyclerView.getItemDecorationCount() != 0 || dVar == null) {
            return;
        }
        recyclerView.h(dVar);
    }

    public static void K(DoDigitalMenuActivity doDigitalMenuActivity, int i2, int i3, Function0 function0) {
        androidx.appcompat.app.i title = new androidx.appcompat.app.i(doDigitalMenuActivity).setTitle(doDigitalMenuActivity.getString(i2));
        title.f265a.f236f = doDigitalMenuActivity.getString(i3);
        title.setPositiveButton(in.swiggy.dls.dodigitalmenu.f.dm_live_perm_open_settings, new com.payu.threedsui.view.activities.c(function0, 1)).setNegativeButton(in.swiggy.dls.dodigitalmenu.f.dm_live_perm_not_now, null).c();
    }

    public static final String L(String str) {
        str.getClass();
        int iD = r.d(200, 0, str.length());
        if (1 <= iD && iD < str.length() && Character.isHighSurrogate(str.charAt(iD - 1)) && Character.isLowSurrogate(str.charAt(iD))) {
            iD--;
        }
        return str.substring(0, iD);
    }

    public static String M(RestaurantEntity restaurantEntity, String str, String str2, boolean z, WidgetType widgetType, String str3, Pair pair) {
        String str4;
        String theme;
        restaurantEntity.getClass();
        str2.getClass();
        str3.getClass();
        if (str != null && !StringsKt.T(str)) {
            return N(str, z);
        }
        int i2 = widgetType == null ? -1 : in.swiggy.android.widget.rxcards.kit.utils.a.f77947a[widgetType.ordinal()];
        if (i2 != 1) {
            String strM = "";
            if (i2 != 2) {
                CollectionMetadata collectionMetadata = restaurantEntity.getCollectionMetadata();
                theme = collectionMetadata != null ? collectionMetadata.getTheme() : null;
                if (theme != null && !StringsKt.T(theme)) {
                    strM = w.D("t=", theme, "~");
                }
                if (!StringsKt.T(str3)) {
                    strM = w.m(strM, "collid=", str3);
                }
                str4 = strM + "~Favorite=" + z;
            } else if (Intrinsics.e(pair.b, "collection")) {
                str4 = w.m((String) pair.f87263a, "~", str3) + "~Favorite=" + z;
            } else {
                CollectionMetadata collectionMetadata2 = restaurantEntity.getCollectionMetadata();
                theme = collectionMetadata2 != null ? collectionMetadata2.getTheme() : null;
                if (theme != null && !StringsKt.T(theme)) {
                    strM = w.D("t=", theme, "~");
                }
                if (!StringsKt.T(str3)) {
                    strM = w.m(strM, "collid=", str3);
                }
                str4 = strM + "~Favorite=" + z;
            }
        } else {
            str4 = "restaurant~" + restaurantEntity.getData().mId + "~Favorite=" + z;
        }
        return e.z(str2, str4);
    }

    public static String N(String str, boolean z) {
        if (str == null || StringsKt.T(str) || !in.swiggy.android.widget.instamart.item.kit.marker.c.u(str)) {
            if (str == null || StringsKt.T(str)) {
                return "Favorite=" + z;
            }
            return str + "~Favorite=" + z;
        }
        String string = str.toString();
        String strValueOf = String.valueOf(z);
        string.getClass();
        strValueOf.getClass();
        try {
            JSONObject jSONObject = new JSONObject(string);
            jSONObject.put("Favorite", strValueOf);
            String string2 = JSONObjectInstrumentation.toString(jSONObject);
            string2.getClass();
            return string2;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            return string;
        }
    }

    public static final h0 O(h0 h0Var, String str, boolean z) {
        return new h0(h0Var.f69889a, h0Var.t, h0Var.u, h0Var.b, h0Var.f69890c, str, z, h0Var.f69893f, h0Var.f69894g, h0Var.f69895h, h0Var.f69896i, h0Var.f69897j, h0Var.v, h0Var.f69898k, h0Var.f69899l, null, MessageValidator.MAX_MESSAGE_LEN);
    }

    public static final void a(y2 y2Var, g gVar, m mVar, int i2) {
        y2Var.getClass();
        gVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(638615229);
        int i3 = (i0Var.g(y2Var) ? 4 : 2) | i2 | (i0Var.i(gVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            u.b(n2.e(n.b, 1.0f), null, a0.f7014j, 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-1389469447, new in.swiggy.android.feature.kycDownloader.b(y2Var, gVar), i0Var), i0Var, 1573254, 58);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.kycDownloader.b(y2Var, gVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:51:0x011c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0172  */
    /* JADX WARN: Code duplicated, block: B:56:0x017c  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public static final void b(q qVar, androidx.compose.ui.f fVar, int i2, String str, m mVar, int i3, int i4) {
        q qVar2;
        int i5;
        androidx.compose.ui.f fVar2;
        boolean z;
        boolean z2;
        i0 i0Var;
        y1 y1VarW;
        n nVar;
        androidx.compose.ui.f fVar3;
        Function0 function0;
        int i6;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1652451620);
        int i7 = i4 & 1;
        if (i7 != 0) {
            i5 = i3 | 6;
            qVar2 = qVar;
        } else if ((i3 & 6) == 0) {
            qVar2 = qVar;
            i5 = (i0Var2.g(qVar2) ? 4 : 2) | i3;
        } else {
            qVar2 = qVar;
            i5 = i3;
        }
        int i8 = i4 & 2;
        if (i8 == 0) {
            if ((i3 & 48) == 0) {
                fVar2 = fVar;
                i5 |= i0Var2.g(fVar2) ? 32 : 16;
            }
            if ((i3 & 3072) != 0) {
                if (i0Var2.g(str)) {
                    i6 = Barcode.FORMAT_PDF417;
                } else {
                    i6 = 1024;
                }
                i5 |= i6;
            }
            z = false;
            if ((i5 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var2.Z(i5 & 1, z2)) {
                nVar = n.b;
                if (i7 != 0) {
                    qVar2 = nVar;
                }
                if (i8 != 0) {
                    fVar3 = androidx.compose.ui.b.f6888k;
                } else {
                    fVar3 = fVar2;
                }
                i2 i2VarA = g2.a(new h(8.0f, true, new c0(z)), fVar3, i0Var2, (((((i5 & 14) | 48) | ((i5 << 3) & 896)) >> 3) & 112) | 6);
                int iHashCode = Long.hashCode(i0Var2.T);
                k kVarM = i0Var2.m();
                q qVarD = androidx.compose.ui.j.d(i0Var2, qVar2);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                Function2 function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
                Function2 function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function4 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                Function1 function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function1);
                Function2 function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
                q qVarO = n2.o(nVar, 31.0f);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                androidx.compose.ui.f fVar4 = fVar3;
                q qVarD2 = androidx.compose.foundation.p.d(qVarO, wVar.r0(), androidx.compose.foundation.shape.g.f4514a);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                k kVarM2 = i0Var2.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarD2);
                i0Var2.n0();
                q qVar3 = qVar2;
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
                androidx.compose.runtime.j.r(i0Var2, qVarD3, function5);
                q qVarA = androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6882e);
                String strValueOf = String.valueOf(i2);
                TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                com.facebook.internal.x.g(strValueOf, textStyleV2, textColor, qVarA, 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
                i0Var = i0Var2;
                i0Var.s(true);
                com.facebook.internal.x.g(str, TextStyleV2.BODY1_NEUTRAL_REGULAR, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var2, ((i5 >> 9) & 14) | 432, 0, 8184);
                i0Var.s(true);
                fVar2 = fVar4;
                qVar2 = qVar3;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.address.formV2.ui.common.g(qVar2, fVar2, i2, str, i3, i4, 1);
            }
        }
        i5 |= 48;
        fVar2 = fVar;
        if ((i3 & 3072) != 0) {
            if (i0Var2.g(str)) {
                i6 = Barcode.FORMAT_PDF417;
            } else {
                i6 = 1024;
            }
            i5 |= i6;
        }
        z = false;
        if ((i5 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var2.Z(i5 & 1, z2)) {
            nVar = n.b;
            if (i7 != 0) {
                qVar2 = nVar;
            }
            if (i8 != 0) {
                fVar3 = androidx.compose.ui.b.f6888k;
            } else {
                fVar3 = fVar2;
            }
            i2 i2VarA2 = g2.a(new h(8.0f, true, new c0(z)), fVar3, i0Var2, (((((i5 & 14) | 48) | ((i5 << 3) & 896)) >> 3) & 112) | 6);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            k kVarM3 = i0Var2.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVar2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA2, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function7);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf2, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD4, function10);
            q qVarO2 = n2.o(nVar, 31.0f);
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            androidx.compose.ui.f fVar5 = fVar3;
            q qVarD5 = androidx.compose.foundation.p.d(qVarO2, wVar2.r0(), androidx.compose.foundation.shape.g.f4514a);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode4 = Long.hashCode(i0Var2.T);
            k kVarM4 = i0Var2.m();
            q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarD5);
            i0Var2.n0();
            q qVar4 = qVar2;
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function6);
            androidx.compose.runtime.j.r(i0Var2, kVarM4, function7);
            androidx.activity.a.u(iHashCode4, i0Var2, function8, i0Var2, function9);
            androidx.compose.runtime.j.r(i0Var2, qVarD6, function10);
            q qVarA2 = androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6882e);
            String strValueOf2 = String.valueOf(i2);
            TextStyleV2 textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            TextColor textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
            com.facebook.internal.x.g(strValueOf2, textStyleV3, textColor2, qVarA2, 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
            i0Var = i0Var2;
            i0Var.s(true);
            com.facebook.internal.x.g(str, TextStyleV2.BODY1_NEUTRAL_REGULAR, textColor2, null, 0, null, 0, false, null, false, null, null, null, i0Var2, ((i5 >> 9) & 14) | 432, 0, 8184);
            i0Var.s(true);
            fVar2 = fVar5;
            qVar2 = qVar4;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.common.g(qVar2, fVar2, i2, str, i3, i4, 1);
        }
    }

    public static final void c(String str, String str2, int i2, int i3, Function0 function0, Function0 function1, m mVar, int i4) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2084529205);
        int i5 = i4 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.e(i2) ? 256 : 128) | (i0Var.e(i3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function0) ? 16384 : 8192) | (i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i5 & 1, (74899 & i5) != 74898)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-213298250, new in.swiggy.android.composer.feature.smartNudges.ui.b(i2, i3, str2, str, function0, function1), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.smartNudges.ui.b(str, str2, i2, i3, function0, function1, i4);
        }
    }

    public static final void d(int i2, m mVar, in.swiggy.address.ui.addAddress.b bVar, Function0 function0, Function0 function1) {
        String str;
        String str2;
        Function0 function2 = function0;
        Function0 function3 = function1;
        bVar.getClass();
        function2.getClass();
        function3.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-928668797);
        int i3 = i2 | (i0Var.g(bVar) ? 4 : 2) | (i0Var.i(function2) ? 32 : 16) | (i0Var.i(function3) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            n nVar = n.b;
            q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(nVar, jQ1, fVarB), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5));
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function9);
            q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 7);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function9);
            q qVarA = j2.a(nVar, 1.0f);
            if (bVar.equals(in.swiggy.address.ui.addAddress.c.f28863a)) {
                str = "Turn on device location";
            } else if (bVar.equals(in.swiggy.address.ui.addAddress.d.f28864a)) {
                str = "Grant location permission";
            } else {
                str = bVar.equals(in.swiggy.address.ui.addAddress.e.f28865a) ? "Turn on precise location" : "Permissions Granted";
            }
            com.facebook.internal.x.g(str, TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, qVarA, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            int i4 = i3 & 112;
            boolean z = i4 == 32;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z || objU == w0Var) {
                objU = new v1(26, function2);
                i0Var.t0(objU);
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_clear_filled_24dp), "Close", in.swiggy.android.network.interceptors.v.v(nVar, (Function0) objU), null, false, i0Var, 48, 24);
            i0Var.s(true);
            b(null, null, 1, "Go to Settings", i0Var, 3456, 3);
            b(androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 1, nVar), null, 2, "Select Location", i0Var, 3462, 2);
            List list = in.swiggy.address.v5.utils.b.f29210a;
            z2 z2Var = s.f37745a;
            ThemeType themeType = (ThemeType) i0Var.k(z2Var);
            themeType.getClass();
            int i5 = in.swiggy.address.v5.utils.a.f29209a[themeType.ordinal()];
            if (i5 != 1) {
                str2 = i5 != 2 ? "Swiggy" : "Toing";
            } else {
                str2 = "Snacc";
            }
            b(null, fVar, 3, "Grant location permission to ".concat(str2), i0Var, 432, 1);
            q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA2 = g2.a(new h(12.0f, true, new c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode3 = Long.hashCode(i0Var.T);
            k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function6);
            androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
            q qVarA2 = j2.a(nVar, 1.0f);
            o oVar = new o(null);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            List list2 = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
            ((ThemeType) i0Var.k(z2Var)).getClass();
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.f44504c;
            in.swiggy.android.dls.compose.superbutton.l lVar = in.swiggy.android.dls.compose.superbutton.l.b;
            in.swiggy.android.dls.compose.superbutton.b bVar2 = in.swiggy.android.dls.compose.superbutton.b.f44479c;
            in.swiggy.android.dls.compose.superbutton.e eVar = in.swiggy.android.dls.compose.superbutton.e.f44492a;
            in.swiggy.android.dls.compose.superbutton.w wVar2 = in.swiggy.android.dls.compose.superbutton.w.f44519a;
            in.swiggy.android.dls.compose.superbutton.r rVar = in.swiggy.android.dls.compose.superbutton.r.b;
            function2 = function0;
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, lVar, bVar2, eVar, wVar2, rVar, buttonElevationConfig, "Cancel", (String) null, hVar, function2, 1024), qVarA2, null, null, null, null, i0Var, 0, 60);
            q qVarA3 = j2.a(nVar, 1.0f);
            o oVar2 = new o(null);
            ((ThemeType) i0Var.k(z2Var)).getClass();
            ((ThemeType) i0Var.k(z2Var)).getClass();
            boolean z2 = (i4 == 32) | ((i3 & 896) == 256);
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                function3 = function1;
                objU2 = new in.swiggy.address.v5.ui.permissionCard.c(function3, function2, 0);
                i0Var.t0(objU2);
            } else {
                function3 = function1;
            }
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar2, in.swiggy.android.dls.compose.superbutton.k.b, bVar2, eVar, wVar2, rVar, buttonElevationConfig, "Settings", (String) null, hVar, (Function0) objU2, 1024), qVarA3, null, null, null, null, i0Var, 0, 60);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.v5.ui.permissionCard.b(bVar, function2, function3, i2);
        }
    }

    public static final void e(boolean z, in.swiggy.address.ui.addAddress.b bVar, Function0 function0, Function0 function1, m mVar, int i2) {
        bVar.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1511662028);
        int i3 = (i0Var.h(z) ? 4 : 2) | i2 | (i0Var.g(bVar) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            if (z) {
                i0Var.j0(-1191182875);
                Object objU = i0Var.U();
                if (objU == l.f6605a) {
                    objU = new in.swiggy.address.searchLocation.ui.addressComponent.e(9);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(-2131131546, new in.swiggy.address.v5.ui.permissionCard.b(bVar, function0, function1), i0Var), i0Var, 390, 2);
            } else {
                i0Var.j0(-1193638354);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.o(z, bVar, function0, function1, i2);
        }
    }

    public static final m0 f(float f2, int i2, long j2, m mVar) {
        androidx.compose.animation.core.h0 h0VarB = u1.b(u1.h(null, mVar, 1), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1000.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(i2, 0, androidx.compose.animation.core.a0.f2462a, 2), RepeatMode.Restart), null, mVar, 4536, 8);
        List listJ = kotlin.collections.a0.j(new a0(j2), new a0(a0.c(f2, j2, 14)), new a0(j2));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(10.0f)) << 32) | (((long) Float.floatToRawIntBits(10.0f)) & 4294967295L);
        float fFloatValue = ((Number) h0VarB.getValue()).floatValue();
        float fFloatValue2 = ((Number) h0VarB.getValue()).floatValue();
        return new m0(0, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue2)) & 4294967295L), null, listJ);
    }

    public static final float g(float f2, androidx.compose.foundation.relocation.b bVar) {
        return Float.isNaN(f2) ? ((Number) bVar.invoke()).floatValue() : f2;
    }

    public static void h(RecyclerView recyclerView, in.swiggy.android.mxn.grid.usecase.a aVar) {
        recyclerView.getClass();
        if (recyclerView.getWidth() <= 0) {
            return;
        }
        float width = recyclerView.getWidth() / 2.0f;
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView.getChildAt(i2);
            if (childAt != null) {
                float fC = r.c(Math.abs(((childAt.getRight() + childAt.getLeft()) / 2.0f) - width) / width, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                float fC2 = r.c(1.0f - (aVar.f59483a * fC), 0.65f, 1.0f);
                float fC3 = r.c(1.0f - (fC * aVar.b), 0.9f, 1.0f);
                childAt.setAlpha(fC2);
                childAt.setScaleX(fC3);
                childAt.setScaleY(fC3);
            }
        }
    }

    public static in.swiggy.android.mxn.grid.usecase.a i(Integer num) {
        int iIntValue = num != null ? num.intValue() : 0;
        Integer numValueOf = Integer.valueOf(iIntValue);
        if (iIntValue <= 0) {
            numValueOf = null;
        }
        float fC = r.c((numValueOf != null ? numValueOf.intValue() : in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST) / 400.0f, 0.75f, 1.75f);
        return new in.swiggy.android.mxn.grid.usecase.a(r.c(0.42f / fC, 0.2f, 0.55f), r.c(0.1f / fC, 0.04f, 0.16f));
    }

    public static void j(int i2, long[] jArr, long[] jArr2) {
        jArr2[i2] = jArr[0];
        jArr2[i2 + 1] = jArr[1];
        jArr2[i2 + 2] = jArr[2];
        jArr2[i2 + 3] = jArr[3];
        jArr2[i2 + 4] = jArr[4];
        jArr2[i2 + 5] = jArr[5];
        jArr2[i2 + 6] = jArr[6];
        jArr2[i2 + 7] = jArr[7];
        jArr2[i2 + 8] = jArr[8];
    }

    public static void k(Canvas canvas, boolean z) {
        Method method;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            androidx.camera.camera2.internal.compat.a.l(canvas, z);
            return;
        }
        if (!f72393c) {
            try {
                if (i2 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f72392a = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    b = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f72392a = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    b = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f72392a;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = b;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f72393c = true;
        }
        if (z) {
            try {
                Method method4 = f72392a;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = b) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static void l(DoDigitalMenuActivity doDigitalMenuActivity, j jVar) {
        jVar.getClass();
        in.swiggy.android.notificationkit.utils.i iVarA = com.google.android.gms.common.wrappers.b.a(doDigitalMenuActivity);
        if (iVarA instanceof in.swiggy.android.notificationkit.utils.f) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - doDigitalMenuActivity.getSharedPreferences("dm_live_permission", 0).getLong("last_prompt_ms", 0L);
        if (0 <= jCurrentTimeMillis && jCurrentTimeMillis < 604800001) {
            Context applicationContext = doDigitalMenuActivity.getApplicationContext();
            applicationContext.getClass();
            com.bumptech.glide.d.H(applicationContext, new in.swiggy.android.notificationkit.pushnotification.k(LiveUpdateTracker$PermissionEvent.COOLDOWN_SKIPPED, iVarA));
            return;
        }
        DoDigitalMenuActivity doDigitalMenuActivity2 = (DoDigitalMenuActivity) jVar.b;
        in.swiggy.android.notificationkit.utils.i iVarA2 = com.google.android.gms.common.wrappers.b.a(doDigitalMenuActivity2);
        if (!(iVarA2 instanceof in.swiggy.android.notificationkit.utils.h) || Build.VERSION.SDK_INT < 33) {
            ((c) jVar.f60455c).invoke(iVarA2);
            return;
        }
        Context applicationContext2 = doDigitalMenuActivity2.getApplicationContext();
        applicationContext2.getClass();
        com.bumptech.glide.d.H(applicationContext2, new in.swiggy.android.notificationkit.pushnotification.k(LiveUpdateTracker$PermissionEvent.PROMPT_SHOWN, iVarA2));
        ((androidx.activity.result.b) jVar.f60456d).a("android.permission.POST_NOTIFICATIONS");
    }

    public static final int m(int i2) {
        com.swiggy.android.dw.schema.properties.e eVar = com.swiggy.android.dw.schema.properties.f.Companion;
        eVar.getClass();
        if (i2 == 1) {
            return 51;
        }
        eVar.getClass();
        if (i2 == 2) {
            return 49;
        }
        eVar.getClass();
        if (i2 == 3) {
            return 53;
        }
        eVar.getClass();
        if (i2 == 4) {
            return 19;
        }
        eVar.getClass();
        if (i2 == 5) {
            return 17;
        }
        eVar.getClass();
        if (i2 == 6) {
            return 21;
        }
        eVar.getClass();
        if (i2 == 7) {
            return 83;
        }
        eVar.getClass();
        if (i2 == 8) {
            return 81;
        }
        eVar.getClass();
        return i2 == 9 ? 85 : 51;
    }

    public static final t0 n(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("im_cart_url_preheating_config");
        if (value == null) {
            value = "{\"timeout_ms\": \"120000\", \"delay_ms\": \"1000\", \"url_preheating_enabled\": false, \"preheat_url\": \"https://stores.swiggy.com/connect\"}";
        }
        try {
            if (StringsKt.T(value)) {
                return new t0();
            }
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            return (t0) aVar.b(value, t0.Companion.serializer());
        } catch (Exception unused) {
            return new t0();
        }
    }

    public static final String o(in.swiggy.android.repositories.interfaces.b bVar) {
        bVar.getClass();
        return ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("im_cart_url_preheating", "default");
    }

    public static final boolean p(Context context) {
        context.getClass();
        int iC = com.afollestad.materialdialogs.utils.b.c(context, null, Integer.valueOf(R.attr.textColorPrimary), null, 10);
        if (iC == 0) {
            return false;
        }
        return 1.0d - (((((double) Color.blue(iC)) * 0.114d) + ((((double) Color.green(iC)) * 0.587d) + (((double) Color.red(iC)) * 0.299d))) / 255.0d) >= 0.5d;
    }

    public static final boolean q(XmlResourceParser xmlResourceParser) {
        return xmlResourceParser.getEventType() == 1 || (xmlResourceParser.getDepth() < 1 && xmlResourceParser.getEventType() == 3);
    }

    public static boolean r(String str, String str2, IFeatureFlags iFeatureFlags, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, dagger.a aVar) {
        str.getClass();
        str2.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        aVar.getClass();
        boolean z = false;
        try {
            DiscoveryScreenLinkResolver discoveryScreenLinkResolver = new DiscoveryScreenLinkResolver(iFeatureFlags, bVar, aVar);
            if (!discoveryScreenLinkResolver.resolve(str) || !discoveryScreenLinkResolver.resolve(str2)) {
                in.swiggy.android.commons.utils.w.d("Invalid deeplinks passed: " + str + ", " + str2);
            }
            List listJ = kotlin.collections.a0.j("layout_type", "collection_id", "screen_type", "tags", "customerPage", "pageType", "sourceHost");
            Uri uri = Uri.parse(str);
            Uri uri2 = Uri.parse(str2);
            List<String> list = listJ;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (String str3 : list) {
                    if (!Intrinsics.e(uri.getQueryParameter(str3), uri2.getQueryParameter(str3))) {
                        z = true;
                        break;
                    }
                }
            }
            return !z;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("DiscoveryDeeplinkUtils", e2);
            return false;
        }
    }

    public static boolean s(long[] jArr) {
        for (int i2 = 0; i2 < 9; i2++) {
            if (jArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static final void t(in.swiggy.android.analytics.interfaces.a aVar, String str, int i2, int i3, String str2) {
        HashMap map = new HashMap();
        map.put("request_code", Integer.valueOf(i2));
        map.put("result_code", Integer.valueOf(i3));
        aVar.a(aVar.t(str2, str, map.toString(), 0));
    }

    public static final void u(in.swiggy.android.analytics.newrelic.b bVar, String str, int i2, int i3, String str2) {
        HashMap map = new HashMap();
        com.airbnb.lottie.compose.a.w(i2, map, "request_code", i3, "result_code");
        map.put("source", str2);
        bVar.a(str, map);
    }

    public static final void v(in.swiggy.android.analytics.interfaces.a aVar, SwiggyLynxWebView swiggyLynxWebView, int i2, int i3, String str) {
        aVar.getClass();
        if (swiggyLynxWebView != null) {
            t(aVar, "web_cart_activity_result", i2, i3, str);
        } else {
            t(aVar, "web_cart_killed", i2, i3, str);
        }
    }

    public static final void w(in.swiggy.android.analytics.newrelic.b bVar, SwiggyLynxWebView swiggyLynxWebView, int i2, int i3, String str) {
        bVar.getClass();
        if (swiggyLynxWebView != null) {
            u(bVar, "web_cart_activity_result", i2, i3, str);
        } else {
            u(bVar, "web_cart_killed", i2, i3, str);
        }
    }

    public static final void x(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.swiggylynx.state.b bVar, String str) {
        HashMap map = new HashMap();
        in.swiggy.android.swiggylynx.utils.a aVar2 = bVar.b;
        map.put("request_code", Integer.valueOf(aVar2 != null ? aVar2.f66054a : -999));
        in.swiggy.android.swiggylynx.utils.a aVar3 = bVar.b;
        map.put("result_code", Integer.valueOf(aVar3 != null ? aVar3.b : -999));
        PaymentType paymentTypeA = bVar.a();
        String identifier = paymentTypeA != null ? paymentTypeA.getIdentifier() : null;
        if (identifier == null) {
            identifier = "";
        }
        map.put("payment_method", identifier);
        aVar.a(aVar.t(str, "web_cart_refresh_handle", map.toString(), 0));
    }

    public static final void y(in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.swiggylynx.state.b bVar2, String str) {
        HashMap map = new HashMap();
        in.swiggy.android.swiggylynx.utils.a aVar = bVar2.b;
        map.put("request_code", Integer.valueOf(aVar != null ? aVar.f66054a : -999));
        in.swiggy.android.swiggylynx.utils.a aVar2 = bVar2.b;
        map.put("result_code", Integer.valueOf(aVar2 != null ? aVar2.b : -999));
        map.put("source", str);
        PaymentType paymentTypeA = bVar2.a();
        String identifier = paymentTypeA != null ? paymentTypeA.getIdentifier() : null;
        if (identifier == null) {
            identifier = "";
        }
        map.put("payment_method", identifier);
        bVar.a("web_cart_refresh_handle", map);
    }

    public static final long z(long j2, float f2) {
        return (Float.isNaN(f2) || f2 >= 1.0f) ? j2 : a0.c(a0.e(j2) * f2, j2, 14);
    }
}
