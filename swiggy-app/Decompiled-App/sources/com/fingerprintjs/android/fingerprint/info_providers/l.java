package com.fingerprintjs.android.fingerprint.info_providers;

import android.app.KeyguardManager;
import android.app.admin.DevicePolicyManager;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DevicePolicyManager f16449a;
    public final KeyguardManager b;

    public l(DevicePolicyManager devicePolicyManager, KeyguardManager keyguardManager) {
        this.f16449a = devicePolicyManager;
        this.b = keyguardManager;
    }

    public final String a() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProviderImpl$encryptionStatus$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                DevicePolicyManager devicePolicyManager = this.b.f16449a;
                devicePolicyManager.getClass();
                int storageEncryptionStatus = devicePolicyManager.getStorageEncryptionStatus();
                if (storageEncryptionStatus == 0) {
                    return "unsupported";
                }
                if (storageEncryptionStatus == 1) {
                    return "inactive";
                }
                if (storageEncryptionStatus == 2) {
                    return "activating";
                }
                if (storageEncryptionStatus != 3) {
                    return storageEncryptionStatus != 5 ? "" : "active_per_user";
                }
                return "active";
            }
        });
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public final boolean b() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<Boolean>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProviderImpl$isPinSecurityEnabled$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KeyguardManager keyguardManager = this.b.b;
                keyguardManager.getClass();
                return Boolean.valueOf(keyguardManager.isKeyguardSecure());
            }
        });
        Boolean bool = Boolean.FALSE;
        if (objG instanceof Result.Failure) {
            objG = bool;
        }
        return ((Boolean) objG).booleanValue();
    }

    public final List c() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, DeviceSecurityInfoProviderImpl$securityProvidersData$1.b);
        EmptyList emptyList = EmptyList.f87280a;
        if (objG instanceof Result.Failure) {
            objG = emptyList;
        }
        return (List) objG;
    }
}
