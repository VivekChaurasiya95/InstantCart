package com.amazon.android.apay.commonlibrary.instrumentationlib.logger;

import androidx.camera.camera2.internal.compat.c;
import androidx.camera.core.processing.concurrent.f;
import androidx.work.ExistingWorkPolicy;
import androidx.work.t;
import androidx.work.u;
import com.amazon.android.apay.commonlibrary.instrumentationlib.utils.SingletonHolder;
import com.amazon.android.apay.commonlibrary.instrumentationlib.utils.UtilsHelper;
import com.amazon.android.apay.commonlibrary.instrumentationlib.writer.a;
import com.amazon.android.apay.commonlibrary.interfaces.model.ClientSdkData;
import com.newrelic.agent.android.HttpHeaders;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsui.constants.UIConstant;
import defpackage.i;
import java.io.File;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J2\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006J\"\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\u0016\u0010\u0018\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0002R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/instrumentationlib/logger/KuberMetricEventsLogger;", "", "clientSdkData", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/ClientSdkData;", "(Lcom/amazon/android/apay/commonlibrary/interfaces/model/ClientSdkData;)V", "TAG", "", "kotlin.jvm.PlatformType", "fileWriter", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/writer/PrivateAppFileWriter;", "myExecutor", "Ljava/util/concurrent/ExecutorService;", "publisher", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/publisher/EventsPublisher;", "sessionId", "addMetricEvent", "", LoggingConstants.THREE_DS_EVENT, HttpHeaders.OPERATION_NAME, "reasonCode", "stackTrace", "stitchingId", "addMetricEventHelper", "data", "findCurrentActiveFile", "listOfFiles", "", "writeToCurrentActiveFile", "currentActiveFile", "Companion", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class KuberMetricEventsLogger {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14657a;

    @NotNull
    public final ExecutorService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f14658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final a f14659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final com.amazon.android.apay.commonlibrary.instrumentationlib.publisher.a f14660e;

    public KuberMetricEventsLogger(@NotNull ClientSdkData clientSdkData) {
        clientSdkData.getClass();
        this.f14657a = "KuberMetricEventsLogger";
        this.f14658c = com.amazon.android.apay.commonlibrary.instrumentationlib.utils.a.b.getInstance(clientSdkData).f14664a;
        this.f14659d = new a(clientSdkData.getB());
        this.f14660e = new com.amazon.android.apay.commonlibrary.instrumentationlib.publisher.a(clientSdkData);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        this.b = executorServiceNewSingleThreadExecutor;
        Runtime.getRuntime().addShutdownHook(new Thread(new i(this, 8)));
    }

    public static final void a(String str, String str2, KuberMetricEventsLogger kuberMetricEventsLogger, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        kuberMetricEventsLogger.getClass();
        str4.getClass();
        str5.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(LoggingConstants.THREE_DS_EVENT, str);
            jSONObject.put("operation", str2);
            jSONObject.put("sessionId", kuberMetricEventsLogger.f14658c);
            if (str3 != null) {
                jSONObject.put("stitchingId", str3);
            }
            jSONObject.put("timestamp", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US).format(new Date()));
            jSONObject.put("reasonCode", str4);
            jSONObject.put("stackTrace", str5);
            kuberMetricEventsLogger.a(JSONObjectInstrumentation.toString(jSONObject) + '\n');
        } catch (Exception e2) {
            String str6 = kuberMetricEventsLogger.f14657a;
            e2.toString();
            Objects.toString(e2.getCause());
        }
    }

    public static /* synthetic */ void addMetricEvent$default(KuberMetricEventsLogger kuberMetricEventsLogger, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str5 = null;
        }
        kuberMetricEventsLogger.addMetricEvent(str, str2, str3, str4, str5);
    }

    public final void addMetricEvent(@NotNull String event, @NotNull String operationName, String stitchingId) {
        event.getClass();
        operationName.getClass();
        this.b.execute(new c(event, operationName, this, stitchingId, 5));
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/instrumentationlib/logger/KuberMetricEventsLogger$Companion;", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/utils/SingletonHolder;", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/logger/KuberMetricEventsLogger;", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/ClientSdkData;", "()V", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion extends SingletonHolder<KuberMetricEventsLogger, ClientSdkData> {

        @Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<ClientSdkData, KuberMetricEventsLogger> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f14661a = new a();

            public a() {
                super(1, KuberMetricEventsLogger.class, "<init>", "<init>(Lcom/amazon/android/apay/commonlibrary/interfaces/model/ClientSdkData;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                ClientSdkData clientSdkData = (ClientSdkData) obj;
                clientSdkData.getClass();
                return new KuberMetricEventsLogger(clientSdkData);
            }
        }

        public Companion() {
            super(a.f14661a);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ void addMetricEvent$default(KuberMetricEventsLogger kuberMetricEventsLogger, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str3 = null;
        }
        kuberMetricEventsLogger.addMetricEvent(str, str2, str3);
    }

    public final void addMetricEvent(@NotNull String event, @NotNull String operationName, @NotNull String reasonCode, @NotNull String stackTrace, String stitchingId) {
        androidx.compose.ui.unit.a.D(event, operationName, reasonCode, stackTrace);
        this.b.execute(new f(event, operationName, this, stitchingId, reasonCode, stackTrace, 2));
    }

    public static final void a(String str, String str2, KuberMetricEventsLogger kuberMetricEventsLogger, String str3) {
        str.getClass();
        str2.getClass();
        kuberMetricEventsLogger.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(LoggingConstants.THREE_DS_EVENT, str);
            jSONObject.put("operation", str2);
            jSONObject.put("sessionId", kuberMetricEventsLogger.f14658c);
            if (str3 != null) {
                jSONObject.put("stitchingId", str3);
            }
            jSONObject.put("timestamp", new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US).format(new Date()));
            kuberMetricEventsLogger.a(JSONObjectInstrumentation.toString(jSONObject) + '\n');
        } catch (Exception e2) {
            String str4 = kuberMetricEventsLogger.f14657a;
            e2.toString();
            Objects.toString(e2.getCause());
        }
    }

    public static final void a(KuberMetricEventsLogger kuberMetricEventsLogger) {
        kuberMetricEventsLogger.getClass();
        kuberMetricEventsLogger.b.shutdown();
    }

    public final void a(String str) {
        synchronized (this) {
            ArrayList arrayListA = this.f14659d.a("MetricEvent");
            UtilsHelper utilsHelper = UtilsHelper.f14665a;
            a aVar = this.f14659d;
            utilsHelper.getClass();
            UtilsHelper.b(arrayListA, aVar, "MetricEvent");
            a(a(arrayListA), str);
        }
    }

    public final void a(String str, String str2) {
        this.f14659d.d(str, str2, "MetricEvent");
        a aVar = this.f14659d;
        aVar.getClass();
        if (new File(aVar.f14674a, str).length() >= UIConstant.DOUBLE_CLICK_TIME_INTERVAL) {
            UtilsHelper utilsHelper = UtilsHelper.f14665a;
            a aVar2 = this.f14659d;
            utilsHelper.getClass();
            UtilsHelper.a(aVar2, str, "MetricEvent");
        }
        com.amazon.android.apay.commonlibrary.instrumentationlib.publisher.a aVar3 = this.f14660e;
        aVar3.getClass();
        TimeUnit timeUnit = TimeUnit.MINUTES;
        timeUnit.getClass();
        aVar3.f14662a.c("MetricEventsRecordsPublisherWorker", ExistingWorkPolicy.REPLACE, (u) ((t) aVar3.a("MetricEvent").f(5L, timeUnit)).b()).getClass();
    }

    public final String a(List<String> list) {
        long time = new Timestamp(System.currentTimeMillis()).getTime();
        for (String str : list) {
            a aVar = this.f14659d;
            aVar.getClass();
            str.getClass();
            long jLastModified = new File(aVar.f14674a, str).lastModified();
            if (StringsKt.K(str, AbstractFileStore.TMP_SUFFIX, false) && time - jLastModified < 240000) {
                return str;
            }
        }
        return "MetricEvent-" + new Timestamp(System.currentTimeMillis()) + AbstractFileStore.TMP_SUFFIX;
    }
}
