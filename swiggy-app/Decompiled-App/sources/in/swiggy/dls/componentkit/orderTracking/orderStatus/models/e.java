package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81311a;
    public final in.swiggy.android.payment.utility.placeorder.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f81312c;

    public e(String str, in.swiggy.android.payment.utility.placeorder.e eVar, ArrayList arrayList) {
        this.f81311a = str;
        this.b = eVar;
        this.f81312c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f81311a.equals(eVar.f81311a) && this.b == eVar.b && this.f81312c.equals(eVar.f81312c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f81312c.hashCode() + ((this.b.hashCode() + (this.f81311a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DlsCkRatingItemsRowModel(title=");
        sb.append(this.f81311a);
        sb.append(", onTitleClick=");
        sb.append(this.b);
        sb.append(", imageUrls=");
        return androidx.activity.a.l(")", sb, this.f81312c);
    }
}
