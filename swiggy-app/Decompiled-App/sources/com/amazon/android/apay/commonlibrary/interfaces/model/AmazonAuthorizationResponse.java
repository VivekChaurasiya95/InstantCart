package com.amazon.android.apay.commonlibrary.interfaces.model;

import android.content.Intent;
import android.os.Bundle;
import com.amazon.android.apay.commonlibrary.interfaces.external.MerchantConstants;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \r2\u00020\u0001:\u0001\rB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonAuthorizationResponse;", "", "status", "", "authCode", "lwaClientId", "redirectUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAuthCode", "()Ljava/lang/String;", "getLwaClientId", "getRedirectUrl", "getStatus", "Companion", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AmazonAuthorizationResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("status")
    @NotNull
    public final String f14675a;

    @SerializedName("authCode")
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("lwaClientId")
    public final String f14676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("redirectUrl")
    public final String f14677d;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonAuthorizationResponse$Companion;", "", "()V", "fromIntent", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonAuthorizationResponse;", "data", "Landroid/content/Intent;", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AmazonAuthorizationResponse fromIntent(Intent data) {
            if (data != null) {
                try {
                    Bundle extras = data.getExtras();
                    extras.getClass();
                    if (extras.containsKey("AUTH_STATUS")) {
                        Bundle extras2 = data.getExtras();
                        extras2.getClass();
                        String string = extras2.getString("AUTH_STATUS");
                        string.getClass();
                        Bundle extras3 = data.getExtras();
                        extras3.getClass();
                        String string2 = extras3.getString("authCode");
                        Bundle extras4 = data.getExtras();
                        extras4.getClass();
                        String string3 = extras4.getString("lwaClientId");
                        Bundle extras5 = data.getExtras();
                        extras5.getClass();
                        return new AmazonAuthorizationResponse(string, string2, string3, extras5.getString(AuthorizationResponseParser.REDIRECT_URI_STATE));
                    }
                } catch (Exception unused) {
                    throw new AmazonPayError(MerchantConstants.AUTH_ERROR, "Error while reading authorization result");
                }
            }
            throw new AmazonPayError(MerchantConstants.AUTH_ERROR, "Intent passed is null or intent does not contain status extra");
        }

        public Companion() {
        }
    }

    public AmazonAuthorizationResponse(@NotNull String str, String str2, String str3, String str4) {
        str.getClass();
        this.f14675a = str;
        this.b = str2;
        this.f14676c = str3;
        this.f14677d = str4;
    }

    /* JADX INFO: renamed from: getAuthCode, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: getLwaClientId, reason: from getter */
    public final String getF14676c() {
        return this.f14676c;
    }

    /* JADX INFO: renamed from: getRedirectUrl, reason: from getter */
    public final String getF14677d() {
        return this.f14677d;
    }

    @NotNull
    /* JADX INFO: renamed from: getStatus, reason: from getter */
    public final String getF14675a() {
        return this.f14675a;
    }
}
