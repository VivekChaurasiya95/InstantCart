package in.swiggy.android.feature.scratchCards.ui;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50104a;

    public c(String str) {
        str.getClass();
        this.f50104a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f50104a, ((c) obj).f50104a);
    }

    public final int hashCode() {
        return this.f50104a.hashCode();
    }

    public final String toString() {
        return w.D("OnCopyCode(couponCode=", this.f50104a, ")");
    }
}
