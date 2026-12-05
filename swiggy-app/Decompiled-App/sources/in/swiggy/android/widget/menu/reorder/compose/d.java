package in.swiggy.android.widget.menu.reorder.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75735a;

    public d(String str) {
        str.getClass();
        this.f75735a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f75735a, ((d) obj).f75735a);
    }

    @Override // in.swiggy.android.widget.menu.reorder.compose.i
    public final String getItemId() {
        return this.f75735a;
    }

    public final int hashCode() {
        return this.f75735a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ImageTap(itemId=", this.f75735a, ")");
    }
}
