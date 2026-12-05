package com.amazon.android.apay.commonlibrary.interfaces.model;

import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonPayAuthorizationRequest;", "", "clientId", "", "codeChallenge", "(Ljava/lang/String;Ljava/lang/String;)V", "additionalAuthScopes", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAdditionalAuthScopes", "()Ljava/util/List;", "getClientId", "()Ljava/lang/String;", "getCodeChallenge", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AmazonPayAuthorizationRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f14678a;

    @NotNull
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<String> f14679c;

    public AmazonPayAuthorizationRequest(@NotNull String str, @NotNull String str2, List<String> list) {
        str.getClass();
        str2.getClass();
        this.f14678a = str;
        this.b = str2;
        this.f14679c = list;
    }

    public final List<String> getAdditionalAuthScopes() {
        return this.f14679c;
    }

    @NotNull
    /* JADX INFO: renamed from: getClientId, reason: from getter */
    public final String getF14678a() {
        return this.f14678a;
    }

    @NotNull
    /* JADX INFO: renamed from: getCodeChallenge, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AmazonPayAuthorizationRequest(@NotNull String str, @NotNull String str2) {
        this(str, str2, null);
        str.getClass();
        str2.getClass();
    }
}
