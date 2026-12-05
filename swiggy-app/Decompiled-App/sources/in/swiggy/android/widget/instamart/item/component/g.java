package in.swiggy.android.widget.instamart.item.component;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f73952a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.grid.viewModel.i f73954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final YGTIViewTypes f73955e;

    public g(ArrayList arrayList, String str, String str2, in.swiggy.android.widget.instamart.item.grid.viewModel.i iVar, YGTIViewTypes yGTIViewTypes) {
        yGTIViewTypes.getClass();
        this.f73952a = arrayList;
        this.b = str;
        this.f73953c = str2;
        this.f73954d = iVar;
        this.f73955e = yGTIViewTypes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f73952a.equals(gVar.f73952a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f73953c, gVar.f73953c) && this.f73954d == gVar.f73954d && this.f73955e == gVar.f73955e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f73952a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f73953c;
        return this.f73955e.hashCode() + ((this.f73954d.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "CategoryItemDataModel(imageData=" + this.f73952a + ", title=" + this.b + ", count=" + this.f73953c + ", onItemClick=" + this.f73954d + ", viewType=" + this.f73955e + ")";
    }
}
