package in.swiggy.dls.im.componentkit.items.shoppingList;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84016a;

    public d(String str) {
        this.f84016a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f84016a, ((d) obj).f84016a);
    }

    public final int hashCode() {
        String str = this.f84016a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("UnavailableButton(text=", this.f84016a, ")");
    }
}
