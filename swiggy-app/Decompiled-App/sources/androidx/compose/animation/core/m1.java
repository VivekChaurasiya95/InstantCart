package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class m1 implements l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2595a;
    public final Object b;

    public m1(Object obj, Object obj2) {
        this.f2595a = obj;
        this.b = obj2;
    }

    @Override // androidx.compose.animation.core.l1
    public final Object a() {
        return this.b;
    }

    @Override // androidx.compose.animation.core.l1
    public final Object b() {
        return this.f2595a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return Intrinsics.e(this.f2595a, l1Var.b()) && Intrinsics.e(this.b, l1Var.a());
    }

    public final int hashCode() {
        Object obj = this.f2595a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
