package com.google.android.gms.common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f20820c;

    public k(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f20820c = bArr;
    }

    @Override // com.google.android.gms.common.j
    public final byte[] d() {
        return this.f20820c;
    }
}
