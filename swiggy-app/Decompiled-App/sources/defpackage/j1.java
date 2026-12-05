package defpackage;

import in.swiggy.android.accounts.utils.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class j1 extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f87221h;

    public j1(String str) {
        this.f87221h = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j1) && Intrinsics.e(this.f87221h, ((j1) obj).f87221h);
    }

    public final int hashCode() {
        String str = this.f87221h;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("Duplicate(inFlightEventId=", this.f87221h, ")");
    }
}
