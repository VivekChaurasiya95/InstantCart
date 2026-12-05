package in.swiggy.android.compose.search.suggestion;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37571a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f37573d;

    public f(String str, String str2, long j2, e eVar) {
        str.getClass();
        str2.getClass();
        this.f37571a = str;
        this.b = str2;
        this.f37572c = j2;
        this.f37573d = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f37571a, fVar.f37571a) && Intrinsics.e(this.b, fVar.b) && this.f37572c == fVar.f37572c && this.f37573d.equals(fVar.f37573d);
    }

    public final int hashCode() {
        return this.f37573d.hashCode() + androidx.camera.camera2.internal.l.c(defpackage.w.b(this.f37571a.hashCode() * 31, 31, this.b), 31, this.f37572c);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchAutoSuggestEffect(launchId=", this.f37571a, ", trackingId=", this.b, ", inputRevision=");
        sbW.append(this.f37572c);
        sbW.append(", action=");
        sbW.append(this.f37573d);
        sbW.append(")");
        return sbW.toString();
    }
}
