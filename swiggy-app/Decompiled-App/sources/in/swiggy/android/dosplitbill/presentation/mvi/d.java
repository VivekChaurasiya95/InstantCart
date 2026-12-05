package in.swiggy.android.dosplitbill.presentation.mvi;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47287a;

    public d(String str) {
        str.getClass();
        this.f47287a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f47287a, ((d) obj).f47287a);
    }

    public final int hashCode() {
        return this.f47287a.hashCode();
    }

    public final String toString() {
        return w.D("SearchQuery(query=", this.f47287a, ")");
    }
}
