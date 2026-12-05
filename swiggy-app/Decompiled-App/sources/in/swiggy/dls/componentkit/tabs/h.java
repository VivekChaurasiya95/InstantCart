package in.swiggy.dls.componentkit.tabs;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f82138a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f82139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f82140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82141e;

    public h(ArrayList arrayList, TextColor textColor, Integer num, Integer num2, int i2) {
        num = (i2 & 4) != 0 ? null : num;
        num2 = (i2 & 8) != 0 ? null : num2;
        boolean z = (i2 & 16) == 0;
        this.f82138a = arrayList;
        this.b = textColor;
        this.f82139c = num;
        this.f82140d = num2;
        this.f82141e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f82138a.equals(hVar.f82138a) && this.b == hVar.b && Intrinsics.e(this.f82139c, hVar.f82139c) && Intrinsics.e(this.f82140d, hVar.f82140d) && this.f82141e == hVar.f82141e;
    }

    public final int hashCode() {
        int iHashCode = this.f82138a.hashCode() * 31;
        TextColor textColor = this.b;
        int iHashCode2 = (iHashCode + (textColor == null ? 0 : textColor.hashCode())) * 31;
        Integer num = this.f82139c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f82140d;
        return Boolean.hashCode(this.f82141e) + ((iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabComponentDataModel(tabs=");
        sb.append(this.f82138a);
        sb.append(", tabBackgroundColor=");
        sb.append(this.b);
        sb.append(", tabsBackgroundMargin=");
        a1.A(sb, this.f82139c, ", tabsThemeBackgroundColor=", this.f82140d, ", tabInitialSelectionUseCase=");
        return w.q(sb, this.f82141e, ")");
    }
}
