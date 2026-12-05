package in.swiggy.android.dodigitalmenu.ui.state;

import androidx.compose.ui.graphics.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f46206a;
    public final a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f46207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f46208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a0 f46209e;

    public b(a0 a0Var, a0 a0Var2, a0 a0Var3, a0 a0Var4, a0 a0Var5) {
        this.f46206a = a0Var;
        this.b = a0Var2;
        this.f46207c = a0Var3;
        this.f46208d = a0Var4;
        this.f46209e = a0Var5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f46206a, bVar.f46206a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f46207c, bVar.f46207c) && Intrinsics.e(this.f46208d, bVar.f46208d) && Intrinsics.e(this.f46209e, bVar.f46209e);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5 = 0;
        a0 a0Var = this.f46206a;
        if (a0Var == null) {
            iHashCode = 0;
        } else {
            long j2 = a0Var.f7017a;
            u uVar = v.b;
            iHashCode = Long.hashCode(j2);
        }
        int i2 = iHashCode * 31;
        a0 a0Var2 = this.b;
        if (a0Var2 == null) {
            iHashCode2 = 0;
        } else {
            long j3 = a0Var2.f7017a;
            u uVar2 = v.b;
            iHashCode2 = Long.hashCode(j3);
        }
        int i3 = (i2 + iHashCode2) * 31;
        a0 a0Var3 = this.f46207c;
        if (a0Var3 == null) {
            iHashCode3 = 0;
        } else {
            long j4 = a0Var3.f7017a;
            u uVar3 = v.b;
            iHashCode3 = Long.hashCode(j4);
        }
        int i4 = (i3 + iHashCode3) * 31;
        a0 a0Var4 = this.f46208d;
        if (a0Var4 == null) {
            iHashCode4 = 0;
        } else {
            long j5 = a0Var4.f7017a;
            u uVar4 = v.b;
            iHashCode4 = Long.hashCode(j5);
        }
        int i5 = (i4 + iHashCode4) * 31;
        a0 a0Var5 = this.f46209e;
        if (a0Var5 != null) {
            long j6 = a0Var5.f7017a;
            u uVar5 = v.b;
            iHashCode5 = Long.hashCode(j6);
        }
        return i5 + iHashCode5;
    }

    public final String toString() {
        return "FabStylingColors(selectedBackgroundColor=" + this.f46206a + ", unselectedBackgroundColor=" + this.b + ", selectedBorderColor=" + this.f46207c + ", unselectedBorderColor=" + this.f46208d + ", fabArcColor=" + this.f46209e + ")";
    }
}
