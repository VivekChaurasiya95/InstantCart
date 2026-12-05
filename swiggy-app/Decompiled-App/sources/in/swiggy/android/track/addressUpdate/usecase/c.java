package in.swiggy.android.track.addressUpdate.usecase;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.track.addressUpdate.models.e f66248a;

    public c(in.swiggy.android.track.addressUpdate.models.e eVar) {
        eVar.getClass();
        this.f66248a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f66248a, ((c) obj).f66248a);
    }

    public final int hashCode() {
        return this.f66248a.hashCode();
    }

    public final String toString() {
        return "LiApi(data=" + this.f66248a + ")";
    }
}
