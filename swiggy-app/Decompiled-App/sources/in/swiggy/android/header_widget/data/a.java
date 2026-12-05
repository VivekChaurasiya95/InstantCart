package in.swiggy.android.header_widget.data;

import android.graphics.drawable.Drawable;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.unit.g;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51795a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GlobalPMMHeaderTitleType f51796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f51797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Drawable f51798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f51799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f51800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f51801h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PmmAnimationSequence f51802i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f51803j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f51804k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Integer f51805l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f51806m;
    public final boolean n;
    public final b o;
    public final c p;
    public final float q;

    public a(String str, String str2, GlobalPMMHeaderTitleType globalPMMHeaderTitleType, List list, Drawable drawable, Drawable drawable2, long j2, long j3, PmmAnimationSequence pmmAnimationSequence, boolean z, boolean z2, Integer num, Integer num2, boolean z3, b bVar, c cVar, float f2) {
        str.getClass();
        str2.getClass();
        globalPMMHeaderTitleType.getClass();
        list.getClass();
        pmmAnimationSequence.getClass();
        this.f51795a = str;
        this.b = str2;
        this.f51796c = globalPMMHeaderTitleType;
        this.f51797d = list;
        this.f51798e = drawable;
        this.f51799f = drawable2;
        this.f51800g = j2;
        this.f51801h = j3;
        this.f51802i = pmmAnimationSequence;
        this.f51803j = z;
        this.f51804k = z2;
        this.f51805l = num;
        this.f51806m = num2;
        this.n = z3;
        this.o = bVar;
        this.p = cVar;
        this.q = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f51795a, aVar.f51795a) && Intrinsics.e(this.b, aVar.b) && this.f51796c == aVar.f51796c && Intrinsics.e(this.f51797d, aVar.f51797d) && Intrinsics.e(this.f51798e, aVar.f51798e) && Intrinsics.e(this.f51799f, aVar.f51799f) && a0.d(this.f51800g, aVar.f51800g) && a0.d(this.f51801h, aVar.f51801h) && this.f51802i == aVar.f51802i && this.f51803j == aVar.f51803j && this.f51804k == aVar.f51804k && Intrinsics.e(this.f51805l, aVar.f51805l) && Intrinsics.e(this.f51806m, aVar.f51806m) && this.n == aVar.n && Intrinsics.e(this.o, aVar.o) && Intrinsics.e(this.p, aVar.p) && g.c(this.q, aVar.q);
    }

    public final int hashCode() {
        int iD = l.d((this.f51796c.hashCode() + w.b(this.f51795a.hashCode() * 31, 31, this.b)) * 31, 31, this.f51797d);
        Drawable drawable = this.f51798e;
        int iHashCode = (iD + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.f51799f;
        int iHashCode2 = (iHashCode + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        int i2 = a0.f7016l;
        u uVar = v.b;
        int iC = w.c(w.c((this.f51802i.hashCode() + w.c(l.c(l.c(iHashCode2, 31, this.f51800g), 31, this.f51801h), 31, false)) * 31, 31, this.f51803j), 31, this.f51804k);
        Integer num = this.f51805l;
        int iHashCode3 = (iC + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f51806m;
        int iC2 = w.c((iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.n);
        b bVar = this.o;
        int iHashCode4 = (iC2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        c cVar = this.p;
        return Float.hashCode(this.q) + ((iHashCode4 + (cVar != null ? cVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strJ = a0.j(this.f51800g);
        String strJ2 = a0.j(this.f51801h);
        String strD = g.d(this.q);
        StringBuilder sbW = w.w("GlobalPMMHeaderData(primaryAddressTitle=", this.f51795a, ", secondaryAddressTitle=", this.b, ", primaryAddressTitleType=");
        sbW.append(this.f51796c);
        sbW.append(", globalPMMList=");
        sbW.append(this.f51797d);
        sbW.append(", globalPMMIcon=");
        sbW.append(this.f51798e);
        sbW.append(", profileIcon=");
        sbW.append(this.f51799f);
        sbW.append(", contentColor=");
        androidx.compose.ui.unit.a.z(sbW, strJ, ", chipBackgroundColor=", strJ2, ", repeatPmmAnimation=false, animationSequence=");
        sbW.append(this.f51802i);
        sbW.append(", skipAnimation=");
        sbW.append(this.f51803j);
        sbW.append(", showAddressErrorIndicator=");
        sbW.append(this.f51804k);
        sbW.append(", addressErrorIconBgColor=");
        sbW.append(this.f51805l);
        sbW.append(", addressErrorIconTintColor=");
        sbW.append(this.f51806m);
        sbW.append(", isStoryPlaying=");
        sbW.append(this.n);
        sbW.append(", storyData=");
        sbW.append(this.o);
        sbW.append(", surgeData=");
        sbW.append(this.p);
        sbW.append(", statusBarTopInset=");
        return l.v(sbW, strD, ")");
    }
}
