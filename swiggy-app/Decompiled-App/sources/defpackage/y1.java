package defpackage;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f91179a;
    public final Lazy b;

    public y1(Context context) {
        context.getClass();
        this.f91179a = context;
        this.b = LazyKt.lazy(new Function0<DevicePolicyManager>() { // from class: throw$LPT9
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                try {
                    Object systemService = this.b.f91179a.getSystemService("device_policy");
                    if (systemService instanceof DevicePolicyManager) {
                        return (DevicePolicyManager) systemService;
                    }
                    return null;
                } catch (Throwable th) {
                    ExceptionSafeExecutorKt.logError(th);
                    return null;
                }
            }
        });
    }

    public final int a() {
        try {
            DevicePolicyManager devicePolicyManager = (DevicePolicyManager) this.b.getF87262a();
            if (devicePolicyManager != null) {
                return devicePolicyManager.getStorageEncryptionStatus();
            }
            return -1;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return -1;
        }
    }
}
