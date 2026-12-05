package in.swiggy.android.menucommons.datamodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56054a;

    public e1(String str) {
        str.getClass();
        this.f56054a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e1) && Intrinsics.e(this.f56054a, ((e1) obj).f56054a);
    }

    public final int hashCode() {
        return this.f56054a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("UpdateCategory(category=", this.f56054a, ")");
    }
}
