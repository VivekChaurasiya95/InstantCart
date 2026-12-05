package in.swiggy.android.clusterwidget.datamodel;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends in.swiggy.android.widget.rxcards.viewmodels.rig.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31147a;

    public c(String str) {
        str.getClass();
        this.f31147a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f31147a, ((c) obj).f31147a);
    }

    public final int hashCode() {
        return this.f31147a.hashCode();
    }

    public final String toString() {
        return w.D("Lottie(url=", this.f31147a, ")");
    }
}
