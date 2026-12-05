package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f69844a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ItemFocusScrollBehavior f69846d;

    public a0(long j2, String str, String str2, ItemFocusScrollBehavior itemFocusScrollBehavior) {
        itemFocusScrollBehavior.getClass();
        this.f69844a = j2;
        this.b = str;
        this.f69845c = str2;
        this.f69846d = itemFocusScrollBehavior;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f69844a == a0Var.f69844a && Intrinsics.e(this.b, a0Var.b) && Intrinsics.e(this.f69845c, a0Var.f69845c) && this.f69846d == a0Var.f69846d;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f69844a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f69845c;
        return this.f69846d.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ItemFocusRequest(token=" + this.f69844a + ", targetKey=" + this.b + ", scopeKey=" + this.f69845c + ", scrollBehavior=" + this.f69846d + ")";
    }
}
