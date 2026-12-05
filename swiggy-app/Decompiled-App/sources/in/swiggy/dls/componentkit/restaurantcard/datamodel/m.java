package in.swiggy.dls.componentkit.restaurantcard.datamodel;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81794a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f81795c;

    public m(String str, TextColor textColor, Integer num) {
        textColor.getClass();
        this.f81794a = str;
        this.b = textColor;
        this.f81795c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f81794a.equals(mVar.f81794a) && this.b == mVar.b && Intrinsics.e(this.f81795c, mVar.f81795c);
    }

    public final int hashCode() {
        int iC = x0.c(this.b, this.f81794a.hashCode() * 31, 31);
        Integer num = this.f81795c;
        return iC + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return a1.l(com.swiggy.gandalf.widgets.v2.h.s("SLAInfo(sla=", this.f81794a, ", slaTextColor=", this.b, ", slaIcon="), this.f81795c, ")");
    }
}
