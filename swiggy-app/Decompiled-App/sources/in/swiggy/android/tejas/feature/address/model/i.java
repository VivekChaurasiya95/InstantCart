package in.swiggy.android.tejas.feature.address.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends d {
    private String userId;

    public i(int i2) {
        super(0);
        this.userId = null;
    }

    public final String R() {
        return this.userId;
    }

    public final void S(String str) {
        this.userId = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.userId, ((i) obj).userId);
    }

    public final int hashCode() {
        String str = this.userId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("PostableAddress(userId=", this.userId, ")");
    }

    public i() {
        this(0);
    }
}
