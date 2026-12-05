package in.swiggy.android.widget.menu.empty.filter.compose;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75162a;

    public e(String str) {
        str.getClass();
        this.f75162a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f75162a, ((e) obj).f75162a);
    }

    public final int hashCode() {
        return this.f75162a.hashCode();
    }

    public final String toString() {
        return w.D("SingleNamedFilter(name=", this.f75162a, ")");
    }
}
