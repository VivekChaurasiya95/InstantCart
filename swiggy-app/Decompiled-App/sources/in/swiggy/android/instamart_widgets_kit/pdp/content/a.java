package in.swiggy.android.instamart_widgets_kit.pdp.content;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55044a;

    public a(String str) {
        str.getClass();
        this.f55044a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f55044a, ((a) obj).f55044a);
    }

    public final int hashCode() {
        return this.f55044a.hashCode();
    }

    public final String toString() {
        return w.D("ImageContent(imageUrl=", this.f55044a, ")");
    }
}
