package in.swiggy.android.dls.imageloading;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45173a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f45174c;

    public e(String str, h hVar, g gVar) {
        str.getClass();
        hVar.getClass();
        gVar.getClass();
        this.f45173a = str;
        this.b = hVar;
        this.f45174c = gVar;
    }

    public final String a() {
        return this.f45173a;
    }

    public final g b() {
        return this.f45174c;
    }

    public final h c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f45173a, eVar.f45173a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f45174c, eVar.f45174c);
    }

    public final int hashCode() {
        return this.f45174c.hashCode() + ((this.b.hashCode() + (this.f45173a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ImageData(assetID=" + this.f45173a + ", urlBuilder=" + this.b + ", imageLoader=" + this.f45174c + ")";
    }
}
