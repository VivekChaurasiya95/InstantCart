package in.swiggy.android.widget.menu.reorder.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75722a;

    public b(String str) {
        str.getClass();
        this.f75722a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f75722a, ((b) obj).f75722a);
    }

    @Override // in.swiggy.android.widget.menu.reorder.compose.i
    public final String getItemId() {
        return this.f75722a;
    }

    public final int hashCode() {
        return this.f75722a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("CardTap(itemId=", this.f75722a, ")");
    }
}
