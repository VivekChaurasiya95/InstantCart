package com.amazon.android.apay.commonlibrary.interfaces.internal;

import android.app.Activity;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayTransactionMetadataRequest;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/interfaces/internal/SDKPaymentMetadataRole;", "", "fetchPaymentMetadata", "", "amazonPayTransactionMetaDataRequest", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonPayTransactionMetadataRequest;", "activity", "Landroid/app/Activity;", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface SDKPaymentMetadataRole {
    @NotNull
    String fetchPaymentMetadata(@NotNull AmazonPayTransactionMetadataRequest amazonPayTransactionMetaDataRequest, @NotNull Activity activity);
}
