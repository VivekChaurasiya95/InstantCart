package in.swiggy.dls.im.componentkit.croutons.cart.gifting;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.commonsui.utils.dls.g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83542a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f83543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f83544d;

    public c(String str, int i2, in.swiggy.android.commonsui.utils.dls.a aVar, g gVar) {
        this.f83542a = str;
        this.b = i2;
        this.f83543c = aVar;
        this.f83544d = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return Intrinsics.e(this.f83542a, cVar.f83542a) && this.b == cVar.b && this.f83543c == cVar.f83543c && this.f83544d == cVar.f83544d;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f83542a;
        return this.f83544d.hashCode() + ((this.f83543c.hashCode() + l.b(this.b, (str == null ? 0 : str.hashCode()) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "GiftingCartLatestItemData(imageId=", this.f83542a, ", count=", ", imageUrlBuilder=");
        sbR.append(this.f83543c);
        sbR.append(", imageLoader=");
        sbR.append(this.f83544d);
        sbR.append(")");
        return sbR.toString();
    }
}
