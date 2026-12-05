package in.swiggy.android.feature.dbbpopup.datamodel;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48305a;
    public final in.swiggy.android.commonsui.utils.dls.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.g f48306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f48307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f48308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.view.slapill.a f48309f;

    public d(String str, in.swiggy.android.commonsui.utils.dls.a aVar, in.swiggy.android.commonsui.utils.dls.g gVar, int i2, int i3, in.swiggy.android.view.slapill.a aVar2) {
        str.getClass();
        this.f48305a = str;
        this.b = aVar;
        this.f48306c = gVar;
        this.f48307d = i2;
        this.f48308e = i3;
        this.f48309f = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (Intrinsics.e(this.f48305a, dVar.f48305a) && this.b == dVar.b && this.f48306c == dVar.f48306c && this.f48307d == dVar.f48307d && this.f48308e == dVar.f48308e && Intrinsics.e(this.f48309f, dVar.f48309f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = l.b(this.f48308e, l.b(this.f48307d, (this.f48306c.hashCode() + ((this.b.hashCode() + (this.f48305a.hashCode() * 31)) * 31)) * 31, 31), 31);
        in.swiggy.android.view.slapill.a aVar = this.f48309f;
        return iB + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        return "CloseIconData(assetID=" + this.f48305a + ", urlBuilder=" + this.b + ", imageLoader=" + this.f48306c + ", width=" + this.f48307d + ", height=" + this.f48308e + ", padding=" + this.f48309f + ")";
    }
}
