package in.swiggy.android.dls.addbutton;

import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f43941a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f43943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyle f43944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f43945f;

    public c(int i2, int i3, int i4, TextStyleV2 textStyleV2, TextStyle textStyle, Integer num) {
        textStyleV2.getClass();
        textStyle.getClass();
        this.f43941a = i2;
        this.b = i3;
        this.f43942c = i4;
        this.f43943d = textStyleV2;
        this.f43944e = textStyle;
        this.f43945f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f43941a == cVar.f43941a && this.b == cVar.b && this.f43942c == cVar.f43942c && this.f43943d == cVar.f43943d && this.f43944e == cVar.f43944e && Intrinsics.e(this.f43945f, cVar.f43945f);
    }

    public final int hashCode() {
        int iHashCode = (this.f43944e.hashCode() + com.swiggy.gandalf.widgets.v2.h.b(this.f43943d, androidx.camera.camera2.internal.l.b(this.f43942c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f43941a) * 31, 31), 31), 31)) * 31;
        Integer num = this.f43945f;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("AddButtonStyleConfig(padding=", ", defaultPlusIcon=", this.f43941a, this.b, ", defaultMinusIcon=");
        sbU.append(this.f43942c);
        sbU.append(", primaryTextStyle=");
        sbU.append(this.f43943d);
        sbU.append(", defaultTextStyle=");
        sbU.append(this.f43944e);
        sbU.append(", primaryIconPadding=");
        sbU.append(this.f43945f);
        sbU.append(")");
        return sbU.toString();
    }
}
