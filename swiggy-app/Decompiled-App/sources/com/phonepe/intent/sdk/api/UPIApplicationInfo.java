package com.phonepe.intent.sdk.api;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.payu.threeDS2.constants.LoggingConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/phonepe/intent/sdk/api/UPIApplicationInfo;", "", "", "irjuc", "Ljava/lang/String;", "getPackageName", "()Ljava/lang/String;", RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, "cqqlq", "getApplicationName", "applicationName", "", "chmha", "J", "getVersion", "()J", LoggingConstants.VERSION_KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "IntentSDK_release"}, k = 1, mv = {1, 6, 0})
@MerchantAPI
public final class UPIApplicationInfo {

    /* JADX INFO: renamed from: chmha, reason: collision with root package name and from kotlin metadata */
    public final long version;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final String applicationName;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public final String packageName;

    public UPIApplicationInfo(@NotNull String str, @NotNull String str2, long j2) {
        str.getClass();
        str2.getClass();
        this.packageName = str;
        this.applicationName = str2;
        this.version = j2;
    }

    @NotNull
    public final String getApplicationName() {
        return this.applicationName;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    public final long getVersion() {
        return this.version;
    }
}
