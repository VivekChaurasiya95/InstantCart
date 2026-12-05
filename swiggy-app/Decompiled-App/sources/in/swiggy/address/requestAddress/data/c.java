package in.swiggy.address.requestAddress.data;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28391d;

    public c(String str, String str2) {
        super("RequestAddressImageItem");
        this.f28390c = str;
        this.f28391d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f28390c, cVar.f28390c) && Intrinsics.e(this.f28391d, cVar.f28391d);
    }

    public final int hashCode() {
        return this.f28391d.hashCode() + (this.f28390c.hashCode() * 31);
    }

    public final String toString() {
        return l.q("RequestAddressImageItem(imageUrl=", this.f28390c, ", contentDescription=", this.f28391d, ")");
    }
}
