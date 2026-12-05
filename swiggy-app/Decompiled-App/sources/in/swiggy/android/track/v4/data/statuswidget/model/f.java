package in.swiggy.android.track.v4.data.statuswidget.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66614a;

    public f(String str) {
        str.getClass();
        this.f66614a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f66614a, ((f) obj).f66614a);
    }

    public final int hashCode() {
        return this.f66614a.hashCode();
    }

    public final String toString() {
        return w.D("StatusCardCTATooltip(message=", this.f66614a, ")");
    }
}
