package in.swiggy.android.widget.menu.reorder.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75773a;

    public g(String str) {
        str.getClass();
        this.f75773a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f75773a, ((g) obj).f75773a);
    }

    @Override // in.swiggy.android.widget.menu.reorder.compose.i
    public final String getItemId() {
        return this.f75773a;
    }

    public final int hashCode() {
        return this.f75773a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ItemVisible(itemId=", this.f75773a, ")");
    }
}
