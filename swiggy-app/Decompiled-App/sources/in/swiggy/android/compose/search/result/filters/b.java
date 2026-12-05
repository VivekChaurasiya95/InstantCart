package in.swiggy.android.compose.search.result.filters;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36676a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f36677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.discovery.facets.compose.kit.b f36679e;

    public b(String str, String str2, a0 a0Var, int i2, in.swiggy.android.widget.discovery.facets.compose.kit.b bVar) {
        str2.getClass();
        this.f36676a = str;
        this.b = str2;
        this.f36677c = a0Var;
        this.f36678d = i2;
        this.f36679e = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f36676a.equals(bVar.f36676a) && Intrinsics.e(this.b, bVar.b) && this.f36677c.equals(bVar.f36677c) && this.f36678d == bVar.f36678d && this.f36679e.equals(bVar.f36679e);
    }

    public final int hashCode() {
        return this.f36679e.hashCode() + androidx.camera.camera2.internal.l.b(this.f36678d, (this.f36677c.hashCode() + defpackage.w.b(this.f36676a.hashCode() * 31, 31, this.b)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchFilterSuggestion(id=", this.f36676a, ", groupId=", this.b, ", facet=");
        sbW.append(this.f36677c);
        sbW.append(", sourcePosition=");
        sbW.append(this.f36678d);
        sbW.append(", chip=");
        sbW.append(this.f36679e);
        sbW.append(")");
        return sbW.toString();
    }
}
