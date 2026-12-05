package in.swiggy.android.dls.filterchip.dropdown;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45061a;

    public j(String str) {
        str.getClass();
        this.f45061a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Intrinsics.e(this.f45061a, ((j) obj).f45061a);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f45061a.hashCode() * 31);
    }

    public final String toString() {
        return w.D("RadioItem(label=", this.f45061a, ", isEnabled=true)");
    }
}
