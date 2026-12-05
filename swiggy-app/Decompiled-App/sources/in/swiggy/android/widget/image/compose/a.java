package in.swiggy.android.widget.image.compose;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73530a;

    public a(String str) {
        str.getClass();
        this.f73530a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f73530a, ((a) obj).f73530a);
    }

    public final int hashCode() {
        return this.f73530a.hashCode();
    }

    public final String toString() {
        return w.D("CardTap(imageId=", this.f73530a, ")");
    }
}
