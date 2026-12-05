package com.payu.otpparser;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.security.keystore.KeyGenParameterSpec;
import android.text.style.ImageSpan;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.c0;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.b1;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.animation.core.u1;
import androidx.compose.animation.d1;
import androidx.compose.animation.e1;
import androidx.compose.animation.g0;
import androidx.compose.animation.g1;
import androidx.compose.animation.t0;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.p;
import androidx.compose.material.b2;
import androidx.compose.material.k1;
import androidx.compose.material.t2;
import androidx.compose.material.v1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.i;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.q;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.h;
import androidx.compose.ui.text.x0;
import androidx.compose.ui.text.z;
import androidx.databinding.ObservableArrayList;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.b0;
import com.airbnb.lottie.j;
import com.airbnb.lottie.model.e;
import com.facebook.appevents.f;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.instrument.InstrumentData$Type;
import com.facebook.internal.l;
import com.facebook.k;
import com.google.android.gms.ads.y;
import com.google.android.material.snackbar.n;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.agent.android.util.Streams;
import com.payu.otpparser.d;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.APIConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.o;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.LoadState;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.UploadState;
import in.swiggy.address.formV2.ui.f0;
import in.swiggy.android.accounts.components.ui.header.s;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.e7;
import in.swiggy.android.compose.screen.host.h4;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.compose.screen.host.pa;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.dls.compose.filterchip.FilterChipShape;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.orderdetails.fragments.OrderDetailsFragment;
import in.swiggy.android.orderdetails.viewmodel.account.g;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.widget.grid.compose.GridAssetPositionUi;
import in.swiggy.android.widget.grid.compose.GridBackgroundMediaUi;
import in.swiggy.android.widget.grid.compose.GridBackgroundScaleUi;
import in.swiggy.android.widget.grid.compose.h0;
import in.swiggy.android.widget.grid.compose.l0;
import in.swiggy.android.widget.grid.compose.l1;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;
import kotlin.ranges.r;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.json.JSONArray;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f25148a;
    public static ComposeView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static n f25149c;

    public static void A(Closeable closeable) {
        int iMin;
        try {
            closeable.close();
        } catch (IOException e2) {
            String strE = com.google.android.gms.internal.ads.a.e(e2, new StringBuilder("Ex "));
            if (strE.length() == 0) {
                return;
            }
            int length = strE.length();
            int i2 = 0;
            while (i2 < length) {
                int iQ = StringsKt.Q(strE, '\n', i2, 4);
                if (iQ == -1) {
                    iQ = length;
                }
                while (true) {
                    iMin = Math.min(iQ, i2 + 4000);
                    if (Log.isLoggable("PAYU", 2)) {
                        LogInstrumentation.v("PAYU", strE.substring(i2, iMin));
                    }
                    if (iMin >= iQ) {
                        break;
                    } else {
                        i2 = iMin;
                    }
                }
                i2 = iMin + 1;
            }
        }
    }

    public static final void B(LottieAnimationView lottieAnimationView, j jVar, float f2, String str) {
        float fB = jVar.b() / 1000.0f;
        if (fB <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        float fC = r.c(f2 * fB, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fB);
        try {
            lottieAnimationView.f13953e.a(new e(str), b0.C, new in.swiggy.android.widget.compact.item.v2.compose.factory.j(Float.valueOf(fC)));
            if (lottieAnimationView.f13953e.l()) {
                return;
            }
            lottieAnimationView.j();
        } catch (Exception e2) {
            w.l("LottieProgressAdapter", e2);
        }
    }

    public static SecretKey C() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyStore.Entry entry = keyStore.getEntry("PayUKeyAlias", null);
            KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
            SecretKey secretKey = secretKeyEntry == null ? null : secretKeyEntry.getSecretKey();
            return secretKey == null ? y() : secretKey;
        } catch (Exception e2) {
            LogInstrumentation.d(d.class.getSimpleName(), Intrinsics.i(e2.getLocalizedMessage(), "getKeys:Exception"));
            y();
            return null;
        }
    }

    public static com.google.android.play.core.review.b D(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new com.google.android.play.core.review.b(new com.google.android.play.core.review.d(context));
    }

    public static final void E(Throwable th) {
        HashMap map;
        FeatureManager$Feature featureManager$Feature;
        if (!f25148a || th == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        StackTraceElement[] stackTrace = th.getStackTrace();
        stackTrace.getClass();
        for (StackTraceElement stackTraceElement : stackTrace) {
            String className = stackTraceElement.getClassName();
            className.getClass();
            synchronized (l.f16302a) {
                map = l.b;
                if (map.isEmpty()) {
                    map.put(FeatureManager$Feature.AAM, new String[]{"com.facebook.appevents.aam."});
                    map.put(FeatureManager$Feature.CodelessEvents, new String[]{"com.facebook.appevents.codeless."});
                    map.put(FeatureManager$Feature.CloudBridge, new String[]{"com.facebook.appevents.cloudbridge."});
                    map.put(FeatureManager$Feature.ErrorReport, new String[]{"com.facebook.internal.instrument.errorreport."});
                    map.put(FeatureManager$Feature.AnrReport, new String[]{"com.facebook.internal.instrument.anrreport."});
                    map.put(FeatureManager$Feature.PrivacyProtection, new String[]{"com.facebook.appevents.ml."});
                    map.put(FeatureManager$Feature.SuggestedEvents, new String[]{"com.facebook.appevents.suggestedevents."});
                    map.put(FeatureManager$Feature.RestrictiveDataFiltering, new String[]{"com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager"});
                    map.put(FeatureManager$Feature.IntelligentIntegrity, new String[]{"com.facebook.appevents.integrity.IntegrityManager"});
                    map.put(FeatureManager$Feature.ProtectedMode, new String[]{"com.facebook.appevents.integrity.ProtectedModeManager"});
                    map.put(FeatureManager$Feature.MACARuleMatching, new String[]{"com.facebook.appevents.integrity.MACARuleMatchingManager"});
                    map.put(FeatureManager$Feature.BlocklistEvents, new String[]{"com.facebook.appevents.integrity.BlocklistEventsManager"});
                    map.put(FeatureManager$Feature.FilterRedactedEvents, new String[]{"com.facebook.appevents.integrity.RedactedEventsManager"});
                    map.put(FeatureManager$Feature.FilterSensitiveParams, new String[]{"com.facebook.appevents.integrity.SensitiveParamsManager"});
                    map.put(FeatureManager$Feature.EventDeactivation, new String[]{"com.facebook.appevents.eventdeactivation."});
                    map.put(FeatureManager$Feature.OnDeviceEventProcessing, new String[]{"com.facebook.appevents.ondeviceprocessing."});
                    map.put(FeatureManager$Feature.IapLogging, new String[]{"com.facebook.appevents.iap."});
                    map.put(FeatureManager$Feature.Monitoring, new String[]{"com.facebook.internal.logging.monitor"});
                    map.put(FeatureManager$Feature.GPSARATriggers, new String[]{"com.facebook.appevents.gps.ara.GpsARAManager"});
                    map.put(FeatureManager$Feature.GPSPACAProcessing, new String[]{"com.facebook.appevents.gps.pa.PACustomAudienceClient"});
                    map.put(FeatureManager$Feature.GPSTopicsObservation, new String[]{"com.facebook.appevents.gps.topics.GpsTopicsManager"});
                }
            }
            Iterator it = map.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    featureManager$Feature = FeatureManager$Feature.Unknown;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                featureManager$Feature = (FeatureManager$Feature) entry.getKey();
                for (String str : (String[]) entry.getValue()) {
                    if (x.x(className, str, false)) {
                        break;
                    }
                }
            }
            if (featureManager$Feature != FeatureManager$Feature.Unknown) {
                featureManager$Feature.getClass();
                k.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).edit().putString(featureManager$Feature.toKey(), "18.1.3").apply();
                hashSet.add(featureManager$Feature.toString());
            }
        }
        k kVar = k.f16347a;
        if (!com.facebook.w.c() || hashSet.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray((Collection) hashSet);
        com.facebook.internal.instrument.c cVar = new com.facebook.internal.instrument.c();
        cVar.b = InstrumentData$Type.Analysis;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        cVar.f16293g = lValueOf;
        cVar.f16289c = jSONArray;
        StringBuffer stringBuffer = new StringBuffer("analysis_log_");
        stringBuffer.append(String.valueOf(lValueOf));
        stringBuffer.append(AbstractFileStore.FILE_SUFFIX);
        String string = stringBuffer.toString();
        string.getClass();
        cVar.f16288a = string;
        cVar.b();
    }

    public static in.swiggy.kmm.asseturlbuilder.util.e F(String str, String str2) {
        if (str == null) {
            return in.swiggy.kmm.asseturlbuilder.util.e.f84700c;
        }
        if (str.length() == 0) {
            return in.swiggy.kmm.asseturlbuilder.util.e.f84701d;
        }
        if (str2 == null) {
            return in.swiggy.kmm.asseturlbuilder.util.e.f84700c;
        }
        return str2.length() == 0 ? in.swiggy.kmm.asseturlbuilder.util.e.f84701d : new in.swiggy.kmm.asseturlbuilder.util.e(str, str2);
    }

    public static String G(String str) {
        if (str == null) {
            return "other";
        }
        if (StringsKt.K(str, "com.whatsapp", false)) {
            return "whatsapp";
        }
        if (StringsKt.K(str, "com.facebook", false)) {
            return "facebook";
        }
        if (StringsKt.K(str, "com.instagram", false)) {
            return "instagram";
        }
        if (StringsKt.K(str, "com.telegram", false)) {
            return "facebook";
        }
        return StringsKt.K(str, "com.signal", false) ? "instagram" : "other~".concat(str);
    }

    public static int H(AppCompatTextView appCompatTextView) {
        return appCompatTextView.getBreakStrategy();
    }

    public static final in.swiggy.android.doutils.d I(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("xp_dineout_cart_webview_urls");
        if (value == null) {
            value = "{\"table_reservation_cart\":\"https://payments.swiggy.com/?flow=dineoutcart&state=TABLE_RESERVATION_CART\",\"bill_payment_cart\":\"https://payments.swiggy.com/?flow=dineoutcart&state=BILL_PAYMENT_CART\",\"success_page\":\"https://payments.swiggy.com/dineout/success\"}";
        }
        try {
            in.swiggy.android.doutils.d dVar = (in.swiggy.android.doutils.d) in.swiggy.android.tejas.commons.utils.a.a().a(value, in.swiggy.android.doutils.d.class);
            return dVar == null ? new in.swiggy.android.doutils.d(0) : dVar;
        } catch (Exception unused) {
            return new in.swiggy.android.doutils.d(0);
        }
    }

    public static int J(AppCompatTextView appCompatTextView) {
        return appCompatTextView.getHyphenationFrequency();
    }

    public static String K(in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
        return String.format("lat=%f&lng=%f", Arrays.copyOf(new Object[]{Double.valueOf(eVar.f85061a), Double.valueOf(eVar.b)}, 2));
    }

    public static final long L(x0 x0Var, int i2, boolean z, boolean z2) {
        androidx.compose.ui.text.x xVar = x0Var.b;
        long j2 = x0Var.f8701c;
        int iD = xVar.d(i2);
        if (iD >= xVar.f8697f) {
            return 9205357640488583168L;
        }
        boolean z3 = x0Var.a(((!z || z2) && (z || !z2)) ? Math.max(i2 + (-1), 0) : i2) == x0Var.h(i2);
        xVar.k(i2);
        int length = ((h) xVar.f8693a.f6552a).b.length();
        ArrayList arrayList = xVar.f8699h;
        z zVar = (z) arrayList.get(i2 == length ? a0.i(arrayList) : f.k(i2, arrayList));
        androidx.compose.ui.text.a aVar = zVar.f8709a;
        int iD2 = zVar.d(i2);
        androidx.compose.ui.text.android.n nVar = aVar.f8303d;
        return (((long) Float.floatToRawIntBits(r.c(z3 ? nVar.h(iD2, false) : nVar.i(iD2, false), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (int) (j2 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(r.c(xVar.b(iD), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (int) (j2 & 4294967295L)))) & 4294967295L);
    }

    public static String M(String str, String str2, String str3) {
        if (StringsKt.K(str, "?", false) && str2.length() > 0) {
            return defpackage.w.m(str, "&", str2);
        }
        if (str2.length() > 0) {
            str = defpackage.w.m(str, "?", str2);
        }
        Locale locale = Locale.getDefault();
        locale.getClass();
        String lowerCase = str3.toLowerCase(locale);
        lowerCase.getClass();
        return str.concat(lowerCase.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) ? "" : "&ignore_sw=1");
    }

    public static final void N(androidx.compose.ui.graphics.drawscope.d dVar, in.swiggy.android.widget.grid.compose.j jVar, long j2, long j3) {
        androidx.compose.ui.graphics.a0 a0VarE0;
        if (jVar == null || (a0VarE0 = e0(jVar.f71630a)) == null) {
            return;
        }
        long j4 = a0VarE0.f7017a;
        float fV0 = dVar.v0(jVar.b);
        if (fV0 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            dVar.w(j4, j2, j3, (496 & 8) != 0 ? 0.0f : fV0, (496 & 16) != 0 ? 0 : 0, (496 & 32) != 0 ? null : null);
        }
    }

    public static /* synthetic */ void O(in.swiggy.android.dls.span.e eVar, ImageSpan imageSpan, TextColor textColor, int i2) {
        if ((i2 & 2) != 0) {
            textColor = null;
        }
        eVar.d(imageSpan, textColor, (i2 & 4) != 0 ? 18 : 33);
    }

    public static final i P(int i2, Resources resources) {
        Drawable drawable = resources.getDrawable(i2, null);
        drawable.getClass();
        return new i(((BitmapDrawable) drawable).getBitmap());
    }

    public static String Q(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("dash_force_clear_web", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        return string == null ? "" : string;
    }

    public static final arrow.core.d R(List list, Function1 function1) {
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(function1.invoke(it.next()));
        }
        return new arrow.core.d(arrayList);
    }

    public static OrderDetailsFragment S(Order order) {
        order.getClass();
        String strC = m.t().c(order);
        Bundle bundle = new Bundle();
        bundle.putString(OrderDetailsFragment.C0, strC);
        OrderDetailsFragment orderDetailsFragment = new OrderDetailsFragment();
        orderDetailsFragment.setArguments(bundle);
        return orderDetailsFragment;
    }

    public static OrderDetailsFragment T(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(g.h2, str);
        OrderDetailsFragment orderDetailsFragment = new OrderDetailsFragment();
        orderDetailsFragment.setArguments(bundle);
        return orderDetailsFragment;
    }

    public static OrderDetailsFragment U(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(OrderDetailsFragment.c1, str);
        bundle.putBoolean("is_for_refunds", true);
        OrderDetailsFragment orderDetailsFragment = new OrderDetailsFragment();
        orderDetailsFragment.setArguments(bundle);
        return orderDetailsFragment;
    }

    public static final String V(String str, androidx.compose.runtime.m mVar) {
        str.getClass();
        i0 i0Var = (i0) mVar;
        DisplayMetrics displayMetrics = ((Context) i0Var.k(AndroidCompositionLocals_androidKt.b)).getResources().getDisplayMetrics();
        int i2 = displayMetrics.widthPixels;
        boolean zE = i0Var.e(i2) | i0Var.g(str);
        Object objU = i0Var.U();
        if (zE || objU == androidx.compose.runtime.l.f6605a) {
            objU = in.swiggy.android.widget.compose.kit.r.a(displayMetrics.widthPixels, 0, 248, null, str, false, false, false, false);
            i0Var.t0(objU);
        }
        return (String) objU;
    }

    public static void W(AppCompatTextView appCompatTextView, int i2) {
        appCompatTextView.setBreakStrategy(i2);
    }

    public static void X(TextView textView, ColorStateList colorStateList) {
        textView.setCompoundDrawableTintList(colorStateList);
    }

    public static void Y(TextView textView, PorterDuff.Mode mode) {
        textView.setCompoundDrawableTintMode(mode);
    }

    public static final void Z(View view, boolean z, ObservableArrayList observableArrayList) {
        view.getClass();
        if (!z) {
            view.animate().setListener(null);
            view.animate().cancel();
            view.setVisibility(8);
            view.setAlpha(1.0f);
            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setTag(in.swiggy.android.smart_filters.c.filter_suggestions_animation_signature_tag, null);
            return;
        }
        int size = 0;
        view.setVisibility(0);
        if (observableArrayList != null && !observableArrayList.isEmpty()) {
            size = observableArrayList.size();
            Iterator<T> it = observableArrayList.iterator();
            while (it.hasNext()) {
                size = (size * 31) + System.identityHashCode(it.next());
            }
        }
        if (size == 0) {
            view.animate().setListener(null);
            view.animate().cancel();
            view.setAlpha(1.0f);
            view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            view.setTag(in.swiggy.android.smart_filters.c.filter_suggestions_animation_signature_tag, null);
            return;
        }
        if (Intrinsics.e(view.getTag(in.swiggy.android.smart_filters.c.filter_suggestions_animation_signature_tag), Integer.valueOf(size))) {
            return;
        }
        view.animate().setListener(null);
        view.animate().cancel();
        view.setTag(in.swiggy.android.smart_filters.c.filter_suggestions_animation_signature_tag, Integer.valueOf(size));
        view.post(new in.swiggy.android.instamart.b(view, size, 2));
    }

    public static final void a(final float f2, final Function0 function0, final boolean z, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1592679050);
        int i3 = (i0Var.i(function0) ? 32 : 16) | i2 | (i0Var.h(z) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jT0 = wVar.T0();
            boolean zF = i0Var.f(jT0);
            Object objU = i0Var.U();
            int i4 = 2;
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zF || objU == w0Var) {
                objU = new androidx.compose.foundation.text.c(jT0, i4);
                i0Var.t0(objU);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarThen = androidx.compose.ui.draw.n.a(n2.o(nVar, f2), fVarB).then(androidx.compose.ui.draw.h.a(nVar, (Function1) objU));
            boolean zI = ((i3 & 112) == 32) | i0Var.i(view);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.f(i4, view, function0);
                i0Var.t0(objU2);
            }
            q qVarV = in.swiggy.android.network.interceptors.v.v(qVarThen, (Function0) objU2);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarV);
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
            q qVarO = n2.o(nVar, 16.0f);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(z ? in.swiggy.android.address.b.ic_photo_building_gallery : in.swiggy.android.address.b.ic_photo_building, i0Var, 0);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            p.a(cVarA0, "Add building photo", qVarO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar2.T0(), 5), i0Var, 440, 56);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(f2, function0, z, i2) { // from class: in.swiggy.address.formV2.ui.buildingPhoto.m

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ float f28176a;
                public final /* synthetic */ Function0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f28177c;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(7);
                    com.payu.otpparser.d.a(this.f28176a, this.b, this.f28177c, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static void a0(AppCompatTextView appCompatTextView, int i2) {
        appCompatTextView.setHyphenationFrequency(i2);
    }

    public static final void b(final q qVar, final in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar, final in.swiggy.address.formV2.actionHandler.b bVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        q qVar2;
        in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar2;
        in.swiggy.address.formV2.actionHandler.b bVar2;
        bVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2132640943);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(dVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? i0Var.g(bVar) : i0Var.i(bVar) ? 256 : 128;
        }
        int i5 = i3 | 3072;
        if (!i0Var.Z(i5 & 1, (i5 & 1171) != 1170)) {
            qVar2 = qVar;
            dVar2 = dVar;
            bVar2 = bVar;
            i0Var.c0();
        } else {
            if (!dVar.f27934c) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i6 = 0;
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.address.formV2.ui.buildingPhoto.i
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = i6;
                            int i8 = i2;
                            in.swiggy.address.formV2.actionHandler.b bVar3 = bVar;
                            in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar3 = dVar;
                            androidx.compose.ui.q qVar3 = qVar;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i7) {
                                case 0:
                                    com.payu.otpparser.d.b(qVar3, dVar3, bVar3, mVar2, androidx.compose.runtime.j.t(i8 | 1));
                                    break;
                                default:
                                    com.payu.otpparser.d.b(qVar3, dVar3, bVar3, mVar2, androidx.compose.runtime.j.t(i8 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            dVar2 = dVar;
            bVar2 = bVar;
            in.swiggy.address.formV2.ui.common.b.b(qVar, (String) t.d(dVar2.f27933a, i0Var, 0).getValue(), "(Recommended)", androidx.compose.runtime.internal.g.d(2125159006, new androidx.compose.foundation.contextmenu.i(i4, dVar2, bVar2), i0Var), i0Var, (i5 & 14) | 24576, 8);
            qVar2 = qVar;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final q qVar3 = qVar2;
            final int i7 = 1;
            final in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar3 = dVar2;
            final in.swiggy.address.formV2.actionHandler.b bVar3 = bVar2;
            y1VarW2.f6839d = new Function2() { // from class: in.swiggy.address.formV2.ui.buildingPhoto.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = i7;
                    int i9 = i2;
                    in.swiggy.address.formV2.actionHandler.b bVar4 = bVar3;
                    in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar4 = dVar3;
                    androidx.compose.ui.q qVar4 = qVar3;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i8) {
                        case 0:
                            com.payu.otpparser.d.b(qVar4, dVar4, bVar4, mVar2, androidx.compose.runtime.j.t(i9 | 1));
                            break;
                        default:
                            com.payu.otpparser.d.b(qVar4, dVar4, bVar4, mVar2, androidx.compose.runtime.j.t(i9 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b0(final LottieAnimationView lottieAnimationView, Map map) {
        Float f2;
        Object obj = Boolean.TRUE;
        lottieAnimationView.getClass();
        if (!obj.equals(obj) || StringsKt.T("PROGRESS_FRACTION") || map == null || map.isEmpty() || (f2 = (Float) map.get("PROGRESS_FRACTION")) == null) {
            return;
        }
        final float fC = r.c(f2.floatValue(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        j composition = lottieAnimationView.getComposition();
        final String str = "Progress";
        if (composition != null) {
            B(lottieAnimationView, composition, fC, "Progress");
        } else {
            lottieAnimationView.d(new com.airbnb.lottie.a0() { // from class: in.swiggy.android.widget.multisizemxn.binding.a
                @Override // com.airbnb.lottie.a0
                public final void a(j jVar) {
                    jVar.getClass();
                    d.B(lottieAnimationView, jVar, fC, str);
                }
            });
        }
    }

    public static final void c(q qVar, in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar, final in.swiggy.address.formV2.actionHandler.b bVar, final boolean z, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        bVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(426348544);
        int i3 = i2 | 6 | (i0Var.g(dVar) ? 32 : 16) | (i0Var.g(bVar) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            final h1 h1VarD = t.d(dVar.b, i0Var, 0);
            final h1 h1VarD2 = t.d(dVar.f27938g, i0Var, 0);
            in.swiggy.address.formV2.data.j jVar = (in.swiggy.address.formV2.data.j) t.d(dVar.f27939h, i0Var, 0).getValue();
            final Integer numValueOf = jVar != null ? Integer.valueOf(jVar.f27849c) : null;
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            final h1 h1Var = (h1) objU;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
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
            qVar2 = nVar;
            androidx.compose.animation.f.b(Boolean.valueOf(((List) h1VarD.getValue()).isEmpty()), null, null, null, null, null, androidx.compose.runtime.internal.g.d(971479191, new kotlin.jvm.functions.d() { // from class: in.swiggy.address.formV2.ui.buildingPhoto.j
                /* JADX WARN: Type inference failed for: r2v12 */
                /* JADX WARN: Type inference failed for: r2v13, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r2v14 */
                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    ?? r2;
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                    ((Integer) obj4).getClass();
                    ((androidx.compose.animation.h) obj).getClass();
                    final in.swiggy.address.formV2.actionHandler.b bVar2 = bVar;
                    final boolean z2 = z;
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zBooleanValue) {
                        i0 i0Var2 = (i0) mVar2;
                        i0Var2.j0(1847015205);
                        androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar2, 1.0f), 16.0f, 8.0f, 8.0f, 8.0f);
                        i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
                        int iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarN);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function1 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        Function2 function2 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
                        Function2 function3 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                        Integer numValueOf2 = Integer.valueOf(iHashCode2);
                        Function2 function4 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var2, numValueOf2, function4);
                        Function1 function5 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var2, function5);
                        Function2 function6 = androidx.compose.ui.node.f.f7794d;
                        com.facebook.internal.x.g("Upload door/building photos to help us deliver faster and reduce extra calls", TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.h(i0Var2, qVarD2, function6, 1.0f, true), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 59.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 2, null, 0, false, null, false, null, null, null, i0Var2, 25014, 0, 8160);
                        z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode3 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, nVar2);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD2, function2);
                        androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
                        androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function5);
                        androidx.compose.runtime.j.r(i0Var2, qVarD3, function6);
                        boolean zI = i0Var2.i(bVar2);
                        Object objU2 = i0Var2.U();
                        h1 h1Var2 = h1Var;
                        if (zI || objU2 == w0Var) {
                            r2 = 1;
                            objU2 = new b(bVar2, h1Var2, 1);
                            i0Var2.t0(objU2);
                        } else {
                            r2 = 1;
                        }
                        com.payu.otpparser.d.a(48.0f, (Function0) objU2, z2, i0Var2, 6);
                        if (((Boolean) h1Var2.getValue()).booleanValue()) {
                            i0Var2.j0(-17770403);
                            ArrowPosition arrowPosition = ArrowPosition.END;
                            boolean zI2 = i0Var2.i(bVar2);
                            Object objU3 = i0Var2.U();
                            if (zI2 || objU3 == w0Var) {
                                objU3 = new c(bVar2, h1Var2, r2);
                                i0Var2.t0(objU3);
                            }
                            Function1 function7 = (Function1) objU3;
                            Object objU4 = i0Var2.U();
                            if (objU4 == w0Var) {
                                objU4 = new androidx.compose.foundation.lazy.o(10, h1Var2);
                                i0Var2.t0(objU4);
                            }
                            y.a(arrowPosition, function7, (Function0) objU4, i0Var2, 390);
                        } else {
                            i0Var2.j0(-24984506);
                        }
                        i0Var2.s(false);
                        a1.x(i0Var2, r2, r2, false);
                    } else {
                        i0 i0Var3 = (i0) mVar2;
                        i0Var3.j0(1848873562);
                        final y2 y2Var = h1VarD2;
                        Boolean bool = (Boolean) y2Var.getValue();
                        bool.getClass();
                        Object objU5 = i0Var3.U();
                        if (objU5 == w0Var) {
                            objU5 = new com.mixpanel.android.sessionreplay.models.a(13);
                            i0Var3.t0(objU5);
                        }
                        final h1 h1Var3 = h1VarD;
                        final Integer num = numValueOf;
                        androidx.compose.animation.f.b(bool, null, (Function1) objU5, null, "building_photo_row", null, androidx.compose.runtime.internal.g.d(-520891010, new kotlin.jvm.functions.d() { // from class: in.swiggy.address.formV2.ui.buildingPhoto.k
                            @Override // kotlin.jvm.functions.d
                            public final Object invoke(Object obj5, Object obj6, Object obj7, Object obj8) {
                                androidx.compose.animation.h hVar = (androidx.compose.animation.h) obj5;
                                boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj7;
                                ((Integer) obj8).getClass();
                                hVar.getClass();
                                if (zBooleanValue2) {
                                    i0 i0Var4 = (i0) mVar3;
                                    i0Var4.j0(-147175096);
                                    n1.a(i0Var4, n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), 80.0f));
                                    i0Var4.s(false);
                                } else {
                                    i0 i0Var5 = (i0) mVar3;
                                    i0Var5.j0(-146684800);
                                    androidx.compose.runtime.j.a(f0.b.a(hVar), androidx.compose.runtime.internal.g.d(-365665126, new l(h1Var3, num, bVar2, y2Var, z2), i0Var5), i0Var5, 56);
                                    i0Var5.s(false);
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var3), i0Var3, 1597824, 42);
                        i0Var3.s(false);
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 1572864, 62);
            i0Var.s(true);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.a0(qVar2, dVar, bVar, z, i2, 1);
        }
    }

    public static final void c0(in.swiggy.android.repositories.interfaces.a aVar) {
        aVar.getClass();
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
        String strT = fVar.t();
        if (strT == null) {
            strT = "0";
        }
        in.swiggy.klytics.model.input.h hVar = new in.swiggy.klytics.model.input.h(strT);
        in.swiggy.klytics.singleton.b.a();
        com.google.android.gms.maps.l lVar = in.swiggy.klytics.singleton.a.f84653c;
        if (lVar == null) {
            Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
            throw null;
        }
        ((co.touchlab.kermit.e) lVar.f21193a).f12960a = hVar;
        String strJ = fVar.J();
        if (strJ == null) {
            strJ = "";
        }
        in.swiggy.klytics.singleton.b.a();
        com.google.android.gms.maps.l lVar2 = in.swiggy.klytics.singleton.a.f84653c;
        if (lVar2 == null) {
            Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
            throw null;
        }
        ((co.touchlab.kermit.e) lVar2.f21196e).f12960a = strJ;
        String strG = fVar.G();
        String str = strG != null ? strG : "";
        in.swiggy.klytics.singleton.b.a();
        com.google.android.gms.maps.l lVar3 = in.swiggy.klytics.singleton.a.f84653c;
        if (lVar3 != null) {
            ((co.touchlab.kermit.e) lVar3.f21195d).f12960a = str;
        } else {
            Intrinsics.l(CLConstants.DYNAMIC_DATA_FIELD);
            throw null;
        }
    }

    public static final void d(m0 m0Var, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-791040297);
        int i3 = (i0Var.g(m0Var) ? 4 : 2) | i2;
        boolean z = false;
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(z)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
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
            androidx.compose.foundation.layout.r.a(p.c(androidx.compose.ui.draw.n.a(n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1.0f), 126.0f), androidx.compose.foundation.shape.g.b(8.0f)), m0Var, null, 6), i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.manageAddress.ui.b(m0Var, i2, i4);
        }
    }

    public static final boolean d0(IFeatureFlags iFeatureFlags) {
        return com.facebook.appevents.j.O(iFeatureFlags.getValue("dish_price_as_superscript_enabled"), true) && com.airbnb.lottie.compose.a.C(iFeatureFlags, "dish_price_as_superscript", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    public static final void e(in.swiggy.android.dls.compose.filterchip.dropdown.b bVar, boolean z, q qVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        long jF;
        ?? r3;
        Object obj;
        q qVar2;
        i0 i0Var;
        boolean z2 = bVar.b;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1815960041);
        int i3 = i2 | (i0Var2.g(bVar) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | 384 | (i0Var2.i(function0) ? 2048 : 1024);
        if ((i3 & 1171) == 1170 && i0Var2.I()) {
            i0Var2.c0();
            qVar2 = qVar;
            i0Var = i0Var2;
        } else {
            if (!z2) {
                i0Var2.j0(1380884696);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jF = wVar.M1();
                i0Var2.s(false);
            } else if (z) {
                i0Var2.j0(1380886352);
                i0Var2.j0(468356887);
                jF = com.airbnb.lottie.compose.a.D(i0Var2, false, (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var2.j0(1380887608);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jF = wVar2.f();
                i0Var2.s(false);
            }
            long j2 = jF;
            TextColor textColor = !z2 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_MED_EMPHASIS;
            int i4 = z ? in.swiggy.android.dls.i.ic_dropdown_checkbox_checked : in.swiggy.android.dls.i.ic_dropdown_checkbox_unchecked;
            i0Var2.j0(1849434622);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            Object objE = objU;
            if (objU == w0Var) {
                objE = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objE;
            i0Var2.s(false);
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(z ? in.swiggy.android.dls.p.dropdown_checkbox_adapter_content_description_checked : in.swiggy.android.dls.p.dropdown_checkbox_adapter_content_description_unchecked, new Object[]{bVar.f44220a}, i0Var2);
            i0Var2.j0(-1633490746);
            boolean zI = ((i3 & 7168) == 2048) | i0Var2.i(view);
            Object objU2 = i0Var2.U();
            Object obj2 = objU2;
            if (zI || objU2 == w0Var) {
                in.swiggy.address.formV2.ui.buildingPhoto.f fVar = new in.swiggy.address.formV2.ui.buildingPhoto.f(9, view, function0);
                i0Var2.t0(fVar);
                obj2 = fVar;
            }
            Function0 function1 = (Function0) obj2;
            i0Var2.s(false);
            androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6887j;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarE = n2.e(nVar, 1.0f);
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
            q qVarD = in.swiggy.android.feature.logout.a.d(n2.i(20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 5)), "checkbox");
            i0Var2.j0(-1746271574);
            boolean zG = ((i3 & 14) == 4) | i0Var2.g(strZ) | i0Var2.g(function1);
            Object objU3 = i0Var2.U();
            if (zG || objU3 == w0Var) {
                r3 = 0;
                in.swiggy.android.dls.compose.filterchip.dropdown.a aVar = new in.swiggy.android.dls.compose.filterchip.dropdown.a((int) (false ? 1 : 0), (Object) strZ, (Object) bVar, (Object) function1);
                i0Var2.t0(aVar);
                obj = aVar;
            } else {
                r3 = 0;
                obj = objU3;
            }
            i0Var2.s(r3);
            q qVarC = androidx.compose.foundation.selection.g.c(androidx.compose.ui.semantics.r.a(qVarD, (Function1) obj), z ? ToggleableState.On : ToggleableState.Off, lVar, null, bVar.b, new androidx.compose.ui.semantics.k(1), function1);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3592h, fVar2, i0Var2, 54);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function3 = androidx.compose.ui.node.f.f7800j;
            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iHashCode))) {
                defpackage.w.A(iHashCode, i0Var2, iHashCode, function3);
            }
            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(bVar.f44220a, TextStyleV2.BODY2_NEUTRAL_REGULAR, textColor, new r1(1.0f, true), 2, null, 0, false, null, false, null, null, null, i0Var2, 24624, 0, 8160);
            i0 i0Var3 = i0Var2;
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i4, i0Var3, r3);
            com.swiggy.gandalf.widgets.v2.h.t(i0Var3, i0Var3, i0Var3);
            k1.b(cVarA0, null, androidx.compose.foundation.layout.k.o(nVar, 8.0f, 2.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), j2, i0Var3, 48, 0);
            i0Var3.s(true);
            qVar2 = nVar;
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o(bVar, z, qVar2, function0, i2, 13);
        }
    }

    public static final androidx.compose.ui.graphics.a0 e0(String str) {
        Object failure;
        if (str == null) {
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

    public static final void f(in.swiggy.android.dls.compose.filterchip.dropdown.h hVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar, androidx.compose.runtime.m mVar, int i2) {
        List list;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1680792345);
        int i3 = (i0Var.g(hVar) ? 4 : 2) | i2 | (i0Var.g(aVar) ? 32 : 16);
        if ((i3 & 19) == 18 && i0Var.I()) {
            i0Var.c0();
        } else {
            in.swiggy.android.widget.instamart.item.kit.marker.c cVar = hVar.f44228a;
            boolean z = cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.d;
            in.swiggy.android.dls.compose.filterchip.dropdown.d dVar = z ? (in.swiggy.android.dls.compose.filterchip.dropdown.d) cVar : null;
            Collection collection = dVar != null ? dVar.f44224c : EmptyList.f87280a;
            in.swiggy.android.dls.compose.filterchip.dropdown.d dVar2 = z ? (in.swiggy.android.dls.compose.filterchip.dropdown.d) cVar : null;
            boolean z2 = (dVar2 == null || (list = dVar2.b.f44226a) == null || !(list.isEmpty() ^ true)) ? false : true;
            i0Var.j0(-333726368);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z2) {
                i0Var.j0(1043118094);
                z2 z2Var = e0.f44707a;
                d0 d0Var = (d0) i0Var.k(z2Var);
                i0Var.s(false);
                d0Var.getClass();
                q qVarG = n2.g(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f);
                i0Var.j0(1043118094);
                d0 d0Var2 = (d0) i0Var.k(z2Var);
                i0Var.s(false);
                d0Var2.getClass();
                q qVarE = n2.e(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarG), 1.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.foundation.layout.r.a(in.swiggy.android.feature.logout.a.d(p.d(qVarE, wVar.w1(), androidx.compose.ui.graphics.i0.b), "dropdown_window_checkbox_divider"), i0Var, 0);
            }
            i0Var.s(false);
            if (!collection.isEmpty()) {
                q qVarE2 = n2.e(nVar, 1.0f);
                i0Var.j0(1043118094);
                d0 d0Var3 = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var3.getClass();
                q qVarD = in.swiggy.android.feature.logout.a.d(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarE2), "dropdown_window_checkbox_list");
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                Function2 function2 = androidx.compose.ui.node.f.f7800j;
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                    defpackage.w.A(iHashCode, i0Var, iHashCode, function2);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(597257462);
                int i4 = 0;
                for (Object obj : collection) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.dls.compose.filterchip.dropdown.b bVar = (in.swiggy.android.dls.compose.filterchip.dropdown.b) obj;
                    boolean z3 = bVar.f44221c;
                    i0Var.j0(-1224400529);
                    boolean zE = ((i3 & 14) == 4) | i0Var.e(i4) | i0Var.h(z3) | ((i3 & 112) == 32);
                    Object objU = i0Var.U();
                    if (zE || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new pa(hVar, i4, z3, aVar);
                        i0Var.t0(objU);
                    }
                    i0Var.s(false);
                    e(bVar, z3, null, (Function0) objU, i0Var, 0);
                    i4 = i5;
                }
                i0Var.s(false);
                i0Var.s(true);
            }
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.customisationsheets.sheets.viewmodels.h(hVar, aVar, i2, 2);
        }
    }

    public static final androidx.compose.ui.layout.p f0(GridBackgroundScaleUi gridBackgroundScaleUi) {
        int i2 = l0.b[gridBackgroundScaleUi.ordinal()];
        if (i2 == 1) {
            return androidx.compose.ui.layout.o.f7679a;
        }
        if (i2 == 2) {
            return androidx.compose.ui.layout.o.f7684g;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public static final void g(int i2, androidx.compose.runtime.m mVar, q qVar, Function0 function0) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1775437644);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16);
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            q qVarO = n2.o(androidx.compose.foundation.layout.k.k(qVar, 4.0f), 16.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD = p.d(qVarO, wVar.d1(), androidx.compose.foundation.shape.g.f4514a);
            boolean zI = ((i3 & 112) == 32) | i0Var.i(view);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.address.formV2.ui.buildingPhoto.f(i4, view, function0);
                i0Var.t0(objU);
            }
            q qVarV = in.swiggy.android.network.interceptors.v.v(qVarD, (Function0) objU);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarV);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            q qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -0.5f, 1, androidx.transition.o.I(androidx.compose.ui.n.b, 0.65f));
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.accounts.utils.b.b;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_close_12dp);
                in.swiggy.android.accounts.utils.b.b = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "Delete photo", qVarH, IconColor.COLOR_BACKGROUND_PRIMARY, false, i0Var, 3504, 16);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.g(qVar, function0, i2, i4);
        }
    }

    public static final c2 g0(h0 h0Var) {
        h0Var.getClass();
        float f2 = h0Var.f71607a;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = 0.0f;
        }
        float f4 = h0Var.b;
        if (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f4 = 0.0f;
        }
        float f5 = h0Var.f71608c;
        if (f5 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f5 = 0.0f;
        }
        float f6 = h0Var.f71609d;
        if (f6 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f3 = f6;
        }
        return new c2(f2, f4, f5, f3);
    }

    public static final void h(in.swiggy.android.dls.compose.filterchip.dropdown.h hVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar, q qVar, boolean z, FilterChipShape filterChipShape, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        float fJ;
        i0 i0Var;
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(397393593);
        if (((i2 | (i0Var2.g(hVar) ? 4 : 2) | (i0Var2.g(aVar) ? 32 : 16) | (i0Var2.g(qVar) ? 256 : 128) | (i0Var2.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.e(filterChipShape == null ? -1 : filterChipShape.ordinal()) ? 16384 : 8192) | (i0Var2.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE)) & 74899) == 74898 && i0Var2.I()) {
            i0Var2.c0();
            i0Var = i0Var2;
        } else {
            i0Var2.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
            i0Var2.s(false);
            long jQ1 = wVar.Q1();
            i0Var2.j0(1043118094);
            d0 d0Var = (d0) i0Var2.k(e0.f44707a);
            i0Var2.s(false);
            d0Var.getClass();
            q qVarD = in.swiggy.android.feature.logout.a.d(n2.r(qVar, m.j(i0Var2, in.swiggy.android.dls.h.dropdown_window_min_text_width) + m.j(i0Var2, in.swiggy.android.dls.h.dropdown_window_text_outer_space), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, m.j(i0Var2, in.swiggy.android.dls.h.dropdown_window_text_outer_space) + m.j(i0Var2, in.swiggy.android.dls.h.dropdown_window_max_text_width), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), "parent_linear_layout");
            if (z) {
                i0Var2.j0(-356820436);
                fJ = m.j(i0Var2, in.swiggy.android.dls.h.corner_radius_small);
                i0Var2.s(false);
            } else if (filterChipShape == FilterChipShape.Rectangle) {
                i0Var2.j0(-356816842);
                fJ = m.j(i0Var2, in.swiggy.android.dls.h.corner_radius_filter_rec_chip);
                i0Var2.s(false);
            } else {
                i0Var2.j0(-356814355);
                fJ = m.j(i0Var2, in.swiggy.android.dls.h.corner_radius_medium);
                i0Var2.s(false);
            }
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(fJ);
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
            i0Var2.s(false);
            i0Var = i0Var2;
            u.b(qVarD, fVarB, jQ1, 0L, com.facebook.appevents.j.a(wVar2.X1(), 1.0f), 4.0f, androidx.compose.runtime.internal.g.d(-661635339, new in.swiggy.android.dls.compose.filterchip.i(z, hVar, aVar, function0, 1), i0Var2), i0Var, 1572864, 8);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.screen.a(hVar, aVar, qVar, z, filterChipShape, function0, i2);
        }
    }

    public static OrderDetailsFragment h0(Order order) {
        order.getClass();
        String strC = m.t().c(order);
        Bundle bundle = new Bundle();
        bundle.putString(OrderDetailsFragment.C0, strC);
        bundle.putBoolean("is_from_track", true);
        OrderDetailsFragment orderDetailsFragment = new OrderDetailsFragment();
        orderDetailsFragment.setArguments(bundle);
        return orderDetailsFragment;
    }

    public static final void i(h4 h4Var, q qVar, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        h4Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1211357411);
        int i3 = i2 | (i0Var.g(h4Var) ? 4 : 2) | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            k0 k0Var = n2.f3607c;
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD = p.d(k0Var, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            p.a(com.google.android.play.core.appupdate.b.A0(h4Var.f34997a, i0Var, 0), null, n2.p(nVar, 280.0f, 200.0f), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            n1.a(i0Var, n2.g(nVar, 48.0f));
            qVar2 = nVar;
            com.facebook.internal.x.g(h4Var.b, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, n2.e(nVar, 0.8f), 2, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 28080, 0, 8128);
            n1.a(i0Var, n2.g(qVar2, 16.0f));
            com.facebook.internal.x.g(h4Var.f34998c, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, n2.e(qVar2, 0.75f), 4, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 28080, 0, 8128);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(h4Var, qVar2, i2, 26);
        }
    }

    public static OrderDetailsFragment i0(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(OrderDetailsFragment.c1, str);
        bundle.putBoolean("is_from_track", true);
        OrderDetailsFragment orderDetailsFragment = new OrderDetailsFragment();
        orderDetailsFragment.setArguments(bundle);
        return orderDetailsFragment;
    }

    public static final void j(final in.swiggy.android.widget.grid.compose.i iVar, final q qVar, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        Object obj;
        boolean z;
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(100811332);
        int i3 = 2;
        int i4 = (i0Var.i(iVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            q qVarA = androidx.compose.ui.draw.h.a(n2.e(qVar, 1.0f), new in.swiggy.android.widget.faq.compose.a(iVar, i3));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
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
            String str = iVar.b;
            GridBackgroundScaleUi gridBackgroundScaleUi = iVar.f71612d;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            if (str == null) {
                i0Var.j0(944306811);
                i0Var.s(false);
                obj = wVar;
            } else {
                i0Var.j0(944306812);
                q qVarA2 = androidx.compose.ui.n.b;
                q qVarB = wVar.b(qVarA2);
                if (iVar.f71613e) {
                    qVarA2 = androidx.compose.ui.draw.a.a(qVarA2, 16.0f);
                }
                q qVarJ = y.j(qVarB.then(qVarA2), r.c(iVar.f71614f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
                if (iVar.f71611c == GridBackgroundMediaUi.Lottie) {
                    i0Var.j0(1937520117);
                    com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62);
                    obj = wVar;
                    com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Integer.MAX_VALUE, i0Var, 958);
                    j jVarC = lVarG.getValue();
                    androidx.compose.ui.layout.p pVarF0 = f0(gridBackgroundScaleUi);
                    boolean zG = i0Var.g(fVarA);
                    Object objU = i0Var.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.address.ui.editaddressV2.a(fVarA, 14);
                        i0Var.t0(objU);
                    }
                    z = false;
                    com.airbnb.lottie.compose.c.c(jVarC, (Function0) objU, qVarJ, false, false, false, false, null, false, null, null, pVarF0, false, false, null, null, false, i0Var, 0, 0, 129016);
                    i0Var = i0Var;
                    i0Var.s(false);
                } else {
                    obj = wVar;
                    z = false;
                    i0Var.j0(1938090641);
                    coil.compose.l.a(V(str, i0Var), null, qVarJ, null, null, f0(gridBackgroundScaleUi), null, i0Var, 48, 952);
                    i0Var.s(false);
                }
                i0Var.s(z);
            }
            fVar.invoke(obj, i0Var, 54);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(qVar, fVar, i2) { // from class: in.swiggy.android.widget.grid.compose.j0
                public final /* synthetic */ androidx.compose.ui.q b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f71632c;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iT = androidx.compose.runtime.j.t(393);
                    com.payu.otpparser.d.j(this.f71631a, this.b, this.f71632c, (androidx.compose.runtime.m) obj2, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:75:0x0104  */
    /* JADX WARN: Code duplicated, block: B:78:0x0145  */
    /* JADX WARN: Code duplicated, block: B:79:0x0149  */
    /* JADX WARN: Code duplicated, block: B:84:0x0183  */
    public static final void k(androidx.compose.foundation.layout.v vVar, in.swiggy.android.widget.grid.compose.g gVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.g gVar2;
        float f2;
        q qVarF;
        float f3;
        boolean z;
        boolean z2;
        boolean z3;
        Object objU;
        Function0 function0;
        Float f4;
        q qVarE;
        Float f5;
        q qVarG;
        vVar.getClass();
        gVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1326492836);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(vVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? i0Var.g(gVar) : i0Var.i(gVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            GridAssetPositionUi gridAssetPositionUi = gVar.f71599e;
            in.swiggy.android.widget.grid.compose.a0 a0Var = gVar.f71604j;
            in.swiggy.android.widget.grid.compose.j jVar = gVar.f71600f;
            float f6 = gVar.f71601g;
            float f7 = gVar.f71603i;
            int i4 = l0.f71656a[gridAssetPositionUi.ordinal()];
            if (i4 == 1) {
                gVar2 = androidx.compose.ui.b.b;
            } else if (i4 == 2) {
                gVar2 = androidx.compose.ui.b.f6885h;
            } else {
                if (i4 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                gVar2 = androidx.compose.ui.b.f6882e;
            }
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(f7 + f6);
            q qVar = androidx.compose.ui.n.b;
            q qVarJ = androidx.compose.foundation.layout.k.j(vVar.a(qVar, gVar2), g0(gVar.f71598d));
            if (jVar != null) {
                float f8 = jVar.b;
                androidx.compose.ui.graphics.a0 a0VarE0 = e0(jVar.f71630a);
                long j2 = a0VarE0 != null ? a0VarE0.f7017a : androidx.compose.ui.graphics.a0.f7014j;
                float f9 = gVar.f71602h;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                qVarF = p.f(qVar, f8, androidx.compose.ui.graphics.a0.c(r.c(f9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), j2, 14), fVarB);
                if (qVarF == null) {
                }
                q qVarThen = qVarJ.then(qVarF);
                if (jVar != null) {
                    f3 = jVar.b;
                } else {
                    f3 = f2;
                }
                q qVarK = androidx.compose.foundation.layout.k.k(qVarThen, f3);
                if ((i3 & 112) != 32 || ((i3 & 64) != 0 && i0Var.i(gVar))) {
                    z = true;
                } else {
                    z = false;
                }
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | z;
                objU = i0Var.U();
                if (z3 || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.cart.crouton.compose.p(6, (Object) gVar, (Object) function1);
                    i0Var.t0(objU);
                }
                q qVarK2 = p.k(qVarK, true, null, null, null, (Function0) objU, 14);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarK2);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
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
                String strV = V(gVar.f71596a, i0Var);
                String str = a0Var.f71481c;
                q qVarK3 = androidx.compose.foundation.layout.k.k(qVar, f6);
                f4 = gVar.b;
                if (f4 != null || (qVarE = n2.s(qVar, f4.floatValue())) == null) {
                    qVarE = n2.e(qVar, 1.0f);
                }
                q qVarThen2 = qVarK3.then(qVarE);
                f5 = gVar.f71597c;
                if (f5 != null && (qVarG = n2.g(qVar, f5.floatValue())) != null) {
                    qVar = qVarG;
                }
                coil.compose.l.a(strV, str, androidx.compose.ui.draw.n.a(qVarThen2.then(qVar), androidx.compose.foundation.shape.g.b(f7)), null, null, androidx.compose.ui.layout.o.f7681d, null, i0Var, 1572864, 952);
                i0Var.s(true);
            } else {
                f7 = f7;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            qVarF = qVar;
            q qVarThen3 = qVarJ.then(qVarF);
            if (jVar != null) {
                f3 = jVar.b;
            } else {
                f3 = f2;
            }
            q qVarK4 = androidx.compose.foundation.layout.k.k(qVarThen3, f3);
            if ((i3 & 112) != 32) {
                z = true;
            } else {
                z = true;
            }
            if ((i3 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | z;
            objU = i0Var.U();
            if (z3) {
                objU = new in.swiggy.android.widget.cart.crouton.compose.p(6, (Object) gVar, (Object) function1);
                i0Var.t0(objU);
            } else {
                objU = new in.swiggy.android.widget.cart.crouton.compose.p(6, (Object) gVar, (Object) function1);
                i0Var.t0(objU);
            }
            q qVarK5 = p.k(qVarK4, true, null, null, null, (Function0) objU, 14);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK5);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            String strV2 = V(gVar.f71596a, i0Var);
            String str2 = a0Var.f71481c;
            q qVarK6 = androidx.compose.foundation.layout.k.k(qVar, f6);
            f4 = gVar.b;
            if (f4 != null) {
                qVarE = n2.e(qVar, 1.0f);
            } else {
                qVarE = n2.e(qVar, 1.0f);
            }
            q qVarThen4 = qVarK6.then(qVarE);
            f5 = gVar.f71597c;
            if (f5 != null) {
                qVar = qVarG;
            }
            coil.compose.l.a(strV2, str2, androidx.compose.ui.draw.n.a(qVarThen4.then(qVar), androidx.compose.foundation.shape.g.b(f7)), null, null, androidx.compose.ui.layout.o.f7681d, null, i0Var, 1572864, 952);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je((Object) vVar, (Object) gVar, (kotlin.f) function1, i2, 23);
        }
    }

    public static final void l(l1 l1Var, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1470592991);
        int i3 = (i0Var.g(l1Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.graphics.a0 a0VarE0 = e0(l1Var.f71657a);
            long j2 = a0VarE0 != null ? a0VarE0.f7017a : androidx.compose.ui.graphics.a0.f7014j;
            q qVarG = n2.g(androidx.compose.foundation.layout.k.j(n2.e(androidx.compose.ui.n.b, 1.0f), g0(l1Var.f71658c)), l1Var.b);
            boolean zF = i0Var.f(j2) | ((i3 & 14) == 4);
            Object objU = i0Var.U();
            if (zF || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.lazy.layout.c0(j2, l1Var, 6);
                i0Var.t0(objU);
            }
            f2.c(qVarG, (Function1) objU, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.mvvm.viewmodels.address.e(l1Var, i2, 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:110:0x02be  */
    /* JADX WARN: Code duplicated, block: B:78:0x0226  */
    /* JADX WARN: Code duplicated, block: B:86:0x0242  */
    /* JADX WARN: Code duplicated, block: B:92:0x027b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0294  */
    /* JADX WARN: Code duplicated, block: B:96:0x0296  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a0  */
    public static final void m(in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, androidx.compose.runtime.m mVar, int i2) {
        Function0 function5;
        Function0 function6;
        q qVarA;
        w0 w0Var;
        boolean z2;
        androidx.compose.animation.core.w wVar;
        q qVarB;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objU;
        i0 i0Var = (i0) mVar;
        i0Var.l0(429529318);
        int i3 = i2 | (i0Var.g(cVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function4) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            g1 g1Var = (g1) i0Var.k(f0.f28251a);
            androidx.compose.animation.p pVar = (androidx.compose.animation.p) i0Var.k(f0.b);
            String strA = cVar.a();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (g1Var == null || pVar == null) {
                i0Var.j0(460852942);
                i0Var.s(false);
                qVarA = nVar;
            } else {
                i0Var.j0(1400934413);
                e1 e1VarD = g1.d(strA, i0Var);
                androidx.compose.animation.f0 f0VarE = androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2);
                g0 g0VarF = androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, null, 6), 2);
                Object objU2 = i0Var.U();
                if (objU2 == w0Var2) {
                    objU2 = new t0(1);
                    i0Var.t0(objU2);
                }
                d1.f2703a.getClass();
                qVarA = androidx.compose.ui.draw.n.a(g1.f(g1Var, e1VarD, pVar, f0VarE, g0VarF, (t0) objU2, b1.f2378d), fVarB);
                i0Var.s(false);
            }
            int i4 = i3 & 14;
            boolean z7 = i4 == 4;
            Object objU3 = i0Var.U();
            if (z7 || objU3 == w0Var2) {
                objU3 = t.p(Boolean.FALSE);
                i0Var.t0(objU3);
            }
            h1 h1Var = (h1) objU3;
            q qVarO = n2.o(nVar, 56.0f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function7);
            } else {
                i0Var.w0();
            }
            Function2 function8 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function9);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function10 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function10);
            Function1 function11 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function12);
            q qVarA2 = androidx.compose.ui.draw.n.a(n2.f3607c.then(qVarA), fVarB);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function7);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function8);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function9);
            androidx.activity.a.u(iHashCode2, i0Var, function10, i0Var, function11);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function12);
            boolean z8 = cVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.a;
            if (z8) {
                i0Var.j0(1146137697);
                n((in.swiggy.address.formV2.statemanagers.buildingPhoto.a) cVar, function0, function3, i0Var, i4 | ((i3 >> 3) & 112) | ((i3 >> 9) & 896));
                i0Var.s(false);
                w0Var = w0Var2;
                z2 = true;
                wVar = null;
            } else {
                if (!(cVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.b)) {
                    throw defpackage.w.y(1146135423, i0Var, false);
                }
                i0Var.j0(1146141733);
                in.swiggy.address.formV2.statemanagers.buildingPhoto.b bVar = (in.swiggy.address.formV2.statemanagers.buildingPhoto.b) cVar;
                boolean zG = i0Var.g(h1Var);
                Object objU4 = i0Var.U();
                if (zG) {
                    w0Var = w0Var2;
                } else {
                    w0Var = w0Var2;
                    if (objU4 == w0Var) {
                    }
                    z2 = true;
                    wVar = null;
                    s(bVar, function0, function4, (Function0) objU4, i0Var, ((i3 >> 12) & 896) | i4 | ((i3 >> 3) & 112));
                    i0Var.s(false);
                }
                objU4 = new androidx.compose.foundation.lazy.o(9, h1Var);
                i0Var.t0(objU4);
                z2 = true;
                wVar = null;
                s(bVar, function0, function4, (Function0) objU4, i0Var, ((i3 >> 12) & 896) | i4 | ((i3 >> 3) & 112));
                i0Var.s(false);
            }
            i0Var.s(z2);
            if (z8) {
                if (((in.swiggy.address.formV2.statemanagers.buildingPhoto.a) cVar).b != UploadState.UPLOADING) {
                    i0Var.j0(-1252737441);
                    if (z || g1Var == null || pVar == 0) {
                        qVarB = nVar;
                    } else {
                        qVarB = pVar.b(g1.e(g1Var), androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(200, 0, wVar, 6), 2), androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(0, 0, wVar, 6), 2));
                    }
                    q qVarThen = n1.g(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c), 8.0f, -8.0f).then(qVarB);
                    if (i4 == 4) {
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    if ((i3 & 57344) == 16384) {
                        z4 = z2;
                    } else {
                        z4 = false;
                    }
                    boolean z9 = z4 | z3;
                    if ((i3 & 7168) == 2048) {
                        z5 = z2;
                    } else {
                        z5 = false;
                    }
                    z6 = z9 | z5;
                    objU = i0Var.U();
                    if (!z6 || objU == w0Var) {
                        function5 = function1;
                        function6 = function2;
                        objU = new androidx.compose.foundation.gestures.h(14, cVar, function6, function5);
                        i0Var.t0(objU);
                    } else {
                        function5 = function1;
                        function6 = function2;
                    }
                    g(0, i0Var, qVarThen, (Function0) objU);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1269468234);
                    i0Var.s(false);
                    function5 = function1;
                    function6 = function2;
                }
            } else {
                if (!(cVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.b)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                if (((Boolean) h1Var.getValue()).booleanValue() || ((in.swiggy.address.formV2.statemanagers.buildingPhoto.b) cVar).b == LoadState.FAILED) {
                    i0Var.j0(-1252737441);
                    if (z) {
                        qVarB = nVar;
                    } else {
                        qVarB = nVar;
                    }
                    q qVarThen2 = n1.g(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c), 8.0f, -8.0f).then(qVarB);
                    if (i4 == 4) {
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    if ((i3 & 57344) == 16384) {
                        z4 = z2;
                    } else {
                        z4 = false;
                    }
                    boolean z10 = z4 | z3;
                    if ((i3 & 7168) == 2048) {
                        z5 = z2;
                    } else {
                        z5 = false;
                    }
                    z6 = z10 | z5;
                    objU = i0Var.U();
                    if (z6) {
                        function5 = function1;
                        function6 = function2;
                        objU = new androidx.compose.foundation.gestures.h(14, cVar, function6, function5);
                        i0Var.t0(objU);
                    } else {
                        function5 = function1;
                        function6 = function2;
                        objU = new androidx.compose.foundation.gestures.h(14, cVar, function6, function5);
                        i0Var.t0(objU);
                    }
                    g(0, i0Var, qVarThen2, (Function0) objU);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1269468234);
                    i0Var.s(false);
                    function5 = function1;
                    function6 = function2;
                }
            }
            i0Var.s(z2);
        } else {
            function5 = function1;
            function6 = function2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.v(cVar, z, function0, function5, function6, function3, function4, i2);
        }
    }

    public static final void n(in.swiggy.address.formV2.statemanagers.buildingPhoto.a aVar, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        q qVarV;
        boolean z2;
        Uri uri = aVar.f27929a;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-33277939);
        int i3 = (i0Var.i(aVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            k0 k0Var = n2.f3607c;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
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
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            UploadState uploadState = aVar.b;
            boolean zG = i0Var.g(uri);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                coil.request.i iVar = new coil.request.i(context);
                iVar.f13340c = uri;
                iVar.d(true);
                iVar.f(aVar.a());
                objU = iVar.b();
                i0Var.t0(objU);
            }
            coil.request.k kVar = (coil.request.k) objU;
            UploadState uploadState2 = UploadState.SUCCESS;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (uploadState == uploadState2) {
                i0Var.j0(19708164);
                boolean z3 = (i3 & 112) == 32;
                Object objU2 = i0Var.U();
                if (z3 || objU2 == w0Var) {
                    z = true;
                    objU2 = new v1(1, function0);
                    i0Var.t0(objU2);
                } else {
                    z = true;
                }
                qVarV = in.swiggy.android.network.interceptors.v.v(nVar, (Function0) objU2);
                i0Var.s(false);
            } else {
                z = true;
                i0Var.j0(19709903);
                i0Var.s(false);
                qVarV = nVar;
            }
            boolean z4 = z;
            int i4 = i3;
            coil.compose.l.a(kVar, "Building photo", k0Var.then(qVarV), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 1572912, 952);
            int i5 = in.swiggy.address.formV2.ui.buildingPhoto.n.f28178a[uploadState.ordinal()];
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            if (i5 != z4) {
                if (i5 == 2) {
                    i0Var.j0(611900105);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    q qVarD2 = p.d(k0Var, wVar.r0(), u0Var);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarD2);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, function3);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
                    androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function7);
                    t("Retry", function1, i0Var, ((i4 >> 3) & 112) | 6);
                    i0Var.s(z4);
                    i0Var.s(false);
                } else {
                    if (i5 != 3) {
                        throw defpackage.w.y(19712693, i0Var, false);
                    }
                    i0Var.j0(19753355);
                    i0Var.s(false);
                }
                z2 = z4;
            } else {
                i0Var.j0(611137877);
                q qVarD4 = p.d(k0Var, androidx.compose.ui.graphics.a0.c(0.45f, androidx.compose.ui.graphics.a0.b, 14), u0Var);
                z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarD4);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
                androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
                androidx.compose.runtime.j.r(i0Var, qVarD5, function7);
                q qVarO = n2.o(nVar, 24.0f);
                i0Var.j0(468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                long jQ1 = wVar2.Q1();
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                t2.a(qVarO, jQ1, 5.0f, wVar3.d(), 1, i0Var, 390, 0);
                z2 = true;
                i0Var.s(true);
                i0Var.s(false);
            }
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(aVar, function0, function1, i2, 17);
        }
    }

    public static final androidx.activity.result.j o(androidx.activity.result.contract.j jVar) {
        int iA = androidx.activity.result.contract.c.a();
        androidx.activity.result.j jVar2 = new androidx.activity.result.j();
        jVar2.f217a = androidx.activity.result.contract.g.f199a;
        androidx.activity.result.contract.c.a();
        jVar2.f217a = jVar;
        jVar2.b = iA;
        jVar2.f218c = androidx.activity.result.contract.f.f198a;
        return jVar2;
    }

    public static androidx.activity.result.j p() {
        int iA = androidx.activity.result.contract.c.a();
        androidx.activity.result.contract.c.a();
        androidx.activity.result.j jVar = new androidx.activity.result.j();
        jVar.f217a = androidx.activity.result.contract.g.f199a;
        androidx.activity.result.contract.c.a();
        jVar.f217a = androidx.activity.result.contract.h.f200a;
        jVar.b = iA;
        jVar.f218c = androidx.activity.result.contract.f.f198a;
        return jVar;
    }

    public static final void q(in.swiggy.android.dls.compose.filterchip.dropdown.g gVar, boolean z, boolean z2, Function0 function0, q qVar, Haptic haptic, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function2;
        long jF;
        TextColor textColor;
        Object e7Var;
        int i4;
        androidx.compose.ui.n nVar;
        q qVar2;
        float f2;
        in.swiggy.android.dls.compose.filterchip.dropdown.g gVar2;
        i0 i0Var;
        Haptic haptic2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-758439786);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(gVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.h(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            function2 = function0;
            i3 |= i0Var2.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function2 = function0;
        }
        int i5 = i3 | 221184;
        if ((1572864 & i2) == 0) {
            i5 |= i0Var2.i(function1) ? 1048576 : 524288;
        }
        if ((599187 & i5) == 599186 && i0Var2.I()) {
            i0Var2.c0();
            nVar = qVar;
            haptic2 = haptic;
            i0Var = i0Var2;
        } else {
            Haptic haptic3 = Haptic.Weak;
            i0Var2.j0(1849434622);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            i0Var2.s(false);
            int i6 = z ? in.swiggy.android.dls.i.ic_dropdown_radio_selected : in.swiggy.android.dls.i.ic_dropdown_radio_unselected;
            if (!gVar.b) {
                i0Var2.j0(1283823781);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jF = wVar.M1();
                i0Var2.s(false);
            } else if (z) {
                i0Var2.j0(1283825437);
                i0Var2.j0(468356887);
                jF = com.airbnb.lottie.compose.a.D(i0Var2, false, (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var2.j0(1283826693);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jF = wVar2.f();
                i0Var2.s(false);
            }
            long j2 = jF;
            if (gVar.b) {
                textColor = z ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_MED_EMPHASIS;
            } else {
                textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            }
            TextColor textColor2 = textColor;
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(z ? in.swiggy.android.dls.p.dropdown_popup_content_description_checked : in.swiggy.android.dls.p.dropdown_popup_content_description_unchecked, new Object[]{gVar.f44227a}, i0Var2);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.dls.p.dropdown_popup_click_action_label);
            i0Var2.j0(-1224400529);
            int i7 = i5 & 112;
            boolean zI = (i7 == 32) | ((i5 & 896) == 256) | ((i5 & 7168) == 2048) | i0Var2.i(view) | ((458752 & i5) == 131072) | ((3670016 & i5) == 1048576);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                i4 = -1224400529;
                e7Var = new e7(z, z2, function2, view, haptic3, function1);
                i0Var2.t0(e7Var);
            } else {
                e7Var = objU2;
                i4 = -1224400529;
            }
            Function0 function3 = (Function0) e7Var;
            i0Var2.s(false);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            nVar = androidx.compose.ui.n.b;
            q qVarE = n2.e(nVar, 1.0f);
            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
            int i8 = i5;
            q qVarI = n2.i(20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
            i0Var2.j0(i4);
            boolean zG = (i7 == 32) | i0Var2.g(strZ) | ((i8 & 14) == 4) | i0Var2.g(strA) | i0Var2.g(function3);
            Object objU3 = i0Var2.U();
            if (zG || objU3 == w0Var) {
                qVar2 = qVarI;
                f2 = 1.0f;
                androidx.navigation.internal.f fVar2 = new androidx.navigation.internal.f(strZ, gVar, z, strA, function3, 1);
                gVar2 = gVar;
                i0Var2.t0(fVar2);
                objU3 = fVar2;
            } else {
                f2 = 1.0f;
                gVar2 = gVar;
                qVar2 = qVarI;
            }
            i0Var2.s(false);
            q qVarA = androidx.compose.ui.semantics.r.a(qVar2, (Function1) objU3);
            boolean z3 = gVar2.b;
            i0Var2.j0(5004770);
            boolean zG2 = i0Var2.g(function3);
            Object objU4 = i0Var2.U();
            if (zG2 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.composer.feature.voiceSearch.ui.f(16, function3);
                i0Var2.t0(objU4);
            }
            i0Var2.s(false);
            q qVarA2 = androidx.compose.foundation.selection.c.a(qVarA, z, lVar, null, z3, null, (Function0) objU4);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3592h, fVar, i0Var2, 54);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarA2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function4);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iHashCode))) {
                defpackage.w.A(iHashCode, i0Var2, iHashCode, function5);
            }
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(gVar2.f44227a, TextStyleV2.BODY2_NEUTRAL_REGULAR, textColor2, new r1(f2, true), 2, null, 0, false, null, false, null, null, null, i0Var2, 24624, 0, 8160);
            i0Var = i0Var2;
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i6, i0Var, 0);
            com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
            k1.b(cVarA0, null, androidx.compose.foundation.layout.k.o(nVar, 8.0f, 2.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), j2, i0Var, 48, 0);
            i0Var.s(true);
            haptic2 = haptic3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.navigationevent.compose.e(gVar, z, z2, function0, nVar, haptic2, function1, i2);
        }
    }

    public static final void r(in.swiggy.android.dls.compose.filterchip.dropdown.h hVar, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.dls.compose.filterchip.dropdown.f fVar;
        in.swiggy.android.dls.compose.filterchip.dropdown.h hVar2 = hVar;
        in.swiggy.android.widget.instamart.item.kit.marker.c cVar = hVar2.f44228a;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1341461816);
        int i3 = 4;
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = aVar;
        int i4 = 32;
        Function0 function1 = function0;
        int i5 = 256;
        int i6 = i2 | (i0Var.g(hVar2) ? 4 : 2) | (i0Var.g(aVar2) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if ((i6 & 147) != 146 || !i0Var.I()) {
            if (cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.e) {
                fVar = ((in.swiggy.android.dls.compose.filterchip.dropdown.e) cVar).b;
            } else {
                if (!(cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.d)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                fVar = ((in.swiggy.android.dls.compose.filterchip.dropdown.d) cVar).b;
            }
            in.swiggy.android.dls.compose.filterchip.dropdown.f fVar2 = fVar;
            q qVarE = n2.e(androidx.compose.ui.n.b, 1.0f);
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            q qVarD = in.swiggy.android.feature.logout.a.d(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarE), "dropdown_window_radio_group");
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function3 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                defpackage.w.A(iHashCode, i0Var, iHashCode, function3);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(555097730);
            Iterator it = fVar2.f44226a.iterator();
            int i7 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i0Var.s(false);
                    i0Var.s(true);
                    break;
                }
                Object next = it.next();
                int i8 = i7 + 1;
                if (i7 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.dls.compose.filterchip.dropdown.g gVar = (in.swiggy.android.dls.compose.filterchip.dropdown.g) next;
                Integer num = fVar2.b;
                boolean z = num != null && i7 == num.intValue() && gVar.b;
                boolean z2 = cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.e;
                i0Var.j0(-1224400529);
                boolean zE = ((i6 & 14) == i3) | i0Var.e(i7) | ((i6 & 112) == i4) | ((i6 & 896) == i5);
                Object objU = i0Var.U();
                if (zE || objU == androidx.compose.runtime.l.f6605a) {
                    com.moengage.richnotification.internal.b bVar = new com.moengage.richnotification.internal.b(hVar2, i7, aVar2, function1, 4);
                    i0Var.t0(bVar);
                    objU = bVar;
                }
                i0Var.s(false);
                q(gVar, z, z2, function0, null, null, (Function0) objU, i0Var, (i6 << 3) & 7168);
                function1 = function0;
                i6 = i6;
                i5 = i5;
                fVar2 = fVar2;
                i4 = i4;
                i7 = i8;
                i3 = 4;
                hVar2 = hVar;
                aVar2 = aVar;
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(hVar, aVar, function0, i2, 17);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void s(in.swiggy.address.formV2.statemanagers.buildingPhoto.b bVar, Function0 function0, Function0 function1, Function0 function2, androidx.compose.runtime.m mVar, int i2) {
        Function0 function3;
        boolean z;
        boolean z2;
        int i3;
        int i4;
        Function0 function4 = function2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1359374367);
        int i5 = (i0Var.g(bVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i5 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= i0Var.i(function1) ? 256 : 128;
        }
        int i6 = i5 | (i0Var.i(function4) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i6 & 1, (i6 & 1171) != 1170)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            k0 k0Var = n2.f3607c;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function7);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function10);
            i0Var.j0(468356887);
            androidx.compose.runtime.v1 v1Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(v1Var);
            i0Var.s(false);
            m0 m0VarF = in.swiggy.android.widget.grid.meals.view.di.a.f(0.3f, 1400, wVar.r0(), i0Var);
            int i7 = in.swiggy.address.formV2.ui.buildingPhoto.n.b[bVar.b.ordinal()];
            if (i7 == 1) {
                function3 = function0;
                function4 = function2;
                z = 1;
                i0Var.j0(971548432);
                androidx.compose.foundation.layout.r.a(p.c(k0Var, m0VarF, null, 6), i0Var, 0);
                i0Var.s(false);
            } else if (i7 == 2) {
                i0Var.j0(971817450);
                String str = bVar.f27932c;
                in.swiggy.address.formV2.statemanagers.buildingPhoto.i iVar = str != null ? new in.swiggy.address.formV2.statemanagers.buildingPhoto.i(str) : null;
                if (iVar != null) {
                    i0Var.j0(971914077);
                    String strA = bVar.a();
                    boolean zG = i0Var.g(strA);
                    Object objU = i0Var.U();
                    Object obj = androidx.compose.runtime.l.f6605a;
                    if (zG || objU == obj) {
                        coil.request.i iVar2 = new coil.request.i(context);
                        iVar2.f13340c = iVar.f27955a;
                        iVar2.d(true);
                        iVar2.f(strA);
                        objU = iVar2.b();
                        i0Var.t0(objU);
                    }
                    coil.request.k kVar = (coil.request.k) objU;
                    boolean z3 = (i6 & 112) == 32;
                    Object objU2 = i0Var.U();
                    if (z3 || objU2 == obj) {
                        function3 = function0;
                        objU2 = new v1(2, function3);
                        i0Var.t0(objU2);
                    } else {
                        function3 = function0;
                    }
                    q qVarV = in.swiggy.android.network.interceptors.v.v(k0Var, (Function0) objU2);
                    int i8 = 0;
                    androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-94865511, new in.swiggy.address.formV2.ui.buildingPhoto.d(m0VarF, i8), i0Var);
                    androidx.compose.runtime.internal.f fVarD2 = androidx.compose.runtime.internal.g.d(1266102691, new in.swiggy.address.formV2.ui.buildingPhoto.e(function1, i8), i0Var);
                    boolean z4 = (i6 & 7168) == 2048;
                    Object objU3 = i0Var.U();
                    if (z4 || objU3 == obj) {
                        function4 = function2;
                        i4 = 1;
                        objU3 = new b2(i4, function4);
                        i0Var.t0(objU3);
                    } else {
                        function4 = function2;
                        i4 = 1;
                    }
                    i3 = i4;
                    z2 = false;
                    coil.compose.l.c(kVar, "Building photo", qVarV, fVarD, fVarD2, (Function1) objU3, androidx.compose.ui.layout.o.f7679a, i0Var, 199728, 15184);
                } else {
                    function3 = function0;
                    function4 = function2;
                    z2 = false;
                    i3 = 1;
                    i0Var.j0(950818887);
                }
                i0Var.s(z2);
                i0Var.s(z2);
                z = i3;
            } else {
                if (i7 != 3) {
                    throw defpackage.w.y(-2046869124, i0Var, false);
                }
                i0Var.j0(973704513);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(v1Var);
                i0Var.s(false);
                q qVarD2 = p.d(k0Var, wVar2.r0(), androidx.compose.ui.graphics.i0.b);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarD2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function5);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function6);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function7);
                androidx.activity.a.u(iHashCode2, i0Var, function8, i0Var, function9);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function10);
                t("Reload", function1, i0Var, ((i6 >> 3) & 112) | 6);
                i0Var.s(true);
                i0Var.s(false);
                function3 = function0;
                function4 = function2;
                z = 1;
            }
            i0Var.s(z);
        } else {
            function3 = function0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 3, bVar, function3, function1, function4);
        }
    }

    public static final void t(String str, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(479706244);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(str) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        int i4 = i3;
        int i5 = 1;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            boolean zI = ((i4 & 112) == 32) | i0Var.i(view);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.address.formV2.ui.buildingPhoto.f(i5, view, function0);
                i0Var.t0(objU);
            }
            q qVarV = in.swiggy.android.network.interceptors.v.v(qVarO, (Function0) objU);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarV);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.home.bookinghud.f.f48997a;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_refresh_12dp);
                in.swiggy.android.feature.home.bookinghud.f.f48997a = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, null, IconColor.SPECIAL_PRIMARY, false, i0Var, 3120, 20);
            com.facebook.internal.x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BLACK, TextColor.SPECIAL_PRIMARY, null, 0, null, 0, false, null, false, null, null, null, i0Var, (i4 & 14) | 432, 0, 8184);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.h(str, function0, i2, 0);
        }
    }

    public static final void u(in.swiggy.android.composer.feature.deliveryInstructions.data.a aVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-913787387);
        int i3 = 16;
        int i4 = (i0Var.g(aVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new com.mixpanel.android.sessionreplay.models.a(22);
                i0Var.t0(objU);
            }
            qVar2 = qVar;
            androidx.compose.animation.o.d(true, qVar2, androidx.compose.animation.c0.q((Function1) objU), null, null, androidx.compose.runtime.internal.g.d(-1229394387, new androidx.compose.foundation.gestures.v(aVar, i3), i0Var), i0Var, (i4 & 112) | 196998, 24);
        } else {
            qVar2 = qVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(aVar, qVar2, i2, 9);
        }
    }

    public static final void v(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1836889479);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            List listJ = a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4293454056L)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4294309365L)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4293454056L)));
            androidx.compose.animation.core.h0 h0VarB = u1.b(u1.h("shimmerTransition", i0Var, 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1000.0f, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1200, 0, androidx.compose.animation.core.a0.f2462a, 2), RepeatMode.Restart), "shimmerTransition", i0Var, 29112, 0);
            m0 m0Var = new m0(0, (((long) Float.floatToRawIntBits(10.0f)) << 32) | (((long) Float.floatToRawIntBits(10.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue())) & 4294967295L), null, listJ);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            q qVarO2 = androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.l(nVar, 10.0f, i0Var, nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, 5);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6887j, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD2, function5, 1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(6.0f, true, new c0(false)), eVar, i0Var, 6);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, r1VarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            androidx.compose.foundation.layout.r.a(p.c(androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar, 0.85f), 63.0f), androidx.compose.foundation.shape.g.b(8.0f)), m0Var, null, 6), i0Var, 0);
            i0Var.s(true);
            androidx.compose.foundation.layout.r.a(p.c(androidx.compose.ui.draw.n.a(n2.g(n2.s(nVar, 44.0f), 32.0f), androidx.compose.foundation.shape.g.b(8.0f)), m0Var, null, 6), i0Var, 0);
            com.swiggy.assure.v1.x0.u(i0Var, true, nVar, 16.0f, i0Var);
            androidx.compose.foundation.layout.r.a(p.c(n2.e(n2.g(nVar, 1.0f), 1.0f), m0Var, null, 6), i0Var, 0);
            q qVarL = com.swiggy.gandalf.widgets.v2.h.l(nVar, 16.0f, i0Var, nVar, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(6.0f, true, new c0(false)), eVar, i0Var, 6);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarL);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA3, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            d(m0Var, i0Var, 0);
            n1.a(i0Var, n2.g(nVar, 92.0f));
            androidx.compose.foundation.layout.r.a(p.c(androidx.compose.ui.draw.n.a(n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1.0f), 14.0f), androidx.compose.foundation.shape.g.b(8.0f)), m0Var, null, 6), i0Var, 0);
            com.swiggy.assure.v1.x0.u(i0Var, true, nVar, 48.0f, i0Var);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dosplitbill.presentation.ui.c(i2, 4);
        }
    }

    public static String w(BufferedInputStream bufferedInputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(bufferedInputStream));
        StringBuilder sb = new StringBuilder();
        com.facebook.appevents.cloudbridge.c.o(bufferedReader, new com.payu.crashlogger.network.a(sb));
        return sb.toString();
    }

    public static String x(String str) {
        try {
            SecretKey secretKeyC = C();
            if (secretKeyC == null) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(x.t(str, "\n", "", false), 0);
            bArrDecode.getClass();
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(2, secretKeyC, new IvParameterSpec(kotlin.collections.u.j(0, bArrDecode, cipher.getBlockSize())));
            byte[] bArrDoFinal = cipher.doFinal(kotlin.collections.u.j(cipher.getBlockSize(), bArrDecode, bArrDecode.length));
            bArrDoFinal.getClass();
            return new String(bArrDoFinal, Charsets.UTF_8);
        } catch (Exception e2) {
            LogInstrumentation.d(d.class.getSimpleName(), Intrinsics.i(e2.getLocalizedMessage(), "decrypt:Exception"));
            return null;
        }
    }

    public static SecretKey y() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(CLConstants.AES_KEY_VAULT_KEY, "AndroidKeyStore");
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("PayUKeyAlias", 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").build();
            keyGenParameterSpecBuild.getClass();
            keyGenerator.init(keyGenParameterSpecBuild);
            return keyGenerator.generateKey();
        } catch (Exception e2) {
            LogInstrumentation.d(d.class.getSimpleName(), Intrinsics.i(e2.getLocalizedMessage(), "createKey:Exception"));
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:114:0x0169 A[EDGE_INSN: B:114:0x0169->B:71:0x0169 BREAK  A[LOOP:2: B:60:0x0144->B:69:0x0164], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf A[Catch: all -> 0x0136, Exception -> 0x0139, TRY_ENTER, TryCatch #7 {Exception -> 0x0139, all -> 0x0136, blocks: (B:44:0x00cf, B:46:0x00dc, B:57:0x013b, B:62:0x0148, B:65:0x014f, B:67:0x015b), top: B:110:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc A[Catch: all -> 0x0136, Exception -> 0x0139, TRY_LEAVE, TryCatch #7 {Exception -> 0x0139, all -> 0x0136, blocks: (B:44:0x00cf, B:46:0x00dc, B:57:0x013b, B:62:0x0148, B:65:0x014f, B:67:0x015b), top: B:110:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:57:0x013b A[Catch: all -> 0x0136, Exception -> 0x0139, TRY_ENTER, TryCatch #7 {Exception -> 0x0139, all -> 0x0136, blocks: (B:44:0x00cf, B:46:0x00dc, B:57:0x013b, B:62:0x0148, B:65:0x014f, B:67:0x015b), top: B:110:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0141  */
    /* JADX WARN: Code duplicated, block: B:62:0x0148 A[Catch: all -> 0x0136, Exception -> 0x0139, TryCatch #7 {Exception -> 0x0139, all -> 0x0136, blocks: (B:44:0x00cf, B:46:0x00dc, B:57:0x013b, B:62:0x0148, B:65:0x014f, B:67:0x015b), top: B:110:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    /* JADX WARN: Code duplicated, block: B:67:0x015b A[Catch: all -> 0x0136, Exception -> 0x0139, TRY_LEAVE, TryCatch #7 {Exception -> 0x0139, all -> 0x0136, blocks: (B:44:0x00cf, B:46:0x00dc, B:57:0x013b, B:62:0x0148, B:65:0x014f, B:67:0x015b), top: B:110:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0167 A[LOOP:3: B:65:0x014f->B:70:0x0167, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x016b  */
    /* JADX WARN: Code duplicated, block: B:98:0x01bf  */
    /* JADX WARN: Multi-variable type inference failed */
    public static JSONObject z(String str, String str2, JSONObject jSONObject) throws Throwable {
        OutputStream outputStream;
        int iMin;
        BufferedInputStream bufferedInputStream;
        int iMin2;
        int i2;
        int i3;
        int iMin3;
        JSONObject jSONObject2 = new JSONObject();
        String string = JSONObjectInstrumentation.toString(jSONObject);
        int i4 = 0;
        AssetFileDescriptor.AutoCloseInputStream autoCloseInputStream = 0;
        BufferedInputStream bufferedInputStream2 = null;
        BufferedInputStream bufferedInputStream3 = null;
        try {
            try {
                URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(new URL(str).openConnection());
                if (uRLConnectionOpenConnection == null) {
                    throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                }
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_POST);
                httpsURLConnection.setRequestProperty(com.newrelic.agent.android.util.Constants.Network.CONTENT_TYPE_HEADER, "application/x-www-form-urlencoded");
                httpsURLConnection.setRequestProperty("X-Sentry-Auth", "Sentry sentry_version=7,sentry_client=com.payu.crashlogger/1.1.14,sentry_key=" + str2);
                if (string != null) {
                    httpsURLConnection.setRequestProperty(com.newrelic.agent.android.util.Constants.Network.CONTENT_LENGTH_HEADER, String.valueOf(string.length()));
                }
                if (string != null) {
                    byte[] bytes = string.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    outputStream = httpsURLConnection.getOutputStream();
                    try {
                        outputStream.write(bytes);
                    } catch (Exception e2) {
                        e = e2;
                        String str3 = "Ex " + e.getMessage();
                        if (str3.length() != 0) {
                            int length = str3.length();
                            int i5 = 0;
                            while (i5 < length) {
                                int iQ = StringsKt.Q(str3, '\n', i5, 4);
                                if (iQ == -1) {
                                    iQ = length;
                                }
                                while (true) {
                                    iMin = Math.min(iQ, i5 + 4000);
                                    if (Log.isLoggable("PAYU", 2)) {
                                        LogInstrumentation.v("PAYU", str3.substring(i5, iMin));
                                    }
                                    if (iMin >= iQ) {
                                        break;
                                    }
                                    i5 = iMin;
                                }
                                i5 = iMin + 1;
                            }
                        }
                        httpsURLConnection = null;
                        if (outputStream != null) {
                        }
                        if (httpsURLConnection != null) {
                            i2 = 0;
                            while (true) {
                                if (i2 < 9) {
                                    break;
                                }
                                int iQ2 = StringsKt.Q("Http null", '\n', i2, 4);
                                i3 = iQ2 != -1 ? iQ2 : 9;
                                while (true) {
                                    iMin3 = Math.min(i3, i2 + 4000);
                                    if (Log.isLoggable("PAYU", 2)) {
                                        LogInstrumentation.v("PAYU", "Http null".substring(i2, iMin3));
                                    }
                                    if (iMin3 >= i3) {
                                        break;
                                    }
                                    i2 = iMin3;
                                }
                                i2 = iMin3 + 1;
                            }
                        } else {
                            com.payu.crashlogger.e.m("Http Call to Server");
                            if (httpsURLConnection.getResponseCode() == 200) {
                                com.payu.crashlogger.e.m(LoggingConstants.LOGGING_ERROR_KEY);
                                return jSONObject;
                            }
                            bufferedInputStream = new BufferedInputStream(httpsURLConnection.getInputStream());
                            try {
                                String strW = w(bufferedInputStream);
                                JSONObject jSONObject3 = new JSONObject(strW);
                                com.payu.crashlogger.e.m("Data " + strW);
                                com.payu.crashlogger.e.m("response " + jSONObject3);
                                com.payu.crashlogger.e.m("Http Response " + httpsURLConnection.getResponseCode());
                                bufferedInputStream2 = bufferedInputStream;
                                jSONObject2 = jSONObject3;
                            } catch (Exception e3) {
                                e = e3;
                                try {
                                    String str4 = "Ex " + e.getMessage();
                                    if (str4.length() != 0) {
                                        int length2 = str4.length();
                                        while (i4 < length2) {
                                            int iQ3 = StringsKt.Q(str4, '\n', i4, 4);
                                            if (iQ3 == -1) {
                                                iQ3 = length2;
                                            }
                                            while (true) {
                                                iMin2 = Math.min(iQ3, i4 + 4000);
                                                if (Log.isLoggable("PAYU", 2)) {
                                                    LogInstrumentation.v("PAYU", str4.substring(i4, iMin2));
                                                }
                                                if (iMin2 >= iQ3) {
                                                    break;
                                                }
                                                i4 = iMin2;
                                            }
                                            i4 = iMin2 + 1;
                                        }
                                    }
                                    if (bufferedInputStream != null) {
                                        A(bufferedInputStream);
                                    }
                                    return null;
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedInputStream3 = bufferedInputStream;
                                    bufferedInputStream = bufferedInputStream3;
                                    if (bufferedInputStream != null) {
                                        A(bufferedInputStream);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (bufferedInputStream != null) {
                                    A(bufferedInputStream);
                                }
                                throw th;
                            }
                        }
                        if (bufferedInputStream2 != null) {
                            A(bufferedInputStream2);
                        }
                        return jSONObject2;
                    }
                } else {
                    outputStream = null;
                }
                if (outputStream != null) {
                    A(outputStream);
                }
                try {
                    if (httpsURLConnection != null) {
                        i2 = 0;
                        while (true) {
                            if (i2 < 9) {
                                break;
                                break;
                            }
                            int iQ4 = StringsKt.Q("Http null", '\n', i2, 4);
                            if (iQ4 != -1) {
                            }
                            while (true) {
                                iMin3 = Math.min(i3, i2 + 4000);
                                if (Log.isLoggable("PAYU", 2)) {
                                    LogInstrumentation.v("PAYU", "Http null".substring(i2, iMin3));
                                }
                                if (iMin3 >= i3) {
                                    break;
                                }
                                i2 = iMin3;
                            }
                            i2 = iMin3 + 1;
                        }
                    } else {
                        com.payu.crashlogger.e.m("Http Call to Server");
                        if (httpsURLConnection.getResponseCode() == 200) {
                            com.payu.crashlogger.e.m(LoggingConstants.LOGGING_ERROR_KEY);
                            return jSONObject;
                        }
                        bufferedInputStream = new BufferedInputStream(httpsURLConnection.getInputStream());
                        String strW2 = w(bufferedInputStream);
                        JSONObject jSONObject4 = new JSONObject(strW2);
                        com.payu.crashlogger.e.m("Data " + strW2);
                        com.payu.crashlogger.e.m("response " + jSONObject4);
                        com.payu.crashlogger.e.m("Http Response " + httpsURLConnection.getResponseCode());
                        bufferedInputStream2 = bufferedInputStream;
                        jSONObject2 = jSONObject4;
                    }
                    if (bufferedInputStream2 != null) {
                        A(bufferedInputStream2);
                    }
                    return jSONObject2;
                } catch (Exception e4) {
                    e = e4;
                    bufferedInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream = bufferedInputStream3;
                    if (bufferedInputStream != null) {
                        A(bufferedInputStream);
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                autoCloseInputStream = "Sentry sentry_version=7,sentry_client=com.payu.crashlogger/1.1.14,sentry_key=";
                if (autoCloseInputStream != 0) {
                    A(autoCloseInputStream);
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            outputStream = null;
        } catch (Throwable th5) {
            th = th5;
            if (autoCloseInputStream != 0) {
                A(autoCloseInputStream);
            }
            throw th;
        }
    }
}
