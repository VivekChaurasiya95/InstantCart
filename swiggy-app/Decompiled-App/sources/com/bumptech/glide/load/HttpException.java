package com.bumptech.glide.load;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class HttpException extends IOException {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15105a;

    public HttpException(String str, int i2, IOException iOException) {
        super(androidx.compose.ui.unit.a.i(i2, str, ", status code: "), iOException);
        this.f15105a = i2;
    }
}
