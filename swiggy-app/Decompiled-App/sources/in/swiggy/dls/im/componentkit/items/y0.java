package in.swiggy.dls.im.componentkit.items;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84200a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f84201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f84202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f84203e;

    public y0(String str, TextColor textColor, int i2, in.swiggy.android.dls.imageloading.e eVar) {
        TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
        str.getClass();
        textColor.getClass();
        this.f84200a = str;
        this.b = textColor;
        this.f84201c = i2;
        this.f84202d = eVar;
        this.f84203e = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return Intrinsics.e(this.f84200a, y0Var.f84200a) && this.b == y0Var.b && this.f84201c == y0Var.f84201c && Intrinsics.e(this.f84202d, y0Var.f84202d) && this.f84203e == y0Var.f84203e;
    }

    public final int hashCode() {
        int iA = o6.a(androidx.camera.camera2.internal.l.b(this.f84201c, com.swiggy.assure.v1.x0.c(this.b, this.f84200a.hashCode() * 31, 31), 31), 31, this.f84202d);
        TextStyleV2 textStyleV2 = this.f84203e;
        return iA + (textStyleV2 == null ? 0 : textStyleV2.hashCode());
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("SlaTagDataModel(text=", this.f84200a, ", textColor=", this.b, ", backgroundColor=");
        sbS.append(this.f84201c);
        sbS.append(", icon=");
        sbS.append(this.f84202d);
        sbS.append(", textStyleV2=");
        sbS.append(this.f84203e);
        sbS.append(")");
        return sbS.toString();
    }
}
