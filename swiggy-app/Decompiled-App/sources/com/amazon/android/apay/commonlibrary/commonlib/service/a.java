package com.amazon.android.apay.commonlibrary.commonlib.service;

import PrefetchAgreementWallet.b;
import PrefetchAgreementWallet.c;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import androidx.activity.o;
import com.airbnb.lottie.e;
import com.amazon.android.apay.commonlibrary.commonlib.utils.InstrumentUtil;
import com.amazon.android.apay.commonlibrary.commonlib.utils.MshopUtil;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements ServiceConnection {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c f14631c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f14632d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Future f14633e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14634a;
    public final ExecutorService b;

    /* JADX INFO: renamed from: com.amazon.android.apay.commonlibrary.commonlib.service.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R6\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\tR*\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\n8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u000eR&\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/commonlib/service/BoundServiceConnection$Companion;", "", "()V", "<set-?>", "Ljava/util/concurrent/Future;", "", "deviceDetailsFuture", "getDeviceDetailsFuture$annotations", "getDeviceDetailsFuture", "()Ljava/util/concurrent/Future;", "LPrefetchAgreementWallet/PrefetchAgreementWalletInterface;", "globalBinderObject", "getGlobalBinderObject$annotations", "getGlobalBinderObject", "()LPrefetchAgreementWallet/PrefetchAgreementWalletInterface;", "", "isBoundServiceConnected", "isBoundServiceConnected$annotations", "()Z", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public final class C0023a {
    }

    static {
        new C0023a();
    }

    public a(Context context) {
        this.f14634a = context;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        this.b = executorServiceNewSingleThreadExecutor;
        Runtime.getRuntime().addShutdownHook(new Thread(new o(this, 27)));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c cVar;
        f14632d = true;
        int i2 = b.f33a;
        if (iBinder == null) {
            cVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("PrefetchAgreementWallet.PrefetchAgreementWalletInterface");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof c)) {
                PrefetchAgreementWallet.a aVar = new PrefetchAgreementWallet.a();
                aVar.f32a = iBinder;
                cVar = aVar;
            } else {
                cVar = (c) iInterfaceQueryLocalInterface;
            }
        }
        f14631c = cVar;
        f14633e = this.b.submit(new e(2, MshopUtil.a(this.f14634a), this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        InstrumentUtil.addMetricEvent$default("boundOnServiceDisConnected", "BoundService", this.f14634a, (String) null, (String) null, 24, (Object) null);
        f14631c = null;
        f14632d = false;
    }
}
