package in.swiggy.android.feature.print.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49737a;

    public e(String str) {
        str.getClass();
        this.f49737a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f49737a, ((e) obj).f49737a);
    }

    public final int hashCode() {
        return this.f49737a.hashCode();
    }

    public final String toString() {
        return w.D("ChangePrintColor(colorType=", this.f49737a, ")");
    }
}
