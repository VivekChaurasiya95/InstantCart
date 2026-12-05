package in.swiggy.android.compose.search.result.overlays;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37032a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f37034d;

    public f(in.swiggy.android.dls.imageloading.a aVar, String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.f37032a = z;
        this.b = str;
        this.f37033c = str2;
        this.f37034d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f37032a == fVar.f37032a && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f37033c, fVar.f37033c) && Intrinsics.e(this.f37034d, fVar.f37034d);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(Boolean.hashCode(this.f37032a) * 31, 31, this.b), 31, this.f37033c);
        in.swiggy.android.dls.imageloading.a aVar = this.f37034d;
        return iB + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("SearchBackToTopState(visible=", ", title=", this.b, this.f37032a, ", imageUrl=");
        sbH.append(this.f37033c);
        sbH.append(", imageBuilder=");
        sbH.append(this.f37034d);
        sbH.append(")");
        return sbH.toString();
    }
}
