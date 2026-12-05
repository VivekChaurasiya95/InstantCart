package in.swiggy.android.dls.compose.filterchip.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.commons.utils.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f44265d;

    public a(String str) {
        str.getClass();
        this.f44265d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f44265d, ((a) obj).f44265d);
    }

    public final int hashCode() {
        return this.f44265d.hashCode() * 31;
    }

    public final String toString() {
        return w.D("Inline(label=", this.f44265d, ", icon=null)");
    }
}
