package com.amazon.android.apay.commonlibrary.interfaces.model;

import java.util.HashMap;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012&\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0007¢\u0006\u0002\u0010\bR1\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/interfaces/model/AmazonPayTransactionRequest;", "", "paymentUrl", "", "(Ljava/lang/String;)V", "data", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "(Ljava/lang/String;Ljava/util/HashMap;)V", "getData", "()Ljava/util/HashMap;", "getPaymentUrl", "()Ljava/lang/String;", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AmazonPayTransactionRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f14683a;
    public final HashMap<String, Object> b;

    public AmazonPayTransactionRequest(@NotNull String str, HashMap<String, Object> map) {
        str.getClass();
        this.f14683a = str;
        this.b = map;
    }

    public final HashMap<String, Object> getData() {
        return this.b;
    }

    @NotNull
    /* JADX INFO: renamed from: getPaymentUrl, reason: from getter */
    public final String getF14683a() {
        return this.f14683a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AmazonPayTransactionRequest(@NotNull String str) {
        this(str, null);
        str.getClass();
    }
}
