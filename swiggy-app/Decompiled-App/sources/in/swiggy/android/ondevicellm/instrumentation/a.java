package in.swiggy.android.ondevicellm.instrumentation;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import androidx.concurrent.futures.q;
import com.google.mlkit.common.MlKit;
import com.payu.threedsui.constants.UIConstant;
import defpackage.e;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.swiggylytics.core.interfaces.ISwiggylyticsInstrumentationEventSender;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.k;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap.KeySetView f61166a = ConcurrentHashMap.newKeySet();
    public static final q b = n.a(g.c(n.d(), o0.f88175a));

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object a(Context context, ContinuationImpl continuationImpl) {
        OnDeviceAiCapabilityInstrumentation$createSnapshot$1 onDeviceAiCapabilityInstrumentation$createSnapshot$1;
        String str;
        String str2;
        String str3;
        String str4;
        Object failure;
        LinkedHashMap linkedHashMap;
        long j2;
        Object failure2;
        String strI;
        String str5;
        if (continuationImpl instanceof OnDeviceAiCapabilityInstrumentation$createSnapshot$1) {
            onDeviceAiCapabilityInstrumentation$createSnapshot$1 = (OnDeviceAiCapabilityInstrumentation$createSnapshot$1) continuationImpl;
            int i2 = onDeviceAiCapabilityInstrumentation$createSnapshot$1.f61157d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                onDeviceAiCapabilityInstrumentation$createSnapshot$1.f61157d = i2 - Integer.MIN_VALUE;
            } else {
                onDeviceAiCapabilityInstrumentation$createSnapshot$1 = new OnDeviceAiCapabilityInstrumentation$createSnapshot$1(continuationImpl);
            }
        } else {
            onDeviceAiCapabilityInstrumentation$createSnapshot$1 = new OnDeviceAiCapabilityInstrumentation$createSnapshot$1(continuationImpl);
        }
        Object objH = onDeviceAiCapabilityInstrumentation$createSnapshot$1.f61156c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = onDeviceAiCapabilityInstrumentation$createSnapshot$1.f61157d;
        if (i3 == 0) {
            l.b(objH);
            int i4 = Build.VERSION.SDK_INT;
            Pair pair = new Pair("sdk_int", String.valueOf(i4));
            String str6 = Build.MANUFACTURER;
            if (str6 == null) {
                str6 = "";
                str = str6;
            } else {
                str = "";
            }
            Pair pair2 = new Pair("manufacturer", str6);
            String str7 = Build.BRAND;
            if (str7 == null) {
                str7 = str;
                str2 = str7;
            } else {
                str2 = str;
            }
            Pair pair3 = new Pair("brand", str7);
            String str8 = Build.MODEL;
            if (str8 == null) {
                str8 = str2;
                str3 = str8;
            } else {
                str3 = str2;
            }
            Pair pair4 = new Pair("model", str8);
            String str9 = Build.DEVICE;
            if (str9 == null) {
                str9 = str3;
                str4 = str9;
            } else {
                str4 = str3;
            }
            Pair pair5 = new Pair(LogSubCategory.Context.DEVICE, str9);
            String str10 = Build.PRODUCT;
            if (str10 == null) {
                str10 = str4;
            }
            LinkedHashMap linkedHashMapI = p0.i(pair, pair2, pair3, pair4, pair5, new Pair("product", str10), new Pair("llm_model_release_stage", "default"), new Pair("llm_model_preference", "default"), new Pair("llm_warmup_status", "not_attempted"), new Pair("llm_warmup_latency_ms", "0"));
            if (i4 < 26) {
                linkedHashMapI.putAll(b(false, "not_checked", false, "api_below_26", 0L));
                return linkedHashMapI;
            }
            try {
                k kVar = Result.b;
                MlKit.initialize(context);
                failure = Unit.f87273a;
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                linkedHashMapI.putAll(b(true, "error", false, "init_failed", 0L));
                return linkedHashMapI;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                OnDeviceAiCapabilityInstrumentation$createSnapshot$statusResult$1$1 onDeviceAiCapabilityInstrumentation$createSnapshot$statusResult$1$1 = new OnDeviceAiCapabilityInstrumentation$createSnapshot$statusResult$1$1(2, null);
                onDeviceAiCapabilityInstrumentation$createSnapshot$1.f61155a = linkedHashMapI;
                onDeviceAiCapabilityInstrumentation$createSnapshot$1.b = jElapsedRealtime;
                onDeviceAiCapabilityInstrumentation$createSnapshot$1.f61157d = 1;
                objH = f0.h(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, onDeviceAiCapabilityInstrumentation$createSnapshot$statusResult$1$1, onDeviceAiCapabilityInstrumentation$createSnapshot$1);
                if (objH == coroutineSingletons) {
                    return coroutineSingletons;
                }
                linkedHashMap = linkedHashMapI;
                j2 = jElapsedRealtime;
            } catch (Throwable th2) {
                th = th2;
                linkedHashMap = linkedHashMapI;
                j2 = jElapsedRealtime;
                k kVar3 = Result.b;
                failure2 = new Result.Failure(th);
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = onDeviceAiCapabilityInstrumentation$createSnapshot$1.b;
            linkedHashMap = onDeviceAiCapabilityInstrumentation$createSnapshot$1.f61155a;
            try {
                l.b(objH);
            } catch (Throwable th3) {
                th = th3;
                k kVar4 = Result.b;
                failure2 = new Result.Failure(th);
            }
        }
        failure2 = (Integer) objH;
        k kVar5 = Result.b;
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j2;
        boolean z = failure2 instanceof Result.Failure;
        Integer num = (Integer) (z ? null : failure2);
        boolean z2 = z || num == null;
        String str11 = "error";
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                strI = "unavailable";
            } else if (iIntValue == 1) {
                strI = "downloadable";
            } else if (iIntValue != 2) {
                strI = iIntValue != 3 ? androidx.camera.camera2.internal.l.i(iIntValue, "unknown_") : "available";
            } else {
                strI = "downloading";
            }
        } else {
            strI = "error";
        }
        boolean z3 = num != null && num.intValue() == 3;
        if (z2) {
            str11 = "status_error";
        } else {
            if (num == null || num.intValue() != 3) {
                if (num != null && num.intValue() == 1) {
                    str5 = "downloadable";
                } else if (num != null && num.intValue() == 2) {
                    str5 = "downloading";
                } else if (num != null && num.intValue() == 0) {
                    str5 = "unavailable";
                }
                linkedHashMap.putAll(b(true, strI, z3, str5, jElapsedRealtime2));
                return linkedHashMap;
            }
            str11 = "none";
        }
        str5 = str11;
        linkedHashMap.putAll(b(true, strI, z3, str5, jElapsedRealtime2));
        return linkedHashMap;
    }

    public static Map b(boolean z, String str, boolean z2, String str2, long j2) {
        return p0.g(new Pair("llm_sdk_supported", String.valueOf(z)), new Pair("llm_prompt_api_status", str), new Pair("llm_can_use", String.valueOf(z2)), new Pair("llm_skip_reason", str2), new Pair("llm_status_latency_ms", String.valueOf(j2)));
    }

    public static void c(Context context, String str, SharedPreferences sharedPreferences, ISwiggylyticsInstrumentationEventSender iSwiggylyticsInstrumentationEventSender) {
        context.getClass();
        iSwiggylyticsInstrumentationEventSender.getClass();
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return;
        }
        String strConcat = "on_device_ai_capability_snapshot_logged_device_".concat(string);
        if (!sharedPreferences.getBoolean(strConcat, false) && f61166a.add(string)) {
            n.w(b, null, null, new OnDeviceAiCapabilityInstrumentation$logOnce$1(context, iSwiggylyticsInstrumentationEventSender, sharedPreferences, strConcat, null), 3);
        }
    }
}
