package com.amazon.android.apay.commonlibrary.interfaces.model;

import androidx.compose.ui.unit.a;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.LoggingConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/interfaces/model/AppDetails;", "", RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME, "", "applicationName", LoggingConstants.VERSION_KEY, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApplicationName", "()Ljava/lang/String;", "getPackageName", "getVersion", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AppDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME)
    @NotNull
    public final String f14684a;

    @SerializedName("applicationName")
    @NotNull
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName(LoggingConstants.VERSION_KEY)
    @NotNull
    public final String f14685c;

    public AppDetails(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        a.u(str, str2, str3);
        this.f14684a = str;
        this.b = str2;
        this.f14685c = str3;
    }

    @NotNull
    /* JADX INFO: renamed from: getApplicationName, reason: from getter */
    public final String getB() {
        return this.b;
    }

    @NotNull
    /* JADX INFO: renamed from: getPackageName, reason: from getter */
    public final String getF14684a() {
        return this.f14684a;
    }

    @NotNull
    /* JADX INFO: renamed from: getVersion, reason: from getter */
    public final String getF14685c() {
        return this.f14685c;
    }
}
