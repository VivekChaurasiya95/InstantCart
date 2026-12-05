package in.swiggy.android.compose.search.result;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36591a;
    public final g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f36592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f36593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f36594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f36595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.staggeredgrid.t f36596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f36597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f36598i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f36599j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f36600k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.filters.i0 f36601l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.filters.i0 f36602m;

    public f0(long j2, g0 g0Var, b0 b0Var, List list, t tVar, boolean z, androidx.compose.foundation.lazy.staggeredgrid.t tVar2, String str, int i2, int i3, boolean z2, in.swiggy.android.compose.search.result.filters.i0 i0Var, in.swiggy.android.compose.search.result.filters.i0 i0Var2) {
        g0Var.getClass();
        list.getClass();
        str.getClass();
        this.f36591a = j2;
        this.b = g0Var;
        this.f36592c = b0Var;
        this.f36593d = list;
        this.f36594e = tVar;
        this.f36595f = z;
        this.f36596g = tVar2;
        this.f36597h = str;
        this.f36598i = i2;
        this.f36599j = i3;
        this.f36600k = z2;
        this.f36601l = i0Var;
        this.f36602m = i0Var2;
    }

    public static f0 a(f0 f0Var, b0 b0Var, List list, t tVar, boolean z, androidx.compose.foundation.lazy.staggeredgrid.t tVar2, String str, int i2, int i3, boolean z2, in.swiggy.android.compose.search.result.filters.i0 i0Var, in.swiggy.android.compose.search.result.filters.i0 i0Var2, int i4) {
        long j2 = f0Var.f36591a;
        g0 g0Var = f0Var.b;
        b0 b0Var2 = (i4 & 4) != 0 ? f0Var.f36592c : b0Var;
        List list2 = (i4 & 8) != 0 ? f0Var.f36593d : list;
        t tVar3 = (i4 & 16) != 0 ? f0Var.f36594e : tVar;
        androidx.compose.foundation.lazy.staggeredgrid.t tVar4 = (i4 & 64) != 0 ? f0Var.f36596g : tVar2;
        String str2 = (i4 & 128) != 0 ? f0Var.f36597h : str;
        int i5 = (i4 & 256) != 0 ? f0Var.f36598i : i2;
        int i6 = (i4 & 512) != 0 ? f0Var.f36599j : i3;
        boolean z3 = (i4 & 1024) != 0 ? f0Var.f36600k : z2;
        in.swiggy.android.compose.search.result.filters.i0 i0Var3 = (i4 & Barcode.FORMAT_PDF417) != 0 ? f0Var.f36601l : i0Var;
        in.swiggy.android.compose.search.result.filters.i0 i0Var4 = (i4 & 4096) != 0 ? f0Var.f36602m : i0Var2;
        f0Var.getClass();
        g0Var.getClass();
        b0Var2.getClass();
        list2.getClass();
        str2.getClass();
        return new f0(j2, g0Var, b0Var2, list2, tVar3, z, tVar4, str2, i5, i6, z3, i0Var3, i0Var4);
    }

    public final t b() {
        return this.f36594e;
    }

    public final b0 c() {
        return this.f36592c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f36591a == f0Var.f36591a && Intrinsics.e(this.b, f0Var.b) && Intrinsics.e(this.f36592c, f0Var.f36592c) && Intrinsics.e(this.f36593d, f0Var.f36593d) && Intrinsics.e(this.f36594e, f0Var.f36594e) && this.f36595f == f0Var.f36595f && Intrinsics.e(this.f36596g, f0Var.f36596g) && Intrinsics.e(this.f36597h, f0Var.f36597h) && this.f36598i == f0Var.f36598i && this.f36599j == f0Var.f36599j && this.f36600k == f0Var.f36600k && Intrinsics.e(this.f36601l, f0Var.f36601l) && Intrinsics.e(this.f36602m, f0Var.f36602m);
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d((this.f36592c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.f36591a) * 31)) * 31)) * 31, 31, this.f36593d);
        t tVar = this.f36594e;
        int iC = defpackage.w.c((iD + (tVar == null ? 0 : tVar.hashCode())) * 31, 31, this.f36595f);
        androidx.compose.foundation.lazy.staggeredgrid.t tVar2 = this.f36596g;
        int iC2 = defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f36599j, androidx.camera.camera2.internal.l.b(this.f36598i, defpackage.w.b((iC + (tVar2 == null ? 0 : tVar2.hashCode())) * 31, 31, this.f36597h), 31), 31), 31, this.f36600k);
        in.swiggy.android.compose.search.result.filters.i0 i0Var = this.f36601l;
        int iHashCode = (iC2 + (i0Var == null ? 0 : i0Var.hashCode())) * 31;
        in.swiggy.android.compose.search.result.filters.i0 i0Var2 = this.f36602m;
        return iHashCode + (i0Var2 != null ? i0Var2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResultState(sessionId=");
        sb.append(this.f36591a);
        sb.append(", submission=");
        sb.append(this.b);
        sb.append(", request=");
        sb.append(this.f36592c);
        sb.append(", rows=");
        sb.append(this.f36593d);
        sb.append(", error=");
        sb.append(this.f36594e);
        sb.append(", callInProgress=");
        sb.append(this.f36595f);
        sb.append(", navigation=");
        sb.append(this.f36596g);
        sb.append(", selectedTabId=");
        sb.append(this.f36597h);
        androidx.compose.ui.unit.a.r(this.f36598i, this.f36599j, ", initialScrollIndex=", ", initialScrollOffset=", sb);
        sb.append(", isEmpty=");
        sb.append(this.f36600k);
        sb.append(", primaryFilters=");
        sb.append(this.f36601l);
        sb.append(", secondaryFilters=");
        sb.append(this.f36602m);
        sb.append(")");
        return sb.toString();
    }

    public f0(long j2, g0 g0Var, b0 b0Var) {
        this(j2, g0Var, b0Var, EmptyList.f87280a, null, true, null, b0Var.b, 0, 0, false, null, null);
    }
}
