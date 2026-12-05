package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f41441a;
    public final Intent b;

    public e0(Intent intent, boolean z) {
        this.f41441a = z;
        this.b = intent;
    }

    public final boolean a() {
        return this.f41441a;
    }

    public final Intent b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f41441a == e0Var.f41441a && Intrinsics.e(this.b, e0Var.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f41441a) * 31;
        Intent intent = this.b;
        return iHashCode + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        return "CityMismatchForSearchResult(cityMismatch=" + this.f41441a + ", coordinatorIntent=" + this.b + ")";
    }
}
