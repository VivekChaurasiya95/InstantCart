package in.swiggy.android.feature.print.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49739a;

    public g(String str) {
        str.getClass();
        this.f49739a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f49739a, ((g) obj).f49739a);
    }

    public final int hashCode() {
        return this.f49739a.hashCode();
    }

    public final String toString() {
        return w.D("DeleteDoc(docId=", this.f49739a, ")");
    }
}
