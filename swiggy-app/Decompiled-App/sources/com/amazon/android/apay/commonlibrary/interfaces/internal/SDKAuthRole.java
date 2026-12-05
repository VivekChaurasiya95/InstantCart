package com.amazon.android.apay.commonlibrary.interfaces.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayAuthorizationRequest;
import in.juspay.hyper.constants.LogCategory;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J8\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0013"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/interfaces/internal/SDKAuthRole;", "", "getAuthorizationIntent", "Landroid/content/Intent;", "amazonPayAuthorizationRequest", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonPayAuthorizationRequest;", LogCategory.CONTEXT, "Landroid/content/Context;", "startAuth", "", "authScopes", "", "", "clientId", "codeChallenge", "activity", "Landroid/app/Activity;", "requestCode", "", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface SDKAuthRole {
    @NotNull
    Intent getAuthorizationIntent(@NotNull AmazonPayAuthorizationRequest amazonPayAuthorizationRequest, @NotNull Context context);

    void startAuth(List<String> authScopes, @NotNull String clientId, @NotNull String codeChallenge, @NotNull Activity activity, int requestCode);
}
