package in.swiggy.android.widget.discovery.card.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f70425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f70426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f70427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f70428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f70429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f70430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f70431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f70432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f70433l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f70434m;
    public final float n;
    public final boolean o;
    public final long p;
    public final long q;
    public final q0 r;
    public final f2 s;
    public final e2 t;

    public k(String str, ArrayList arrayList, t tVar, int i2, int i3, boolean z, float f2, float f3, float f4, float f5, float f6, float f7, boolean z2, long j2, long j3, q0 q0Var, f2 f2Var, e2 e2Var) {
        this.f70424c = str;
        this.f70425d = arrayList;
        this.f70426e = tVar;
        this.f70427f = i2;
        this.f70428g = i3;
        this.f70429h = z;
        this.f70430i = f2;
        this.f70431j = f3;
        this.f70432k = f4;
        this.f70433l = f5;
        this.f70434m = f6;
        this.n = f7;
        this.o = z2;
        this.p = j2;
        this.q = j3;
        this.r = q0Var;
        this.s = f2Var;
        this.t = e2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f70424c, kVar.f70424c) && Intrinsics.e(this.f70425d, kVar.f70425d) && Intrinsics.e(this.f70426e, kVar.f70426e) && this.f70427f == kVar.f70427f && this.f70428g == kVar.f70428g && this.f70429h == kVar.f70429h && Float.compare(this.f70430i, kVar.f70430i) == 0 && Float.compare(this.f70431j, kVar.f70431j) == 0 && Float.compare(this.f70432k, kVar.f70432k) == 0 && Float.compare(this.f70433l, kVar.f70433l) == 0 && Float.compare(this.f70434m, kVar.f70434m) == 0 && Float.compare(this.n, kVar.n) == 0 && this.o == kVar.o && this.p == kVar.p && this.q == kVar.q && Intrinsics.e(this.r, kVar.r) && Intrinsics.e(this.s, kVar.s) && Intrinsics.e(this.t, kVar.t);
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.f70425d, this.f70424c.hashCode() * 31, 31);
        t tVar = this.f70426e;
        return Float.hashCode(this.t.b) + a1.c(this.s.b, (this.r.hashCode() + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(w.c(a1.c(this.n, a1.c(this.f70434m, a1.c(this.f70433l, a1.c(this.f70432k, a1.c(this.f70431j, a1.c(this.f70430i, w.c(androidx.camera.camera2.internal.l.b(this.f70428g, androidx.camera.camera2.internal.l.b(this.f70427f, (iC + (tVar == null ? 0 : tVar.hashCode())) * 31, 31), 31), 31, this.f70429h), 31), 31), 31), 31), 31), 31), 31, this.o), 31, this.p), 31, this.q)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.t;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f70424c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.s;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiscoveryCardUiItem(id=");
        sb.append(this.f70424c);
        sb.append(", cards=");
        sb.append(this.f70425d);
        sb.append(", viewMoreCard=");
        sb.append(this.f70426e);
        sb.append(", rows=");
        sb.append(this.f70427f);
        sb.append(", columns=");
        com.swiggy.gandalf.widgets.v2.h.B(sb, this.f70428g, ", rowWise=", this.f70429h, ", itemWidthDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f70430i, ", itemHeightDp=", this.f70431j, ", itemSpacingDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f70432k, ", lineSpacingDp=", this.f70433l, ", startOverflowDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f70434m, ", endOverflowDp=", this.n, ", autoScrollEnabled=");
        sb.append(this.o);
        sb.append(", autoScrollDurationMillis=");
        sb.append(this.p);
        androidx.camera.camera2.internal.l.C(this.q, ", autoScrollResetDurationMillis=", ", isMuted=", sb);
        sb.append(this.r);
        sb.append(", widthDimension=");
        sb.append(this.s);
        sb.append(", heightDimension=");
        sb.append(this.t);
        sb.append(")");
        return sb.toString();
    }
}
