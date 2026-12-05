package in.swiggy.android.dodigitalmenu.model;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.itemcategory.models.d f45967a;
    public final ArrayList b;

    public c(in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar, ArrayList arrayList) {
        this.f45967a = dVar;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f45967a, cVar.f45967a) && this.b.equals(cVar.b);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = this.f45967a;
        return this.b.hashCode() + ((dVar == null ? 0 : dVar.hashCode()) * 31);
    }

    public final String toString() {
        return "CategoryMenu(specialCategory=" + this.f45967a + ", categories=" + this.b + ")";
    }
}
