package in.swiggy.android.feature.rating.util;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49989a;

    public a(String str) {
        str.getClass();
        this.f49989a = str;
    }

    public final String a() {
        return this.f49989a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f49989a, ((a) obj).f49989a);
    }

    public final int hashCode() {
        return this.f49989a.hashCode() + (Boolean.hashCode(true) * 31);
    }

    public final String toString() {
        return w.D("RatingCroutonEvent(hide=true, orderId=", this.f49989a, ")");
    }
}
