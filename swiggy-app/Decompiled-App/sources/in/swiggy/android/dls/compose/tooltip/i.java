package in.swiggy.android.dls.compose.tooltip;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.a0;
import defpackage.w;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrowPosition f44922a;
    public final ArrowDirection b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f44924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f44925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f44926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f44927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f44928h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j f44929i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f44930j;

    public i(ArrowPosition arrowPosition, ArrowDirection arrowDirection, k kVar, long j2, j jVar, Function1 function1, int i2) {
        this(arrowPosition, arrowDirection, true, null, kVar, a0.f7015k, 4294967290L, j2, (i2 & 256) != 0 ? null : jVar, function1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f44922a == iVar.f44922a && this.b == iVar.b && this.f44923c == iVar.f44923c && Intrinsics.e(this.f44924d, iVar.f44924d) && Intrinsics.e(this.f44925e, iVar.f44925e) && a0.d(this.f44926f, iVar.f44926f) && androidx.compose.ui.unit.k.b(this.f44927g, iVar.f44927g) && this.f44928h == iVar.f44928h && Intrinsics.e(this.f44929i, iVar.f44929i) && Intrinsics.e(this.f44930j, iVar.f44930j);
    }

    public final int hashCode() {
        int iC = w.c((this.b.hashCode() + (this.f44922a.hashCode() * 31)) * 31, 31, this.f44923c);
        j jVar = this.f44924d;
        int iHashCode = (this.f44925e.hashCode() + ((iC + (jVar == null ? 0 : jVar.hashCode())) * 31)) * 31;
        int i2 = a0.f7016l;
        u uVar = v.b;
        int iC2 = l.c(l.c(l.c(iHashCode, 31, this.f44926f), 31, this.f44927g), 31, this.f44928h);
        j jVar2 = this.f44929i;
        return this.f44930j.hashCode() + ((iC2 + (jVar2 != null ? jVar2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strJ = a0.j(this.f44926f);
        String strE = androidx.compose.ui.unit.k.e(this.f44927g);
        StringBuilder sb = new StringBuilder("TooltipDataModel(arrowPosition=");
        sb.append(this.f44922a);
        sb.append(", arrowDirection=");
        sb.append(this.b);
        sb.append(", showArrow=");
        sb.append(this.f44923c);
        sb.append(", startIcon=");
        sb.append(this.f44924d);
        sb.append(", textConfig=");
        sb.append(this.f44925e);
        sb.append(", backgroundColor=");
        sb.append(strJ);
        sb.append(", positionOffset=");
        com.appsflyer.internal.k.r(this.f44928h, strE, ", autoDismissDuration=", sb);
        sb.append(", endIcon=");
        sb.append(this.f44929i);
        sb.append(", onDismiss=");
        sb.append(this.f44930j);
        sb.append(")");
        return sb.toString();
    }

    public i(ArrowPosition arrowPosition, ArrowDirection arrowDirection, boolean z, j jVar, k kVar, long j2, long j3, long j4, j jVar2, Function1 function1) {
        arrowPosition.getClass();
        arrowDirection.getClass();
        function1.getClass();
        this.f44922a = arrowPosition;
        this.b = arrowDirection;
        this.f44923c = z;
        this.f44924d = jVar;
        this.f44925e = kVar;
        this.f44926f = j2;
        this.f44927g = j3;
        this.f44928h = j4;
        this.f44929i = jVar2;
        this.f44930j = function1;
    }
}
