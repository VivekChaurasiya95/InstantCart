package in.swiggy.address.searchLocation.sources.data;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28562c;

    public d(String str) {
        super("HeaderItem");
        this.f28562c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f28562c, ((d) obj).f28562c);
    }

    public final int hashCode() {
        return this.f28562c.hashCode();
    }

    public final String toString() {
        return w.D("HeaderItem(text=", this.f28562c, ")");
    }
}
