package in.swiggy.dls.componentkit.addressSelector.datamodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f79977a;
    public final Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f79978c;

    public o(Boolean bool, Boolean bool2, i iVar) {
        this.f79977a = bool;
        this.b = bool2;
        this.f79978c = iVar;
    }

    public final i a() {
        return this.f79978c;
    }

    public final Boolean b() {
        return this.b;
    }

    public final Boolean c() {
        return this.f79977a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (!Intrinsics.e(this.f79977a, oVar.f79977a) || !Intrinsics.e(this.b, oVar.b) || !Intrinsics.e(this.f79978c, oVar.f79978c)) {
            return false;
        }
        Object obj2 = Boolean.FALSE;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        Boolean bool = this.f79977a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        i iVar = this.f79978c;
        return Boolean.FALSE.hashCode() + ((iHashCode2 + (iVar != null ? iVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ToolBarInfo(isServiceable=" + this.f79977a + ", isFastServiceable=" + this.b + ", sla=" + this.f79978c + ", isOpen=" + Boolean.FALSE + ")";
    }
}
