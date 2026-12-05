package in.swiggy.android.discovery.pageskeleton.request;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.j;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.discovery.pageskeleton.model.i f42069a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42071d;

    public h(in.swiggy.android.tejas.feature.discovery.pageskeleton.model.i iVar, j jVar, String str, String str2) {
        iVar.getClass();
        this.f42069a = iVar;
        this.b = jVar;
        this.f42070c = str;
        this.f42071d = str2;
    }

    public final in.swiggy.android.tejas.feature.discovery.pageskeleton.model.i a() {
        return this.f42069a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f42069a, hVar.f42069a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f42070c, hVar.f42070c) && Intrinsics.e(this.f42071d, hVar.f42071d);
    }

    public final int hashCode() {
        int iHashCode = this.f42069a.hashCode() * 31;
        j jVar = this.b;
        int iHashCode2 = (iHashCode + (jVar == null ? 0 : jVar.hashCode())) * 31;
        String str = this.f42070c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f42071d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Success(response=");
        sb.append(this.f42069a);
        sb.append(", preferredBl=");
        sb.append(this.b);
        sb.append(", selectedTab=");
        return l.w(sb, this.f42070c, ", queryId=", this.f42071d, ")");
    }
}
