package in.swiggy.android.widget.menu.reorder.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75729a;

    public c(String str) {
        str.getClass();
        this.f75729a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f75729a, ((c) obj).f75729a);
    }

    @Override // in.swiggy.android.widget.menu.reorder.compose.i
    public final String getItemId() {
        return this.f75729a;
    }

    public final int hashCode() {
        return this.f75729a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("DecrementTap(itemId=", this.f75729a, ")");
    }
}
