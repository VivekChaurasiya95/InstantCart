package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer;

import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82572a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dinersone.ui.scenes.a f82574d;

    public b(String str, TextColor textColor, String str2, in.swiggy.android.dinersone.ui.scenes.a aVar) {
        textColor.getClass();
        this.f82572a = str;
        this.b = textColor;
        this.f82573c = str2;
        this.f82574d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return Intrinsics.e(this.f82572a, bVar.f82572a) && this.b == bVar.b && Intrinsics.e(this.f82573c, bVar.f82573c) && this.f82574d == bVar.f82574d;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f82572a;
        int iC = x0.c(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.f82573c;
        return this.f82574d.hashCode() + ((iC + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = h.s("DealCTA(text=", this.f82572a, ", textColor=", this.b, ", ctaLink=");
        sbS.append(this.f82573c);
        sbS.append(", onClick=");
        sbS.append(this.f82574d);
        sbS.append(")");
        return sbS.toString();
    }
}
