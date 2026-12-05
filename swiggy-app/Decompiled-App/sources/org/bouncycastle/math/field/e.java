package org.bouncycastle.math.field;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f89790a;

    public e(BigInteger bigInteger) {
        this.f89790a = bigInteger;
    }

    @Override // org.bouncycastle.math.field.a
    public final int a() {
        return 1;
    }

    @Override // org.bouncycastle.math.field.a
    public final BigInteger b() {
        return this.f89790a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.f89790a.equals(((e) obj).f89790a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f89790a.hashCode();
    }
}
