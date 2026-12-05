package com.amazon.android.apay.commonlibrary.role;

import android.app.Activity;
import com.amazon.android.apay.commonlibrary.commonlib.manager.PaymentMetaDataManager;
import com.amazon.android.apay.commonlibrary.interfaces.internal.SDKPaymentMetadataRole;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayTransactionMetadataRequest;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/role/SDKPaymentMetadataRoleImpl;", "Lcom/amazon/android/apay/commonlibrary/interfaces/internal/SDKPaymentMetadataRole;", "()V", "fetchPaymentMetadata", "", "amazonPayTransactionMetaDataRequest", "Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonPayTransactionMetadataRequest;", "activity", "Landroid/app/Activity;", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SDKPaymentMetadataRoleImpl implements SDKPaymentMetadataRole {
    @Override // com.amazon.android.apay.commonlibrary.interfaces.internal.SDKPaymentMetadataRole
    @NotNull
    public String fetchPaymentMetadata(@NotNull AmazonPayTransactionMetadataRequest amazonPayTransactionMetaDataRequest, @NotNull Activity activity) {
        amazonPayTransactionMetaDataRequest.getClass();
        activity.getClass();
        return new PaymentMetaDataManager().getPaymentMetaData(amazonPayTransactionMetaDataRequest, activity);
    }
}
