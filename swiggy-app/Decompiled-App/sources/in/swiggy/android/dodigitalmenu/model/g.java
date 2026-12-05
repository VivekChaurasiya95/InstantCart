package in.swiggy.android.dodigitalmenu.model;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f45977a;
    public final ArrayList b;

    public g(ArrayList arrayList, LinkedHashMap linkedHashMap) {
        this.f45977a = linkedHashMap;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f45977a.equals(gVar.f45977a) && this.b.equals(gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f45977a.hashCode() * 31);
    }

    public final String toString() {
        return "DigitalMenuMap(categories=" + this.f45977a + ", categoryOrder=" + this.b + ")";
    }
}
