package in.swiggy.android.tejas.im.configs;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class p {
    private final String backgroundColor;

    public p(String str) {
        this.backgroundColor = str;
    }

    public final String a() {
        return this.backgroundColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Intrinsics.e(this.backgroundColor, ((p) obj).backgroundColor);
    }

    public final int hashCode() {
        String str = this.backgroundColor;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("ThemeConfig(backgroundColor=", this.backgroundColor, ")");
    }

    public p() {
        this(null);
    }
}
