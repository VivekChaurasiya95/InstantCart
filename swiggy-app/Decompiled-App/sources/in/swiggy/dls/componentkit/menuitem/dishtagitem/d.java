package in.swiggy.dls.componentkit.menuitem.dishtagitem;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f81047a;

    public d(List list) {
        list.getClass();
        this.f81047a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f81047a, ((d) obj).f81047a);
    }

    public final int hashCode() {
        return this.f81047a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("DishTagItemDataModel(tags=", ")", this.f81047a);
    }
}
