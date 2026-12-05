package coil3.network;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.LocaleList;
import android.text.Html;
import android.text.style.LocaleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.l0;
import androidx.appcompat.app.c0;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.j2;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.b1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.a0;
import androidx.compose.material.y2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.work.impl.model.p;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.internal.instrument.InstrumentData$Type;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.accounts.servicelines.o;
import in.swiggy.android.apputils.v;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.TrackableObservableBoolean;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.eh;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.d0;
import in.swiggy.android.dls.compose.superbutton.f0;
import in.swiggy.android.dls.compose.superbutton.g0;
import in.swiggy.android.dls.compose.superbutton.h0;
import in.swiggy.android.dls.compose.superbutton.r;
import in.swiggy.android.dls.compose.superbutton.u;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.systemcheck.ui.SystemCheckFragment;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DisplayType;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import in.swiggy.android.tejas.feature.search.request.srp.SrpGuidedFacetRequest;
import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.compose.kit.a2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.n1;
import in.swiggy.dls.componentkit.orderitemcard.models.h;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.CombinedInventoryDisplayType;
import java.io.File;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;
import kotlinx.coroutines.internal.ExceptionSuccessfullyProcessed;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.android.tejas.f f13721a;

    public static final TextColor A(y yVar, androidx.compose.runtime.m mVar) {
        TextColor textColor;
        i0 i0Var = (i0) mVar;
        i0Var.j0(1860093718);
        in.swiggy.android.dls.compose.superbutton.f fVar = yVar.f44522d;
        in.swiggy.android.foodcartcommons.services.c cVar = yVar.b;
        if (fVar instanceof in.swiggy.android.dls.compose.superbutton.d) {
            TextColor textColor2 = TextColor.TEXT_COLOR_DISABLED;
            i0Var.s(false);
            return textColor2;
        }
        if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.k.b)) {
            textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
        } else if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.l.b)) {
            textColor = TextColor.COLOR_PRIMARY;
        } else if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.j.b)) {
            textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
        } else {
            if (!(cVar instanceof in.swiggy.android.dls.compose.superbutton.m)) {
                p.j();
                return null;
            }
            textColor = ((in.swiggy.android.dls.compose.superbutton.m) cVar).b instanceof h0 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        i0Var.s(false);
        return textColor;
    }

    public static final void B(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.getClass();
        Object tag = lottieAnimationView.getTag(v.wishlist_callback_key);
        androidx.databinding.m mVar = tag instanceof androidx.databinding.m ? (androidx.databinding.m) tag : null;
        Object tag2 = lottieAnimationView.getTag(v.wishlist_state_update_key);
        ObservableBoolean observableBoolean = tag2 instanceof ObservableBoolean ? (ObservableBoolean) tag2 : null;
        Object tag3 = lottieAnimationView.getTag(v.wishlist_helper_key);
        in.swiggy.dls.im.componentkit.utils.c cVar = tag3 instanceof in.swiggy.dls.im.componentkit.utils.c ? (in.swiggy.dls.im.componentkit.utils.c) tag3 : null;
        com.facebook.appevents.j.N(observableBoolean, mVar, new in.swiggy.android.accounts.components.ui.header.f(12));
        if (cVar != null) {
            cVar.b();
        }
        lottieAnimationView.setTag(v.wishlist_callback_key, null);
        lottieAnimationView.setTag(v.wishlist_state_update_key, null);
        lottieAnimationView.setTag(v.wishlist_helper_key, null);
    }

    public static final void C(a2 a2Var, in.swiggy.android.compose.navigation.e eVar, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.compose.search.navigation.m mVar, SearchRoute searchRoute, boolean z) {
        String str;
        a2Var.getClass();
        eVar.getClass();
        kVar.getClass();
        if (a2Var instanceof n1) {
            if (searchRoute != null) {
                str = ((n1) a2Var).f69937a;
                String strA = in.swiggy.android.compose.search.navigation.m.a(str, searchRoute);
                if (strA != null) {
                    str = strA;
                }
            } else {
                str = ((n1) a2Var).f69937a;
            }
            eVar.a(new in.swiggy.android.compose.navigation.kit.a(str));
            return;
        }
        if ((a2Var instanceof h1) && z) {
            h1 h1Var = (h1) a2Var;
            if (((Boolean) h1Var.f69907h.invoke()).booleanValue()) {
                kVar.r(h1Var.f69901a, h1Var.b, h1Var.f69902c, h1Var.f69903d, h1Var.f69904e);
                Function0 function0 = h1Var.f69906g;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public static final void D(Throwable th, CoroutineContext coroutineContext) {
        Throwable runtimeException;
        Iterator it = kotlinx.coroutines.internal.d.f88103a.iterator();
        while (it.hasNext()) {
            try {
                ((b0) it.next()).I(th, coroutineContext);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    kotlin.e.a(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            kotlin.e.a(th, new DiagnosticCoroutineContextException(coroutineContext));
        } catch (Throwable unused2) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
        } catch (Throwable unused3) {
        }
    }

    public static final boolean E(List list) {
        if (list == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.i) {
                arrayList.add(obj);
            }
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.i iVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.i) CollectionsKt.firstOrNull(arrayList);
        return iVar != null && iVar.b();
    }

    public static void F(boolean z) {
        if (z) {
            return;
        }
        com.google.gson.internal.c.t("Must be true");
    }

    public static final com.facebook.internal.instrument.c G(File file) {
        InstrumentData$Type instrumentData$Type;
        file.getClass();
        com.facebook.internal.instrument.c cVar = new com.facebook.internal.instrument.c();
        String name = file.getName();
        name.getClass();
        cVar.f16288a = name;
        if (x.x(name, "crash_log_", false)) {
            instrumentData$Type = InstrumentData$Type.CrashReport;
        } else if (x.x(name, "shield_log_", false)) {
            instrumentData$Type = InstrumentData$Type.CrashShield;
        } else if (x.x(name, "thread_check_log_", false)) {
            instrumentData$Type = InstrumentData$Type.ThreadCheck;
        } else if (x.x(name, "analysis_log_", false)) {
            instrumentData$Type = InstrumentData$Type.Analysis;
        } else {
            instrumentData$Type = x.x(name, "anr_log_", false) ? InstrumentData$Type.AnrReport : InstrumentData$Type.Unknown;
        }
        cVar.b = instrumentData$Type;
        JSONObject jSONObjectL = coil3.svg.internal.a.L(name);
        if (jSONObjectL != null) {
            cVar.f16293g = Long.valueOf(jSONObjectL.optLong("timestamp", 0L));
            cVar.f16290d = jSONObjectL.optString("app_version", null);
            cVar.f16291e = jSONObjectL.optString(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, null);
            cVar.f16292f = jSONObjectL.optString("callstack", null);
            cVar.f16289c = jSONObjectL.optJSONArray("feature_names");
        }
        return cVar;
    }

    public static LocaleSpan H(androidx.compose.ui.text.intl.b bVar) {
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(bVar, 10));
        Iterator it = bVar.f8545a.iterator();
        while (it.hasNext()) {
            arrayList.add(((androidx.compose.ui.text.intl.a) it.next()).f8543a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public static void I(String str, boolean z) {
        try {
            NewRelic.recordCustomEvent("swiggy_generic_event", "empty_store_id_set_in_im_cart", p0.g(new Pair(LogCategory.CONTEXT, str), new Pair("is_im_cart_empty", Boolean.valueOf(z))));
        } catch (Throwable th) {
            w.l("StoreIdEmptyNrLogger", th);
        }
    }

    public static SystemCheckFragment J() {
        return new SystemCheckFragment();
    }

    public static void K(String str) {
        if (str == null || str.length() == 0) {
            com.google.gson.internal.c.t("String must not be empty");
        }
    }

    public static void L(String str, String str2) {
        if (str.length() != 0) {
            return;
        }
        com.google.gson.internal.c.t(str2);
    }

    public static void M(Object obj) {
        if (obj != null) {
            return;
        }
        com.google.gson.internal.c.t("Object must not be null");
    }

    public static final androidx.compose.runtime.h1 N(LiveData liveData, androidx.compose.runtime.m mVar) {
        return O(liveData, liveData.getValue(), mVar, 0);
    }

    public static final androidx.compose.runtime.h1 O(LiveData liveData, Object obj, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            if (liveData.isInitialized()) {
                obj = liveData.getValue();
            }
            objU = t.p(obj);
            i0Var.t0(objU);
        }
        androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
        boolean zI = i0Var.i(liveData) | i0Var.i(lifecycleOwner);
        Object objU2 = i0Var.U();
        if (zI || objU2 == w0Var) {
            objU2 = new androidx.compose.foundation.i(7, liveData, lifecycleOwner, h1Var);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.d(liveData, lifecycleOwner, (Function1) objU2, i0Var);
        return h1Var;
    }

    public static com.mixpanel.android.mpmetrics.v P(JSONObject jSONObject) throws JSONException {
        Object objR;
        if (jSONObject == null) {
            coil3.svg.internal.a.w("MixpanelAPI.JsonUtils", "Cannot parse null flag definition");
            throw new JSONException("Cannot parse null flag definition");
        }
        try {
            if (!jSONObject.has("variant_key") || jSONObject.isNull("variant_key")) {
                coil3.svg.internal.a.a0("MixpanelAPI.JsonUtils", "Flag definition missing required 'variant_key' field");
                throw new JSONException("Flag variant missing required 'variant_key' field");
            }
            jSONObject.getString("variant_key");
            if (jSONObject.has("variant_value")) {
                objR = R(jSONObject.get("variant_value"));
            } else {
                coil3.svg.internal.a.a0("MixpanelAPI.JsonUtils", "Flag definition missing 'variant_value'. Assuming null value.");
                objR = null;
            }
            if (jSONObject.has("experiment_id") && !jSONObject.isNull("experiment_id")) {
                jSONObject.getString("experiment_id");
            }
            if (jSONObject.has("is_experiment_active") && !jSONObject.isNull("is_experiment_active")) {
                jSONObject.getBoolean("is_experiment_active");
            }
            if (jSONObject.has("is_qa_tester") && !jSONObject.isNull("is_qa_tester")) {
                jSONObject.getBoolean("is_qa_tester");
            }
            return new com.mixpanel.android.mpmetrics.v(objR);
        } catch (JSONException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.JsonUtils", "Error parsing flag variant", e2);
            throw e2;
        }
    }

    public static HashMap Q(JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            if (!jSONObject.has("flags") || jSONObject.isNull("flags")) {
                coil3.svg.internal.a.a0("MixpanelAPI.JsonUtils", "Flags response JSON does not contain 'flags' key or it's null.");
                return map;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("flags");
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    if (jSONObject2.isNull(next)) {
                        coil3.svg.internal.a.a0("MixpanelAPI.JsonUtils", "Flag definition is null for key: " + next);
                    } else {
                        map.put(next, P(jSONObject2.getJSONObject(next)));
                    }
                } catch (JSONException e2) {
                    coil3.svg.internal.a.x("MixpanelAPI.JsonUtils", "Error parsing individual flag definition for key: " + next, e2);
                }
            }
            return map;
        } catch (JSONException e3) {
            coil3.svg.internal.a.x("MixpanelAPI.JsonUtils", "Error parsing outer 'flags' object in response", e3);
        }
    }

    public static Object R(Object obj) throws JSONException {
        if (obj == null || obj == JSONObject.NULL) {
            return null;
        }
        if ((obj instanceof Boolean) || (obj instanceof String) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Number)) {
            return obj;
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, R(jSONObject.get(next)));
            }
            return map;
        }
        if (!(obj instanceof JSONArray)) {
            coil3.svg.internal.a.a0("MixpanelAPI.JsonUtils", "Could not parse JSON value of type: ".concat(obj.getClass().getSimpleName()));
            throw new JSONException("Unsupported JSON type encountered: ".concat(obj.getClass().getSimpleName()));
        }
        JSONArray jSONArray = (JSONArray) obj;
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            arrayList.add(R(jSONArray.get(i2)));
        }
        return arrayList;
    }

    public static final void S(HashMap map, Function1 function1) {
        int i2;
        map.getClass();
        HashMap map2 = new HashMap(999);
        Iterator it = map.keySet().iterator();
        loop0: while (true) {
            i2 = 0;
            do {
                if (!it.hasNext()) {
                    break loop0;
                }
                Object next = it.next();
                next.getClass();
                map2.put(next, map.get(next));
                i2++;
            } while (i2 != 999);
            function1.invoke(map2);
            map2.clear();
        }
        if (i2 > 0) {
            function1.invoke(map2);
        }
    }

    public static final boolean T(in.swiggy.android.tejas.feature.listing.l lVar, boolean z, boolean z2) {
        List listF;
        lVar.getClass();
        return (z2 || !lVar.e() || (listF = lVar.f()) == null || listF.isEmpty()) ? z : E(lVar.f());
    }

    public static final void U(View view, ComponentActivity componentActivity) {
        view.getClass();
        view.setTag(l0.report_drawn, componentActivity);
    }

    public static final void V(ContextualTriggerView contextualTriggerView, in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a aVar, String str) {
        contextualTriggerView.getClass();
        if (str == null || aVar == null) {
            return;
        }
        contextualTriggerView.setScreenName(str);
        contextualTriggerView.setAnalyticsHandler(aVar);
    }

    public static final void W(ContextualTriggerView contextualTriggerView, Function0 function0) {
        contextualTriggerView.getClass();
        if (function0 == null) {
            return;
        }
        contextualTriggerView.setDismissingListener(function0);
    }

    public static final void X(ContextualTriggerView contextualTriggerView, in.swiggy.android.analytics.interfaces.a aVar) {
        contextualTriggerView.getClass();
        if (aVar == null) {
            return;
        }
        contextualTriggerView.setSwiggyEventHandler(aVar);
    }

    public static final void Y(DlsTextView dlsTextView, String str) {
        dlsTextView.getClass();
        str.getClass();
        dlsTextView.setText(Html.fromHtml(str));
    }

    public static final void Z(LottieAnimationView lottieAnimationView, in.swiggy.dls.im.componentkit.models.k kVar, TrackableObservableBoolean trackableObservableBoolean) {
        lottieAnimationView.getClass();
        if (kVar != null) {
            in.swiggy.android.dls.c cVar = kVar.f84234a;
            if (trackableObservableBoolean == null) {
                return;
            }
            if (!kVar.b) {
                lottieAnimationView.setVisibility(8);
                return;
            }
            B(lottieAnimationView);
            int i2 = 0;
            in.swiggy.dls.im.componentkit.utils.c cVar2 = new in.swiggy.dls.im.componentkit.utils.c(lottieAnimationView, false, 4);
            cVar2.e(-1.0f, cVar);
            cVar2.d(cVar, trackableObservableBoolean.b);
            io.reactivex.disposables.b bVarA = in.swiggy.android.commons.utils.p.a(trackableObservableBoolean, new in.swiggy.android.adapters.a(cVar2, kVar, i2));
            if (lottieAnimationView.isAttachedToWindow()) {
                lottieAnimationView.addOnAttachStateChangeListener(new in.swiggy.android.adapters.b(lottieAnimationView, lottieAnimationView, bVarA, i2));
            } else {
                B(lottieAnimationView);
                bVarA.dispose();
                lottieAnimationView.k();
                lottieAnimationView.f();
            }
            lottieAnimationView.setTag(v.wishlist_callback_key, bVarA);
            lottieAnimationView.setTag(v.wishlist_state_update_key, trackableObservableBoolean);
            lottieAnimationView.setTag(v.wishlist_helper_key, cVar2);
        }
    }

    public static final void a(y yVar, q qVar, boolean z, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        yVar.getClass();
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(123914805);
        int i3 = (i0Var.g(yVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16) | (i0Var.h(z) ? 256 : 128);
        if ((i3 & 1171) == 1170 && i0Var.I()) {
            i0Var.c0();
        } else {
            b(yVar, n2.z(qVar, null, 3), z, fVar, i0Var, i3 & 8078);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d0(yVar, qVar, z, fVar, i2, 0);
        }
    }

    public static final void a0(ContextualTriggerView contextualTriggerView, Function0 function0) {
        contextualTriggerView.getClass();
        if (function0 == null) {
            return;
        }
        contextualTriggerView.setOnTriggerClickedListener(new in.swiggy.android.composer.feature.settings.ui.e(3, function0));
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:107:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:72:0x0105  */
    /* JADX WARN: Code duplicated, block: B:73:0x0108  */
    /* JADX WARN: Code duplicated, block: B:75:0x0110  */
    /* JADX WARN: Code duplicated, block: B:76:0x0113  */
    /* JADX WARN: Code duplicated, block: B:78:0x011b  */
    /* JADX WARN: Code duplicated, block: B:79:0x011e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0122  */
    /* JADX WARN: Code duplicated, block: B:83:0x012a  */
    /* JADX WARN: Code duplicated, block: B:84:0x012d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0145  */
    /* JADX WARN: Code duplicated, block: B:93:0x0162  */
    /* JADX WARN: Code duplicated, block: B:94:0x0172  */
    /* JADX WARN: Code duplicated, block: B:96:0x017a  */
    /* JADX WARN: Code duplicated, block: B:97:0x018a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0192  */
    public static final void b(y yVar, q qVar, boolean z, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.dls.cardcontainer.p kVar;
        boolean z2;
        boolean z3;
        in.swiggy.android.dls.cardcontainer.j jVar;
        in.swiggy.android.foodcartcommons.services.c cVar;
        CardThemeColor cardThemeColor;
        boolean zE0;
        s sVar;
        float fJ;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-846525109);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(yVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(fVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 1171) == 1170 && i0Var.I()) {
            i0Var.c0();
        } else {
            j0 j0Var = (j0) i0Var.k(k0.f44780a);
            in.swiggy.android.dls.compose.superbutton.f fVar2 = yVar.f44522d;
            boolean zE1 = com.google.android.gms.dynamite.f.e0(i0Var);
            i0Var.j0(369937283);
            z2 z2Var = in.swiggy.android.dls.compose.theme.v.b;
            boolean zBooleanValue = ((Boolean) i0Var.k(z2Var)).booleanValue();
            i0Var.s(false);
            in.swiggy.android.dls.compose.superbutton.d dVar = in.swiggy.android.dls.compose.superbutton.d.f44487a;
            if (zE1 || zBooleanValue) {
                kVar = Intrinsics.e(fVar2, dVar) ? new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.COLOR_BORDER_SECONDARY) : new in.swiggy.android.dls.cardcontainer.k(CardThemeColor.TEXT_COLOR_BUTTON_PRIMARY_SUB);
            } else {
                kVar = in.swiggy.android.dls.cardcontainer.l.b;
            }
            com.bumptech.glide.d dVar2 = yVar.f44529k;
            if (dVar2 == null) {
                dVar2 = new in.swiggy.android.dls.cardcontainer.d(j0Var.f44774d);
            }
            i0Var.j0(-1761793742);
            if (com.google.android.gms.dynamite.f.e0(i0Var)) {
                z2 = false;
            } else {
                i0Var.j0(369937283);
                boolean zBooleanValue2 = ((Boolean) i0Var.k(z2Var)).booleanValue();
                z2 = false;
                i0Var.s(false);
                if (!zBooleanValue2) {
                    z3 = false;
                }
                i0Var.s(z2);
                jVar = in.swiggy.android.dls.cardcontainer.h.f44054a;
                if (!z3) {
                    if (!z3) {
                        p.j();
                        return;
                    } else if (yVar.f44525g == ButtonElevationConfig.ON && !Intrinsics.e(fVar2, dVar)) {
                        jVar = in.swiggy.android.dls.cardcontainer.i.f44055a;
                    }
                }
                if (fVar2 instanceof in.swiggy.android.dls.compose.superbutton.d) {
                    cardThemeColor = CardThemeColor.COLOR_BACKGROUND_BUTTON_DISABLED;
                } else {
                    cVar = yVar.b;
                    if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.k.b)) {
                        cardThemeColor = CardThemeColor.COLOR_BACKGROUND_BUTTON_PRIMARY;
                    } else if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.j.b)) {
                        cardThemeColor = CardThemeColor.COLOR_POSITIVE;
                    } else if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.l.b)) {
                        cardThemeColor = CardThemeColor.COLOR_BACKGROUND_BUTTON_SECONDARY;
                    } else if (cVar instanceof in.swiggy.android.dls.compose.superbutton.m) {
                        p.j();
                        return;
                    } else if (((in.swiggy.android.dls.compose.superbutton.m) cVar).b instanceof h0) {
                        cardThemeColor = CardThemeColor.COLOR_BACKGROUND_BUTTON_TERTIARY;
                    } else {
                        cardThemeColor = CardThemeColor.COLOR_BACKGROUND_BUTTON_TERTIARY_LOW;
                    }
                }
                CardThemeColor cardThemeColor2 = cardThemeColor;
                i0Var.j0(-1761777912);
                if (!Intrinsics.e(fVar2, dVar) || z) {
                    zE0 = false;
                } else {
                    zE0 = com.google.android.gms.dynamite.f.e0(i0Var);
                }
                i0Var.s(false);
                in.swiggy.android.dls.cardcontainer.a aVar = new in.swiggy.android.dls.cardcontainer.a(kVar, dVar2, jVar, cardThemeColor2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, zE0, 16);
                sVar = yVar.f44521c;
                i0Var.j0(-1872349554);
                if (Intrinsics.e(sVar, in.swiggy.android.dls.compose.superbutton.c.f44481c)) {
                    i0Var.j0(263379496);
                    fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.normal_button_height_small);
                    i0Var.s(false);
                } else if (Intrinsics.e(sVar, in.swiggy.android.dls.compose.superbutton.b.f44479c)) {
                    i0Var.j0(263382249);
                    fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.normal_button_height_medium);
                    i0Var.s(false);
                } else {
                    if (Intrinsics.e(sVar, in.swiggy.android.dls.compose.superbutton.a.f44472c)) {
                        throw defpackage.w.y(263378370, i0Var, false);
                    }
                    i0Var.j0(263385000);
                    fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.normal_button_height_large);
                    i0Var.s(false);
                }
                i0Var.s(false);
                com.facebook.appevents.c.a(aVar, n2.g(qVar, fJ), fVar, i0Var, (i3 >> 3) & 896);
            }
            z3 = true;
            i0Var.s(z2);
            jVar = in.swiggy.android.dls.cardcontainer.h.f44054a;
            if (!z3) {
                if (!z3) {
                    p.j();
                    return;
                } else if (yVar.f44525g == ButtonElevationConfig.ON) {
                    jVar = in.swiggy.android.dls.cardcontainer.i.f44055a;
                }
            }
            if (fVar2 instanceof in.swiggy.android.dls.compose.superbutton.d) {
                cardThemeColor = CardThemeColor.COLOR_BACKGROUND_BUTTON_DISABLED;
            } else {
                cVar = yVar.b;
                if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.k.b)) {
                    cardThemeColor = CardThemeColor.COLOR_BACKGROUND_BUTTON_PRIMARY;
                } else if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.j.b)) {
                    cardThemeColor = CardThemeColor.COLOR_POSITIVE;
                } else if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.l.b)) {
                    cardThemeColor = CardThemeColor.COLOR_BACKGROUND_BUTTON_SECONDARY;
                } else if (cVar instanceof in.swiggy.android.dls.compose.superbutton.m) {
                    p.j();
                    return;
                } else if (((in.swiggy.android.dls.compose.superbutton.m) cVar).b instanceof h0) {
                    cardThemeColor = CardThemeColor.COLOR_BACKGROUND_BUTTON_TERTIARY;
                } else {
                    cardThemeColor = CardThemeColor.COLOR_BACKGROUND_BUTTON_TERTIARY_LOW;
                }
            }
            CardThemeColor cardThemeColor3 = cardThemeColor;
            i0Var.j0(-1761777912);
            if (Intrinsics.e(fVar2, dVar)) {
                zE0 = false;
            } else {
                zE0 = false;
            }
            i0Var.s(false);
            in.swiggy.android.dls.cardcontainer.a aVar2 = new in.swiggy.android.dls.cardcontainer.a(kVar, dVar2, jVar, cardThemeColor3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, zE0, 16);
            sVar = yVar.f44521c;
            i0Var.j0(-1872349554);
            if (Intrinsics.e(sVar, in.swiggy.android.dls.compose.superbutton.c.f44481c)) {
                i0Var.j0(263379496);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.normal_button_height_small);
                i0Var.s(false);
            } else if (Intrinsics.e(sVar, in.swiggy.android.dls.compose.superbutton.b.f44479c)) {
                i0Var.j0(263382249);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.normal_button_height_medium);
                i0Var.s(false);
            } else {
                if (Intrinsics.e(sVar, in.swiggy.android.dls.compose.superbutton.a.f44472c)) {
                    throw defpackage.w.y(263378370, i0Var, false);
                }
                i0Var.j0(263385000);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.normal_button_height_large);
                i0Var.s(false);
            }
            i0Var.s(false);
            com.facebook.appevents.c.a(aVar2, n2.g(qVar, fJ), fVar, i0Var, (i3 >> 3) & 896);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a0(yVar, qVar, z, fVar, i2);
        }
    }

    public static final void b0(TextView textView, String str) {
        CharSequence text;
        textView.getClass();
        if (str == null || Intrinsics.e(textView.getText(), str) || (text = textView.getText()) == null || text.length() == 0) {
            textView.setText(str);
        } else {
            textView.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(250L).withEndAction(new in.swiggy.android.commonsui.bindingadapters.b(11, textView, new in.swiggy.android.composer.feature.referral.ui.t(textView, str, new o(12), false, 24)));
        }
    }

    public static final void c(y yVar, String str, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        androidx.compose.foundation.layout.g gVar;
        y yVar2;
        boolean z;
        yVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1819902537);
        int i5 = i2 | (i0Var.g(yVar) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i5 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 = i5 | 384;
        } else {
            i4 = i5 | (i0Var.g(null) ? 256 : 128);
        }
        if ((i4 & 147) == 146 && i0Var.I()) {
            i0Var.c0();
            yVar2 = yVar;
        } else {
            in.swiggy.android.instamart_widgets.di.a aVar = yVar.f44524f;
            in.swiggy.android.dls.compose.superbutton.x xVar = yVar.f44523e;
            boolean z2 = ((aVar instanceof r) || (xVar instanceof in.swiggy.android.dls.compose.superbutton.v)) ? false : true;
            boolean z3 = z2 && (aVar instanceof in.swiggy.android.dls.compose.superbutton.s);
            if (z2) {
                gVar = z3 ? androidx.compose.foundation.layout.k.f3591g : androidx.compose.foundation.layout.k.f3586a;
            } else {
                gVar = androidx.compose.foundation.layout.k.f3589e;
            }
            boolean z4 = yVar.f44520a instanceof in.swiggy.android.dls.compose.superbutton.n;
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarO = androidx.compose.foundation.layout.k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            q qVarA = androidx.compose.ui.j.a(nVar, t1.a(), new androidx.compose.foundation.text.contextmenu.internal.n(yVar, 6));
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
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
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            boolean z5 = z2;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                defpackage.w.A(iHashCode, i0Var, iHashCode, function4);
            }
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            q qVarThen = !z4 ? qVarO.then(n2.f3607c) : n2.c(qVarO, 1.0f);
            i2 i2VarA = g2.a(gVar, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarThen);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode2))) {
                defpackage.w.A(iHashCode2, i0Var, iHashCode2, function4);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            int i6 = i4 & 14;
            g(yVar, i0Var, i6);
            i(yVar, str, null, z5, i0Var, i4 & 1022);
            yVar2 = yVar;
            o(yVar2, i0Var, i6);
            i0Var.s(true);
            i0Var.j0(1385136298);
            if (xVar instanceof u) {
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
                q qVarB = wVar.b(nVar);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar2, false);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarB);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode3))) {
                    defpackage.w.A(iHashCode3, i0Var, iHashCode3, function4);
                }
                androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
                u uVar = (u) xVar;
                in.swiggy.android.dls.compose.utils.h.a((int) uVar.f44517a, wVar.a(com.facebook.appevents.codeless.i.L(androidx.compose.foundation.p.n(n2.e(nVar, 1.0f), false, 2), 1.0f), androidx.compose.ui.b.f6884g), z(yVar2, i0Var), y(yVar2, i0Var), uVar.b, i0Var, 6);
                i0Var = i0Var;
                z = true;
                i0Var.s(true);
            } else {
                z = true;
            }
            i0Var.s(false);
            i0Var.s(z);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f0(i2, i3, 0, yVar2, str);
        }
    }

    public static void c0(androidx.compose.ui.text.platform.f fVar, androidx.compose.ui.text.intl.b bVar) {
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(bVar, 10));
        Iterator it = bVar.f8545a.iterator();
        while (it.hasNext()) {
            arrayList.add(((androidx.compose.ui.text.intl.a) it.next()).f8543a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        fVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public static final void d(in.swiggy.grouporder.states.b bVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z2;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Function1 function1;
        Function0 function0;
        Function2 function5;
        boolean z3;
        boolean z4;
        bVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-239648515);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function6 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            Function2 function7 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function8);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function9 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function9);
            Function1 function10 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function11);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarN = androidx.compose.foundation.layout.k.n(nVar, 20.0f, 24.0f, 20.0f, 32.0f);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            androidx.compose.ui.n nVar2 = nVar;
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function7);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function8);
            androidx.activity.a.u(iHashCode2, i0Var, function9, i0Var, function10);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function11);
            int i4 = in.swiggy.grouporder.screens.a.f84538a[bVar.f84548g.ordinal()];
            if (i4 == 1) {
                z2 = false;
                i0Var.j0(2018760361);
                q qVarG = n2.g(n2.e(nVar2, 1.0f), 180.0f);
                function2 = function11;
                function3 = function8;
                nVar2 = nVar2;
                function4 = function9;
                function1 = function10;
                function0 = function6;
                function5 = function7;
                androidx.compose.foundation.p.a(coil.compose.b.h(bVar.f84543a, i0Var, 0), null, qVarG, null, androidx.compose.ui.layout.o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25008, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(false);
            } else {
                if (i4 != 2) {
                    throw defpackage.w.y(-904712060, i0Var, false);
                }
                i0Var.j0(2019213302);
                in.swiggy.grouporder.states.t tVar = bVar.f84549h;
                if (tVar == null) {
                    i0Var.j0(2019213301);
                    z2 = false;
                } else {
                    z2 = false;
                    i0Var.j0(2019213302);
                    com.bumptech.glide.f.a(tVar, i0Var, 0);
                }
                i0Var.s(z2);
                i0Var.s(z2);
                function3 = function8;
                function1 = function10;
                function4 = function9;
                function0 = function6;
                function5 = function7;
                function2 = function11;
            }
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.n nVar3 = nVar2;
            com.facebook.internal.x.g(bVar.b, TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.facebook.internal.x.g(bVar.f84544c, TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var = i0Var;
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar3, 40.0f));
            androidx.camera.core.c.a(bVar.f84545d, bVar.f84546e, null, i0Var, 0);
            i0Var.s(true);
            if (z) {
                z3 = true;
                z4 = false;
                i0Var.j0(-1612145557);
            } else {
                i0Var.j0(-1608461176);
                q qVarE = n2.e(nVar3, 1.0f);
                com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                q qVarO = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.b, androidx.compose.ui.b.f6887j, i0Var, 6);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function5);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD3, function2);
                z4 = false;
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.b(0, i0Var, null, bVar.f84547f);
                z3 = true;
                i0Var.s(true);
            }
            i0Var.s(z4);
            i0Var.s(z3);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.screen.a0(i2, z, bVar, 5);
        }
    }

    public static final void d0(ContextualTriggerView contextualTriggerView, boolean z) {
        contextualTriggerView.getClass();
        if (z) {
            contextualTriggerView.d(true, false);
        }
    }

    public static final void e(y yVar, q qVar, boolean z, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        yVar.getClass();
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-356196011);
        int i3 = (i0Var.g(yVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16) | (i0Var.h(z) ? 256 : 128);
        if ((i3 & 1171) == 1170 && i0Var.I()) {
            i0Var.c0();
        } else {
            b(yVar, n2.e(qVar, 1.0f), z, fVar, i0Var, i3 & 8078);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d0(yVar, qVar, z, fVar, i2, 1);
        }
    }

    public static final Integer e0(String str) {
        String string = StringsKt.u0(str).toString();
        if (string != null) {
            if (!StringsKt.h0(string, '#')) {
                string = null;
            }
            if (string != null) {
                String strD = kotlin.text.b0.D(1, string);
                for (int i2 = 0; i2 < strD.length(); i2++) {
                    if (kotlin.text.a.a(strD.charAt(i2)) != null) {
                    }
                }
                int length = strD.length();
                if (length == 3) {
                    strD = "FF".concat(v(strD));
                } else if (length == 4) {
                    strD = v(strD);
                } else if (length == 6) {
                    strD = "FF".concat(strD);
                } else if (length == 8) {
                }
                Long lS0 = StringsKt.s0(16, strD);
                if (lS0 != null) {
                    return Integer.valueOf((int) lS0.longValue());
                }
            }
        }
        return null;
    }

    public static final void f(in.swiggy.android.widget.restaurant.highlights.compose.kit.d dVar, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        androidx.compose.ui.n nVar;
        boolean z2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(544988123);
        int i3 = i2 | (i0Var.g(dVar) ? 4 : 2);
        boolean z3 = false;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            z2 z2Var = i1.f8066h;
            androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var.k(z2Var);
            float f2 = dVar.b;
            float f3 = dVar.f77279c;
            int iS = dVar2.S(f2);
            int iS2 = ((androidx.compose.ui.unit.d) i0Var.k(z2Var)).S(f3);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            q qVarL = androidx.compose.foundation.layout.k.l(nVar2, 16.0f, 16.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            coil.request.i iVar = new coil.request.i(context);
            iVar.f13340c = in.swiggy.android.widget.compose.kit.r.a(iS, iS2, 240, BusinessLine.Dineout, dVar.f77278a, false, false, false, false);
            in.swiggy.android.utils.toolargetool.d.V(iVar, ImageBucket.MODERATE_HIGH);
            iVar.d(true);
            coil.compose.l.a(iVar.b(), null, n2.p(nVar2, dVar.b, f3), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
            androidx.compose.foundation.layout.n1.a(i0Var, n2.s(nVar2, 12.0f));
            androidx.compose.foundation.layout.a0 a0VarA = z.a(new androidx.compose.foundation.layout.h(2.0f, true, new c0(z3)), androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar2);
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
            if (dVar.f77283g) {
                i0Var.j0(1107392763);
                String str = dVar.f77280d;
                TextStyleV2 textStyleV2 = dVar.f77282f;
                if (textStyleV2 == null) {
                    textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
                }
                i0Var = i0Var;
                z = false;
                nVar = nVar2;
                com.facebook.internal.x.g(str, textStyleV2, dVar.f77281e, n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 120.0f, 1, nVar2), 1, null, 2, false, null, false, null, null, null, i0Var, 1600512, 0, 8096);
            } else {
                i0Var = i0Var;
                z = false;
                nVar = nVar2;
                i0Var.j0(1100592417);
            }
            i0Var.s(z);
            if (dVar.f77287k) {
                i0Var.j0(1107815665);
                String str2 = dVar.f77284h;
                TextStyleV2 textStyleV3 = dVar.f77286j;
                if (textStyleV3 == null) {
                    textStyleV3 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
                }
                z2 = true;
                com.facebook.internal.x.g(str2, textStyleV3, dVar.f77285i, n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 120.0f, 1, nVar), 2, null, 2, false, null, false, null, null, null, i0Var, 1600512, 0, 8096);
            } else {
                z2 = true;
                i0Var.j0(1100592417);
            }
            i0Var.s(z);
            i0Var.s(z2);
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.j0(dVar, i2, 22);
        }
    }

    public static final LinkedHashMap f0(Map map) {
        MultiLevelFacetType multiLevelFacetType;
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(map.size()));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            List<in.swiggy.android.compose.search.result.filters.a0> list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (in.swiggy.android.compose.search.result.filters.a0 a0Var : list) {
                String str = a0Var.f36666a;
                String str2 = a0Var.b;
                String str3 = a0Var.f36667c;
                String str4 = a0Var.f36668d;
                String str5 = a0Var.f36669e;
                boolean z = a0Var.f36670f;
                boolean z2 = a0Var.f36671g;
                int i2 = in.swiggy.android.commonapp.search.compose.result.o0.f31601a[a0Var.f36672h.ordinal()];
                if (i2 == 1) {
                    multiLevelFacetType = MultiLevelFacetType.FACET_TYPE_FIXED;
                } else {
                    if (i2 != 2) {
                        p.j();
                        return null;
                    }
                    multiLevelFacetType = MultiLevelFacetType.FACET_TYPE_QUICK;
                }
                arrayList.add(new Facet(str, str2, str3, str4, str5, z, z2, multiLevelFacetType, a0Var.f36673i, a0Var.f36674j, a0Var.f36675k));
                it = it;
            }
            linkedHashMap.put(key, arrayList);
        }
        return linkedHashMap;
    }

    public static final void g(y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1358359522);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(yVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i5 = 3;
        if ((i3 & 3) == 2 && i0Var.I()) {
            i0Var.c0();
        } else {
            if (yVar.f44523e instanceof in.swiggy.android.dls.compose.superbutton.v) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new g0(yVar, i2, i4);
                    return;
                }
                return;
            }
            in.swiggy.android.instamart_widgets.di.a aVar = yVar.f44524f;
            if (aVar instanceof in.swiggy.android.dls.compose.superbutton.q) {
                in.swiggy.android.dls.compose.superbutton.t tVar = ((in.swiggy.android.dls.compose.superbutton.q) aVar).b;
                i0Var.j0(-286549076);
                in.swiggy.android.dls.icon.compose.b bVar = tVar.f44515a;
                String str = tVar.f44516c;
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, str, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), tVar.b, false, i0Var, 0, 16);
                i0Var.s(false);
            }
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new g0(yVar, i2, i5);
        }
    }

    public static final in.swiggy.android.tejas.feature.search.request.srp.g g0(in.swiggy.android.compose.search.result.b0 b0Var) {
        b0Var.getClass();
        String str = b0Var.f36559a;
        Map map = b0Var.t;
        String str2 = b0Var.b;
        in.swiggy.android.compose.search.contract.n nVar = b0Var.f36560c;
        double d2 = nVar.f36073a;
        double d3 = nVar.b;
        String str3 = b0Var.f36561d;
        String str4 = b0Var.f36562e;
        String str5 = b0Var.f36563f;
        String str6 = b0Var.f36564g;
        boolean z = b0Var.f36565h;
        String str7 = b0Var.f36566i;
        String str8 = b0Var.o;
        String str9 = b0Var.p;
        String str10 = b0Var.q;
        boolean z2 = b0Var.f36567j;
        List list = b0Var.f36568k;
        List list2 = b0Var.f36569l;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        for (Iterator it = list2.iterator(); it.hasNext(); it = it) {
            in.swiggy.android.compose.search.result.z zVar = (in.swiggy.android.compose.search.result.z) it.next();
            arrayList.add(new MarketPlace(zVar.f37215a, zVar.b));
        }
        List list3 = b0Var.f36570m;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list3, 10));
        for (Iterator it2 = list3.iterator(); it2.hasNext(); it2 = it2) {
            in.swiggy.android.compose.search.result.z zVar2 = (in.swiggy.android.compose.search.result.z) it2.next();
            arrayList2.add(new MarketPlace(zVar2.f37215a, zVar2.b));
        }
        String str11 = b0Var.n;
        Map map2 = b0Var.r;
        String str12 = b0Var.s;
        LinkedHashMap linkedHashMap = null;
        LinkedHashMap linkedHashMapF0 = map != null ? f0(map) : null;
        Map map3 = b0Var.u;
        LinkedHashMap linkedHashMapF1 = map3 != null ? f0(map3) : null;
        String str13 = b0Var.v;
        boolean z3 = b0Var.x;
        boolean z4 = b0Var.C;
        Map map4 = b0Var.D;
        if (map4 != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(map4.size()));
            Iterator it3 = map4.entrySet().iterator();
            while (it3.hasNext()) {
                Map.Entry entry = (Map.Entry) it3.next();
                Iterator it4 = it3;
                Object key = entry.getKey();
                ArrayList arrayList3 = arrayList2;
                List list4 = (List) entry.getValue();
                String str14 = str12;
                double d4 = d3;
                ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(list4, 10));
                Iterator it5 = list4.iterator();
                while (it5.hasNext()) {
                    eh ehVar = (eh) it5.next();
                    arrayList4.add(new SrpGuidedFacetRequest(ehVar.f34886a, ehVar.b, ehVar.f34887c));
                    it5 = it5;
                    str3 = str3;
                }
                linkedHashMap2.put(key, arrayList4);
                it3 = it4;
                arrayList2 = arrayList3;
                str12 = str14;
                d3 = d4;
            }
            linkedHashMap = linkedHashMap2;
        }
        return new in.swiggy.android.tejas.feature.search.request.srp.g(str, str2, d2, d3, str3, str4, str5, str6, z, null, linkedHashMapF0, str7, str8, str13, str9, Boolean.valueOf(z2), list, null, str10, arrayList, arrayList2, str11, z3, map2, str12, in.swiggy.android.mxn.feature.filters.a.a((map == null || map.isEmpty()) ? f0(b0Var.w) : p0.c()), b0Var.y, b0Var.z, b0Var.A, linkedHashMapF1, linkedHashMap, false, z4, -2147352064, 0);
    }

    public static final void h(y yVar, q qVar, boolean z, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        yVar.getClass();
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1842051970);
        int i3 = (i0Var.g(yVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16) | (i0Var.h(z) ? 256 : 128);
        if ((i3 & 1171) == 1170 && i0Var.I()) {
            i0Var.c0();
        } else {
            _COROUTINE.a aVar = yVar.f44520a;
            aVar.getClass();
            b(yVar, n2.s(qVar, ((in.swiggy.android.dls.compose.superbutton.p) aVar).f44513e), z, fVar, i0Var, i3 & 8078);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d0(yVar, qVar, z, fVar, i2, 2);
        }
    }

    public static final void i(y yVar, String str, String str2, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        String str3;
        String str4;
        boolean z2;
        float fJ;
        i0 i0Var = (i0) mVar;
        i0Var.l0(477969462);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(yVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            str3 = str;
            i3 |= i0Var.g(str3) ? 32 : 16;
        } else {
            str3 = str;
        }
        if ((i2 & 384) == 0) {
            str4 = str2;
            i3 |= i0Var.g(str4) ? 256 : 128;
        } else {
            str4 = str2;
        }
        if ((i2 & 3072) == 0) {
            z2 = z;
            i3 |= i0Var.h(z2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            z2 = z;
        }
        if ((i3 & 1171) == 1170 && i0Var.I()) {
            i0Var.c0();
        } else if (yVar.f44523e instanceof in.swiggy.android.dls.compose.superbutton.v) {
            i0Var.j0(1372085027);
            i0Var.j0(1087251369);
            s sVar = yVar.f44521c;
            if (Intrinsics.e(sVar, in.swiggy.android.dls.compose.superbutton.c.f44481c)) {
                i0Var.j0(1171518095);
                i0Var.j0(1043118094);
                com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(e0.f44707a), false);
                fJ = 16.0f;
            } else if (Intrinsics.e(sVar, in.swiggy.android.dls.compose.superbutton.b.f44479c)) {
                i0Var.j0(1171519234);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.filter_chip_corner_radius);
                i0Var.s(false);
            } else {
                if (!Intrinsics.e(sVar, in.swiggy.android.dls.compose.superbutton.a.f44472c)) {
                    throw defpackage.w.y(1171515818, i0Var, false);
                }
                i0Var.j0(1171522510);
                i0Var.j0(1043118094);
                com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(e0.f44707a), false);
                fJ = 24.0f;
            }
            float f2 = fJ;
            i0Var.s(false);
            in.swiggy.android.dls.compose.utils.c.a(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24576, 2, z(yVar, i0Var), y(yVar, i0Var), i0Var, androidx.compose.foundation.p.n(androidx.compose.ui.n.b, false, 2));
            i0Var.s(false);
        } else {
            i0Var.j0(1371887991);
            p(yVar, str3, str4, z2, i0Var, i3 & 8190);
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.superbutton.e0(yVar, str, str2, z, i2, 1);
        }
    }

    public static final void j(in.swiggy.dls.componentkit.orderitemcard.models.i iVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(2056536783);
        int i3 = (i0Var.g(iVar) ? 4 : 2) | i2;
        boolean z = false;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new c0(z)), androidx.compose.ui.b.f6888k, i0Var, 54);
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
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String str = iVar.b;
            if (str == null) {
                i0Var.j0(1642802657);
            } else {
                i0Var.j0(1642802658);
                androidx.compose.foundation.p.a(coil.compose.b.h(str, i0Var, 0), "OBD Status", n2.g(n2.s(nVar, 13.0f), 13.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 432, 120);
            }
            i0Var.s(false);
            String str2 = iVar.f81381a;
            if (str2 == null) {
                str2 = "";
            }
            com.facebook.internal.x.g(str2, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.j0(iVar, i2, 26);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0158  */
    /* JADX WARN: Code duplicated, block: B:42:0x0187  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static final void k(final in.swiggy.dls.componentkit.orderitemcard.models.h hVar, q qVar, boolean z, Function2 function2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        Function2 function3;
        androidx.compose.foundation.layout.d dVar;
        Function2 function4;
        Object obj;
        Function1 function1;
        Function2 function5;
        Function2 function6;
        androidx.compose.ui.n nVar;
        ?? r3;
        Function0 function7;
        i0 i0Var2;
        i0 i0Var3;
        i0 i0Var4;
        i0 i0Var5;
        Object obj2;
        boolean z2;
        boolean z3;
        i0 i0Var6;
        hVar.getClass();
        function0.getClass();
        i0 i0Var7 = (i0) mVar;
        i0Var7.l0(551645085);
        int i3 = i2 | (i0Var7.i(hVar) ? 4 : 2) | (i0Var7.h(z) ? 256 : 128) | (i0Var7.i(function0) ? 16384 : 8192);
        if (i0Var7.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar2, eVar, i0Var7, 0);
            int iHashCode = Long.hashCode(i0Var7.T);
            androidx.compose.runtime.internal.k kVarM = i0Var7.m();
            q qVarD = androidx.compose.ui.j.d(i0Var7, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function8 = androidx.compose.ui.node.f.b;
            i0Var7.n0();
            if (i0Var7.S) {
                i0Var7.l(function8);
            } else {
                i0Var7.w0();
            }
            Function2 function9 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var7, a0VarA, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var7, kVarM, function10);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function11 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var7, numValueOf, function11);
            Function1 function12 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var7, function12);
            Function2 function13 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var7, qVarD, function13);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            Object obj3 = androidx.compose.runtime.l.f6605a;
            if (z) {
                i0Var7.j0(1303324768);
                q qVarE = n2.e(nVar2, 1.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6888k, i0Var7, 54);
                int iHashCode2 = Long.hashCode(i0Var7.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var7.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var7, qVarE);
                i0Var7.n0();
                if (i0Var7.S) {
                    i0Var7.l(function8);
                } else {
                    i0Var7.w0();
                }
                androidx.compose.runtime.j.r(i0Var7, i2VarA, function9);
                androidx.compose.runtime.j.r(i0Var7, kVarM2, function10);
                androidx.activity.a.u(iHashCode2, i0Var7, function11, i0Var7, function12);
                r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var7, qVarD2, function13, 1.0f, true);
                boolean zI = i0Var7.i(hVar);
                Object objU = i0Var7.U();
                if (zI) {
                    obj2 = obj3;
                } else {
                    obj2 = obj3;
                    if (objU != obj2) {
                        z2 = false;
                    }
                    q qVarB = androidx.compose.ui.semantics.r.b(r1VarH, z2, (Function1) objU);
                    z3 = z2;
                    function4 = function10;
                    function1 = function12;
                    function5 = function11;
                    function6 = function13;
                    nVar = nVar2;
                    obj = obj2;
                    dVar = dVar2;
                    function3 = function9;
                    function7 = function8;
                    com.facebook.internal.x.g(hVar.f81376a, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, qVarB, 1, null, 2, false, null, false, null, null, null, i0Var7, 1597872, 0, 8096);
                    i0Var6 = i0Var7;
                    if (function2 != null) {
                        i0Var6.j0(2010640903);
                        i0Var6.j0(1043118094);
                        in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var6.k(e0.f44707a);
                        i0Var6.s(z3);
                        d0Var.getClass();
                        androidx.compose.foundation.layout.n1.a(i0Var6, n2.s(nVar, 8.0f));
                        function2.invoke(i0Var6, 6);
                    } else {
                        i0Var6.j0(2007718192);
                    }
                    i0Var6.s(z3);
                    x0.u(i0Var6, true, nVar, 12.0f, i0Var6);
                    r3 = z3;
                    i0Var2 = i0Var6;
                }
                z2 = false;
                final boolean z4 = false ? 1 : 0;
                objU = new Function1() { // from class: in.swiggy.dls.componentkit.orderitemcard.ui.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        int i4 = z4;
                        h hVar2 = hVar;
                        androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj4;
                        switch (i4) {
                            case 0:
                                b0Var.getClass();
                                androidx.compose.ui.semantics.y.h(b0Var, hVar2.f81376a);
                                break;
                            default:
                                b0Var.getClass();
                                androidx.compose.ui.semantics.y.h(b0Var, hVar2.f81377c);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var7.t0(objU);
                q qVarB2 = androidx.compose.ui.semantics.r.b(r1VarH, z2, (Function1) objU);
                z3 = z2;
                function4 = function10;
                function1 = function12;
                function5 = function11;
                function6 = function13;
                nVar = nVar2;
                obj = obj2;
                dVar = dVar2;
                function3 = function9;
                function7 = function8;
                com.facebook.internal.x.g(hVar.f81376a, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, qVarB2, 1, null, 2, false, null, false, null, null, null, i0Var7, 1597872, 0, 8096);
                i0Var6 = i0Var7;
                if (function2 != null) {
                    i0Var6.j0(2010640903);
                    i0Var6.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var6.k(e0.f44707a);
                    i0Var6.s(z3);
                    d0Var2.getClass();
                    androidx.compose.foundation.layout.n1.a(i0Var6, n2.s(nVar, 8.0f));
                    function2.invoke(i0Var6, 6);
                } else {
                    i0Var6.j0(2007718192);
                }
                i0Var6.s(z3);
                x0.u(i0Var6, true, nVar, 12.0f, i0Var6);
                r3 = z3;
                i0Var2 = i0Var6;
            } else {
                function3 = function9;
                dVar = dVar2;
                function4 = function10;
                obj = obj3;
                function1 = function12;
                function5 = function11;
                function6 = function13;
                nVar = nVar2;
                r3 = 0;
                i0 i0Var8 = i0Var7;
                function7 = function8;
                i0Var8.j0(1300972271);
                i0Var2 = i0Var8;
            }
            i0Var2.s(r3);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var2, r3);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var2, nVar);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function7);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var2, function5, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function6);
            List list = hVar.b;
            if (list.isEmpty()) {
                Object obj4 = obj;
                String str = hVar.f81377c;
                if (str == null || str.length() <= 0) {
                    i0Var2.j0(1474583769);
                    i0Var3 = i0Var2;
                } else {
                    i0Var2.j0(1479084070);
                    String str2 = hVar.f81377c;
                    TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                    TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                    q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    boolean zI2 = i0Var2.i(hVar);
                    Object objU2 = i0Var2.U();
                    if (zI2 || objU2 == obj4) {
                        final int i4 = 1;
                        objU2 = new Function1() { // from class: in.swiggy.dls.componentkit.orderitemcard.ui.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                int i5 = i4;
                                h hVar2 = hVar;
                                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj5;
                                switch (i5) {
                                    case 0:
                                        b0Var.getClass();
                                        androidx.compose.ui.semantics.y.h(b0Var, hVar2.f81376a);
                                        break;
                                    default:
                                        b0Var.getClass();
                                        androidx.compose.ui.semantics.y.h(b0Var, hVar2.f81377c);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(objU2);
                    }
                    i0 i0Var9 = i0Var2;
                    com.facebook.internal.x.g(str2, textStyleV2, textColor, androidx.compose.ui.semantics.r.b(qVarO, r3, (Function1) objU2), 2, null, 2, false, null, false, null, null, null, i0Var9, 1597872, 0, 8096);
                    i0Var3 = i0Var9;
                }
                i0Var3.s(r3);
                i0Var4 = i0Var3;
            } else {
                i0Var2.j0(1477769081);
                l(CollectionsKt.w0(list, 2), i0Var2, r3);
                if (list.size() > 2) {
                    i0Var2.j0(1477882169);
                    String str3 = String.format(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.dls.componentkit.l.more_text), Arrays.copyOf(new Object[]{Integer.valueOf(list.size() - 2)}, 1));
                    androidx.compose.foundation.layout.n1.a(i0Var2, n2.g(nVar, 4.0f));
                    TextStyleV2 textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                    TextColor textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                    Object objU3 = i0Var2.U();
                    Object obj5 = obj;
                    if (objU3 == obj5) {
                        objU3 = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(24);
                        i0Var2.t0(objU3);
                    }
                    q qVarA = androidx.compose.ui.draw.h.a(nVar, (Function1) objU3);
                    Object objU4 = i0Var2.U();
                    if (objU4 == obj5) {
                        objU4 = androidx.camera.camera2.internal.l.e(i0Var2);
                    }
                    q qVarI = androidx.compose.foundation.p.i(qVarA, (androidx.compose.foundation.interaction.l) objU4, y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3, in.swiggy.dls.componentkit.orderitemcard.ui.a.f81404f, r3), false, null, null, function0, 28);
                    boolean zG = i0Var2.g(str3);
                    Object objU5 = i0Var2.U();
                    if (zG || objU5 == obj5) {
                        objU5 = new in.swiggy.android.widget.menu.header.compose.p(str3, 10);
                        i0Var2.t0(objU5);
                    }
                    i0 i0Var10 = i0Var2;
                    com.facebook.internal.x.g(str3, textStyleV3, textColor2, androidx.compose.ui.semantics.r.b(qVarI, r3, (Function1) objU5), 0, null, 0, false, null, false, null, null, null, i0Var10, 432, 0, 8176);
                    i0Var5 = i0Var10;
                } else {
                    i0Var2.j0(1474583769);
                    i0Var5 = i0Var2;
                }
                i0Var5.s(r3);
                i0Var5.s(r3);
                i0Var4 = i0Var5;
            }
            i0Var4.s(true);
            i0Var4.s(true);
            i0Var = i0Var4;
        } else {
            i0 i0Var11 = i0Var7;
            i0Var11.c0();
            i0Var = i0Var11;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(hVar, qVar, z, function2, function0, i2, 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0066  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public static final void l(List list, androidx.compose.runtime.m mVar, int i2) {
        Object obj;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-25750632);
        int i3 = i2 | (i0Var.i(list) ? 4 : 2);
        ?? r5 = 0;
        boolean z = true;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            List<in.swiggy.dls.componentkit.orderitemcard.models.l> list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
            for (in.swiggy.dls.componentkit.orderitemcard.models.l lVar : list2) {
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 7);
                boolean zG = i0Var.g(lVar);
                Object objU = i0Var.U();
                if (zG) {
                    Object cVar = new in.swiggy.dls.componentkit.orderitemcard.ui.c(lVar, r5);
                    i0Var.t0(cVar);
                    obj = cVar;
                } else {
                    obj = objU;
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        Object cVar2 = new in.swiggy.dls.componentkit.orderitemcard.ui.c(lVar, r5);
                        i0Var.t0(cVar2);
                        obj = cVar2;
                    }
                }
                q qVarB = androidx.compose.ui.semantics.r.b(qVarO, r5, (Function1) obj);
                i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, z, new c0((boolean) r5)), androidx.compose.ui.b.f6888k, i0Var, 54);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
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
                m(n2.s(nVar, 28.0f), lVar, i0Var, 6);
                ArrayList arrayList2 = arrayList;
                boolean z2 = r5;
                com.facebook.internal.x.g(lVar.f81398a, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, new r1(1.0f, z), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                in.swiggy.dls.componentkit.orderitemcard.models.i iVar = lVar.f81399c;
                if (iVar == null) {
                    i0Var.j0(496303355);
                } else {
                    i0Var.j0(496303356);
                    j(iVar, i0Var, z2 ? 1 : 0);
                }
                i0Var.s(z2);
                i0Var.s(true);
                arrayList2.add(Unit.f87273a);
                r5 = z2 ? 1 : 0;
                z = true;
                arrayList = arrayList2;
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.mrocart.n(i2, 9, list);
        }
    }

    public static final void m(q qVar, in.swiggy.dls.componentkit.orderitemcard.models.l lVar, androidx.compose.runtime.m mVar, int i2) {
        String str;
        i0 i0Var = (i0) mVar;
        i0Var.l0(599421660);
        int i3 = (i0Var.g(lVar) ? 32 : 16) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(qVar, androidx.compose.foundation.shape.g.b(6.0f)), in.swiggy.dls.componentkit.orderitemcard.ui.a.f81400a, androidx.compose.ui.graphics.i0.b), 4.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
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
            if (((int) lVar.b) <= 0) {
                i0Var.j0(2145726452);
                i0Var.s(false);
                str = "-";
            } else {
                i0Var.j0(207765955);
                str = String.format(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.componentkit.l.quantity_x_text), Arrays.copyOf(new Object[]{Integer.valueOf((int) lVar.b)}, 1));
                i0Var.s(false);
            }
            com.facebook.internal.x.g(str, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(qVar, lVar, i2);
        }
    }

    public static final void n(in.swiggy.android.widget.restaurant.highlights.compose.kit.f fVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        q qVar2;
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-719678866);
        int i3 = i2 | (i0Var.g(fVar) ? 4 : 2) | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            l2 l2VarF = f2.f(i0Var);
            in.swiggy.android.widget.restaurant.highlights.compose.kit.a aVar = fVar.f77305i;
            androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(aVar.f77271a, aVar.b, aVar.f77272c, aVar.f77273d);
            long jI0 = kotlin.jvm.internal.u.i0(fVar.f77302f, i0Var);
            long jI1 = kotlin.jvm.internal.u.i0(fVar.f77303g, i0Var);
            long jI2 = kotlin.jvm.internal.u.i0(CardThemeColor.CANVAS_PRIMARY, i0Var);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = t.h(new j2(l2VarF, 5));
                i0Var.t0(objU);
            }
            androidx.compose.runtime.y2 y2Var = (androidx.compose.runtime.y2) objU;
            qVar2 = androidx.compose.ui.n.b;
            q qVarE = n2.e(qVar2, 1.0f);
            in.swiggy.android.widget.restaurant.highlights.compose.kit.b bVar = fVar.f77306j;
            q qVarN = androidx.compose.foundation.layout.k.n(qVarE, bVar.f77274a, bVar.b, bVar.f77275c, bVar.f77276d);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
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
            q qVarD2 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(qVar2, fVarC), jI0, androidx.compose.ui.graphics.i0.b);
            float f2 = fVar.f77304h;
            q qVarThen = qVarD2.then(f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? androidx.compose.foundation.p.f(qVar2, f2, jI1, fVarC) : qVar2);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarThen);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            q qVarG = f2.g(qVar2, l2VarF, false);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            i0Var.j0(760476806);
            for (List list : CollectionsKt.M(fVar.f77300d, fVar.f77301e)) {
                androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                q qVarD5 = androidx.compose.ui.j.d(i0Var, qVar2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function6 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function6);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD5, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(-2006933931);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    f((in.swiggy.android.widget.restaurant.highlights.compose.kit.d) it.next(), i0Var, 0);
                }
                i0Var.s(false);
                i0Var.s(true);
            }
            i0Var.s(false);
            i0Var.s(true);
            if (((Boolean) y2Var.getValue()).booleanValue()) {
                i0Var.j0(294175075);
                q qVarB = androidx.compose.foundation.layout.w.f3660a.b(qVar2);
                Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                long j2 = androidx.compose.ui.graphics.a0.f7014j;
                z = false;
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(qVarB, com.moengage.pushbase.a.A(new Pair[]{new Pair(fValueOf, new androidx.compose.ui.graphics.a0(j2)), new Pair(Float.valueOf(0.7f), new androidx.compose.ui.graphics.a0(j2)), new Pair(Float.valueOf(1.0f), new androidx.compose.ui.graphics.a0(jI2))}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 0);
            } else {
                z = false;
                i0Var.j0(289137544);
            }
            i0Var.s(z);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(fVar, qVar2, i2, 2);
        }
    }

    public static final void o(y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1826135287);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(yVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && i0Var.I()) {
            i0Var.c0();
        } else {
            int i4 = 0;
            if (yVar.f44523e instanceof in.swiggy.android.dls.compose.superbutton.v) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new g0(yVar, i2, i4);
                    return;
                }
                return;
            }
            in.swiggy.android.instamart_widgets.di.a aVar = yVar.f44524f;
            if (aVar instanceof in.swiggy.android.dls.compose.superbutton.s) {
                in.swiggy.android.dls.compose.superbutton.t tVar = ((in.swiggy.android.dls.compose.superbutton.s) aVar).b;
                i0Var.j0(1725621548);
                in.swiggy.android.dls.icon.compose.b bVar = tVar.f44515a;
                String str = tVar.f44516c;
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, str, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), tVar.b, false, i0Var, 0, 16);
                i0Var.s(false);
            }
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new g0(yVar, i2, 1);
        }
    }

    public static final void p(y yVar, String str, String str2, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        TextStyle textStyle;
        TextColor textColor;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1635172018);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(yVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 1171) == 1170 && i0Var.I()) {
            i0Var.c0();
        } else {
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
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
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                defpackage.w.A(iHashCode, i0Var, iHashCode, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            q b1Var = !z ? new b1(androidx.compose.ui.b.n) : nVar;
            String str3 = yVar.f44526h;
            s sVar = yVar.f44521c;
            i0Var.j0(1041120198);
            in.swiggy.android.dls.compose.superbutton.c cVar = in.swiggy.android.dls.compose.superbutton.c.f44481c;
            boolean zE = Intrinsics.e(sVar, cVar);
            in.swiggy.android.dls.compose.superbutton.a aVar = in.swiggy.android.dls.compose.superbutton.a.f44472c;
            if (zE) {
                textStyle = TextStyle.BUTTON5;
            } else if (Intrinsics.e(sVar, in.swiggy.android.dls.compose.superbutton.b.f44479c)) {
                textStyle = TextStyle.BUTTON4_BOLD;
            } else {
                if (!Intrinsics.e(sVar, aVar)) {
                    p.j();
                    return;
                }
                textStyle = TextStyle.BUTTON2;
            }
            TextStyle textStyle2 = textStyle;
            i0Var.s(false);
            i0Var.j0(1243576838);
            in.swiggy.android.dls.compose.superbutton.f fVar = yVar.f44522d;
            in.swiggy.android.foodcartcommons.services.c cVar2 = yVar.b;
            if (fVar instanceof in.swiggy.android.dls.compose.superbutton.d) {
                textColor = TextColor.TEXT_COLOR_DISABLED;
                i0Var.s(false);
            } else {
                if (Intrinsics.e(cVar2, in.swiggy.android.dls.compose.superbutton.k.b)) {
                    textColor = TextColor.TEXT_COLOR_BUTTON_PRIMARY;
                } else if (Intrinsics.e(cVar2, in.swiggy.android.dls.compose.superbutton.l.b)) {
                    textColor = TextColor.TEXT_COLOR_BUTTON_SECONDARY;
                } else if (Intrinsics.e(cVar2, in.swiggy.android.dls.compose.superbutton.j.b)) {
                    textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                } else {
                    if (!(cVar2 instanceof in.swiggy.android.dls.compose.superbutton.m)) {
                        p.j();
                        return;
                    }
                    textColor = ((in.swiggy.android.dls.compose.superbutton.m) cVar2).b instanceof h0 ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                }
                i0Var.s(false);
            }
            com.facebook.internal.x.f(str3, textStyle2, textColor, b1Var, 1, null, 0, false, null, false, i0Var, 24576, 992);
            if (!Intrinsics.e(sVar, aVar) || str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
                q qVar = b1Var;
                if (Intrinsics.e(sVar, cVar) || str == null || str.length() == 0) {
                    i0Var.j0(1281102154);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1280822503);
                    i0Var.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(e0.f44707a);
                    i0Var.s(false);
                    d0Var.getClass();
                    androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
                    i0Var.j0(1657637078);
                    TextStyle textStyle3 = Intrinsics.e(sVar, aVar) ? TextStyle.BODY3_REGULAR : TextStyle.CAPTION_TEXT;
                    i0Var.s(false);
                    com.facebook.internal.x.f(str, textStyle3, A(yVar, i0Var), qVar, 1, null, 0, false, null, false, i0Var, 24576, 992);
                    i0Var.s(false);
                }
            } else {
                i0Var.j0(1280444551);
                i0Var.j0(1657637078);
                TextStyle textStyle4 = Intrinsics.e(sVar, aVar) ? TextStyle.BODY3_REGULAR : TextStyle.CAPTION_TEXT;
                i0Var.s(false);
                com.facebook.internal.x.b(str2, str, textStyle4, A(yVar, i0Var), b1Var, 1, 0, false, null, false, i0Var, 196608);
                i0Var.s(false);
            }
            i0Var.s(true);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.superbutton.e0(yVar, str, str2, z, i2, 0);
        }
    }

    public static SecretKey q(ECPublicKey eCPublicKey, ECPrivateKey eCPrivateKey) {
        SecretKey secretKey = null;
        try {
            KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH");
            keyAgreement.init(eCPrivateKey);
            SecretKey secretKey2 = (SecretKey) keyAgreement.doPhase(eCPublicKey, true);
            if (secretKey2 != null) {
                return secretKey2;
            }
            try {
                System.out.println("Generating secret ...");
                byte[] bArrGenerateSecret = keyAgreement.generateSecret();
                System.out.println("BytesLength :" + bArrGenerateSecret.length);
                return new SecretKeySpec(bArrGenerateSecret, CLConstants.AES_KEY_VAULT_KEY);
            } catch (InvalidKeyException e2) {
                e = e2;
                secretKey = secretKey2;
                e.toString();
                return secretKey;
            } catch (NoSuchAlgorithmException e3) {
                e = e3;
                secretKey = secretKey2;
                e.toString();
                return secretKey;
            }
        } catch (InvalidKeyException e4) {
            e = e4;
        } catch (NoSuchAlgorithmException e5) {
            e = e5;
        }
    }

    public static final Object r(io.reactivex.internal.operators.single.d dVar, kotlin.coroutines.d dVar2) {
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(dVar2));
        mVar.t();
        io.reactivex.disposables.d dVar3 = new io.reactivex.disposables.d();
        mVar.v(new in.swiggy.android.commonapp.search.compose.result.p0(dVar3, 0));
        dVar.c(new in.swiggy.android.widget.compact.item.v2.compose.factory.j(15, dVar3, mVar));
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }

    public static final com.facebook.internal.instrument.c s(String str, String str2) {
        com.facebook.internal.instrument.c cVar = new com.facebook.internal.instrument.c();
        cVar.b = InstrumentData$Type.AnrReport;
        Context contextA = com.facebook.k.a();
        String str3 = null;
        try {
            PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0);
            if (packageInfo != null) {
                str3 = packageInfo.versionName;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        cVar.f16290d = str3;
        cVar.f16291e = str;
        cVar.f16292f = str2;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        cVar.f16293g = lValueOf;
        StringBuffer stringBuffer = new StringBuffer("anr_log_");
        stringBuffer.append(String.valueOf(lValueOf));
        stringBuffer.append(AbstractFileStore.FILE_SUFFIX);
        String string = stringBuffer.toString();
        string.getClass();
        cVar.f16288a = string;
        return cVar;
    }

    public static final com.facebook.internal.instrument.c t(Throwable th, InstrumentData$Type instrumentData$Type) {
        String str;
        instrumentData$Type.getClass();
        com.facebook.internal.instrument.c cVar = new com.facebook.internal.instrument.c();
        cVar.b = instrumentData$Type;
        Context contextA = com.facebook.k.a();
        String string = null;
        Throwable th2 = null;
        try {
            PackageInfo packageInfo = contextA.getPackageManager().getPackageInfo(contextA.getPackageName(), 0);
            str = packageInfo == null ? null : packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        cVar.f16290d = str;
        cVar.f16291e = th == null ? null : th.getCause() == null ? th.toString() : String.valueOf(th.getCause());
        if (th != null) {
            JSONArray jSONArray = new JSONArray();
            while (th != null && th != th2) {
                StackTraceElement[] stackTrace = th.getStackTrace();
                stackTrace.getClass();
                for (StackTraceElement stackTraceElement : stackTrace) {
                    jSONArray.put(stackTraceElement.toString());
                }
                th2 = th;
                th = th.getCause();
            }
            string = JSONArrayInstrumentation.toString(jSONArray);
        }
        cVar.f16292f = string;
        Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        cVar.f16293g = lValueOf;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(instrumentData$Type.getLogPrefix());
        stringBuffer.append(String.valueOf(lValueOf));
        stringBuffer.append(AbstractFileStore.FILE_SUFFIX);
        String string2 = stringBuffer.toString();
        string2.getClass();
        cVar.f16288a = string2;
        return cVar;
    }

    public static androidx.compose.foundation.lazy.grid.l u(BusinessLine businessLine, IFeatureFlags iFeatureFlags, in.swiggy.android.mxn.grid.nativemxn.q qVar, in.swiggy.android.mxn.grid.nativemxn.q qVar2, in.swiggy.android.mxn.grid.nativemxn.t tVar) {
        businessLine.getClass();
        iFeatureFlags.getClass();
        if (businessLine != BusinessLine.Instamart) {
            return null;
        }
        String value = iFeatureFlags.getValue("oic_impression_for_50_enabled");
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (!com.facebook.appevents.j.O(value, false)) {
            return null;
        }
        String value2 = iFeatureFlags.getValue("oic_impression_visibility_percent");
        if (value2 == null) {
            value2 = "25";
        }
        int iS = com.facebook.appevents.j.S(-1, StringsKt.u0(value2).toString());
        int iD = kotlin.ranges.r.d(com.facebook.appevents.j.S(-1, "25"), 1, 100);
        if (1 > iS || iS >= 101) {
            iS = iS > 100 ? 100 : iD;
        }
        return new androidx.compose.foundation.lazy.grid.l(iS, qVar, new in.swiggy.android.menupage.service.a(qVar2, 15), tVar);
    }

    public static final String v(String str) {
        StringBuilder sb = new StringBuilder(str.length() * 2);
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            sb.append(cCharAt);
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static final void w(View view, boolean z, int i2, int i3, in.swiggy.android.pageconfigs.b bVar, boolean z2, boolean z3) {
        view.getClass();
        bVar.getClass();
        if (view instanceof ConstraintLayout) {
            View viewFindViewById = view.findViewById(i2);
            View viewFindViewById2 = view.findViewById(i3);
            if (z2 || !z3) {
                viewFindViewById.getClass();
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                layoutParams.width = 0;
                viewFindViewById.setLayoutParams(layoutParams);
                if (!z) {
                    viewFindViewById2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    bVar.invoke(Boolean.FALSE);
                    return;
                } else {
                    viewFindViewById2.setAlpha(1.0f);
                    viewFindViewById2.setVisibility(0);
                    bVar.invoke(Boolean.TRUE);
                    return;
                }
            }
            Object tag = view.getTag(in.swiggy.android.food.d.veg_mode_view);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            if (viewFindViewById2.getAlpha() == 1.0f && zBooleanValue && z) {
                return;
            }
            if (z) {
                viewFindViewById2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                viewFindViewById2.post(new in.swiggy.android.food.utils.d(view, viewFindViewById, viewFindViewById2, bVar));
                return;
            }
            viewFindViewById2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            viewFindViewById.getClass();
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            layoutParams2.width = -1;
            viewFindViewById.setLayoutParams(layoutParams2);
            bVar.invoke(Boolean.FALSE);
        }
    }

    public static final CombinedInventoryDisplayType x(DisplayType displayType) {
        int i2 = displayType == null ? -1 : in.swiggy.android.docombinedinventory.utils.a.f45729a[displayType.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? CombinedInventoryDisplayType.DISPLAY_TYPE_INVALID : CombinedInventoryDisplayType.DISPLAY_TYPE_SCROLL;
        }
        return CombinedInventoryDisplayType.DISPLAY_TYPE_DROPDOWN;
    }

    public static final long y(y yVar, androidx.compose.runtime.m mVar) {
        long jU;
        i0 i0Var = (i0) mVar;
        i0Var.j0(210510639);
        i0Var.j0(437264306);
        in.swiggy.android.dls.compose.superbutton.f fVar = yVar.f44522d;
        in.swiggy.android.foodcartcommons.services.c cVar = yVar.b;
        if (fVar instanceof in.swiggy.android.dls.compose.superbutton.d) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jS1 = wVar.s1();
            i0Var.s(false);
            i0Var.s(false);
            return jS1;
        }
        i0Var.s(false);
        if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.k.b)) {
            i0Var.j0(437270117);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            jU = wVar2.j0();
            i0Var.s(false);
        } else if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.l.b)) {
            i0Var.j0(437272347);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            jU = wVar3.s1();
            i0Var.s(false);
        } else if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.j.b)) {
            i0Var.j0(437274238);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            jU = wVar4.M1();
            i0Var.s(false);
        } else {
            if (!(cVar instanceof in.swiggy.android.dls.compose.superbutton.m)) {
                throw defpackage.w.y(437268132, i0Var, false);
            }
            i0Var.j0(670650332);
            if (((in.swiggy.android.dls.compose.superbutton.m) cVar).b instanceof h0) {
                i0Var.j0(670715928);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jU = wVar5.Q();
                i0Var.s(false);
            } else {
                i0Var.j0(670779881);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jU = wVar6.U();
                i0Var.s(false);
            }
            i0Var.s(false);
        }
        i0Var.s(false);
        return jU;
    }

    public static final long z(y yVar, androidx.compose.runtime.m mVar) {
        long jA;
        i0 i0Var = (i0) mVar;
        i0Var.j0(179139069);
        i0Var.j0(353956283);
        in.swiggy.android.dls.compose.superbutton.f fVar = yVar.f44522d;
        in.swiggy.android.foodcartcommons.services.c cVar = yVar.b;
        if (fVar instanceof in.swiggy.android.dls.compose.superbutton.d) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jI = wVar.I();
            i0Var.s(false);
            i0Var.s(false);
            return jI;
        }
        i0Var.s(false);
        if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.k.b) || Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.j.b)) {
            i0Var.j0(353962958);
            i0Var.j0(468356887);
            jA = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
        } else if (Intrinsics.e(cVar, in.swiggy.android.dls.compose.superbutton.l.b)) {
            i0Var.j0(353965060);
            i0Var.j0(468356887);
            jA = com.airbnb.lottie.compose.a.D(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
        } else {
            if (!(cVar instanceof in.swiggy.android.dls.compose.superbutton.m)) {
                throw defpackage.w.y(353959924, i0Var, false);
            }
            i0Var.j0(-1911941595);
            if (((in.swiggy.android.dls.compose.superbutton.m) cVar).b instanceof h0) {
                i0Var.j0(-1911876433);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var.j0(-1911816851);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jA = wVar2.B();
                i0Var.s(false);
            }
            i0Var.s(false);
        }
        i0Var.s(false);
        return jA;
    }
}
