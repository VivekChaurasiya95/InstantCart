package in.swiggy.android.track.v4.repository.local.crosssell;

import androidx.appcompat.widget.a1;
import in.swiggy.android.instamart_base.store.m;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f66992a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f66993c;

    public a(m mVar, j jVar, List list) {
        mVar.getClass();
        jVar.getClass();
        list.getClass();
        this.f66992a = mVar;
        this.b = jVar;
        this.f66993c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f66992a, aVar.f66992a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f66993c, aVar.f66993c);
    }

    public final int hashCode() {
        return this.f66993c.hashCode() + ((this.b.hashCode() + (this.f66992a.f54253c.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CrossSellStoreData(newStoreConfigWrapper=");
        sb.append(this.f66992a);
        sb.append(", storeLocation=");
        sb.append(this.b);
        sb.append(", itemIds=");
        return a1.m(sb, this.f66993c, ")");
    }
}
