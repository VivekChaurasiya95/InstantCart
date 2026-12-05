package in.swiggy.android.mxn.coloredChips;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f58371a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f58372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f58373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f58374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Float f58375f;

    public a(List list, int i2, Integer num, List list2, boolean z, Float f2) {
        list.getClass();
        list2.getClass();
        this.f58371a = list;
        this.b = i2;
        this.f58372c = num;
        this.f58373d = list2;
        this.f58374e = z;
        this.f58375f = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f58371a, aVar.f58371a) && this.b == aVar.b && Intrinsics.e(this.f58372c, aVar.f58372c) && Intrinsics.e(this.f58373d, aVar.f58373d) && this.f58374e == aVar.f58374e && Intrinsics.e(this.f58375f, aVar.f58375f);
    }

    public final int hashCode() {
        int iB = l.b(this.b, this.f58371a.hashCode() * 31, 31);
        Integer num = this.f58372c;
        int iC = w.c(l.d((iB + (num == null ? 0 : num.hashCode())) * 31, 31, this.f58373d), 31, this.f58374e);
        Float f2 = this.f58375f;
        return iC + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        return "GradientType(labelTextColor=" + this.f58371a + ", textSize=" + this.b + ", borderRadius=" + this.f58372c + ", borderColors=" + this.f58373d + ", showInnerShadow=" + this.f58374e + ", letterSpacing=" + this.f58375f + ")";
    }

    public /* synthetic */ a(List list, Integer num, List list2) {
        this(list, 14, num, list2, false, null);
    }
}
