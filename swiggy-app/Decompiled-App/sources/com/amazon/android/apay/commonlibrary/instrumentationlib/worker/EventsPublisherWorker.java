package com.amazon.android.apay.commonlibrary.instrumentationlib.worker;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.g;
import androidx.work.p;
import com.amazon.android.apay.commonlibrary.instrumentationlib.clients.HttpsClient;
import com.amazon.android.apay.commonlibrary.instrumentationlib.utils.UtilsHelper;
import com.amazon.android.apay.commonlibrary.instrumentationlib.writer.a;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.payu.threeDS2.constants.LoggingConstants;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.constants.LogSubCategory;
import java.io.File;
import java.sql.Timestamp;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001+B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*¨\u0006,"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/instrumentationlib/worker/EventsPublisherWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "", "file", "", "checkWhetherFileNeedsToBeUploaded", "(Ljava/lang/String;)Z", "createEventsMetadataPayload", "(Landroidx/work/WorkerParameters;)Ljava/lang/String;", "", "responseCode", AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, "", "deleteFileIfSuccess", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "", "aesEncryptedObject", "enrichDataWithIvAndSessionKey", "(Ljava/util/Map;)Ljava/lang/String;", "getAmazonShoppingIndiaAppVersion", "()Ljava/lang/String;", "getEndpoint", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/encryptor/Encryptor;", "aesEncryptor", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/encryptor/Encryptor;", "clientId", "Ljava/lang/String;", "Landroid/content/Context;", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/writer/PrivateAppFileWriter;", "fileWriter", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/writer/PrivateAppFileWriter;", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/clients/HttpsClient;", "httpsClient", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/clients/HttpsClient;", "sessionId", "Landroidx/work/WorkerParameters;", "Companion", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class EventsPublisherWorker extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f14666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WorkerParameters f14667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HttpsClient f14668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f14669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f14670i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.amazon.android.apay.commonlibrary.instrumentationlib.encryptor.a f14671j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f14672k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventsPublisherWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f14666e = context;
        this.f14667f = workerParameters;
        this.f14668g = new HttpsClient();
        this.f14670i = new a(context);
        g gVar = workerParameters.b;
        String strValueOf = String.valueOf(gVar.b("clientId"));
        this.f14672k = strValueOf;
        this.f14671j = new com.amazon.android.apay.commonlibrary.instrumentationlib.encryptor.a(strValueOf);
        this.f14669h = String.valueOf(gVar.b(LoggingConstants.THREE_DS_EVENT));
    }

    public static String b(Map map) {
        StringBuilder sb = new StringBuilder();
        sb.append(((String) map.get("iv")) + '\n');
        sb.append(((String) map.get("encryptedSessionKey")) + '\n');
        sb.append(((String) map.get("encryptedData")) + '\n');
        sb.append(((String) map.get("clientId")) + '\n');
        return sb.toString();
    }

    public final String a(WorkerParameters workerParameters) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sessionId", (Object) null);
        Context context = this.f14666e;
        jSONObject.put("appId", context.getPackageName());
        jSONObject.put("brand", Build.BRAND);
        jSONObject.put(LogSubCategory.Context.DEVICE, Build.DEVICE);
        jSONObject.put("buildId", Build.ID);
        jSONObject.put("clientId", this.f14672k);
        jSONObject.put("clientSdkVersion", workerParameters.b.b("clientSdkVersion"));
        g gVar = workerParameters.b;
        jSONObject.put("clientSdkName", gVar.b("clientSdkName"));
        jSONObject.put("clientAdditionalMetadata", gVar.b("clientAdditionalMetadata"));
        jSONObject.put("instrumentationSdkVersion", "L.1.3.8");
        try {
            str = context.getPackageManager().getPackageInfo("in.amazon.mShop.android.shopping", 0).versionName;
            str.getClass();
        } catch (PackageManager.NameNotFoundException unused) {
            str = "mshopNotInstalled";
        }
        jSONObject.put("mshopVersion", str);
        jSONObject.put("product", Build.PRODUCT);
        jSONObject.put("releaseVersion", Build.VERSION.RELEASE);
        jSONObject.put("sdkVersion", Build.VERSION.SDK_INT);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    @Override // androidx.work.Worker
    public final p doWork() {
        HttpsClient httpsClient;
        a aVar = this.f14670i;
        String str = this.f14669h;
        Iterator it = aVar.a(str).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            httpsClient = this.f14668g;
            if (!zHasNext) {
                break;
            }
            String strA = (String) it.next();
            try {
                long time = new Timestamp(System.currentTimeMillis()).getTime();
                strA.getClass();
                long jLastModified = new File(aVar.f14674a, strA).lastModified();
                if (StringsKt.K(strA, ".log", false) || time - jLastModified > 240000) {
                    if (StringsKt.K(strA, AbstractFileStore.TMP_SUFFIX, false)) {
                        UtilsHelper.f14665a.getClass();
                        strA = UtilsHelper.a(aVar, strA, str);
                    }
                    Integer numA = httpsClient.a(str.equals("MetricEvent") ? "https://amazonpay.amazon.in/v3/sdk/metric-events" : "https://amazonpay.amazon.in/v3/sdk/crash-events", strA, b(this.f14671j.a(a(this.f14667f) + '\n' + aVar.e(strA, str))));
                    if (numA != null && (numA.intValue() / 100 == 2 || numA.intValue() / 100 == 4)) {
                        aVar.b(strA, str);
                    }
                    Thread.sleep(1000L);
                }
            } catch (Exception e2) {
                e2.toString();
                Objects.toString(e2.getCause());
            }
        }
        HttpsURLConnection httpsURLConnection = httpsClient.f14650a;
        if (httpsURLConnection != null) {
            httpsURLConnection.disconnect();
        }
        return p.b();
    }
}
