package in.swiggy.android.mxn.feature.stackedwidget;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.commonsui.rv.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f59137a;

    public b(String str) {
        str.getClass();
        this.f59137a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f59137a, ((b) obj).f59137a);
    }

    public final int hashCode() {
        return this.f59137a.hashCode();
    }

    public final String toString() {
        return w.D("StackWidgetData(identifier=", this.f59137a, ")");
    }
}
