package com.phonepe.intent.sdk.api;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import com.phonepe.intent.sdk.contracts.DeviceIdListener;
import com.phonepe.intent.sdk.ui.B2BPGActivity;
import com.phonepe.intent.sdk.ui.OpenIntentTransactionActivity;
import com.phonepe.intent.sdk.ui.PreCacheService;
import com.phonepe.intent.sdk.ui.TransactionActivity;
import com.phonepe.intent.sdk.ui.UpiAppsSelectionDialogActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import jmjou.jmjou;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.collections.p0;
import krrvc.cqqlq;
import krrvc.dphej;
import krrvc.jmbjl;
import krrvc.oohtx;
import krrvc.rcibs;
import krrvc.zihjx;
import org.json.JSONException;
import org.json.JSONObject;
import qwsnv.krrvc;
import rmqfk.hnxwl;
import rmqfk.npzhg;
import rmqfk.qwsnv;
import rmqfk.uauho;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public class PhonePe {
    public static final String TAG = "PhonePe";

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public static jmjou f25327cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public cqqlq f25328irjuc;

    public class irjuc implements CheckPhonePeAvailabilityInternalCallback {

        /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
        public final /* synthetic */ CheckPhonePeAvailabilityCallback f25329cqqlq;

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public final /* synthetic */ AtomicBoolean f25330irjuc;

        public irjuc(AtomicBoolean atomicBoolean, CheckPhonePeAvailabilityCallback checkPhonePeAvailabilityCallback) {
            this.f25330irjuc = atomicBoolean;
            this.f25329cqqlq = checkPhonePeAvailabilityCallback;
        }

        @Override // com.phonepe.intent.sdk.api.CheckPhonePeAvailabilityInternalCallback
        public final void onFailure(boolean z, @NonNull String str) {
            PhonePe.irjuc(true, "SUCCESS", this.f25330irjuc, this.f25329cqqlq);
        }

        @Override // com.phonepe.intent.sdk.api.CheckPhonePeAvailabilityInternalCallback
        public final void onSuccess(boolean z, @NonNull String str) {
            PhonePe.irjuc(z, str, this.f25330irjuc, this.f25329cqqlq);
        }
    }

    public PhonePe(Context context) {
        irjuc(context);
        try {
            getObjectFactory().getClass();
            if (oohtx.irjuc((Boolean) jmjou.irjuc("com.phonepe.android.sdk.PreCacheEnabled")) && oohtx.irjuc()) {
                Intent intent = new Intent(context, (Class<?>) PreCacheService.class);
                intent.putExtra("data_factory", getObjectFactory());
                context.startService(intent);
            }
        } catch (PhonePeInitException e2) {
            rcibs.irjuc(TAG, e2.getMessage(), e2);
        }
    }

    @MerchantAPI
    public static void checkAvailability(AvailabilityCheckRequest availabilityCheckRequest, CheckPhonePeAvailabilityCallback checkPhonePeAvailabilityCallback) throws PhonePeInitException {
        cqqlq cqqlqVar = (cqqlq) getObjectFactory().irjuc(cqqlq.class);
        cqqlqVar.cqqlq(cqqlqVar.irjuc("CHECK_AVAILABILITY_SDK_CALL_STARTED"));
        irjuc(new c(0, availabilityCheckRequest, checkPhonePeAvailabilityCallback));
    }

    public static void cqqlq(Context context) {
        rcibs.f88747irjuc = new rcibs.cqqlq();
        rcibs.jmjou(TAG, "PhonePe SDK initializing ...");
        f25327cqqlq = new jmjou(context);
        PhonePe phonePe = new PhonePe(context);
        try {
            phonePe.f25328irjuc = (cqqlq) getObjectFactory().irjuc(cqqlq.class);
            jmjou objectFactory = getObjectFactory();
            String canonicalName = PhonePe.class.getCanonicalName();
            objectFactory.getClass();
            jmjou.irjuc(canonicalName, phonePe);
            krrvc.irjuc();
            dphej.irjuc();
            try {
                jmjou objectFactory2 = getObjectFactory();
                Boolean bool = Boolean.TRUE;
                objectFactory2.getClass();
                jmjou.irjuc("SDK_INIT_SUCCESS", bool);
            } catch (PhonePeInitException e2) {
                rcibs.irjuc("Utils", e2.getMessage(), e2);
            }
        } catch (PhonePeInitException e3) {
            rcibs.irjuc(TAG, e3.getMessage(), e3);
        }
        rcibs.jmjou(TAG, "PhonePe SDK initialized");
    }

    @MerchantAPI
    public static void getDeviceId(Context context, DeviceIdListener deviceIdListener) throws PhonePeInitException {
        ((zihjx) getObjectFactory().irjuc(zihjx.class)).irjuc(true, deviceIdListener);
    }

    @MerchantAPI
    public static Intent getImplicitIntent(Context context, @NonNull TransactionRequest transactionRequest, String str) throws PhonePeInitException {
        if (!oohtx.irjuc(context, str)) {
            throw new PhonePeInitException("App is not installed on user's device");
        }
        jmjou objectFactory = getObjectFactory();
        String str2 = OpenIntentTransactionActivity.f25371zihjx;
        uauho uauhoVar = (uauho) objectFactory.irjuc(uauho.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("data_factory", objectFactory);
        bundle.putParcelable("request", transactionRequest);
        bundle.putParcelable("sdk_context", uauhoVar);
        bundle.putString("openIntentWithApp", str);
        Intent intent = new Intent(context, (Class<?>) OpenIntentTransactionActivity.class);
        intent.putExtras(bundle);
        return intent;
    }

    public static jmjou getObjectFactory() throws PhonePeInitException {
        jmjou jmjouVar = f25327cqqlq;
        if (jmjouVar != null) {
            return jmjouVar;
        }
        throw new PhonePeInitException();
    }

    @MerchantAPI
    public static String getPackageSignature() {
        try {
            getObjectFactory().getClass();
            return jmjou.irjuc();
        } catch (PhonePeInitException unused) {
            return "";
        }
    }

    public static long getPhonePeAppVersionCode() throws PhonePeInitException {
        jmjou objectFactory = getObjectFactory();
        return oohtx.cqqlq(objectFactory, oohtx.cqqlq(objectFactory));
    }

    @MerchantAPI
    public static String getSDKVersion() {
        return "1.8.0";
    }

    @MerchantAPI
    public static Intent getTransactionIntent(@NonNull TransactionRequest transactionRequest) throws PhonePeInitException {
        rcibs.jmjou(TAG, "transactionRequest {" + transactionRequest.toString() + "} is submitted");
        getObjectFactory().getClass();
        Context context = jmjou.f87239irjuc;
        jmjou objectFactory = getObjectFactory();
        int i2 = TransactionActivity.f25382krrvc;
        uauho uauhoVar = (uauho) objectFactory.irjuc(uauho.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("data_factory", objectFactory);
        bundle.putParcelable("request", transactionRequest);
        bundle.putParcelable("sdk_context", uauhoVar);
        cqqlq cqqlqVar = (cqqlq) objectFactory.irjuc(cqqlq.class);
        cqqlqVar.cqqlq(cqqlqVar.irjuc("SDK_LAUNCHED"));
        Intent intent = new Intent(context, (Class<?>) TransactionActivity.class);
        intent.putExtras(bundle);
        return intent;
    }

    public static List<UPIApplicationInfo> getUpiApps() throws PhonePeInitException {
        Intent intent = new Intent();
        intent.setData(jmbjl.irjuc.f88733irjuc);
        List<ResolveInfo> listIrjuc = oohtx.irjuc(getObjectFactory(), intent);
        ArrayList arrayList = new ArrayList();
        if (getObjectFactory() != null) {
            getObjectFactory().getClass();
            if (jmjou.f87239irjuc != null && listIrjuc != null) {
                getObjectFactory().getClass();
                PackageManager packageManager = jmjou.f87239irjuc.getPackageManager();
                Iterator<ResolveInfo> it = listIrjuc.iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = it.next().activityInfo;
                    String str = activityInfo.packageName;
                    arrayList.add(new UPIApplicationInfo(str, packageManager.getApplicationLabel(activityInfo.applicationInfo).toString(), oohtx.cqqlq(getObjectFactory(), str)));
                }
            }
        }
        return arrayList;
    }

    @MerchantAPI
    public static void init(Context context) {
        cqqlq(context);
    }

    public static void irjuc(ShouldShowMandateCallback shouldShowMandateCallback, String str) {
        if (shouldShowMandateCallback != null) {
            if (str == null || str.isEmpty()) {
                rcibs.irjuc(TAG, "result is null or empty");
                cqqlq cqqlqVar = (cqqlq) getObjectFactory().irjuc(cqqlq.class);
                cqqlqVar.cqqlq(cqqlqVar.irjuc("IS_MANDATE_SUPPORTED_EMPTY_RESULT"));
                shouldShowMandateCallback.onResponse(new ShouldShowMandateCallbackResult(true, true));
                return;
            }
            rcibs.irjuc(TAG, "got result ".concat(str));
            Map mapB = o0.b(new Pair("asdkAppResult", str));
            cqqlq cqqlqVar2 = (cqqlq) getObjectFactory().irjuc(cqqlq.class);
            qwsnv qwsnvVarIrjuc = cqqlqVar2.irjuc("IS_MANDATE_SUPPORTED_VALID_RESULT");
            if (mapB != null) {
                for (Map.Entry entry : mapB.entrySet()) {
                    qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
                }
            }
            cqqlqVar2.cqqlq(qwsnvVarIrjuc);
            try {
                ShouldShowMandateCallbackResult shouldShowMandateCallbackResultIrjuc = irjuc(new JSONObject(str));
                String string = shouldShowMandateCallbackResultIrjuc.toString();
                string.getClass();
                Map mapB2 = o0.b(new Pair("asdkCallbackResult", string));
                cqqlq cqqlqVar3 = (cqqlq) getObjectFactory().irjuc(cqqlq.class);
                qwsnv qwsnvVarIrjuc2 = cqqlqVar3.irjuc("IS_MANDATE_SUPPORTED_CALLBACK_RESULT");
                if (mapB2 != null) {
                    for (Map.Entry entry2 : mapB2.entrySet()) {
                        qwsnvVarIrjuc2.irjuc((String) entry2.getKey(), entry2.getValue());
                    }
                }
                cqqlqVar3.cqqlq(qwsnvVarIrjuc2);
                rcibs.irjuc(TAG, "sending result " + shouldShowMandateCallbackResultIrjuc);
                shouldShowMandateCallback.onResponse(shouldShowMandateCallbackResultIrjuc);
            } catch (Exception e2) {
                rcibs.cqqlq(TAG, "error " + e2.getMessage());
                Map mapB3 = o0.b(new Pair("asdkAppResult", str));
                cqqlq cqqlqVar4 = (cqqlq) getObjectFactory().irjuc(cqqlq.class);
                qwsnv qwsnvVarIrjuc3 = cqqlqVar4.irjuc("IS_MANDATE_SUPPORTED_PARSING_FAILED");
                if (mapB3 != null) {
                    for (Map.Entry entry3 : mapB3.entrySet()) {
                        qwsnvVarIrjuc3.irjuc((String) entry3.getKey(), entry3.getValue());
                    }
                }
                cqqlqVar4.cqqlq(qwsnvVarIrjuc3);
                shouldShowMandateCallback.onResponse(new ShouldShowMandateCallbackResult(false, false));
            }
        }
    }

    @MerchantAPI
    public static boolean isAppInstalled() throws PhonePeInitException {
        jmjou objectFactory = getObjectFactory();
        objectFactory.getClass();
        return oohtx.irjuc(jmjou.f87239irjuc, oohtx.cqqlq(objectFactory));
    }

    @MerchantAPI
    public static void isMandateSupported(ShouldShowMandateCallback shouldShowMandateCallback) throws PhonePeInitException {
        rcibs.irjuc(TAG, "isMandateSupported started");
        cqqlq cqqlqVar = (cqqlq) getObjectFactory().irjuc(cqqlq.class);
        cqqlqVar.cqqlq(cqqlqVar.irjuc("IS_MANDATE_SUPPORTED_STARTED"));
        if (isAppInstalled()) {
            JSONObject jSONObject = new JSONObject();
            int i2 = 1;
            try {
                jSONObject.put("loggedIn", true);
                jSONObject.put("linkedUpiBankAccount", true);
                jSONObject.put("singleMandateSupportedAccountAvailable", true);
                jSONObject.put("recurringMandateSupportedAccountAvailable", true);
                getObjectFactory().getClass();
                jSONObject.put("merchantAppId", jmjou.irjuc("com.phonepe.android.sdk.AppId"));
            } catch (Exception e2) {
                rcibs.irjuc(TAG, e2.getMessage(), e2);
            }
            rcibs.irjuc(TAG, "communicating with app now");
            request("checkUpiMandateSupported", JSONObjectInstrumentation.toString(jSONObject), new a(shouldShowMandateCallback, i2));
            return;
        }
        rcibs.irjuc(TAG, "app is not installed");
        krrvc.qwsnv.FLOW_IS_MANDATE_SUPPORTED.getClass();
        Map mapB = o0.b(new Pair("asdkflowName", "FLOW_IS_MANDATE_SUPPORTED"));
        cqqlq cqqlqVar2 = (cqqlq) getObjectFactory().irjuc(cqqlq.class);
        qwsnv qwsnvVarIrjuc = cqqlqVar2.irjuc("APP_NOT_INSTALLED");
        if (mapB != null) {
            for (Map.Entry entry : mapB.entrySet()) {
                qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
            }
        }
        cqqlqVar2.cqqlq(qwsnvVarIrjuc);
        shouldShowMandateCallback.onResponse(new ShouldShowMandateCallbackResult(false, false));
    }

    @MerchantAPI
    public static void isUPIAccountRegistered(ShowPhonePeCallback showPhonePeCallback) throws PhonePeInitException {
        if (!isAppInstalled()) {
            showPhonePeCallback.onResponse(false);
        } else {
            shouldShow(new androidx.camera.camera2.interop.d(29, getObjectFactory(), showPhonePeCallback));
        }
    }

    @MerchantAPI
    public static void logout() throws PhonePeInitException {
        ((jmjou.cqqlq) getObjectFactory().irjuc(jmjou.cqqlq.class)).irjuc().edit().clear().commit();
        getObjectFactory().getClass();
        jmjou.f87237chmha.f87240irjuc.clear();
        getObjectFactory().getClass();
        cqqlq(jmjou.f87239irjuc);
    }

    public static void request(String str, String str2, RequestCallback requestCallback) {
        jmjou.chmha chmhaVar = (jmjou.chmha) f25327cqqlq.irjuc(jmjou.chmha.class);
        chmhaVar.put("request", str);
        chmhaVar.put("constraints", str2);
        chmhaVar.put("callback", requestCallback);
        f25327cqqlq.irjuc(cqqlq.irjuc.class, chmhaVar);
    }

    @MerchantAPI
    public static void shouldShow(ShowPhonePeCallback showPhonePeCallback) throws PhonePeInitException {
        if (!isAppInstalled()) {
            showPhonePeCallback.onResponse(false);
            return;
        }
        if (!((hnxwl) getObjectFactory().irjuc(hnxwl.class)).f90951cqqlq.irjuc().getBoolean("showPhonePeEnabled", true)) {
            showPhonePeCallback.onResponse(true);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loggedIn", true);
            jSONObject.put("singlePaymentInstrumentAvailable", true);
            getObjectFactory().getClass();
            jSONObject.put("merchantAppId", jmjou.irjuc("com.phonepe.android.sdk.AppId"));
        } catch (Exception e2) {
            rcibs.irjuc(TAG, e2.getMessage(), e2);
        }
        request("shouldShowPhonePe", JSONObjectInstrumentation.toString(jSONObject), new a(showPhonePeCallback, 0));
    }

    public static void validateUser(String str, UserValidityCallback userValidityCallback) throws PhonePeInitException {
        shouldShow(new c(1, str, userValidityCallback));
    }

    @MerchantAPI
    @Deprecated
    public boolean isDebuggable() {
        return false;
    }

    @MerchantAPI
    public boolean isInUATMode() {
        try {
            getObjectFactory().getClass();
            return oohtx.irjuc((Boolean) jmjou.irjuc("com.phonepe.android.sdk.isUAT"));
        } catch (PhonePeInitException e2) {
            rcibs.irjuc(TAG, e2.getMessage(), e2);
            return false;
        }
    }

    @MerchantAPI
    public static Intent getImplicitIntent(Context context, @NonNull TransactionRequest transactionRequest) throws PhonePeInitException {
        jmjou objectFactory = getObjectFactory();
        int i2 = TransactionActivity.f25382krrvc;
        uauho uauhoVar = (uauho) objectFactory.irjuc(uauho.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("data_factory", objectFactory);
        bundle.putParcelable("request", transactionRequest);
        bundle.putParcelable("sdk_context", uauhoVar);
        cqqlq cqqlqVar = (cqqlq) objectFactory.irjuc(cqqlq.class);
        cqqlqVar.cqqlq(cqqlqVar.irjuc("SDK_LAUNCHED"));
        Intent intent = new Intent(context, (Class<?>) UpiAppsSelectionDialogActivity.class);
        intent.putExtras(bundle);
        return intent;
    }

    @MerchantAPI
    public static Intent getImplicitIntent(Context context, @NonNull B2BPGRequest b2BPGRequest, String str) throws PhonePeInitException {
        jmjou objectFactory = getObjectFactory();
        int i2 = B2BPGActivity.f25367krrvc;
        return B2BPGActivity.chmha.irjuc(context, b2BPGRequest, objectFactory, str, true);
    }

    @MerchantAPI
    public static Intent getImplicitIntent(Context context, @NonNull String str, String str2) throws PhonePeInitException {
        jmjou objectFactory = getObjectFactory();
        int i2 = B2BPGActivity.f25367krrvc;
        str.getClass();
        objectFactory.getClass();
        rcibs.chmha("B2BPGActivity", "getting direct implicit intent");
        Intent intentIrjuc = B2BPGActivity.chmha.irjuc(context, null, objectFactory, str2, false);
        intentIrjuc.putExtra("B2B_PG_Response", str);
        return intentIrjuc;
    }

    public final void irjuc(Context context) {
        try {
            rcibs.jmjou(TAG, "trying to get app metadata ...");
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null && applicationInfo.metaData != null) {
                irjuc(applicationInfo);
                return;
            }
            rcibs.cqqlq cqqlqVar = rcibs.f88747irjuc;
            if (cqqlqVar != null) {
                cqqlqVar.irjuc();
            }
            this.f25328irjuc.cqqlq(this.f25328irjuc.irjuc("SDK_INITIALIZATION_FAILED").irjuc("errorMessage", "failed to get application applicationInfo or applicationMetaData"));
            throw new IllegalArgumentException("failed to get application applicationInfo or applicationMetaData");
        } catch (PackageManager.NameNotFoundException e2) {
            rcibs.cqqlq(TAG, "failed to cache merchant meta with exception message = {" + e2.getMessage() + "}. failed to initialized SDK");
            this.f25328irjuc.cqqlq(this.f25328irjuc.irjuc("SDK_INITIALIZATION_FAILED").irjuc("errorMessage", e2.getMessage()));
            com.google.gson.internal.c.t("Failed to retrieve merchant metaData from manifest");
        }
    }

    public static void irjuc(ApplicationInfo applicationInfo) {
        try {
            jmjou objectFactory = getObjectFactory();
            String string = applicationInfo.metaData.getString("com.phonepe.android.sdk.MerchantId");
            objectFactory.getClass();
            jmjou.irjuc("com.phonepe.android.sdk.MerchantId", string);
            jmjou objectFactory2 = getObjectFactory();
            String string2 = applicationInfo.metaData.getString("com.phonepe.android.sdk.AppId");
            objectFactory2.getClass();
            jmjou.irjuc("com.phonepe.android.sdk.AppId", string2);
            jmjou objectFactory3 = getObjectFactory();
            Boolean boolValueOf = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.phonepe.android.sdk.isUAT"));
            objectFactory3.getClass();
            jmjou.irjuc("com.phonepe.android.sdk.isUAT", boolValueOf);
            jmjou objectFactory4 = getObjectFactory();
            Boolean boolValueOf2 = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.phonepe.android.sdk.PreCacheEnabled"));
            objectFactory4.getClass();
            jmjou.irjuc("com.phonepe.android.sdk.PreCacheEnabled", boolValueOf2);
            jmjou objectFactory5 = getObjectFactory();
            Boolean boolValueOf3 = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.phonepe.android.sdk.useJusPay"));
            objectFactory5.getClass();
            jmjou.irjuc("com.phonepe.android.sdk.useJusPay", boolValueOf3);
            jmjou objectFactory6 = getObjectFactory();
            Boolean boolValueOf4 = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.phonepe.android.sdk.isSimulator"));
            objectFactory6.getClass();
            jmjou.irjuc("com.phonepe.android.sdk.isSimulator", boolValueOf4);
            jmjou objectFactory7 = getObjectFactory();
            Boolean boolValueOf5 = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.phonepe.android.sdk.isSimulatorStage"));
            objectFactory7.getClass();
            jmjou.irjuc("com.phonepe.android.sdk.isSimulatorStage", boolValueOf5);
        } catch (PhonePeInitException e2) {
            rcibs.irjuc(TAG, e2.getMessage(), e2);
        }
    }

    public static /* synthetic */ void irjuc(CheckPhonePeAvailabilityCallback checkPhonePeAvailabilityCallback, String str) {
        if (checkPhonePeAvailabilityCallback != null) {
            if (str != null && !str.isEmpty()) {
                try {
                    boolean zOptBoolean = new JSONObject(str).optBoolean(APIConstants.PAYMENT_API_RESULT, true);
                    checkPhonePeAvailabilityCallback.onResponse(zOptBoolean, zOptBoolean ? "SUCCESS" : "UPI_NOT_REGISTERED");
                    return;
                } catch (Exception unused) {
                }
            }
            checkPhonePeAvailabilityCallback.onResponse(true, "SUCCESS");
        }
    }

    public static /* synthetic */ void irjuc(ShowPhonePeCallback showPhonePeCallback, String str) {
        if (showPhonePeCallback != null) {
            if (str != null && !str.isEmpty()) {
                try {
                    showPhonePeCallback.onResponse(new JSONObject(str).optBoolean(APIConstants.PAYMENT_API_RESULT, true));
                    return;
                } catch (Exception unused) {
                }
            }
            showPhonePeCallback.onResponse(true);
        }
    }

    public static /* synthetic */ void irjuc(UserValidityCallback userValidityCallback, boolean z, String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            userValidityCallback.onResponse(UserValidityStatus.INSTANCE.getValidityStatus(new JSONObject(str).optBoolean("isPhoneNumberValid") && z));
        } catch (JSONException unused) {
            userValidityCallback.onResponse(UserValidityStatus.INSTANCE.getValidityStatus(false));
        }
    }

    public static /* synthetic */ void irjuc(String str, final UserValidityCallback userValidityCallback, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("hashedPhoneNumber", oohtx.jmjou(str));
            request("checkPhoneNumberValidity", JSONObjectInstrumentation.toString(jSONObject), new RequestCallback() { // from class: com.phonepe.intent.sdk.api.b
                @Override // com.phonepe.intent.sdk.api.RequestCallback
                public final void onResponse(String str2) {
                    PhonePe.irjuc(userValidityCallback, z, str2);
                }
            });
        } catch (Exception unused) {
            userValidityCallback.onResponse(UserValidityStatus.INSTANCE.getValidityStatus(false));
        }
    }

    public static void irjuc(AvailabilityCheckRequest availabilityCheckRequest, CheckPhonePeAvailabilityCallback checkPhonePeAvailabilityCallback, boolean z, String str) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        npzhg npzhgVar = (npzhg) f25327cqqlq.irjuc(npzhg.class);
        boolean z2 = npzhgVar.f90953irjuc.irjuc().getBoolean("availability_check_enabled", true);
        long j2 = npzhgVar.f90953irjuc.irjuc().getLong("availability_check_timeout_ms", 5000L);
        if (z && z2) {
            irjuc(atomicBoolean, j2, availabilityCheckRequest, checkPhonePeAvailabilityCallback);
        } else {
            irjuc(z, str, atomicBoolean, checkPhonePeAvailabilityCallback);
        }
    }

    public static void irjuc(jmjou jmjouVar, ShowPhonePeCallback showPhonePeCallback, boolean z) {
        boolean z2;
        try {
            Intent intent = new Intent();
            intent.setData(jmbjl.irjuc.f88733irjuc);
            List<ResolveInfo> listIrjuc = oohtx.irjuc(jmjouVar, intent);
            String strCqqlq = oohtx.cqqlq(jmjouVar);
            Iterator<ResolveInfo> it = listIrjuc.iterator();
            boolean z3 = false;
            while (true) {
                z2 = true;
                if (!it.hasNext()) {
                    break;
                }
                String str = it.next().activityInfo.packageName;
                if (str != null && !str.isEmpty() && strCqqlq.matches(str)) {
                    z3 = true;
                }
            }
            if (!z3 || !z) {
                z2 = false;
            }
            showPhonePeCallback.onResponse(z2);
        } catch (Exception unused) {
            showPhonePeCallback.onResponse(false);
        }
    }

    public static void irjuc(AtomicBoolean atomicBoolean, long j2, Long l2, CheckPhonePeAvailabilityCallback checkPhonePeAvailabilityCallback) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!atomicBoolean.get()) {
            Map mapG = p0.g(new Pair("checkAvailabilityTimeoutMs", Long.valueOf(j2)), new Pair("timeTakenMs", Long.valueOf(jCurrentTimeMillis - l2.longValue())));
            cqqlq cqqlqVar = (cqqlq) getObjectFactory().irjuc(cqqlq.class);
            qwsnv qwsnvVarIrjuc = cqqlqVar.irjuc("CHECK_AVAILABILITY_API_CALL_TIMED_OUT");
            for (Map.Entry entry : mapG.entrySet()) {
                qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
            }
            cqqlqVar.cqqlq(qwsnvVarIrjuc);
        }
        irjuc(true, "SUCCESS", atomicBoolean, checkPhonePeAvailabilityCallback);
    }

    public static void irjuc(boolean z, String str, AtomicBoolean atomicBoolean, CheckPhonePeAvailabilityCallback checkPhonePeAvailabilityCallback) {
        if (atomicBoolean.get()) {
            return;
        }
        checkPhonePeAvailabilityCallback.onResponse(z, str);
        str.getClass();
        Map mapG = p0.g(new Pair("checkAvailabilityFinalResponse", Boolean.valueOf(z)), new Pair("checkAvailabilityFinalResponseCode", str));
        cqqlq cqqlqVar = (cqqlq) getObjectFactory().irjuc(cqqlq.class);
        qwsnv qwsnvVarIrjuc = cqqlqVar.irjuc("CHECK_AVAILABILITY_SDK_FINAL_RESPONSE_SENT");
        for (Map.Entry entry : mapG.entrySet()) {
            qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
        }
        cqqlqVar.cqqlq(qwsnvVarIrjuc);
        atomicBoolean.set(true);
    }

    public static void irjuc(CheckPhonePeAvailabilityCallback checkPhonePeAvailabilityCallback) throws PhonePeInitException {
        if (!isAppInstalled()) {
            checkPhonePeAvailabilityCallback.onResponse(false, "PHONEPE_APP_NOT_INSTALLED");
            return;
        }
        if (!((hnxwl) getObjectFactory().irjuc(hnxwl.class)).f90951cqqlq.irjuc().getBoolean("showPhonePeEnabled", true)) {
            checkPhonePeAvailabilityCallback.onResponse(true, "SUCCESS");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loggedIn", true);
            jSONObject.put("singlePaymentInstrumentAvailable", true);
            getObjectFactory().getClass();
            jSONObject.put("merchantAppId", jmjou.irjuc("com.phonepe.android.sdk.AppId"));
        } catch (Exception e2) {
            rcibs.irjuc(TAG, e2.getMessage(), e2);
        }
        request("shouldShowPhonePe", JSONObjectInstrumentation.toString(jSONObject), new a(checkPhonePeAvailabilityCallback, 2));
    }

    @MerchantAPI
    public static void irjuc(AtomicBoolean atomicBoolean, long j2, AvailabilityCheckRequest availabilityCheckRequest, CheckPhonePeAvailabilityCallback checkPhonePeAvailabilityCallback) {
        uauho uauhoVar;
        new Handler().postDelayed(new d(j2, atomicBoolean, Long.valueOf(System.currentTimeMillis()), checkPhonePeAvailabilityCallback, 0), j2);
        irjuc irjucVar = new irjuc(atomicBoolean, checkPhonePeAvailabilityCallback);
        availabilityCheckRequest.getClass();
        qwsnv.irjuc irjucVar2 = (qwsnv.irjuc) getObjectFactory().irjuc(qwsnv.irjuc.class);
        wlgrx.zihjx zihjxVar = null;
        try {
            uauhoVar = (uauho) getObjectFactory().irjuc(uauho.class);
        } catch (PhonePeInitException unused) {
            uauhoVar = null;
        }
        try {
            zihjxVar = (wlgrx.zihjx) getObjectFactory().irjuc(wlgrx.zihjx.class);
        } catch (PhonePeInitException unused2) {
        }
        irjucVar2.irjuc(availabilityCheckRequest, uauhoVar, zihjxVar, new qwsnv.zihjx(irjucVar));
    }

    public static ShouldShowMandateCallbackResult irjuc(JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder("json result from app for should show mandate : ");
        sb.append(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        rcibs.irjuc(TAG, sb.toString());
        return (jSONObject.optBoolean("loggedIn", false) && jSONObject.optBoolean("linkedUpiBankAccount", false)) ? new ShouldShowMandateCallbackResult(jSONObject.optBoolean("singleMandateSupportedAccountAvailable", false), jSONObject.optBoolean("recurringMandateSupportedAccountAvailable", false)) : new ShouldShowMandateCallbackResult(false, false);
    }
}
