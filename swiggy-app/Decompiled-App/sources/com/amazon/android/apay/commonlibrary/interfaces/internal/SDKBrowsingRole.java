package com.amazon.android.apay.commonlibrary.interfaces.internal;

import android.app.Activity;
import android.content.Context;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayTransactionRequest;
import in.juspay.hyper.constants.LogCategory;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J \u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u000f"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/interfaces/internal/SDKBrowsingRole;", "", "getBrowsingIntent", "", "", "amazonPayTransactionRequest", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonPayTransactionRequest;", LogCategory.CONTEXT, "Landroid/content/Context;", "startBrowsing", "", "activity", "Landroid/app/Activity;", "requestCode", "", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface SDKBrowsingRole {
    @NotNull
    Map<String, Object> getBrowsingIntent(@NotNull AmazonPayTransactionRequest amazonPayTransactionRequest, @NotNull Context context);

    void startBrowsing(@NotNull AmazonPayTransactionRequest amazonPayTransactionRequest, @NotNull Activity activity, int requestCode);
}
