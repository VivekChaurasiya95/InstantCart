package in.swiggy.android.imshoppinglist.shoppingListV2.listing;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53127a;

    public g(String str) {
        str.getClass();
        this.f53127a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f53127a, ((g) obj).f53127a);
    }

    public final int hashCode() {
        return this.f53127a.hashCode();
    }

    public final String toString() {
        return w.D("ShowToast(message=", this.f53127a, ")");
    }
}
