package com.amazon.android.apay.commonlibrary.instrumentationlib.worker;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.m;
import androidx.work.p;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.security.a;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.hyper.constants.LogCategory;
import java.security.Provider;
import java.security.Security;
import javax.net.ssl.SSLContext;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/instrumentationlib/worker/SecurityProviderWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "", "adjustGmsCoreProviderPriority", "()V", "Landroid/content/Context;", "Companion", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SecurityProviderWorker extends Worker {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f14673e;

    static {
        q.a(SecurityProviderWorker.class).f();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecurityProviderWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.f14673e = context;
    }

    public final void a() {
        Provider provider = Security.getProvider("GmsCore_OpenSSL");
        try {
            Security.removeProvider("GmsCore_OpenSSL");
            Security.insertProviderAt(provider, Security.getProviders().length);
        } catch (Exception e2) {
            e2.getMessage();
        }
        SSLContext.getInstance(APIConstants.TLS).getProvider().getName();
    }

    @Override // androidx.work.Worker
    public final p doWork() {
        if (Security.getProvider("GmsCore_OpenSSL") != null) {
            return p.b();
        }
        try {
            a.a(this.f14673e);
            a();
        } catch (GooglePlayServicesNotAvailableException unused) {
            return new m();
        } catch (GooglePlayServicesRepairableException unused2) {
        }
        return p.b();
    }
}
