package in.swiggy.android.feature.print.model;

import in.swiggy.android.tejas.print.data.o;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f49734a;
    public final o b;

    public b(ArrayList arrayList, o oVar) {
        oVar.getClass();
        this.f49734a = arrayList;
        this.b = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f49734a.equals(bVar.f49734a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f49734a.hashCode() * 31);
    }

    public final String toString() {
        return "ConfigurationOptionsSet(configurations=" + this.f49734a + ", itemInfo=" + this.b + ")";
    }
}
