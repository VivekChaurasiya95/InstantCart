package in.swiggy.android.widget.list.paging;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74639a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f74640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f74641d;

    public a0(String str, String str2, Map map, Long l2) {
        this.f74639a = str;
        this.b = map;
        this.f74640c = l2;
        this.f74641d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.f74639a, a0Var.f74639a) && Intrinsics.e(this.b, a0Var.b) && Intrinsics.e(this.f74640c, a0Var.f74640c) && Intrinsics.e(this.f74641d, a0Var.f74641d);
    }

    public final int hashCode() {
        String str = this.f74639a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Long l2 = this.f74640c;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.f74641d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "WidgetPageKey(nextOffset=" + this.f74639a + ", widgetOffset=" + this.b + ", nextPageOffset=" + this.f74640c + ", nextEndPoint=" + this.f74641d + ")";
    }
}
