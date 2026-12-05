package in.swiggy.android.widget.menu.reorder.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75712a;

    public a(String str) {
        str.getClass();
        this.f75712a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f75712a, ((a) obj).f75712a);
    }

    @Override // in.swiggy.android.widget.menu.reorder.compose.i
    public final String getItemId() {
        return this.f75712a;
    }

    public final int hashCode() {
        return this.f75712a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("AddTap(itemId=", this.f75712a, ")");
    }
}
