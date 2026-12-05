package in.swiggy.android.mxn.feature.container.model;

import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58470a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f58471c;

    public c(TextColor textColor, TextStyleV2 textStyleV2, String str) {
        str.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        this.f58470a = str;
        this.b = textColor;
        this.f58471c = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f58470a, cVar.f58470a) && this.b == cVar.b && this.f58471c == cVar.f58471c;
    }

    public final int hashCode() {
        return this.f58471c.hashCode() + x0.c(this.b, this.f58470a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = h.s("TextWithStyle(text=", this.f58470a, ", textColor=", this.b, ", textStyle=");
        sbS.append(this.f58471c);
        sbS.append(")");
        return sbS.toString();
    }
}
