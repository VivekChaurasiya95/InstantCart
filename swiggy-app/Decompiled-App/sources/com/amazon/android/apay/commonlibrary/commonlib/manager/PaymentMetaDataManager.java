package com.amazon.android.apay.commonlibrary.commonlib.manager;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import com.amazon.android.apay.commonlibrary.commonlib.utils.DeviceUtil;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.android.apay.commonlibrary.interfaces.external.MerchantConstants;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayTransactionMetadataRequest;
import com.amazon.android.apay.commonlibrary.interfaces.model.AppDetails;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.payu.threedsbase.constants.APIConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0002J\u001a\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0016\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u001f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010 \u001a\u00020!H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/amazon/android/apay/commonlibrary/commonlib/manager/PaymentMetaDataManager;", "", "()V", "appConfigManager", "Lcom/amazon/android/apay/commonlibrary/commonlib/manager/AppConfigManager;", "getBase64Decoding", "", "data", "encodingStrategy", "", "getBase64Encoding", APIConstants.PAYMENT_API_META_DATA, "getDetailsFromBoundService", "activity", "Landroid/app/Activity;", "timeout", "", "getDetailsFromPersistentStorage", "Ljava/util/concurrent/Future;", "getDeviceAppsListBasedOnArcusConfig", "", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/AppDetails;", "intent", "Landroid/content/Intent;", CLConstants.FIELD_GET_DEVICE_DETAILS, "request", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonPayTransactionMetadataRequest;", "getDeviceDetailsFromPersistentStorage", "getMerchantIdFromRequest", "getPaymentMetaData", "amazonPayTransactionMetaDataRequest", "getWalletPaymentMetaData", "isDeviceDetailsReady", "", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class PaymentMetaDataManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public AppConfigManager f14629a = new AppConfigManager();

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class a extends Lambda implements Function0<Boolean> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            return Boolean.valueOf(PaymentMetaDataManager.this.a());
        }
    }

    public final String a(Activity activity, AmazonPayTransactionMetadataRequest amazonPayTransactionMetadataRequest) {
        try {
            if (!BoundServiceManager.INSTANCE.isMshopInstalled()) {
                InstrumentUtil.addMetricEvent$default("PaymentMetaData", "getDeviceDetailsMshopNotInstalled", activity, (String) null, (String) null, 24, (Object) null);
                return "{}";
            }
            Future<String> futureA = a(activity);
            AppConfigManager appConfigManager = this.f14629a;
            Context applicationContext = activity.getApplicationContext();
            applicationContext.getClass();
            String strA = a(activity, appConfigManager.getConfigData(applicationContext, (amazonPayTransactionMetadataRequest.getData() == null || !amazonPayTransactionMetadataRequest.getData().containsKey(MerchantConstants.MERCHANT_ID)) ? null : (String) amazonPayTransactionMetadataRequest.getData().get(MerchantConstants.MERCHANT_ID)).getLong("timeOutInMillisForDeviceDetails"));
            if (strA != null) {
                InstrumentUtil.addMetricEvent$default("PaymentMetaData", "getDeviceDetailsReady", activity, (String) null, (String) null, 24, (Object) null);
                return strA;
            }
            if (futureA == null) {
                return "{}";
            }
            String str = futureA.get();
            InstrumentUtil.addMetricEvent$default("PaymentMetaData", "deviceDetailsReturnedFromPersistentStorage", activity, (String) null, (String) null, 24, (Object) null);
            str.getClass();
            return str;
        } catch (Exception e2) {
            e2.toString();
            InstrumentUtil.addMetricEvent("getDeviceDetailsException", "PaymentMetaData", activity, "420", e.b(e2));
            return "{}";
        }
    }

    public final String b(Activity activity, AmazonPayTransactionMetadataRequest amazonPayTransactionMetadataRequest) {
        Intent intent = new Intent();
        intent.setData(Uri.parse("upi://pay"));
        intent.addCategory("android.intent.category.BROWSABLE");
        Gson gson = new Gson();
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("appDetails", gson.toJsonTree(a(activity, intent)).getAsJsonArray());
        jsonObject.add("deviceDetails", (JsonElement) GsonInstrumentation.fromJson(gson, a(activity, amazonPayTransactionMetadataRequest), JsonElement.class));
        String json = GsonInstrumentation.toJson(new Gson(), (JsonElement) jsonObject);
        json.getClass();
        return json;
    }

    @NotNull
    public final String getPaymentMetaData(@NotNull AmazonPayTransactionMetadataRequest amazonPayTransactionMetaDataRequest, @NotNull Activity activity) {
        Activity activity2;
        amazonPayTransactionMetaDataRequest.getClass();
        activity.getClass();
        try {
            String strB = b(activity, amazonPayTransactionMetaDataRequest);
            Charset charset = Charsets.UTF_8;
            byte[] bytes = strB.getBytes(charset);
            bytes.getClass();
            byte[] bArrEncode = Base64.encode(bytes, 11);
            bArrEncode.getClass();
            String str = new String(bArrEncode, charset);
            activity2 = activity;
            try {
                InstrumentUtil.addMetricEvent$default("paymentMetaDataFetched", "PaymentMetaData", activity2, (String) null, (String) null, 24, (Object) null);
                return str;
            } catch (Exception e2) {
                e = e2;
                Exception exc = e;
                InstrumentUtil.addMetricEvent("paymentMetadataException", "PaymentMetaData", activity2, "420", e.b(exc));
                exc.toString();
                return "";
            }
        } catch (Exception e3) {
            e = e3;
            activity2 = activity;
        }
    }

    public final boolean a() {
        Future future;
        return com.amazon.android.apay.commonlibrary.commonlib.service.a.f14632d && (future = com.amazon.android.apay.commonlibrary.commonlib.service.a.f14633e) != null && future.isDone();
    }

    public final List<AppDetails> a(Activity activity, Intent intent) {
        try {
            AppConfigManager appConfigManager = this.f14629a;
            Context applicationContext = activity.getApplicationContext();
            applicationContext.getClass();
            int i2 = appConfigManager.getConfigData(applicationContext, "UNKNOWN").getInt("maxSizeOfAppDetailsList");
            if (i2 == 0) {
                return EmptyList.f87280a;
            }
            DeviceUtil.f14636a.getClass();
            return CollectionsKt.w0(DeviceUtil.a(activity, intent), i2);
        } catch (Exception e2) {
            e2.toString();
            InstrumentUtil.addMetricEvent("getAppDetailsException", "PaymentMetaData", activity, "420", e.b(e2));
            return new ArrayList();
        }
    }

    public static final String a(PaymentMetaDataManager paymentMetaDataManager, Activity activity) {
        paymentMetaDataManager.getClass();
        activity.getClass();
        paymentMetaDataManager.getClass();
        String string = activity.getSharedPreferences("AMAZON_DEVICE_DETAILS_FILE", 0).getString("AMAZON_DEVICE_DETAILS", null);
        if (string == null) {
            return "{}";
        }
        String string2 = ((JsonObject) GsonInstrumentation.fromJson(new Gson(), string, JsonObject.class)).get("responseValue").toString();
        string2.getClass();
        Object objFromJson = GsonInstrumentation.fromJson(new Gson(), paymentMetaDataManager.a(string2, 0), (Class<Object>) JsonObject.class);
        objFromJson.getClass();
        JsonObject jsonObject = (JsonObject) objFromJson;
        jsonObject.addProperty("isStale", "true");
        String string3 = jsonObject.toString();
        string3.getClass();
        return string3;
    }

    public final Future<String> a(Activity activity) {
        try {
            return Executors.newSingleThreadExecutor().submit(new com.airbnb.lottie.e(1, this, activity));
        } catch (Exception e2) {
            e2.toString();
            return null;
        }
    }

    public final String a(Activity activity, long j2) {
        try {
            a aVar = new a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis < j2 && !((Boolean) aVar.invoke()).booleanValue()) {
                Thread.sleep(10L);
            }
        } catch (InterruptedException e2) {
            e2.toString();
            InstrumentUtil.addMetricEvent$default("PaymentMetaData", "boundServiceConnectionInterrupted", activity, (String) null, (String) null, 24, (Object) null);
        }
        if (!a()) {
            InstrumentUtil.addMetricEvent$default("PaymentMetaData", "getDeviceDetailsNotReady", activity, (String) null, (String) null, 24, (Object) null);
            return null;
        }
        Future future = com.amazon.android.apay.commonlibrary.commonlib.service.a.f14633e;
        future.getClass();
        String str = (String) future.get();
        InstrumentUtil.addMetricEvent$default("PaymentMetaData", "getDeviceDetailsReady", activity, (String) null, (String) null, 24, (Object) null);
        String string = ((JsonObject) GsonInstrumentation.fromJson(new Gson(), str, JsonObject.class)).get("responseValue").toString();
        string.getClass();
        return a(string, 0);
    }

    public final String a(String str, int i2) {
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        byte[] bArrDecode = Base64.decode(bytes, i2);
        bArrDecode.getClass();
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        return new String(bArrDecode, charset);
    }
}
