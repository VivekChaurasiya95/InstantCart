package com.bureau.devicefingerprint.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0011"}, d2 = {"Lcom/bureau/devicefingerprint/models/SuspiciousSignalCallback;", "", "onADBConnectedStatusChanged", "", "status", "", "onADBEnabledStatusChanged", "onAppCloningDetected", "onBootLoaderUnlocked", "onDebuggerStatusChanged", "onDeveloperModeStatusChanged", "onDeviceRooted", "onHookingStatusChanged", "onMockGpsStatusChanged", "onPackageDebuggable", "onVPNStatusChanged", "onVoiceCallDetected", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface SuspiciousSignalCallback {
    void onADBConnectedStatusChanged(boolean status);

    void onADBEnabledStatusChanged(boolean status);

    void onAppCloningDetected(boolean status);

    void onBootLoaderUnlocked(boolean status);

    void onDebuggerStatusChanged(boolean status);

    void onDeveloperModeStatusChanged(boolean status);

    void onDeviceRooted(boolean status);

    void onHookingStatusChanged(boolean status);

    void onMockGpsStatusChanged(boolean status);

    void onPackageDebuggable(boolean status);

    void onVPNStatusChanged(boolean status);

    void onVoiceCallDetected(boolean status);
}
