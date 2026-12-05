package in.swiggy.address.requestAddress.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f28389f;

    public b() {
        super("RequestAddressErrorItem");
        this.f28386c = "android/static-assets/images/address/circle_add_address_v2.png";
        this.f28387d = "No Saved Addresses";
        this.f28388e = "You don’t have any saved addresses";
        this.f28389f = "Add a new address and\ncontinue sharing";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f28386c, bVar.f28386c) && Intrinsics.e(this.f28387d, bVar.f28387d) && Intrinsics.e(this.f28388e, bVar.f28388e) && Intrinsics.e(this.f28389f, bVar.f28389f);
    }

    public final int hashCode() {
        return this.f28389f.hashCode() + w.b(w.b(this.f28386c.hashCode() * 31, 31, this.f28387d), 31, this.f28388e);
    }

    public final String toString() {
        return l.w(w.w("RequestAddressErrorItem(imageUrl=", this.f28386c, ", contentDescription=", this.f28387d, ", title="), this.f28388e, ", subTitle=", this.f28389f, ")");
    }
}
