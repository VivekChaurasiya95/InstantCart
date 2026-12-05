package in.swiggy.android.imshoppinglist.shoppingListV2.popup;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53160a;

    public b(String str) {
        str.getClass();
        this.f53160a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f53160a, ((b) obj).f53160a);
    }

    public final int hashCode() {
        return this.f53160a.hashCode();
    }

    public final String toString() {
        return w.D("ListSaved(listId=", this.f53160a, ")");
    }
}
