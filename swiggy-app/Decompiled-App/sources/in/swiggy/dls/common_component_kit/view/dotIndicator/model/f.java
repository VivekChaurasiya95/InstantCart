package in.swiggy.dls.common_component_kit.view.dotIndicator.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.dls.q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f79871a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f79872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f79873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f79874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f79875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f79876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f79877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f79878i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f79879j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f79880k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f79881l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f79882m;
    public final boolean n;
    public final int o;

    public /* synthetic */ f(int i2, int i3, float f2, Boolean bool, Boolean bool2, float f3, int i4, int i5, e eVar, e eVar2, e eVar3, boolean z, int i6) {
        this(i2, i3, f2, (i6 & 8) != 0 ? Boolean.FALSE : bool, (i6 & 16) != 0 ? Boolean.FALSE : bool2, (i6 & 32) != 0 ? 15.0f : f3, (i6 & 64) != 0 ? -1 : i4, (i6 & 128) != 0 ? q.TextAppearance_Swiggy_Body3_Medium : i5, eVar, eVar2, (i6 & 1024) != 0 ? null : eVar3, (i6 & Barcode.FORMAT_PDF417) != 0 ? true : z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f79871a == fVar.f79871a && this.b == fVar.b && Float.compare(this.f79872c, fVar.f79872c) == 0 && Intrinsics.e(this.f79873d, fVar.f79873d) && Intrinsics.e(this.f79874e, fVar.f79874e) && Float.compare(this.f79875f, fVar.f79875f) == 0 && this.f79876g == fVar.f79876g && this.f79877h == fVar.f79877h && Intrinsics.e(this.f79878i, fVar.f79878i) && Intrinsics.e(this.f79879j, fVar.f79879j) && Intrinsics.e(this.f79880k, fVar.f79880k) && this.f79881l == fVar.f79881l;
    }

    public final int hashCode() {
        int iC = a1.c(this.f79872c, l.b(this.b, Integer.hashCode(this.f79871a) * 31, 31), 31);
        Boolean bool = this.f79873d;
        int iHashCode = (iC + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f79874e;
        int iHashCode2 = (this.f79879j.hashCode() + ((this.f79878i.hashCode() + l.b(this.f79877h, l.b(this.f79876g, a1.c(this.f79875f, (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31, 31), 31), 31)) * 31)) * 31;
        e eVar = this.f79880k;
        return Boolean.hashCode(this.f79881l) + ((iHashCode2 + (eVar != null ? eVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("DotIndicatorDataModel(size=", ", windowSize=", this.f79871a, this.b, ", dotSpacing=");
        sbU.append(this.f79872c);
        sbU.append(", showCount=");
        sbU.append(this.f79873d);
        sbU.append(", showShadow=");
        sbU.append(this.f79874e);
        sbU.append(", textSize=");
        sbU.append(this.f79875f);
        sbU.append(", textColor=");
        l.B(this.f79876g, this.f79877h, ", textStyle=", ", activeDot=", sbU);
        sbU.append(this.f79878i);
        sbU.append(", inactiveMediumDot=");
        sbU.append(this.f79879j);
        sbU.append(", inactiveSmallDot=");
        sbU.append(this.f79880k);
        sbU.append(", shouldRevertScrollPosition=");
        sbU.append(this.f79881l);
        sbU.append(")");
        return sbU.toString();
    }

    public f(int i2, int i3, float f2, Boolean bool, Boolean bool2, float f3, int i4, int i5, e eVar, e eVar2, e eVar3, boolean z) {
        eVar.getClass();
        eVar2.getClass();
        this.f79871a = i2;
        this.b = i3;
        this.f79872c = f2;
        this.f79873d = bool;
        this.f79874e = bool2;
        this.f79875f = f3;
        this.f79876g = i4;
        this.f79877h = i5;
        this.f79878i = eVar;
        this.f79879j = eVar2;
        this.f79880k = eVar3;
        this.f79881l = z;
        if (i3 < 3 || i3 >= i2) {
            this.b = -1;
        }
        this.f79882m = i2 <= 0;
        int i6 = this.b;
        this.n = i6 != -1;
        this.o = i6 / 2;
    }
}
