package in.swiggy.dls.do_component_kit.aireviewsummary.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82347a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f82348c;

    public f(String str, String str2, in.swiggy.android.dls.imageloading.e eVar) {
        this.f82347a = str;
        this.b = str2;
        this.f82348c = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f82347a, fVar.f82347a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f82348c, fVar.f82348c);
    }

    public final int hashCode() {
        String str = this.f82347a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.f82348c;
        return iHashCode2 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MediaFileDataModel(type=", this.f82347a, ", url=", this.b, ", imageData=");
        sbW.append(this.f82348c);
        sbW.append(")");
        return sbW.toString();
    }
}
