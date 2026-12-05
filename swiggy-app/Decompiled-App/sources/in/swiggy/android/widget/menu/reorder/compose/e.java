package in.swiggy.android.widget.menu.reorder.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75739a;

    public e(String str) {
        str.getClass();
        this.f75739a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f75739a, ((e) obj).f75739a);
    }

    @Override // in.swiggy.android.widget.menu.reorder.compose.i
    public final String getItemId() {
        return this.f75739a;
    }

    public final int hashCode() {
        return this.f75739a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("IncrementTap(itemId=", this.f75739a, ")");
    }
}
