package in.swiggy.dls.componentkit.menuitem;

import android.widget.ImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81153a;

    public s(in.swiggy.android.dls.imageloading.e eVar) {
        this.f81153a = eVar;
    }

    public final void a(ImageView imageView, String str) {
        imageView.getClass();
        str.getClass();
        this.f81153a.f45174c.a(str, imageView, new in.swiggy.android.widget.compact.item.v2.compose.factory.j(24, imageView, str));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && this.f81153a.equals(((s) obj).f81153a);
    }

    public final int hashCode() {
        return this.f81153a.hashCode();
    }

    public final String toString() {
        return "RemoteAsset(imageData=" + this.f81153a + ")";
    }
}
