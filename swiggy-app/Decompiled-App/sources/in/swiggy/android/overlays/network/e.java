package in.swiggy.android.overlays.network;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61431a;

    public e(String str) {
        str.getClass();
        this.f61431a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f61431a, ((e) obj).f61431a);
    }

    public final int hashCode() {
        return this.f61431a.hashCode();
    }

    public final String toString() {
        return w.D("NetworkError(message=", this.f61431a, ")");
    }
}
