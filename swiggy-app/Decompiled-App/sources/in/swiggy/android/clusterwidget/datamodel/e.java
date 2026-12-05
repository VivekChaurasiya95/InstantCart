package in.swiggy.android.clusterwidget.datamodel;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends in.swiggy.android.widget.rxcards.viewmodels.rig.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31151a;

    public e(String str) {
        str.getClass();
        this.f31151a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f31151a, ((e) obj).f31151a);
    }

    public final int hashCode() {
        return this.f31151a.hashCode();
    }

    public final String toString() {
        return w.D("SolidColor(hexCode=", this.f31151a, ")");
    }
}
