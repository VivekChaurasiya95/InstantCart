package in.swiggy.android.accounts.components.data.header;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29400a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CardThemeColor f29401c;

    public u(CardThemeColor cardThemeColor, TextColor textColor, String str) {
        str.getClass();
        textColor.getClass();
        cardThemeColor.getClass();
        this.f29400a = str;
        this.b = textColor;
        this.f29401c = cardThemeColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f29400a, uVar.f29400a) && this.b == uVar.b && this.f29401c == uVar.f29401c;
    }

    public final int hashCode() {
        return this.f29401c.hashCode() + x0.c(this.b, this.f29400a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("Tag(text=", this.f29400a, ", textColor=", this.b, ", backgroundColor=");
        sbS.append(this.f29401c);
        sbS.append(")");
        return sbS.toString();
    }
}
