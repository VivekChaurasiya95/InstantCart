package com.phonepe.intent.sdk.api;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class TransactionRequestBuilder {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final TransactionRequest.TransactionRequestBuilder f25343irjuc = new TransactionRequest.TransactionRequestBuilder();

    public TransactionRequest build() {
        return this.f25343irjuc.build();
    }

    public TransactionRequestBuilder setChecksum(@NonNull String str) {
        this.f25343irjuc.setChecksum(str);
        return this;
    }

    public TransactionRequestBuilder setData(@NonNull String str) {
        this.f25343irjuc.setData(str);
        return this;
    }

    public TransactionRequestBuilder setHeaders(@NonNull HashMap<String, String> map) {
        this.f25343irjuc.setHeaders(map);
        return this;
    }

    public TransactionRequestBuilder setRedirectUrl(@NonNull String str) {
        this.f25343irjuc.setRedirectUrl(str);
        return this;
    }

    public TransactionRequestBuilder setUrl(@NonNull String str) {
        this.f25343irjuc.setUrl(str);
        return this;
    }
}
