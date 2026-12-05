package in.swiggy.android.imshoppinglist.shoppingListV2.search;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53198a;
    public final ArrayList b;

    public d(String str, ArrayList arrayList) {
        str.getClass();
        this.f53198a = str;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f53198a, dVar.f53198a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f53198a.hashCode() * 31);
    }

    public final String toString() {
        return "SaveNameHalfCard(sourceScreen=" + this.f53198a + ", imageIds=" + this.b + ")";
    }
}
