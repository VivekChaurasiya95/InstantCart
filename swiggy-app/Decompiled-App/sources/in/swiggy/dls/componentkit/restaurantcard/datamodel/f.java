package in.swiggy.dls.componentkit.restaurantcard.datamodel;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81773a;

    public f(String str) {
        str.getClass();
        this.f81773a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f81773a, ((f) obj).f81773a);
    }

    public final int hashCode() {
        return this.f81773a.hashCode();
    }

    public final String toString() {
        return w.D("ItemInfo(name=", this.f81773a, ")");
    }
}
