package in.swiggy.dls.componentkit.orderitemcard.models;

import androidx.appcompat.widget.a1;
import in.swiggy.android.dls.textview.TextColor;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81376a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f81379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f81380f;

    public h(String str, List list, String str2, String str3, Integer num, TextColor textColor, int i2) {
        this(str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : str2, str3, num, (i2 & 32) != 0 ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : textColor);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f81376a, hVar.f81376a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f81377c, hVar.f81377c) && Intrinsics.e(this.f81378d, hVar.f81378d) && Intrinsics.e(this.f81379e, hVar.f81379e) && this.f81380f == hVar.f81380f;
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(this.f81376a.hashCode() * 31, 31, this.b);
        String str = this.f81377c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f81378d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f81379e;
        return this.f81380f.hashCode() + ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbQ = a1.q("DeliveryModel(title=", this.f81376a, ", items=", this.b, ", itemSummary=");
        androidx.compose.ui.unit.a.z(sbQ, this.f81377c, ", orderStatus=", this.f81378d, ", orderStatusIcon=");
        sbQ.append(this.f81379e);
        sbQ.append(", orderStatusTextColor=");
        sbQ.append(this.f81380f);
        sbQ.append(")");
        return sbQ.toString();
    }

    public h(String str, List list, String str2, String str3, Integer num, TextColor textColor) {
        str.getClass();
        list.getClass();
        textColor.getClass();
        this.f81376a = str;
        this.b = list;
        this.f81377c = str2;
        this.f81378d = str3;
        this.f81379e = num;
        this.f81380f = textColor;
    }
}
