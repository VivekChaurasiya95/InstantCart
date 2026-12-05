package in.swiggy.android.widget.menu.reorder.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75740a;

    public f(String str) {
        str.getClass();
        this.f75740a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f75740a, ((f) obj).f75740a);
    }

    @Override // in.swiggy.android.widget.menu.reorder.compose.i
    public final String getItemId() {
        return this.f75740a;
    }

    public final int hashCode() {
        return this.f75740a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("InfoTap(itemId=", this.f75740a, ")");
    }
}
