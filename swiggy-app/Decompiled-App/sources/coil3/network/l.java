package coil3.network;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13757a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f13758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final coil3.i f13759d;

    public l(String str, String str2, k kVar, coil3.i iVar) {
        this.f13757a = str;
        this.b = str2;
        this.f13758c = kVar;
        this.f13759d = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f13757a.equals(lVar.f13757a) && Intrinsics.e(this.b, lVar.b) && this.f13758c.equals(lVar.f13758c) && Intrinsics.e(this.f13759d, lVar.f13759d);
    }

    public final int hashCode() {
        return this.f13759d.f13608a.hashCode() + androidx.activity.a.d(this.f13758c.f13737a, w.b(this.f13757a.hashCode() * 31, 31, this.b), 961);
    }

    public final String toString() {
        StringBuilder sbW = w.w("NetworkRequest(url=", this.f13757a, ", method=", this.b, ", headers=");
        sbW.append(this.f13758c);
        sbW.append(", body=null, extras=");
        sbW.append(this.f13759d);
        sbW.append(")");
        return sbW.toString();
    }
}
