package in.swiggy.android.dishkit;

import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f43896a;

    public t(HashMap map) {
        this.f43896a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && this.f43896a.equals(((t) obj).f43896a);
    }

    public final int hashCode() {
        return this.f43896a.hashCode() - 813283275;
    }

    public final String toString() {
        return "LaunchCart(type=web_cart, meta=" + this.f43896a + ")";
    }
}
