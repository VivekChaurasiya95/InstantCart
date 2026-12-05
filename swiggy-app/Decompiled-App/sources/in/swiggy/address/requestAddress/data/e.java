package in.swiggy.address.requestAddress.data;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28393c;

    public e() {
        super("RequestAddressTextItem");
        this.f28393c = "Share your address for a\nhassle free delivery";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f28393c, ((e) obj).f28393c);
    }

    public final int hashCode() {
        return this.f28393c.hashCode();
    }

    public final String toString() {
        return w.D("RequestAddressTextItem(text=", this.f28393c, ")");
    }
}
