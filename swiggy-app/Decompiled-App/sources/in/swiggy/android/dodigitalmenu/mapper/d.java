package in.swiggy.android.dodigitalmenu.mapper;

import in.swiggy.android.dodigitalmenu.model.g;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f45946a;
    public final LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f45947c;

    public d(g gVar, LinkedHashMap linkedHashMap, ArrayList arrayList) {
        this.f45946a = gVar;
        this.b = linkedHashMap;
        this.f45947c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f45946a.equals(dVar.f45946a) && this.b.equals(dVar.b) && this.f45947c.equals(dVar.f45947c);
    }

    public final int hashCode() {
        return this.f45947c.hashCode() + ((this.b.hashCode() + (this.f45946a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MappingResult(digitalMenuMap=");
        sb.append(this.f45946a);
        sb.append(", categoryItemsMap=");
        sb.append(this.b);
        sb.append(", allDishViewModels=");
        return androidx.activity.a.l(")", sb, this.f45947c);
    }
}
