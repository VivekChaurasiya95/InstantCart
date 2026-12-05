package in.swiggy.android.commonapp.search.compose.suggestion;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f31806a;
    public final u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v f31808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f31809e;

    public w(u uVar, u uVar2, int i2, v vVar, t tVar) {
        this.f31806a = uVar;
        this.b = uVar2;
        this.f31807c = i2;
        this.f31808d = vVar;
        this.f31809e = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f31806a.equals(wVar.f31806a) && this.b.equals(wVar.b) && this.f31807c == wVar.f31807c && this.f31808d.equals(wVar.f31808d) && this.f31809e.equals(wVar.f31809e);
    }

    public final int hashCode() {
        return ((this.f31808d.hashCode() + androidx.camera.camera2.internal.l.b(this.f31807c, (this.b.hashCode() + (this.f31806a.hashCode() * 31)) * 31, 31)) * 31) - 1092184357;
    }

    public final String toString() {
        return "SearchSuggestionErrorPresentationProfile(online=" + this.f31806a + ", offline=" + this.b + ", lowerBackgroundColorResId=" + this.f31807c + ", retry=" + this.f31808d + ", analytics=" + this.f31809e + ")";
    }
}
