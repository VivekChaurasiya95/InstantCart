package org.bouncycastle.asn1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f89318a;
    public final byte[] b;

    public j(byte[] bArr) {
        this.f89318a = in.swiggy.android.widget.multisizemxn.item.n.x(bArr);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        return Arrays.equals(this.b, ((j) obj).b);
    }

    public final int hashCode() {
        return this.f89318a;
    }
}
