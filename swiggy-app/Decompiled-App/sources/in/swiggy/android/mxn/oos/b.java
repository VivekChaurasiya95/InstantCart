package in.swiggy.android.mxn.oos;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.e;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f60023a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f60025d;

    public b(ArrayList arrayList, int i2, String str, e eVar) {
        this.f60023a = arrayList;
        this.b = i2;
        this.f60024c = str;
        this.f60025d = eVar;
    }

    public final e a() {
        return this.f60025d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f60023a.equals(bVar.f60023a) && this.b == bVar.b && Intrinsics.e(this.f60024c, bVar.f60024c) && this.f60025d.equals(bVar.f60025d);
    }

    public final int hashCode() {
        int iB = l.b(this.b, this.f60023a.hashCode() * 31, 31);
        String str = this.f60024c;
        return this.f60025d.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "OOSWidgetItem(outOfStockItems=" + this.f60023a + ", oosCount=" + this.b + ", categoryName=" + this.f60024c + ", oosTile=" + this.f60025d + ")";
    }
}
