package in.swiggy.android.widget.grid.compose;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f71488a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f71489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f71490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f71491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f71492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f71493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f71494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f71495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f71496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f71497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f71498l;

    public b(int i2, int i3, float f2, boolean z, float f3, String str, a aVar, a aVar2, a aVar3, TextStyleV2 textStyleV2, TextColor textColor) {
        textStyleV2.getClass();
        textColor.getClass();
        this.f71488a = i2;
        this.b = i3;
        this.f71489c = f2;
        this.f71490d = z;
        this.f71491e = f3;
        this.f71492f = str;
        this.f71493g = aVar;
        this.f71494h = aVar2;
        this.f71495i = aVar3;
        this.f71496j = textStyleV2;
        this.f71497k = textColor;
        if (i3 < 3 || i3 >= i2) {
            this.b = -1;
        }
        this.f71498l = this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f71488a == bVar.f71488a && this.b == bVar.b && Float.compare(this.f71489c, bVar.f71489c) == 0 && this.f71490d == bVar.f71490d && Float.compare(this.f71491e, bVar.f71491e) == 0 && this.f71492f.equals(bVar.f71492f) && this.f71493g.equals(bVar.f71493g) && this.f71494h.equals(bVar.f71494h) && this.f71495i.equals(bVar.f71495i) && this.f71496j == bVar.f71496j && this.f71497k == bVar.f71497k;
    }

    public final int hashCode() {
        return this.f71497k.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.f71496j, (this.f71495i.hashCode() + ((this.f71494h.hashCode() + ((this.f71493g.hashCode() + defpackage.w.b(androidx.appcompat.widget.a1.c(this.f71491e, defpackage.w.c(androidx.appcompat.widget.a1.c(this.f71489c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f71488a) * 31, 31), 31), 31, this.f71490d), 31), 31, this.f71492f)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("DotIndicatorDataModel(size=", ", windowSize=", this.f71488a, this.b, ", dotSpacing=");
        com.appsflyer.internal.k.z(sbU, this.f71489c, ", showCount=", this.f71490d, ", textSize=");
        sbU.append(this.f71491e);
        sbU.append(", textColor=");
        sbU.append(this.f71492f);
        sbU.append(", activeDot=");
        sbU.append(this.f71493g);
        sbU.append(", inactiveMediumDot=");
        sbU.append(this.f71494h);
        sbU.append(", inactiveSmallDot=");
        sbU.append(this.f71495i);
        sbU.append(", textStyle=");
        sbU.append(this.f71496j);
        sbU.append(", textColorToken=");
        return o6.p(sbU, this.f71497k, ")");
    }
}
