package in.swiggy.android.imshoppinglist.shoppingListV2.popup;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53161a;

    public c(String str) {
        str.getClass();
        this.f53161a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f53161a, ((c) obj).f53161a);
    }

    public final int hashCode() {
        return this.f53161a.hashCode();
    }

    public final String toString() {
        return w.D("ShowToast(message=", this.f53161a, ")");
    }
}
