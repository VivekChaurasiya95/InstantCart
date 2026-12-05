package in.swiggy.android.widget.presearchquery.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76223a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PreSearchQueryWidgetKind f76225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f76226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f76227f;

    public n(String str, String str2, String str3, PreSearchQueryWidgetKind preSearchQueryWidgetKind, m mVar, i iVar) {
        str2.getClass();
        str3.getClass();
        this.f76223a = str;
        this.b = str2;
        this.f76224c = str3;
        this.f76225d = preSearchQueryWidgetKind;
        this.f76226e = mVar;
        this.f76227f = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f76223a.equals(nVar.f76223a) && Intrinsics.e(this.b, nVar.b) && Intrinsics.e(this.f76224c, nVar.f76224c) && this.f76225d == nVar.f76225d && this.f76226e.equals(nVar.f76226e) && Intrinsics.e(this.f76227f, nVar.f76227f);
    }

    public final int hashCode() {
        int iHashCode = (this.f76226e.hashCode() + ((this.f76225d.hashCode() + defpackage.w.b(defpackage.w.b(this.f76223a.hashCode() * 31, 31, this.b), 31, this.f76224c)) * 31)) * 31;
        i iVar = this.f76227f;
        return iHashCode + (iVar == null ? 0 : iVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("PreSearchQueryItemUiModel(id=", this.f76223a, ", displayQuery=", this.b, ", fullQuery=");
        sbW.append(this.f76224c);
        sbW.append(", kind=");
        sbW.append(this.f76225d);
        sbW.append(", icon=");
        sbW.append(this.f76226e);
        sbW.append(", accessibility=");
        sbW.append(this.f76227f);
        sbW.append(")");
        return sbW.toString();
    }
}
