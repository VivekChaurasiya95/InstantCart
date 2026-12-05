package in.swiggy.android.compose.instamart.print.composable.common;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33545a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f33546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f33547d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f33548e;

    public h(String str, String str2, f fVar, c cVar, c cVar2) {
        this.f33545a = str;
        this.b = str2;
        this.f33546c = fVar;
        this.f33547d = cVar;
        this.f33548e = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f33545a.equals(hVar.f33545a) && this.b.equals(hVar.b) && this.f33546c.equals(hVar.f33546c) && Intrinsics.e(this.f33547d, hVar.f33547d) && Intrinsics.e(this.f33548e, hVar.f33548e);
    }

    public final int hashCode() {
        int iHashCode = (this.f33546c.hashCode() + w.b(this.f33545a.hashCode() * 31, 31, this.b)) * 31;
        c cVar = this.f33547d;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        c cVar2 = this.f33548e;
        return iHashCode2 + (cVar2 != null ? cVar2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PrintErrorUiState(title=", this.f33545a, ", subtitle=", this.b, ", image=");
        sbW.append(this.f33546c);
        sbW.append(", superCta=");
        sbW.append(this.f33547d);
        sbW.append(", commonCta=");
        sbW.append(this.f33548e);
        sbW.append(")");
        return sbW.toString();
    }
}
