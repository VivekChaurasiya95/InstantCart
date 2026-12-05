package in.swiggy.android.widget.instamart.item.component.shoppingList;

import in.swiggy.android.compose.screen.host.o6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74076a;
    public final in.swiggy.android.dls.imageloading.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f74077c;

    public e(String str, in.swiggy.android.dls.imageloading.e eVar, in.swiggy.android.dls.imageloading.e eVar2) {
        this.f74076a = str;
        this.b = eVar;
        this.f74077c = eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f74076a, eVar.f74076a) && this.b.equals(eVar.b) && Intrinsics.e(this.f74077c, eVar.f74077c);
    }

    public final int hashCode() {
        String str = this.f74076a;
        int iA = o6.a((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        in.swiggy.android.dls.imageloading.e eVar = this.f74077c;
        return iA + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        return "ImageDataWithTitle(title=" + this.f74076a + ", imageData=" + this.b + ", secondaryImageId=" + this.f74077c + ")";
    }
}
