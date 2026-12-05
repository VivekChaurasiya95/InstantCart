package in.swiggy.dls.componentkit.slot;

import in.swiggy.android.tejas.commons.oldapi.models.menu.c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f82046a;
    public final in.swiggy.android.tejas.commons.model.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f82047c;

    public a(List list, in.swiggy.android.tejas.commons.model.a aVar, c cVar) {
        list.getClass();
        this.f82046a = list;
        this.b = aVar;
        this.f82047c = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f82046a, aVar.f82046a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f82047c, aVar.f82047c);
    }

    public final int hashCode() {
        int iHashCode = this.f82046a.hashCode() * 31;
        in.swiggy.android.tejas.commons.model.a aVar = this.b;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        c cVar = this.f82047c;
        return iHashCode2 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "BadgeSlotRow(badges=" + this.f82046a + ", separatorConfig=" + this.b + ", style=" + this.f82047c + ")";
    }
}
