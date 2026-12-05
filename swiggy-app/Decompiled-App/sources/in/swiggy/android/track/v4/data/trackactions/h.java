package in.swiggy.android.track.v4.data.trackactions;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66739a;
    public final Function0 b;

    public h(String str, Function0 function0) {
        str.getClass();
        this.f66739a = str;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f66739a, hVar.f66739a) && this.b.equals(hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f66739a.hashCode() * 31);
    }

    public final String toString() {
        return "PillActionUIState(text=" + this.f66739a + ", onClick=" + this.b + ")";
    }
}
