package com.amazon.android.apay.commonlibrary.commonlib.exception;

import android.app.Activity;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.newrelic.agent.android.agentdata.HexAttribute;
import in.juspay.hyper.constants.LogCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001J\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/commonlib/exception/ApayUncaughtExceptionHandler;", "Ljava/lang/Thread$UncaughtExceptionHandler;", LogCategory.CONTEXT, "Landroid/app/Activity;", "stitchingId", "", "(Landroid/app/Activity;Ljava/lang/String;)V", "getContext", "()Landroid/app/Activity;", "setContext", "(Landroid/app/Activity;)V", "prevDefaultExceptionHandler", "getStitchingId", "()Ljava/lang/String;", "setStitchingId", "(Ljava/lang/String;)V", "getPrevDefaultExceptionHandler", "tearDown", "", "uncaughtException", HexAttribute.HEX_ATTR_THREAD, "Ljava/lang/Thread;", "throwable", "", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ApayUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f14626a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f14627c;

    public /* synthetic */ ApayUncaughtExceptionHandler(Activity activity, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : activity, (i2 & 2) != 0 ? null : str);
    }

    /* JADX INFO: renamed from: getContext, reason: from getter */
    public final Activity getF14626a() {
        return this.f14626a;
    }

    /* JADX INFO: renamed from: getPrevDefaultExceptionHandler, reason: from getter */
    public final Thread.UncaughtExceptionHandler getF14627c() {
        return this.f14627c;
    }

    /* JADX INFO: renamed from: getStitchingId, reason: from getter */
    public final String getB() {
        return this.b;
    }

    public final void setContext(Activity activity) {
        this.f14626a = activity;
    }

    public final void setStitchingId(String str) {
        this.b = str;
    }

    public final void tearDown() {
        this.f14626a = null;
        this.f14627c = null;
        this.b = null;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(@NotNull Thread thread, @NotNull Throwable throwable) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        thread.getClass();
        throwable.getClass();
        try {
            if (StringsKt.K(throwable.toString(), "com.amazon.android.apay.commonlibrary", false)) {
                InstrumentUtil.addMetricEvent("CrashOccurred", "BusinessMetrics", this.b);
                InstrumentUtil.INSTANCE.logCrashEvents(throwable, this.b);
            }
            Activity activity = this.f14626a;
            if (activity != null) {
                activity.finish();
            }
            Thread.setDefaultUncaughtExceptionHandler(this.f14627c);
            uncaughtExceptionHandler = this.f14627c;
            if (uncaughtExceptionHandler == null) {
                return;
            }
        } catch (Exception unused) {
            Thread.setDefaultUncaughtExceptionHandler(this.f14627c);
            uncaughtExceptionHandler = this.f14627c;
            if (uncaughtExceptionHandler == null) {
                return;
            }
        } catch (Throwable th) {
            Thread.setDefaultUncaughtExceptionHandler(this.f14627c);
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f14627c;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, throwable);
            }
            throw th;
        }
        uncaughtExceptionHandler.uncaughtException(thread, throwable);
    }

    public ApayUncaughtExceptionHandler(Activity activity, String str) {
        this.f14626a = activity;
        this.b = str;
        this.f14627c = Thread.getDefaultUncaughtExceptionHandler();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApayUncaughtExceptionHandler() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
