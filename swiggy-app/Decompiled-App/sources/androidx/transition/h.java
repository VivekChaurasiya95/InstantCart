package androidx.transition;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.ImageReader;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.appcompat.app.v;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.y;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.material.k1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.p;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.u1;
import androidx.transition.h;
import androidx.work.impl.model.z;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.ui.m0;
import com.google.android.exoplayer2.x0;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.Streams;
import com.nimbusds.jose.shaded.json.JSONObject;
import com.nimbusds.jose.util.Base64URL;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import in.swiggy.address.formV2.statemanagers.common.e0;
import in.swiggy.android.addresskit.models.IacPnPayload;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mndutils.navigation.b4;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.widget.staggered.grid.compose.kit.StaggeredScaleType;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.collections.a0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static com.google.android.exoplayer2.text.cea.i f12100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f12101d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12102a;
    public final /* synthetic */ Rect b;

    public /* synthetic */ h(int i2, Rect rect) {
        this.f12102a = i2;
        this.b = rect;
    }

    public static in.swiggy.android.imCart.crouton.i A(in.swiggy.android.imCart.data.i iVar) {
        double d2;
        double d3;
        int i2;
        int i3;
        List list;
        double d4 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (iVar == null || (list = iVar.b) == null) {
            d2 = 0.0d;
            d3 = 0.0d;
            i2 = 0;
            i3 = 0;
        } else {
            kotlin.sequences.f fVar = new kotlin.sequences.f(new kotlin.sequences.i(new kotlin.collections.w(list, 1), false, new in.swiggy.android.fragments.j(14)));
            int i4 = 0;
            int i5 = 0;
            double discountValue = 0.0d;
            while (fVar.hasNext()) {
                in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) fVar.next();
                Variation variation = lVar.f52274c;
                int i6 = lVar.b;
                if (variation.getInStock()) {
                    double d5 = i6;
                    double discounted = (variation.getPrice().getDiscounted() * d5) + d4;
                    discountValue += variation.isPrintItem() ? variation.getPrice().getDiscountValue() * d5 : (variation.getPrice().getActual() * d5) - ((double) lVar.f52280i);
                    i5 += i6;
                    d4 = discounted;
                }
                i4 += i6;
            }
            d2 = d4;
            d3 = discountValue;
            i2 = i4;
            i3 = i5;
        }
        return new in.swiggy.android.imCart.crouton.i(d2, d3, i2, i3);
    }

    public static Object B(Map map, String str, Class cls) throws ParseException {
        if (map.get(str) == null) {
            return null;
        }
        Object obj = map.get(str);
        if (cls.isAssignableFrom(obj.getClass())) {
            return obj;
        }
        throw new ParseException(defpackage.w.D("Unexpected type of JSON object member with key \"", str, "\""), 0);
    }

    public static int C(Drawable drawable) {
        return drawable.getLayoutDirection();
    }

    public static long D(JSONObject jSONObject, String str) throws ParseException {
        Number number = (Number) B(jSONObject, str, Number.class);
        if (number != null) {
            return number.longValue();
        }
        throw new ParseException(defpackage.w.D("JSON object member with key \"", str, "\" is missing or null"), 0);
    }

    public static final int E(String str) {
        str.getClass();
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String F(String str, Map map) {
        return (String) B(map, str, String.class);
    }

    public static List G(String str, Map map) throws ParseException {
        String[] strArr;
        List list = (List) B(map, str, List.class);
        if (list == null) {
            strArr = null;
        } else {
            try {
                strArr = (String[]) list.toArray(new String[0]);
            } catch (ArrayStoreException unused) {
                throw new ParseException(defpackage.w.D("JSON object member with key \"", str, "\" is not an array of strings"), 0);
            }
        }
        if (strArr == null) {
            return null;
        }
        return Arrays.asList(strArr);
    }

    public static URI H(String str, Map map) throws ParseException {
        String strF = F(str, map);
        if (strF == null) {
            return null;
        }
        try {
            return new URI(strF);
        } catch (URISyntaxException e2) {
            throw new ParseException(e2.getMessage(), 0);
        }
    }

    public static final void I(in.swiggy.android.discovery.viewmodels.i iVar, Nudge nudge) {
        iVar.getClass();
        nudge.getClass();
        iVar.A.setValue(new in.swiggy.android.commons.utils.l(new b4(nudge)));
    }

    public static final boolean J(List list, SharedPreferences sharedPreferences) {
        Object next;
        list.getClass();
        boolean zT = in.swiggy.android.network.interceptors.v.t(sharedPreferences, "android_enable_im_modular_search_fallback", "true");
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.widget.item.label.kit.a));
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) next;
        return zT && Intrinsics.e(aVar != null ? Boolean.valueOf(kotlin.text.x.q(((in.swiggy.android.widget.item.label.d) ((in.swiggy.android.widget.item.label.kit.a) aVar)).f74488h.getText(), OrderInfo.JOB_TYPE_INSTAMART, true)) : null, Boolean.TRUE);
    }

    public static boolean K(Bundle bundle) {
        return Intrinsics.e(bundle.getString("category"), "smart-nudges-iac-event-pn");
    }

    public static final void L(String str, Function1 function1) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        function1.invoke(str);
    }

    public static final String M(String str) {
        str.getClass();
        try {
            Uri uri = Uri.parse(str);
            String path = uri.getPath();
            boolean z = false;
            if (path != null && StringsKt.K(path, "/api/v1/dinersone-restaurant", false)) {
                z = true;
            }
            boolean zE = Intrinsics.e(uri.getQueryParameter("subPage"), "DINEOUT_RESTAURANT_PAYMENT");
            if (z) {
                return zE ? "DO-PayBill" : "DO-Detail";
            }
            return null;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("DineoutPayBillUtils", e2);
            return null;
        }
    }

    public static boolean N(String... strArr) {
        for (String str : strArr) {
            if (com.bumptech.glide.d.a0(str)) {
                return false;
            }
        }
        return true;
    }

    public static JSONObject O(String str) throws ParseException {
        try {
            com.nimbusds.jose.shaded.json.parser.b bVar = new com.nimbusds.jose.shaded.json.parser.b();
            bVar.f25045a = 640;
            Object objA = bVar.a(str);
            if (objA instanceof JSONObject) {
                return (JSONObject) objA;
            }
            throw new ParseException("JSON entity is not an object", 0);
        } catch (com.nimbusds.jose.shaded.json.parser.ParseException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.j(e2.getMessage(), "Invalid JSON: ");
            return null;
        } catch (Exception e3) {
            com.google.android.exoplayer2.extractor.mp3.d.j(e3.getMessage(), "Unexpected exception: ");
            return null;
        }
    }

    public static float P(String str, in.swiggy.android.commons.utils.contextservice.c cVar, IFeatureFlags iFeatureFlags, in.swiggy.android.instamart.repository.g gVar, boolean z) {
        boolean z2;
        str.getClass();
        cVar.getClass();
        gVar.getClass();
        if (str.equals("store-menu-search-instamart") && !z && gVar.a().f54001d) {
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
            float fT = bVar.t();
            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                z2 = false;
            } else {
                in.swiggy.android.commons.utils.j jVar = bVar.b;
                z2 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
            }
            if (z2 && com.facebook.appevents.j.O(iFeatureFlags.getValue("android_im_large_screen_revamp"), true)) {
                return 120.0f;
            }
        }
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public static void Q(in.swiggy.android.analytics.interfaces.a aVar, Bundle bundle) {
        IacPnPayload iacPnPayload = (IacPnPayload) bundle.getParcelable("iac_address_edit_payload");
        if (iacPnPayload != null) {
            String addressId = iacPnPayload.getAddressId();
            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
            String triggerName = iacPnPayload.getTriggerName();
            String addressId2 = iacPnPayload.getAddressId();
            String string = bundle.getString("landingActivity");
            if (string == null) {
                string = "";
            }
            in.swiggy.android.addresskit.models.c cVar = new in.swiggy.android.addresskit.models.c(triggerName, addressId2, string);
            kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
            aVar.d(aVar.f(9999, "notification", "push_notification_clicked", addressId, rVar2.d(okio.b0.f(rVar2.b, kotlin.jvm.internal.q.c(in.swiggy.android.addresskit.models.c.class)), cVar)));
        }
    }

    public static boolean R(Drawable drawable, int i2) {
        return drawable.setLayoutDirection(i2);
    }

    public static final void S(View view, Haptic haptic, Function0 function0) {
        view.getClass();
        view.setOnClickListener(new m0(1, haptic, function0, view));
    }

    public static com.caverock.androidsvg.n T(int i2, com.google.android.exoplayer2.extractor.k kVar, com.bumptech.glide.util.a aVar) throws ParserException {
        com.caverock.androidsvg.n nVarC = com.caverock.androidsvg.n.c(kVar, aVar);
        while (true) {
            int i3 = nVarC.f15795a;
            if (i3 == i2) {
                return nVarC;
            }
            a1.s(39, i3, "Ignoring unknown WAV chunk: ", "WavHeaderReader");
            long j2 = nVarC.b + 8;
            if (j2 > 2147483647L) {
                StringBuilder sb = new StringBuilder(51);
                sb.append("Chunk is too large (~2GB+) to skip; id: ");
                sb.append(i3);
                throw ParserException.c(sb.toString());
            }
            kVar.w((int) j2);
            nVarC = com.caverock.androidsvg.n.c(kVar, aVar);
        }
    }

    public static final androidx.compose.ui.graphics.a0 U(String str) {
        Object failure;
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str)));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (androidx.compose.ui.graphics.a0) (failure instanceof Result.Failure ? null : failure);
    }

    public static final void a(String str, BusinessLine businessLine, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1832641334);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(businessLine.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(-613087840, new in.swiggy.android.accounts.components.ui.screen.i(12, (Context) i0Var.k(AndroidCompositionLocals_androidKt.b), str, businessLine), i0Var), i0Var, ((i3 >> 6) & 14) | 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.staggered.grid.compose.c(str, businessLine, qVar, i2, 1);
        }
    }

    public static final void b(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str) {
        int i3;
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1319128478);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(str) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z2 = (i3 & 14) == 4;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new com.airbnb.lottie.compose.r(str);
                i0Var.t0(objU);
            }
            com.airbnb.lottie.j jVarC = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(((com.airbnb.lottie.compose.r) objU).f14260a), null, i0Var, 0, 62).getValue();
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            Unit unit = Unit.f87273a;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(10, h1Var);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.e(unit, (Function1) objU3, i0Var);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(jVarC, ((Boolean) h1Var.getValue()).booleanValue(), false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var, 956);
            if (jVarC != null) {
                i0Var.j0(794866527);
                boolean zG = i0Var.g(fVarA);
                Object objU4 = i0Var.U();
                if (zG || objU4 == w0Var) {
                    objU4 = new in.swiggy.address.ui.editaddressV2.a(fVarA, 23);
                    i0Var.t0(objU4);
                }
                z = false;
                com.airbnb.lottie.compose.c.c(jVarC, (Function0) objU4, qVar, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7679a, true, false, null, null, false, i0Var, (i3 << 3) & 896, 432, 124920);
                i0Var = i0Var;
            } else {
                z = false;
                i0Var.j0(784912768);
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.common.b(str, qVar, i2, 3);
        }
    }

    public static final void c(String str, BusinessLine businessLine, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        w0 w0Var;
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1276590058);
        int i4 = 4;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(businessLine.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            qVar2 = qVar;
            i3 |= i0Var.g(qVar2) ? 256 : 128;
        } else {
            qVar2 = qVar;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zBooleanValue = ((Boolean) i0Var.k(u1.f8147a)).booleanValue();
            boolean zH = ((i3 & 14) == 4) | i0Var.h(zBooleanValue);
            Object objU = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zH || objU == w0Var2) {
                if (zBooleanValue) {
                    objU = null;
                    w0Var = w0Var2;
                } else {
                    com.google.android.exoplayer2.e0 e0VarA = new com.google.android.exoplayer2.q(context).a();
                    w0Var = w0Var2;
                    e0VarA.G(x0.b(in.swiggy.android.commons.utils.imageutil.g.s(str, context, 0, 0, false, businessLine, false, 92)));
                    e0VarA.f0(2);
                    e0VarA.T(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    e0VarA.v(true);
                    e0VarA.b();
                    objU = e0VarA;
                }
                i0Var.t0(objU);
            } else {
                w0Var = w0Var2;
            }
            com.google.android.exoplayer2.r rVar = (com.google.android.exoplayer2.r) objU;
            boolean zI = i0Var.i(rVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.discovery.card.compose.e(rVar, i4);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.e(rVar, (Function1) objU2, i0Var);
            if (rVar != null) {
                i0Var.j0(-1040108482);
                boolean zI2 = i0Var.i(rVar);
                Object objU3 = i0Var.U();
                if (zI2 || objU3 == w0Var) {
                    objU3 = new in.swiggy.android.widget.discovery.card.compose.e(rVar, 5);
                    i0Var.t0(objU3);
                }
                androidx.compose.ui.viewinterop.g.a((Function1) objU3, qVar2, null, i0Var, (i3 >> 3) & 112, 4);
                z = false;
            } else {
                z = false;
                i0Var.j0(-1051397256);
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.staggered.grid.compose.c(str, businessLine, qVar, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:63:0x0200  */
    /* JADX WARN: Code duplicated, block: B:66:0x0224  */
    /* JADX WARN: Code duplicated, block: B:68:0x0238  */
    /* JADX WARN: Code duplicated, block: B:71:0x0292  */
    /* JADX WARN: Code duplicated, block: B:72:0x0295  */
    /* JADX WARN: Code duplicated, block: B:76:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:79:0x02db  */
    /* JADX WARN: Code duplicated, block: B:81:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x0312  */
    /* JADX WARN: Code duplicated, block: B:86:0x0325  */
    public static final void d(int i2, List list, int i3, Function2 function2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i4) {
        int i5;
        androidx.compose.ui.q qVar2;
        w0 w0Var;
        long jS1;
        boolean z;
        boolean zI;
        Object objU;
        long jS2;
        list.getClass();
        function2.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-829797457);
        if ((i4 & 6) == 0) {
            i5 = (i0Var.e(i2) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= i0Var.i(list) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= i0Var.e(i3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i6 = i5 | 24576;
        if (i0Var.Z(i6 & 1, (i6 & 9363) != 9362)) {
            final com.google.accompanist.pager.e eVarA = com.google.accompanist.pager.f.a(i2, i0Var, 0);
            Object objU2 = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (objU2 == w0Var2) {
                objU2 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU2);
            }
            final kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU2;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 20.0f, 22.0f, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.foundation.c0 c0VarA = com.facebook.appevents.j.a(com.google.android.gms.dynamite.f.b0(i0Var).X1(), 1.0f);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarG = androidx.compose.foundation.p.g(qVarO, c0VarA.f2969a, c0VarA.b, androidx.compose.foundation.shape.g.b(16.0f));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            int size = list.size();
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(qVarE, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 20.0f, 2);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            final int i7 = 0;
            com.google.accompanist.pager.c.a(size, qVarO2, eVarA, null, fVar, null, false, androidx.compose.runtime.internal.g.d(-604109820, new in.swiggy.android.composer.feature.calendar.a(i3, list, function2), i0Var), i0Var, 1572864);
            i0Var = i0Var;
            androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar, 20.0f, 20.0f, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.ui.q qVarP = n2.p(nVar, 31.0f, 30.0f);
            int iH = eVarA.h();
            androidx.compose.runtime.a0 a0Var = eVarA.f16598d;
            boolean z2 = iH > 0;
            boolean zI2 = i0Var.i(d0Var) | i0Var.g(eVarA);
            Object objU3 = i0Var.U();
            if (zI2) {
                w0Var = w0Var2;
            } else {
                w0Var = w0Var2;
                if (objU3 == w0Var) {
                }
                androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarP, z2, null, null, null, (Function0) objU3, 14);
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarK);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
                androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_cl_right_arrow, i0Var, 0);
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.draw.h.d(nVar, 180.0f);
                if (eVarA.h() > 0) {
                    i0Var.j0(246965133);
                    jS1 = com.google.android.gms.dynamite.f.b0(i0Var).B();
                    i0Var.s(false);
                } else {
                    i0Var.j0(247056180);
                    jS1 = com.google.android.gms.dynamite.f.b0(i0Var).s1();
                    i0Var.s(false);
                }
                w0 w0Var3 = w0Var;
                k1.b(cVarA0, null, qVarD4, jS1, i0Var, 440, 0);
                i0Var.s(true);
                n1.a(i0Var, n2.e(new r1(1.0f, true), 1.0f));
                androidx.compose.ui.q qVarP2 = n2.p(nVar, 31.0f, 30.0f);
                if (eVarA.h() < ((Number) a0Var.getValue()).intValue() - 1) {
                    z = true;
                } else {
                    z = false;
                }
                zI = i0Var.i(d0Var) | i0Var.g(eVarA);
                objU = i0Var.U();
                if (zI || objU == w0Var3) {
                    final int i8 = 1;
                    objU = new Function0() { // from class: in.swiggy.android.composer.feature.calendar.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i9 = i8;
                            com.google.accompanist.pager.e eVar = eVarA;
                            d0 d0Var2 = d0Var;
                            switch (i9) {
                                case 0:
                                    n.w(d0Var2, null, null, new CalendarMonthsViewPagerKt$CalendarMonthsViewPager$1$2$1$1$1(eVar, null), 3);
                                    break;
                                default:
                                    n.w(d0Var2, null, null, new CalendarMonthsViewPagerKt$CalendarMonthsViewPager$1$2$3$1$1(eVar, null), 3);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    i0Var.t0(objU);
                }
                androidx.compose.ui.q qVarK2 = androidx.compose.foundation.p.k(qVarP2, z, null, null, null, (Function0) objU, 14);
                z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarK2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function4);
                androidx.activity.a.u(iHashCode4, i0Var, function5, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD5, function6);
                androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_cl_right_arrow, i0Var, 0);
                if (eVarA.h() < ((Number) a0Var.getValue()).intValue() - 1) {
                    i0Var.j0(-1867804828);
                    jS2 = com.google.android.gms.dynamite.f.b0(i0Var).B();
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1867713781);
                    jS2 = com.google.android.gms.dynamite.f.b0(i0Var).s1();
                    i0Var.s(false);
                }
                k1.b(cVarA1, null, null, jS2, i0Var, 56, 4);
                a1.x(i0Var, true, true, true);
                qVar2 = nVar;
            }
            objU3 = new Function0() { // from class: in.swiggy.android.composer.feature.calendar.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i9 = i7;
                    com.google.accompanist.pager.e eVar = eVarA;
                    d0 d0Var2 = d0Var;
                    switch (i9) {
                        case 0:
                            n.w(d0Var2, null, null, new CalendarMonthsViewPagerKt$CalendarMonthsViewPager$1$2$1$1$1(eVar, null), 3);
                            break;
                        default:
                            n.w(d0Var2, null, null, new CalendarMonthsViewPagerKt$CalendarMonthsViewPager$1$2$3$1$1(eVar, null), 3);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            i0Var.t0(objU3);
            androidx.compose.ui.q qVarK3 = androidx.compose.foundation.p.k(qVarP, z2, null, null, null, (Function0) objU3, 14);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6882e;
            z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarK3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD4, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function4);
            androidx.activity.a.u(iHashCode5, i0Var, function5, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD6, function6);
            androidx.compose.ui.graphics.painter.c cVarA2 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_cl_right_arrow, i0Var, 0);
            androidx.compose.ui.q qVarD7 = androidx.compose.ui.draw.h.d(nVar, 180.0f);
            if (eVarA.h() > 0) {
                i0Var.j0(246965133);
                jS1 = com.google.android.gms.dynamite.f.b0(i0Var).B();
                i0Var.s(false);
            } else {
                i0Var.j0(247056180);
                jS1 = com.google.android.gms.dynamite.f.b0(i0Var).s1();
                i0Var.s(false);
            }
            w0 w0Var4 = w0Var;
            k1.b(cVarA2, null, qVarD7, jS1, i0Var, 440, 0);
            i0Var.s(true);
            n1.a(i0Var, n2.e(new r1(1.0f, true), 1.0f));
            androidx.compose.ui.q qVarP3 = n2.p(nVar, 31.0f, 30.0f);
            if (eVarA.h() < ((Number) a0Var.getValue()).intValue() - 1) {
                z = true;
            } else {
                z = false;
            }
            zI = i0Var.i(d0Var) | i0Var.g(eVarA);
            objU = i0Var.U();
            if (zI) {
                final int i9 = 1;
                objU = new Function0() { // from class: in.swiggy.android.composer.feature.calendar.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i10 = i9;
                        com.google.accompanist.pager.e eVar = eVarA;
                        d0 d0Var2 = d0Var;
                        switch (i10) {
                            case 0:
                                n.w(d0Var2, null, null, new CalendarMonthsViewPagerKt$CalendarMonthsViewPager$1$2$1$1$1(eVar, null), 3);
                                break;
                            default:
                                n.w(d0Var2, null, null, new CalendarMonthsViewPagerKt$CalendarMonthsViewPager$1$2$3$1$1(eVar, null), 3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU);
            } else {
                final int i10 = 1;
                objU = new Function0() { // from class: in.swiggy.android.composer.feature.calendar.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i11 = i10;
                        com.google.accompanist.pager.e eVar = eVarA;
                        d0 d0Var2 = d0Var;
                        switch (i11) {
                            case 0:
                                n.w(d0Var2, null, null, new CalendarMonthsViewPagerKt$CalendarMonthsViewPager$1$2$1$1$1(eVar, null), 3);
                                break;
                            default:
                                n.w(d0Var2, null, null, new CalendarMonthsViewPagerKt$CalendarMonthsViewPager$1$2$3$1$1(eVar, null), 3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarK4 = androidx.compose.foundation.p.k(qVarP3, z, null, null, null, (Function0) objU, 14);
            z0 z0VarD5 = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode6 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
            androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var, qVarK4);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD5, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM6, function4);
            androidx.activity.a.u(iHashCode6, i0Var, function5, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD8, function6);
            androidx.compose.ui.graphics.painter.c cVarA3 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_cl_right_arrow, i0Var, 0);
            if (eVarA.h() < ((Number) a0Var.getValue()).intValue() - 1) {
                i0Var.j0(-1867804828);
                jS2 = com.google.android.gms.dynamite.f.b0(i0Var).B();
                i0Var.s(false);
            } else {
                i0Var.j0(-1867713781);
                jS2 = com.google.android.gms.dynamite.f.b0(i0Var).s1();
                i0Var.s(false);
            }
            k1.b(cVarA3, null, null, jS2, i0Var, 56, 4);
            a1.x(i0Var, true, true, true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.c(i2, list, i3, function2, qVar2, i4);
        }
    }

    public static final void e(in.swiggy.android.widget.cart.crouton.compose.kit.d dVar, Function1 function1, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        dVar.getClass();
        function1.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-939042247);
        int i3 = (i0Var.g(dVar) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.InstamartLight, androidx.compose.runtime.internal.g.d(281500334, new in.swiggy.android.widget.cart.crouton.compose.k(qVar, function0, dVar, function1), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.cart.crouton.compose.k(dVar, function1, function0, qVar, i2);
        }
    }

    public static final void f(in.swiggy.android.widget.cart.crouton.compose.kit.f fVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        in.swiggy.android.dls.imageloading.h hVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(382219023);
        int i3 = (i0Var.g(fVar) ? 4 : 2) | i2;
        int i4 = 0;
        if (!i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            qVar2 = qVar;
            i0Var.c0();
        } else {
            if (!(fVar instanceof in.swiggy.android.widget.cart.crouton.compose.kit.f)) {
                throw defpackage.w.y(-2054702772, i0Var, false);
            }
            i0Var.j0(728990482);
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(in.swiggy.android.widget.cart.crouton.compose.d.y);
            in.swiggy.android.dls.imageloading.a aVar = fVar.b;
            qVar2 = qVar;
            coil.compose.l.a((aVar == null || (hVar = aVar.f45171a) == null) ? null : hVar.b(iS, iS, fVar.f69178a), null, qVar2, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 1573296, 952);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.cart.crouton.compose.l(fVar, qVar2, i2, i4);
        }
    }

    public static final void g(in.swiggy.android.widget.cart.crouton.compose.kit.e eVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        eVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1834633563);
        int i3 = (i0Var.g(eVar) ? 4 : 2) | i2;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.runtime.z2 z2Var = AndroidCompositionLocals_androidKt.b;
            Context context = (Context) i0Var.k(z2Var);
            boolean zG = i0Var.g(context);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.a(z2Var.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(-1227543707, new in.swiggy.android.widget.cart.crouton.compose.n(qVar, eVar, i4), i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.cart.crouton.compose.n(eVar, qVar, i2);
        }
    }

    public static final void h(in.swiggy.android.widget.cart.crouton.compose.kit.e eVar, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        eVar.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1286081535);
        int i3 = (i0Var.g(eVar) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-1899397514, new in.swiggy.android.widget.cart.crouton.compose.o(qVar, eVar, function1), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.cart.crouton.compose.o(eVar, function1, qVar, i2);
        }
    }

    public static final void i(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str, boolean z) {
        int i3;
        androidx.compose.ui.q qVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(509148507);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if ((i2 & 384) == 0) {
            i4 |= i0Var.h(z) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            long j2 = !z ? androidx.compose.ui.graphics.a0.f7009e : androidx.compose.ui.graphics.a0.f7014j;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(n2.g(androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(nVar, j2, u0Var), 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 8.0f), 32.0f), 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean z2 = (i4 & 14) == 4;
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.menu.header.compose.p(str, 17);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(nVar, false, (Function1) objU);
            Locale locale = Locale.ROOT;
            com.facebook.internal.x.g(o6.q(locale, str, locale), TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, qVarB, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var = i0Var;
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.v5.ui.map.p(str, qVar2, z, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0231  */
    /* JADX WARN: Code duplicated, block: B:103:0x026f  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:95:0x0202  */
    /* JADX WARN: Code duplicated, block: B:98:0x0229  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [int] */
    /* JADX WARN: Type inference failed for: r16v4 */
    public static final void j(in.swiggy.android.widget.staggered.grid.compose.kit.i iVar, int i2, int i3, BusinessLine businessLine, ThemeColorMode themeColorMode, androidx.compose.runtime.m mVar, int i4) {
        int i5;
        androidx.compose.ui.layout.n nVar;
        String str;
        Function1 function1;
        int i6;
        Function0 function0;
        androidx.compose.foundation.layout.k0 k0Var;
        boolean z;
        w0 w0Var;
        String str2;
        boolean zG;
        Object objU;
        androidx.compose.ui.graphics.a0 a0Var;
        androidx.compose.ui.q qVarD;
        StaggeredScaleType staggeredScaleType = iVar.f78720g;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-560550425);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? i0Var.g(iVar) : i0Var.i(iVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= i0Var.e(i2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= i0Var.e(i3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= i0Var.e(businessLine.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= i0Var.e(themeColorMode.ordinal()) ? 16384 : 8192;
        }
        if (i0Var.Z(i5 & 1, (i5 & 9363) != 9362)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            String str3 = iVar.f78718e;
            int i7 = in.swiggy.android.widget.staggered.grid.compose.d.f78681a[staggeredScaleType.ordinal()];
            if (i7 == 1 || i7 == 2) {
                nVar = androidx.compose.ui.layout.o.f7679a;
            } else {
                if (i7 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                nVar = androidx.compose.ui.layout.o.b;
            }
            androidx.compose.ui.layout.n nVar2 = nVar;
            boolean zG2 = i0Var.g(iVar.f78715a);
            Object objU2 = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zG2 || objU2 == w0Var2) {
                objU2 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            int i8 = themeColorMode == ThemeColorMode.Light ? in.swiggy.android.dls.i.imagecard_placeholder_light : in.swiggy.android.dls.i.imagecard_placeholder_dark;
            androidx.compose.foundation.layout.k0 k0Var2 = n2.f3607c;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, k0Var2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var.j0(-1882982469);
                z = false;
                k0Var = k0Var2;
                function1 = function6;
                str = str3;
                i6 = -1898771947;
                function0 = function2;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i8, i0Var, 0), null, k0Var, null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            } else {
                str = str3;
                function1 = function6;
                i6 = -1898771947;
                function0 = function2;
                k0Var = k0Var2;
                z = false;
                i0Var.j0(-1898771947);
            }
            i0Var.s(z);
            coil.request.i iVar2 = new coil.request.i(context);
            iVar2.f13340c = in.swiggy.android.widget.compose.kit.r.a(i2, staggeredScaleType == StaggeredScaleType.FIXED_WIDTH_FROM_TOP ? z : i3, 240, businessLine, iVar.f78715a, false, false, false, false);
            iVar2.d(true);
            coil.request.k kVarB = iVar2.b();
            boolean zG3 = i0Var.g(h1Var);
            Object objU3 = i0Var.U();
            if (zG3) {
                w0Var = r18;
            } else {
                w0Var = w0Var2;
                if (objU3 == w0Var) {
                }
                coil.compose.l.a(kVarB, null, k0Var, (Function1) objU3, null, nVar2, null, i0Var, 432, 936);
                str2 = iVar.b;
                if (str2 != null) {
                    i0Var.j0(-1881782428);
                    zG = i0Var.g(str);
                    objU = i0Var.U();
                    if (zG || objU == w0Var) {
                        objU = U(str);
                        i0Var.t0(objU);
                    }
                    a0Var = (androidx.compose.ui.graphics.a0) objU;
                    qVarD = androidx.compose.ui.n.b;
                    if (a0Var != null) {
                        qVarD = androidx.compose.foundation.p.d(qVarD, a0Var.f7017a, androidx.compose.ui.graphics.i0.b);
                    }
                    androidx.compose.ui.q qVarThen = k0Var.then(qVarD);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, z);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarThen);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, function3);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
                    androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
                    com.facebook.internal.x.g(str2, iVar.f78717d, iVar.f78716c, null, 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8184);
                    i0Var = i0Var;
                    i0Var.s(true);
                } else {
                    i0Var.j0(i6);
                }
                i0Var.s(z);
                i0Var.s(true);
            }
            objU3 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(12, h1Var);
            i0Var.t0(objU3);
            coil.compose.l.a(kVarB, null, k0Var, (Function1) objU3, null, nVar2, null, i0Var, 432, 936);
            str2 = iVar.b;
            if (str2 != null) {
                i0Var.j0(-1881782428);
                zG = i0Var.g(str);
                objU = i0Var.U();
                if (zG) {
                    objU = U(str);
                    i0Var.t0(objU);
                } else {
                    objU = U(str);
                    i0Var.t0(objU);
                }
                a0Var = (androidx.compose.ui.graphics.a0) objU;
                qVarD = androidx.compose.ui.n.b;
                if (a0Var != null) {
                    qVarD = androidx.compose.foundation.p.d(qVarD, a0Var.f7017a, androidx.compose.ui.graphics.i0.b);
                }
                androidx.compose.ui.q qVarThen2 = k0Var.then(qVarD);
                z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, z);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarThen2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
                androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function7);
                com.facebook.internal.x.g(str2, iVar.f78717d, iVar.f78716c, null, 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8184);
                i0Var = i0Var;
                i0Var.s(true);
            } else {
                i0Var.j0(i6);
            }
            i0Var.s(z);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.c(iVar, i2, i3, businessLine, themeColorMode, i4);
        }
    }

    public static final void k(in.swiggy.android.widget.staggered.grid.compose.kit.j jVar, int i2, int i3, BusinessLine businessLine, androidx.compose.runtime.m mVar, int i4) {
        int i5;
        int i6;
        int i7;
        String str = jVar.f78721a;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1173852042);
        if ((i4 & 6) == 0) {
            i5 = ((i4 & 8) == 0 ? i0Var.g(jVar) : i0Var.i(jVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 = i2;
            i5 |= i0Var.e(i6) ? 32 : 16;
        } else {
            i6 = i2;
        }
        if ((i4 & 384) == 0) {
            i7 = i3;
            i5 |= i0Var.e(i7) ? 256 : 128;
        } else {
            i7 = i3;
        }
        if ((i4 & 3072) == 0) {
            i5 |= i0Var.e(businessLine.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i5 & 1, (i5 & 1171) != 1170)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = i0Var.g(str);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                str.getClass();
                objU = new com.airbnb.lottie.compose.r(str);
                i0Var.t0(objU);
            }
            com.airbnb.lottie.j jVarC = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(((com.airbnb.lottie.compose.r) objU).f14260a), null, i0Var, 0, 62).getValue();
            int i8 = jVar.f78722c;
            if (i8 <= 0) {
                i8 = Integer.MAX_VALUE;
            }
            int i9 = i8;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            Unit unit = Unit.f87273a;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(11, h1Var);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.e(unit, (Function1) objU3, i0Var);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(jVarC, ((Boolean) h1Var.getValue()).booleanValue(), false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i9, i0Var, 956);
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-1050998398, new y0(jVar.b, context, i6, i7, businessLine), i0Var);
            if (jVarC != null) {
                i0Var.j0(-601036195);
                androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                boolean zG2 = i0Var.g(fVarA);
                Object objU4 = i0Var.U();
                if (zG2 || objU4 == w0Var) {
                    objU4 = new in.swiggy.address.ui.editaddressV2.a(fVarA, 24);
                    i0Var.t0(objU4);
                }
                com.airbnb.lottie.compose.c.c(jVarC, (Function0) objU4, k0Var, false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.f7679a, true, false, null, null, false, i0Var, 384, 432, 124920);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                i0Var.j0(1504640353);
                fVarD.invoke(i0Var, 6);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dosplitbill.presentation.ui.components.b(jVar, i2, i3, businessLine, i4);
        }
    }

    public static final void l(in.swiggy.android.widget.cart.crouton.compose.kit.g gVar, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        gVar.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1057024715);
        int i3 = (i0Var.g(gVar) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(157022144, new in.swiggy.android.widget.cart.crouton.compose.m(qVar, gVar, function1), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.cart.crouton.compose.m(gVar, function1, qVar, i2);
        }
    }

    public static final long m(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final void n(in.swiggy.android.widget.staggered.grid.compose.kit.d dVar, BusinessLine businessLine, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1065851731);
        int i3 = (i0Var.i(dVar) ? 4 : 2) | i2 | (i0Var.e(businessLine.ordinal()) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (!i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.c0();
        } else if (dVar instanceof in.swiggy.android.widget.staggered.grid.compose.kit.a) {
            i0Var.j0(-2081290520);
            a(((in.swiggy.android.widget.staggered.grid.compose.kit.a) dVar).f78694a, businessLine, qVar, i0Var, i3 & 1008);
            i0Var.s(false);
        } else if (dVar instanceof in.swiggy.android.widget.staggered.grid.compose.kit.b) {
            i0Var.j0(-2081287299);
            b((i3 >> 3) & 112, i0Var, qVar, ((in.swiggy.android.widget.staggered.grid.compose.kit.b) dVar).f78695a);
            i0Var.s(false);
        } else {
            if (!(dVar instanceof in.swiggy.android.widget.staggered.grid.compose.kit.c)) {
                throw defpackage.w.y(-2081292184, i0Var, false);
            }
            i0Var.j0(-2081284440);
            c(((in.swiggy.android.widget.staggered.grid.compose.kit.c) dVar).f78696a, businessLine, qVar, i0Var, i3 & 1008);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(dVar, businessLine, qVar, i2, 29);
        }
    }

    public static final void o(in.swiggy.android.widget.staggered.grid.compose.kit.h hVar, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        boolean z;
        boolean z2;
        String str = hVar.f78714m;
        yVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-699820070);
        int i3 = i2 | (i0Var.g(hVar) ? 4 : 2) | (i0Var.g(yVar) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean zG = i0Var.g(str);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = U(str);
                i0Var.t0(objU);
            }
            androidx.compose.ui.graphics.a0 a0Var = (androidx.compose.ui.graphics.a0) objU;
            float f2 = ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).screenWidthDp - hVar.p;
            if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                f2 = 0.0f;
            }
            qVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarThen = n2.e(qVar2, 1.0f).then(a0Var != null ? androidx.compose.foundation.p.d(qVar2, a0Var.f7017a, androidx.compose.ui.graphics.i0.b) : qVar2);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.q qVarE = n2.e(qVar2, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            if (hVar.f78705d) {
                i0Var.j0(1907778308);
                p(hVar, i0Var, i3 & 14);
                z = false;
            } else {
                z = false;
                i0Var.j0(1903198244);
            }
            i0Var.s(z);
            androidx.compose.ui.q qVarE2 = n2.e(qVar2, 1.0f);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, z);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarE2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            in.swiggy.android.widget.staggered.grid.compose.kit.d dVar = hVar.n;
            if (dVar == null) {
                i0Var.j0(-2117687980);
                z2 = false;
            } else {
                z2 = false;
                i0Var.j0(-2117687979);
                n(dVar, hVar.u, androidx.compose.foundation.layout.w.f3660a.b(qVar2), i0Var, 0);
            }
            i0Var.s(z2);
            r(hVar, f2, yVar, i0Var, (i3 & 14) | ((i3 << 3) & 896));
            a1.x(i0Var, true, true, true);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(hVar, yVar, qVar2, i2, 28);
        }
    }

    public static final void p(in.swiggy.android.widget.staggered.grid.compose.kit.h hVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        float f2;
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(759836203);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(hVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            in.swiggy.android.widget.staggered.grid.compose.kit.f fVar = hVar.f78709h;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarE, fVar.f78700a, fVar.b, fVar.f78701c, fVar.f78702d);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            String str = hVar.f78710i;
            if (str == null) {
                i0Var.j0(-1603931050);
                i0Var.s(false);
                z = false;
                f2 = 1.0f;
            } else {
                i0Var.j0(-1603931049);
                int iS = dVar.S(24.0f);
                coil.request.i iVar = new coil.request.i(context);
                iVar.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 240, hVar.u, str, false, false, false, false);
                iVar.d(true);
                f2 = 1.0f;
                coil.compose.l.a(iVar.b(), null, androidx.compose.foundation.layout.k.o(n2.o(nVar, 24.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1573296, 952);
                i0Var.s(false);
                z = false;
            }
            com.facebook.internal.x.g(hVar.f78706e, hVar.f78708g, hVar.f78707f, new r1(f2, true), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
            i0Var.s(true);
            String str2 = hVar.f78711j;
            if (str2 == null) {
                i0Var.j0(172405241);
            } else {
                i0Var.j0(172405242);
                com.facebook.internal.x.g(str2, hVar.f78713l, hVar.f78712k, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var, 1600512, 0, 8096);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.m(hVar, i2, 25);
        }
    }

    public static final void q(in.swiggy.android.widget.staggered.grid.compose.a aVar, BusinessLine businessLine, ThemeColorMode themeColorMode, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-396631541);
        int i3 = i2 | (i0Var.i(aVar) ? 4 : 2) | (i0Var.e(businessLine.ordinal()) ? 32 : 16) | (i0Var.e(themeColorMode.ordinal()) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            in.swiggy.android.widget.staggered.grid.compose.kit.l lVar = aVar.f78668a;
            float f2 = aVar.f78671e;
            float f3 = aVar.f78670d;
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            int iS = dVar.S(f3);
            int iS2 = dVar.S(f2);
            in.swiggy.android.widget.staggered.grid.compose.kit.e eVar = lVar.f78727f;
            String str = lVar.f78728g;
            androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(eVar.f78697a, eVar.b, eVar.f78698c, eVar.f78699d);
            boolean zG = i0Var.g(str);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = U(str);
                i0Var.t0(objU);
            }
            androidx.compose.ui.graphics.a0 a0Var = (androidx.compose.ui.graphics.a0) objU;
            float f4 = aVar.b;
            float f5 = aVar.f78669c;
            androidx.compose.ui.q qVarF = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.p(n1.g(qVarF, f4, f5), f3, f2), fVarC);
            if (a0Var != null) {
                float f6 = lVar.f78729h;
                if (f6 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    qVarF = androidx.compose.foundation.p.f(qVarF, f6, a0Var.f7017a, fVarC);
                }
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarA.then(qVarF), false, null, null, null, function0, 15);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.widget.staggered.grid.compose.kit.k kVar = lVar.f78730i;
            if (kVar instanceof in.swiggy.android.widget.staggered.grid.compose.kit.i) {
                i0Var.j0(-1547715815);
                j((in.swiggy.android.widget.staggered.grid.compose.kit.i) kVar, iS, iS2, businessLine, themeColorMode, i0Var, (i3 << 6) & 64512);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                if (!(kVar instanceof in.swiggy.android.widget.staggered.grid.compose.kit.j)) {
                    throw defpackage.w.y(-1547718084, i0Var, false);
                }
                i0Var.j0(-1547706903);
                k((in.swiggy.android.widget.staggered.grid.compose.kit.j) kVar, iS, iS2, businessLine, i0Var, (i3 << 6) & 7168);
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.dish.compose.v(aVar, businessLine, themeColorMode, function0, i2);
        }
    }

    public static final void r(in.swiggy.android.widget.staggered.grid.compose.kit.h hVar, float f2, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        Float fValueOf;
        Float fValueOf2;
        ArrayList<in.swiggy.android.widget.staggered.grid.compose.kit.l> arrayList = hVar.o;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(79210036);
        int i3 = (i2 & 6) == 0 ? (i0Var.g(hVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            float f3 = hVar.t;
            float f4 = hVar.s;
            boolean zG = ((i4 & 112) == 32) | i0Var.g(arrayList);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            Object obj = objU;
            if (zG || objU == w0Var) {
                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
                for (in.swiggy.android.widget.staggered.grid.compose.kit.l lVar : arrayList) {
                    arrayList2.add(new in.swiggy.android.widget.staggered.grid.compose.a(lVar, (lVar.f78725d * f2) + hVar.q, (lVar.f78726e * f2) + hVar.r, lVar.b * f2, lVar.f78724c * f2));
                }
                i0Var.t0(arrayList2);
                obj = arrayList2;
            }
            List<in.swiggy.android.widget.staggered.grid.compose.a> list = (List) obj;
            boolean zG2 = i0Var.g(list) | i0Var.d(f4);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    in.swiggy.android.widget.staggered.grid.compose.a aVar = (in.swiggy.android.widget.staggered.grid.compose.a) it.next();
                    float fMax = aVar.b + aVar.f78670d;
                    while (it.hasNext()) {
                        in.swiggy.android.widget.staggered.grid.compose.a aVar2 = (in.swiggy.android.widget.staggered.grid.compose.a) it.next();
                        fMax = Math.max(fMax, aVar2.b + aVar2.f78670d);
                    }
                    fValueOf = Float.valueOf(fMax);
                } else {
                    fValueOf = null;
                }
                objU2 = Float.valueOf((fValueOf != null ? fValueOf.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + f4);
                i0Var.t0(objU2);
            }
            float fFloatValue = ((Number) objU2).floatValue();
            boolean zG3 = i0Var.g(list) | i0Var.d(f3);
            Object objU3 = i0Var.U();
            if (zG3 || objU3 == w0Var) {
                Iterator it2 = list.iterator();
                if (it2.hasNext()) {
                    in.swiggy.android.widget.staggered.grid.compose.a aVar3 = (in.swiggy.android.widget.staggered.grid.compose.a) it2.next();
                    float fMax2 = aVar3.f78669c + aVar3.f78671e;
                    while (it2.hasNext()) {
                        in.swiggy.android.widget.staggered.grid.compose.a aVar4 = (in.swiggy.android.widget.staggered.grid.compose.a) it2.next();
                        fMax2 = Math.max(fMax2, aVar4.f78669c + aVar4.f78671e);
                    }
                    fValueOf2 = Float.valueOf(fMax2);
                } else {
                    fValueOf2 = null;
                }
                objU3 = Float.valueOf((fValueOf2 != null ? fValueOf2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + f3);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarG = n2.g(n2.s(f2.g(androidx.compose.ui.n.b, f2.f(i0Var), false), fFloatValue), ((Number) objU3).floatValue());
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(1218882728);
            for (in.swiggy.android.widget.staggered.grid.compose.a aVar5 : list) {
                BusinessLine businessLine = hVar.u;
                ThemeColorMode themeColorMode = hVar.v;
                boolean zI = ((i4 & 896) == 256) | i0Var.i(aVar5);
                Object objU4 = i0Var.U();
                if (zI || objU4 == w0Var) {
                    objU4 = new in.swiggy.android.widget.menu.filter.badge.compose.b(19, yVar, aVar5);
                    i0Var.t0(objU4);
                }
                q(aVar5, businessLine, themeColorMode, (Function0) objU4, i0Var, 8);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.l(hVar, f2, yVar, i2, 7);
        }
    }

    public static final void s(String str, long j2, long j3, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1222255414);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if ((i2 & 384) == 0) {
            i3 |= i0Var.f(j3) ? 256 : 128;
        }
        int i4 = i3 | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(in.swiggy.android.widget.cart.crouton.compose.d.o);
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.k(androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.z(androidx.compose.ui.n.b, null, 3), fVarB), j3, fVarB), 1.0f, j2, fVarB), false, null, null, null, function0, 15), 16.0f, 8.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, (i4 & 14) | 432, 0, 8184);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.utils.g(str, j2, j3, function0, i2);
        }
    }

    public static final void t(in.swiggy.android.widget.cart.crouton.compose.kit.f fVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        in.swiggy.android.dls.imageloading.h hVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1091069302);
        int i3 = (i0Var.g(fVar) ? 4 : 2) | i2;
        int i4 = 1;
        if (!i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            qVar2 = qVar;
            i0Var.c0();
        } else {
            if (!(fVar instanceof in.swiggy.android.widget.cart.crouton.compose.kit.f)) {
                throw defpackage.w.y(-545575791, i0Var, false);
            }
            i0Var.j0(267286637);
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(20.0f);
            in.swiggy.android.dls.imageloading.a aVar = fVar.b;
            qVar2 = qVar;
            coil.compose.l.a((aVar == null || (hVar = aVar.f45171a) == null) ? null : hVar.b(iS, iS, fVar.f69178a), null, qVar2, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 1573296, 952);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.cart.crouton.compose.l(fVar, qVar2, i2, i4);
        }
    }

    public static final void u(final androidx.compose.ui.q qVar, final in.swiggy.address.formV2.statemanagers.common.e0 e0Var, float f2, float f3, final long j2, long j3, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.ui.q qVar2;
        int i3;
        final float f4;
        final long j4;
        final float f5;
        int i4;
        final float f6;
        final float f7;
        final long jT0;
        e0Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1812542374);
        if ((i2 & 6) == 0) {
            qVar2 = qVar;
            i3 = (i0Var.g(qVar2) ? 4 : 2) | i2;
        } else {
            qVar2 = qVar;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(e0Var) ? 32 : 16;
        }
        int i5 = i3 | 3456;
        if ((i2 & 24576) == 0) {
            i5 |= i0Var.f(j2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i5 & 1, (74899 & i5) != 74898)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                i4 = i5 & (-458753);
                f6 = 2.0f;
                f7 = 1.0f;
                jT0 = wVar.T0();
            } else {
                i0Var.c0();
                i4 = i5 & (-458753);
                f6 = f2;
                f7 = f3;
                jT0 = j3;
            }
            i0Var.t();
            z2.a(qVar2, null, false, androidx.compose.runtime.internal.g.d(-1898778736, new kotlin.jvm.functions.c() { // from class: in.swiggy.address.formV2.ui.voice.c
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    long j5;
                    Object obj4;
                    y yVar = (y) obj;
                    m mVar2 = (m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    int i6 = 0;
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        boolean zD = i0Var2.d(yVar.d());
                        float f8 = f6;
                        boolean zD2 = zD | i0Var2.d(f8);
                        float f9 = f7;
                        boolean zD3 = zD2 | i0Var2.d(f9);
                        Object objU = i0Var2.U();
                        w0 w0Var = l.f6605a;
                        if (zD3 || objU == w0Var) {
                            int iD = (int) ((yVar.d() + f9) / (f8 + f9));
                            objU = Integer.valueOf(iD >= 1 ? iD : 1);
                            i0Var2.t0(objU);
                        }
                        int iIntValue2 = ((Number) objU).intValue();
                        e0 e0Var2 = e0Var;
                        boolean zH = i0Var2.h(e0Var2.f27976a) | i0Var2.e(iIntValue2);
                        Object objU2 = i0Var2.U();
                        Object obj5 = objU2;
                        if (zH || objU2 == w0Var) {
                            ArrayList arrayList = new ArrayList(iIntValue2);
                            for (int i7 = 0; i7 < iIntValue2; i7++) {
                                arrayList.add(androidx.compose.animation.core.c.a(0.2f));
                            }
                            i0Var2.t0(arrayList);
                            obj5 = arrayList;
                        }
                        final List list = (List) obj5;
                        Boolean boolValueOf = Boolean.valueOf(e0Var2.f27976a);
                        boolean zG = i0Var2.g(e0Var2) | i0Var2.i(list);
                        Object objU3 = i0Var2.U();
                        if (zG || objU3 == w0Var) {
                            objU3 = new WaveformKt$WaveFormVisualizer$1$1$1(e0Var2, list, null);
                            i0Var2.t0(objU3);
                        }
                        j.i(list, boolValueOf, (Function2) objU3, i0Var2);
                        boolean zH2 = i0Var2.h(e0Var2.b);
                        Object objU4 = i0Var2.U();
                        if (zH2 || objU4 == w0Var) {
                            objU4 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            i0Var2.t0(objU4);
                        }
                        final androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU4;
                        boolean zE = i0Var2.e(e0Var2.f27977c);
                        Object objU5 = i0Var2.U();
                        if (zE || objU5 == w0Var) {
                            objU5 = t.p(EmptySet.f87282a);
                            i0Var2.t0(objU5);
                        }
                        h1 h1Var = (h1) objU5;
                        Object[] objArr = {Integer.valueOf(iIntValue2), Boolean.valueOf(e0Var2.f27978d), Boolean.valueOf(e0Var2.f27979e), Integer.valueOf(e0Var2.a()), Boolean.valueOf(e0Var2.f27980f)};
                        boolean zG2 = i0Var2.g(e0Var2) | i0Var2.i(bVar) | i0Var2.g(h1Var) | i0Var2.e(iIntValue2) | i0Var2.i(list);
                        Object objU6 = i0Var2.U();
                        if (zG2 || objU6 == w0Var) {
                            WaveformKt$WaveFormVisualizer$1$2$1 waveformKt$WaveFormVisualizer$1$2$1 = new WaveformKt$WaveFormVisualizer$1$2$1(e0Var2, bVar, h1Var, iIntValue2, list, null);
                            i0Var2.t0(waveformKt$WaveFormVisualizer$1$2$1);
                            objU6 = waveformKt$WaveFormVisualizer$1$2$1;
                        }
                        j.j(objArr, (Function2) objU6, i0Var2);
                        androidx.compose.runtime.z2 z2Var = i1.f8066h;
                        float fV0 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).v0(f8);
                        float fV1 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).v0(f9);
                        float f10 = fV0 / 2.0f;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
                        boolean zE2 = i0Var2.e(iIntValue2) | i0Var2.d(fV0) | i0Var2.d(fV1);
                        Object objU7 = i0Var2.U();
                        if (zE2 || objU7 == w0Var) {
                            ArrayList arrayList2 = new ArrayList(iIntValue2);
                            while (i6 < iIntValue2) {
                                float f11 = (fV0 + fV1) * i6;
                                long j6 = jFloatToRawIntBits;
                                arrayList2.add(com.bumptech.glide.d.r(f11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f11 + fV0, 1.0f, j6));
                                i6++;
                                jFloatToRawIntBits = j6;
                            }
                            j5 = jFloatToRawIntBits;
                            i0Var2.t0(arrayList2);
                            obj4 = arrayList2;
                        } else {
                            j5 = jFloatToRawIntBits;
                            obj4 = objU7;
                        }
                        final List list2 = (List) obj4;
                        Object objU8 = i0Var2.U();
                        if (objU8 == w0Var) {
                            objU8 = p.a();
                            i0Var2.t0(objU8);
                        }
                        final androidx.compose.ui.graphics.l lVar = (androidx.compose.ui.graphics.l) objU8;
                        k0 k0Var = n2.f3607c;
                        boolean zI = i0Var2.i(lVar) | i0Var2.i(list2) | i0Var2.i(list) | i0Var2.f(j5);
                        final long j7 = jT0;
                        boolean zF = zI | i0Var2.f(j7) | i0Var2.i(bVar);
                        final long j8 = j2;
                        boolean zF2 = i0Var2.f(j8) | zF;
                        Object objU9 = i0Var2.U();
                        if (zF2 || objU9 == w0Var) {
                            final long j9 = j5;
                            Function1 function1 = new Function1() { // from class: in.swiggy.address.formV2.ui.voice.e
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) throws Throwable {
                                    long j10;
                                    long j11 = j7;
                                    androidx.compose.animation.core.b bVar2 = bVar;
                                    long j12 = j8;
                                    androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj6;
                                    dVar.getClass();
                                    float f12 = 2.0f;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) / 2.0f;
                                    androidx.compose.ui.graphics.l lVar2 = lVar;
                                    lVar2.l();
                                    int i8 = 0;
                                    for (Object obj7 : list2) {
                                        int i9 = i8 + 1;
                                        if (i8 < 0) {
                                            a0.p();
                                            throw null;
                                        }
                                        androidx.compose.ui.geometry.d dVar2 = (androidx.compose.ui.geometry.d) obj7;
                                        float f13 = f12;
                                        androidx.compose.ui.graphics.l lVar3 = lVar2;
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar.h() & 4294967295L)) * ((Number) ((androidx.compose.animation.core.b) list.get(i8)).d()).floatValue();
                                        float f14 = fIntBitsToFloat - (fIntBitsToFloat2 / f13);
                                        androidx.compose.ui.graphics.l.d(lVar3, com.bumptech.glide.d.r(dVar2.f6996a, f14, dVar2.f6997c, f14 + fIntBitsToFloat2, j9));
                                        f12 = f13;
                                        i8 = i9;
                                        lVar2 = lVar3;
                                        j11 = j11;
                                    }
                                    long j13 = j11;
                                    androidx.compose.ui.graphics.l lVar4 = lVar2;
                                    z zVarX0 = dVar.x0();
                                    long jY = zVarX0.y();
                                    zVarX0.k().save();
                                    try {
                                        ((z) ((v) zVarX0.b).b).k().b(lVar4);
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (dVar.h() >> 32)) * ((Number) bVar2.d()).floatValue();
                                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (dVar.h() & 4294967295L));
                                        try {
                                            androidx.compose.ui.graphics.drawscope.d.j(dVar, j13, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, ModuleDescriptor.MODULE_VERSION);
                                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.h() >> 32)) * ((Number) bVar2.d()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L);
                                            float fIntBitsToFloat5 = Float.intBitsToFloat((int) (dVar.h() >> 32)) - (Float.intBitsToFloat((int) (dVar.h() >> 32)) * ((Number) bVar2.d()).floatValue());
                                            float fIntBitsToFloat6 = Float.intBitsToFloat((int) (dVar.h() & 4294967295L));
                                            zVarX0 = zVarX0;
                                            try {
                                                androidx.compose.ui.graphics.drawscope.d.j(dVar, j12, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat6)) & 4294967295L), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 120);
                                                w.C(zVarX0, jY);
                                                return Unit.f87273a;
                                            } catch (Throwable th) {
                                                th = th;
                                                j10 = jY;
                                                w.C(zVarX0, j10);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            zVarX0 = zVarX0;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        j10 = jY;
                                    }
                                }
                            };
                            i0Var2.t0(function1);
                            objU9 = function1;
                        }
                        f2.c(k0Var, (Function1) objU9, i0Var2, 6);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, (i4 & 14) | 3072, 6);
            f4 = f6;
            f5 = f7;
            j4 = jT0;
        } else {
            i0Var.c0();
            f4 = f2;
            j4 = j3;
            f5 = f3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.address.formV2.ui.voice.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    h.u(qVar, e0Var, f4, f5, j2, j4, (m) obj, j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static boolean v(com.google.android.exoplayer2.extractor.k kVar) {
        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(8);
        int i2 = com.caverock.androidsvg.n.c(kVar, aVar).f15795a;
        if (i2 != 1380533830 && i2 != 1380333108) {
            return false;
        }
        kVar.n(0, aVar.f15602a, 4);
        aVar.A(0);
        int iD = aVar.d();
        if (iD == 1463899717) {
            return true;
        }
        StringBuilder sb = new StringBuilder(34);
        sb.append("Unsupported form type: ");
        sb.append(iD);
        LogInstrumentation.e("WavHeaderReader", sb.toString());
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0044 A[PHI: r6
  0x0044: PHI (r6v32 int) = (r6v4 int), (r6v18 int), (r6v18 int), (r6v20 int), (r6v28 int), (r6v28 int), (r6v33 int), (r6v39 int) binds: [B:91:0x014f, B:61:0x00d0, B:63:0x00d6, B:55:0x00bd, B:38:0x007d, B:40:0x0083, B:30:0x0060, B:21:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x005e A[PHI: r6
  0x005e: PHI (r6v29 int) = (r6v5 int), (r6v18 int), (r6v18 int), (r6v21 int), (r6v28 int), (r6v37 int), (r6v38 int) binds: [B:90:0x0149, B:65:0x00da, B:67:0x00e0, B:54:0x00b8, B:40:0x0083, B:28:0x0058, B:27:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    public static final String w(int i2, byte[] bArr, int i3) {
        int i4;
        int i5;
        int i6;
        int i7 = i2;
        if (i7 < 0 || i3 > bArr.length || i7 > i3) {
            StringBuilder sb = new StringBuilder("size=");
            androidx.camera.camera2.internal.l.B(bArr.length, i7, " beginIndex=", " endIndex=", sb);
            com.google.gson.internal.c.i(i3, sb);
            return null;
        }
        char[] cArr = new char[i3 - i7];
        int i8 = 0;
        while (i7 < i3) {
            byte b = bArr[i7];
            if (b >= 0) {
                int i9 = i8 + 1;
                cArr[i8] = (char) b;
                i7++;
                while (i7 < i3) {
                    byte b2 = bArr[i7];
                    if (b2 < 0) {
                        break;
                    }
                    i7++;
                    cArr[i9] = (char) b2;
                    i9++;
                }
                i8 = i9;
            } else {
                if ((b >> 5) == -2) {
                    int i10 = i7 + 1;
                    if (i3 <= i10) {
                        i4 = i8 + 1;
                        cArr[i8] = 65533;
                    } else {
                        byte b3 = bArr[i10];
                        if ((b3 & 192) == 128) {
                            int i11 = (b << 6) ^ (b3 ^ 3968);
                            if (i11 < 128) {
                                i4 = i8 + 1;
                                cArr[i8] = 65533;
                            } else {
                                cArr[i8] = (char) i11;
                                i4 = i8 + 1;
                            }
                            i6 = 2;
                            i7 += i6;
                        } else {
                            i4 = i8 + 1;
                            cArr[i8] = 65533;
                        }
                    }
                    i6 = 1;
                    i7 += i6;
                } else if ((b >> 4) == -2) {
                    int i12 = i7 + 2;
                    if (i3 <= i12) {
                        i4 = i8 + 1;
                        cArr[i8] = 65533;
                        int i13 = i7 + 1;
                        if (i3 <= i13 || (bArr[i13] & 192) != 128) {
                            i6 = 1;
                        } else {
                            i6 = 2;
                        }
                    } else {
                        byte b4 = bArr[i7 + 1];
                        if ((b4 & 192) == 128) {
                            byte b5 = bArr[i12];
                            if ((b5 & 192) == 128) {
                                int i14 = (b << 12) ^ ((b5 ^ (-123008)) ^ (b4 << 6));
                                if (i14 < 2048) {
                                    i4 = i8 + 1;
                                    cArr[i8] = 65533;
                                } else if (55296 > i14 || i14 >= 57344) {
                                    cArr[i8] = (char) i14;
                                    i4 = i8 + 1;
                                } else {
                                    i4 = i8 + 1;
                                    cArr[i8] = 65533;
                                }
                                i6 = 3;
                            } else {
                                i4 = i8 + 1;
                                cArr[i8] = 65533;
                                i6 = 2;
                            }
                        } else {
                            i4 = i8 + 1;
                            cArr[i8] = 65533;
                            i6 = 1;
                        }
                    }
                    i7 += i6;
                } else if ((b >> 3) == -2) {
                    int i15 = i7 + 3;
                    if (i3 <= i15) {
                        i4 = i8 + 1;
                        cArr[i8] = 65533;
                        int i16 = i7 + 1;
                        if (i3 <= i16 || (bArr[i16] & 192) != 128) {
                            i6 = 1;
                        } else {
                            int i17 = i7 + 2;
                            if (i3 <= i17 || (bArr[i17] & 192) != 128) {
                                i6 = 2;
                            } else {
                                i6 = 3;
                            }
                        }
                    } else {
                        byte b6 = bArr[i7 + 1];
                        if ((b6 & 192) == 128) {
                            byte b7 = bArr[i7 + 2];
                            if ((b7 & 192) == 128) {
                                byte b8 = bArr[i15];
                                if ((b8 & 192) == 128) {
                                    int i18 = (b << 18) ^ (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12));
                                    if (i18 > 1114111) {
                                        i4 = i8 + 1;
                                        cArr[i8] = 65533;
                                    } else if ((55296 > i18 || i18 >= 57344) && i18 >= 65536) {
                                        if (i18 != 65533) {
                                            cArr[i8] = (char) ((i18 >>> 10) + 55232);
                                            i5 = i8 + 2;
                                            cArr[i8 + 1] = (char) ((i18 & 1023) + 56320);
                                        } else {
                                            cArr[i8] = 65533;
                                            i5 = i8 + 1;
                                        }
                                        i4 = i5;
                                    } else {
                                        i4 = i8 + 1;
                                        cArr[i8] = 65533;
                                    }
                                    i6 = 4;
                                } else {
                                    i4 = i8 + 1;
                                    cArr[i8] = 65533;
                                    i6 = 3;
                                }
                            } else {
                                i4 = i8 + 1;
                                cArr[i8] = 65533;
                                i6 = 2;
                            }
                        } else {
                            i4 = i8 + 1;
                            cArr[i8] = 65533;
                            i6 = 1;
                        }
                    }
                    i7 += i6;
                } else {
                    i4 = i8 + 1;
                    cArr[i8] = 65533;
                    i7++;
                }
                i8 = i4;
            }
        }
        return kotlin.text.x.k(cArr, 0, i8);
    }

    public static androidx.camera.camera2.internal.u1 x(int i2, int i3, int i4, int i5) {
        return new androidx.camera.camera2.internal.u1(ImageReader.newInstance(i2, i3, i4, i5));
    }

    public static String y(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Number) {
                String str = (String) entry.getKey();
                str.getClass();
                kotlinx.serialization.json.d0 d0VarB = kotlinx.serialization.json.m.b((Number) value);
                d0VarB.getClass();
            } else if (value instanceof String) {
                String str2 = (String) entry.getKey();
                str2.getClass();
                kotlinx.serialization.json.d0 d0VarC = kotlinx.serialization.json.m.c((String) value);
                d0VarC.getClass();
            } else if (value instanceof Boolean) {
                String str3 = (String) entry.getKey();
                str3.getClass();
                kotlinx.serialization.json.d0 d0VarA = kotlinx.serialization.json.m.a((Boolean) value);
                d0VarA.getClass();
            }
        }
        return com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
    }

    public static Base64URL z(String str, Map map) {
        String strF = F(str, map);
        if (strF == null) {
            return null;
        }
        return new Base64URL(strF);
    }
}
