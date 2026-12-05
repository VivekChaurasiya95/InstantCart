package in.swiggy.android.dls.compose.inputfield.model;

import androidx.compose.ui.graphics.a0;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44403a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f44404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44405d;

    public l(String str, TextColor textColor, long j2, int i2) {
        textColor.getClass();
        this.f44403a = str;
        this.b = textColor;
        this.f44404c = j2;
        this.f44405d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f44403a, lVar.f44403a) && this.b == lVar.b && a0.d(this.f44404c, lVar.f44404c) && this.f44405d == lVar.f44405d;
    }

    public final int hashCode() {
        String str = this.f44403a;
        int iC = x0.c(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        int i2 = a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return Integer.hashCode(this.f44405d) + androidx.camera.camera2.internal.l.c(iC, 31, this.f44404c);
    }

    public final String toString() {
        String strJ = a0.j(this.f44404c);
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("DlsInputFieldHintData(text=", this.f44403a, ", textColor=", this.b, ", backgroundColor=");
        sbS.append(strJ);
        sbS.append(", maxLines=");
        sbS.append(this.f44405d);
        sbS.append(")");
        return sbS.toString();
    }
}
