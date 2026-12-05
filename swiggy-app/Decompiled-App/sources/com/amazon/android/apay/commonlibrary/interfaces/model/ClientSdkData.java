package com.amazon.android.apay.commonlibrary.interfaces.model;

import android.content.Context;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyper.constants.LogCategory;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/interfaces/model/ClientSdkData;", "", "clientId", "", LogCategory.CONTEXT, "Landroid/content/Context;", AnalyticsAttribute.APP_NAME_ATTRIBUTE, "appVersion", "appMetadata", "(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppMetadata", "()Ljava/lang/String;", "getAppName", "getAppVersion", "getClientId", "getContext", "()Landroid/content/Context;", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ClientSdkData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f14686a;

    @NotNull
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14689e;

    public ClientSdkData(@NotNull String str, @NotNull Context context, String str2, String str3, String str4) {
        str.getClass();
        context.getClass();
        this.f14686a = str;
        this.b = context;
        this.f14687c = str2;
        this.f14688d = str3;
        this.f14689e = str4;
    }

    /* JADX INFO: renamed from: getAppMetadata, reason: from getter */
    public final String getF14689e() {
        return this.f14689e;
    }

    /* JADX INFO: renamed from: getAppName, reason: from getter */
    public final String getF14687c() {
        return this.f14687c;
    }

    /* JADX INFO: renamed from: getAppVersion, reason: from getter */
    public final String getF14688d() {
        return this.f14688d;
    }

    @NotNull
    /* JADX INFO: renamed from: getClientId, reason: from getter */
    public final String getF14686a() {
        return this.f14686a;
    }

    @NotNull
    /* JADX INFO: renamed from: getContext, reason: from getter */
    public final Context getB() {
        return this.b;
    }
}
