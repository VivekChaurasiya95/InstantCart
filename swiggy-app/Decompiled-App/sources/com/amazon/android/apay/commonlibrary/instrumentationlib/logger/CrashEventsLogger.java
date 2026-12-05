package com.amazon.android.apay.commonlibrary.instrumentationlib.logger;

import androidx.work.ExistingWorkPolicy;
import androidx.work.u;
import com.amazon.android.apay.commonlibrary.instrumentationlib.utils.SingletonHolder;
import com.amazon.android.apay.commonlibrary.instrumentationlib.utils.UtilsHelper;
import com.amazon.android.apay.commonlibrary.instrumentationlib.writer.a;
import com.amazon.android.apay.commonlibrary.interfaces.model.ClientSdkData;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\u0011\u001a\u00020\u0006H\u0002J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/instrumentationlib/logger/CrashEventsLogger;", "", "clientSdkData", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/ClientSdkData;", "(Lcom/amazon/android/apay/commonlibrary/interfaces/model/ClientSdkData;)V", "TAG", "", "kotlin.jvm.PlatformType", "fileWriter", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/writer/PrivateAppFileWriter;", "publisher", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/publisher/EventsPublisher;", "sessionId", "createCrashData", "stackTrace", "currentTime", "stitchingId", "getCurrentFileName", "logCrashEvent", "", "throwable", "", "Companion", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class CrashEventsLogger {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f14653a;

    @NotNull
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final com.amazon.android.apay.commonlibrary.instrumentationlib.publisher.a f14654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14655d;

    public CrashEventsLogger(@NotNull ClientSdkData clientSdkData) {
        clientSdkData.getClass();
        this.f14655d = "CrashEventsLogger";
        this.f14653a = com.amazon.android.apay.commonlibrary.instrumentationlib.utils.a.b.getInstance(clientSdkData).f14664a;
        this.b = new a(clientSdkData.getB());
        this.f14654c = new com.amazon.android.apay.commonlibrary.instrumentationlib.publisher.a(clientSdkData);
    }

    public static /* synthetic */ void logCrashEvent$default(CrashEventsLogger crashEventsLogger, Throwable th, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        crashEventsLogger.logCrashEvent(th, str);
    }

    public final void logCrashEvent(@NotNull Throwable throwable, String stitchingId) {
        throwable.getClass();
        try {
            String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US).format(new Date());
            String strB = e.b(throwable);
            str.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sessionId", this.f14653a);
            if (stitchingId != null) {
                jSONObject.put("stitchingId", stitchingId);
            }
            jSONObject.put("timestamp", str);
            jSONObject.put("stackTrace", strB);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            ArrayList arrayListA = this.b.a("CrashEvent");
            UtilsHelper utilsHelper = UtilsHelper.f14665a;
            a aVar = this.b;
            utilsHelper.getClass();
            UtilsHelper.b(arrayListA, aVar, "CrashEvent");
            this.b.d("CrashEvent-" + this.f14653a + ".log", string, "CrashEvent");
            com.amazon.android.apay.commonlibrary.instrumentationlib.publisher.a aVar2 = this.f14654c;
            aVar2.getClass();
            aVar2.f14662a.c("CrashEventsRecordsPublisherWorker", ExistingWorkPolicy.REPLACE, (u) aVar2.a("CrashEvent").b()).getClass();
        } catch (Exception e2) {
            Objects.toString(throwable);
            e2.toString();
            Objects.toString(e2.getCause());
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/instrumentationlib/logger/CrashEventsLogger$Companion;", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/utils/SingletonHolder;", "Lcom/amazon/android/apay/commonlibrary/instrumentationlib/logger/CrashEventsLogger;", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/ClientSdkData;", "()V", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion extends SingletonHolder<CrashEventsLogger, ClientSdkData> {

        @Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<ClientSdkData, CrashEventsLogger> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f14656a = new a();

            public a() {
                super(1, CrashEventsLogger.class, "<init>", "<init>(Lcom/amazon/android/apay/commonlibrary/interfaces/model/ClientSdkData;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public Object invoke(Object obj) {
                ClientSdkData clientSdkData = (ClientSdkData) obj;
                clientSdkData.getClass();
                return new CrashEventsLogger(clientSdkData);
            }
        }

        public Companion() {
            super(a.f14656a);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
