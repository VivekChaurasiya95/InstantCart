package com.amazon.android.apay.commonlibrary.commonlib.arcus;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.m;
import androidx.work.p;
import com.amazon.android.apay.commonlibrary.commonlib.utils.RemoteConfigurationManagerUtils;
import i.c;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/commonlib/arcus/AppConfigWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AppConfigWorker extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f14625e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppConfigWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f14625e = context;
    }

    @Override // androidx.work.Worker
    public final p doWork() {
        Context context = this.f14625e;
        try {
            RemoteConfigurationManagerUtils.f14638a.getClass();
            context.getClass();
            SharedPreferences sharedPreferences = context.getSharedPreferences("lpaconfig", 0);
            sharedPreferences.getClass();
            String string = sharedPreferences.getString(PaymentConstants.MERCHANT_ID, "ALL");
            string.getClass();
            RemoteConfigurationManagerUtils.a(context, string).sync(new c(context));
            return p.b();
        } catch (Exception e2) {
            e2.getMessage();
            return new m();
        }
    }
}
