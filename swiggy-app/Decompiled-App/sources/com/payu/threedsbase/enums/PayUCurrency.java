package com.payu.threedsbase.enums;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/payu/threedsbase/enums/PayUCurrency;", "", "", "getCurrency", "a", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "value", "INR", "3ds2-base-sdk-android_release"}, k = 1, mv = {1, 6, 0})
public enum PayUCurrency {
    INR;


    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String value = "₹";

    @NotNull
    /* JADX INFO: renamed from: getCurrency, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
