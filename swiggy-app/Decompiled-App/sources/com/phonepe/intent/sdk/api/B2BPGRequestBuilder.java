package com.phonepe.intent.sdk.api;

import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0002J*\u0010\r\u001a\u00020\u00002\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\nj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u000bJ\u0006\u0010\u000f\u001a\u00020\u000e¨\u0006\u0012"}, d2 = {"Lcom/phonepe/intent/sdk/api/B2BPGRequestBuilder;", "", "", "checksum", "setChecksum", "data", "setData", "apiUrl", "setUrl", "callbackUrl", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "headers", "setHeaders", "Lcom/phonepe/intent/sdk/api/B2BPGRequest;", "build", "<init>", "()V", "IntentSDK_release"}, k = 1, mv = {1, 6, 0})
public final class B2BPGRequestBuilder {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    @NotNull
    public final B2BPGRequest.Builder f25326irjuc = new B2BPGRequest.Builder();

    @NotNull
    public final B2BPGRequest build() {
        return this.f25326irjuc.build();
    }

    @NotNull
    public final B2BPGRequestBuilder callbackUrl(@NotNull String callbackUrl) {
        callbackUrl.getClass();
        this.f25326irjuc.callbackUrl(callbackUrl);
        return this;
    }

    @NotNull
    public final B2BPGRequestBuilder setChecksum(@NotNull String checksum) {
        checksum.getClass();
        this.f25326irjuc.checksum(checksum);
        return this;
    }

    @NotNull
    public final B2BPGRequestBuilder setData(@NotNull String data) {
        data.getClass();
        this.f25326irjuc.data(data);
        return this;
    }

    @NotNull
    public final B2BPGRequestBuilder setHeaders(@NotNull HashMap<String, String> headers) {
        headers.getClass();
        this.f25326irjuc.headers(headers);
        return this;
    }

    @NotNull
    public final B2BPGRequestBuilder setUrl(@NotNull String apiUrl) {
        apiUrl.getClass();
        this.f25326irjuc.apiUrl(apiUrl);
        return this;
    }
}
