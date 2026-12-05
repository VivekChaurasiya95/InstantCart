package in.swiggy.android.imPdp;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52736a;

    public c(String str) {
        str.getClass();
        this.f52736a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f52736a, ((c) obj).f52736a);
    }

    public final int hashCode() {
        return this.f52736a.hashCode();
    }

    public final String toString() {
        return w.D("OpenGiftCardCustomization(deepLink=", this.f52736a, ")");
    }
}
