package in.swiggy.android.track.v4.data.orderdetailssummarywidget.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66539a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66541d;

    public c(String str, String str2, String str3, List list) {
        list.getClass();
        this.f66539a = str;
        this.b = list;
        this.f66540c = str2;
        this.f66541d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f66539a, cVar.f66539a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f66540c, cVar.f66540c) && Intrinsics.e(this.f66541d, cVar.f66541d);
    }

    public final int hashCode() {
        String str = this.f66539a;
        int iD = l.d((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.f66540c;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f66541d;
        return iHashCode + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return l.w(a1.q("OrderItemSummaryWidgetData(title=", this.f66539a, ", orderItemGroup=", this.b, ", leftFooterText="), this.f66540c, ", rightFooterText=", this.f66541d, ")");
    }
}
