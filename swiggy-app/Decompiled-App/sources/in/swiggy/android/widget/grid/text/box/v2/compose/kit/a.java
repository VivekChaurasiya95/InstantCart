package in.swiggy.android.widget.grid.text.box.v2.compose.kit;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextStyleV2 f73043a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f73044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GridTextBoxV2Alignment f73045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f73046e;

    public a(TextStyleV2 textStyleV2, TextColor textColor, int i2, GridTextBoxV2Alignment gridTextBoxV2Alignment, boolean z) {
        textStyleV2.getClass();
        textColor.getClass();
        gridTextBoxV2Alignment.getClass();
        this.f73043a = textStyleV2;
        this.b = textColor;
        this.f73044c = i2;
        this.f73045d = gridTextBoxV2Alignment;
        this.f73046e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f73043a == aVar.f73043a && this.b == aVar.b && this.f73044c == aVar.f73044c && this.f73045d == aVar.f73045d && this.f73046e == aVar.f73046e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f73046e) + ((this.f73045d.hashCode() + l.b(this.f73044c, x0.c(this.b, this.f73043a.hashCode() * 31, 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GridTextBoxV2TextStyle(textStyle=");
        sb.append(this.f73043a);
        sb.append(", textColor=");
        sb.append(this.b);
        sb.append(", maxLines=");
        sb.append(this.f73044c);
        sb.append(", alignment=");
        sb.append(this.f73045d);
        sb.append(", showSeparator=");
        return w.q(sb, this.f73046e, ")");
    }
}
