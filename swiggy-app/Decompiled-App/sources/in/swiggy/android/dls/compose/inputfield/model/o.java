package in.swiggy.android.dls.compose.inputfield.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o extends com.facebook.appevents.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f44415c;

    public o(q qVar) {
        qVar.getClass();
        this.f44415c = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Intrinsics.e(this.f44415c, ((o) obj).f44415c);
    }

    public final int hashCode() {
        return this.f44415c.hashCode();
    }

    public final String toString() {
        return "TextField(dataModel=" + this.f44415c + ")";
    }
}
