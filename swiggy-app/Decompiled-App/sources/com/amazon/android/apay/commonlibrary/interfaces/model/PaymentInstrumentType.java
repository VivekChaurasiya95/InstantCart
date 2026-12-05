package com.amazon.android.apay.commonlibrary.interfaces.model;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/interfaces/model/PaymentInstrumentType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "getType", "AMAZON_PAY_WALLET", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum PaymentInstrumentType {
    AMAZON_PAY_WALLET("AMAZON_PAY_WALLET");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f14690a;

    PaymentInstrumentType(String str) {
        this.f14690a = str;
    }

    @NotNull
    /* JADX INFO: renamed from: getType, reason: from getter */
    public final String getF14690a() {
        return this.f14690a;
    }

    @NotNull
    public final String getValue() {
        return this.f14690a;
    }
}
