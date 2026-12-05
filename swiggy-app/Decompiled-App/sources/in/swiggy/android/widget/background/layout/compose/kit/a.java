package in.swiggy.android.widget.background.layout.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69012a;

    public a(String str) {
        str.getClass();
        this.f69012a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f69012a, ((a) obj).f69012a);
    }

    public final int hashCode() {
        return this.f69012a.hashCode();
    }

    public final String toString() {
        return w.D("Image(imageId=", this.f69012a, ")");
    }
}
