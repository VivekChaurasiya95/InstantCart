package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82507a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f82508c;

    public c(String str, String str2, d dVar) {
        this.f82507a = str;
        this.b = str2;
        this.f82508c = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f82507a, cVar.f82507a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f82508c, cVar.f82508c);
    }

    public final int hashCode() {
        String str = this.f82507a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        d dVar = this.f82508c;
        return iHashCode2 + (dVar != null ? dVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PopUpHeaderData(title=", this.f82507a, ", subTitle=", this.b, ", headerStyling=");
        sbW.append(this.f82508c);
        sbW.append(")");
        return sbW.toString();
    }
}
