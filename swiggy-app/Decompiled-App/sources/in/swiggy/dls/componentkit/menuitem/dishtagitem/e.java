package in.swiggy.dls.componentkit.menuitem.dishtagitem;

import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81048a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f81049c;

    public e(TextColor textColor, TextStyleV2 textStyleV2, String str) {
        str.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        this.f81048a = str;
        this.b = textColor;
        this.f81049c = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f81048a, eVar.f81048a) && this.b == eVar.b && this.f81049c == eVar.f81049c;
    }

    public final int hashCode() {
        return this.f81049c.hashCode() + x0.c(this.b, this.f81048a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = h.s("MetaDescription(title=", this.f81048a, ", textColor=", this.b, ", textStyle=");
        sbS.append(this.f81049c);
        sbS.append(")");
        return sbS.toString();
    }
}
