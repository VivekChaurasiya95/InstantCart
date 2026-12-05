package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f69933a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ItemFocusScrollBehavior f69935d;

    public m0(long j2, String str, String str2, ItemFocusScrollBehavior itemFocusScrollBehavior) {
        str.getClass();
        str2.getClass();
        itemFocusScrollBehavior.getClass();
        this.f69933a = j2;
        this.b = str;
        this.f69934c = str2;
        this.f69935d = itemFocusScrollBehavior;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return this.f69933a == m0Var.f69933a && Intrinsics.e(this.b, m0Var.b) && Intrinsics.e(this.f69934c, m0Var.f69934c) && this.f69935d == m0Var.f69935d;
    }

    public final int hashCode() {
        return this.f69935d.hashCode() + defpackage.w.b(defpackage.w.b(Long.hashCode(this.f69933a) * 31, 31, this.b), 31, this.f69934c);
    }

    public final String toString() {
        return "NestedItemFocusCommand(token=" + this.f69933a + ", slotId=" + this.b + ", targetKey=" + this.f69934c + ", scrollBehavior=" + this.f69935d + ")";
    }
}
