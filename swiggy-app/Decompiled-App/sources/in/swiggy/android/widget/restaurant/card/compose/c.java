package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends in.swiggy.android.widget.rxcards.viewmodels.rig.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76821a;
    public final String b;

    public c(String str, String str2) {
        str2.getClass();
        this.f76821a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f76821a, cVar.f76821a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        String str = this.f76821a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("WithBadge(badgeIconId=", this.f76821a, ", text=", this.b, ")");
    }
}
