package in.swiggy.android.search.navigation.tabs.compose;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63402a;

    public f(String str) {
        str.getClass();
        this.f63402a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f63402a, ((f) obj).f63402a);
    }

    public final int hashCode() {
        return this.f63402a.hashCode();
    }

    public final String toString() {
        return w.D("TabActivated(rawId=", this.f63402a, ")");
    }
}
