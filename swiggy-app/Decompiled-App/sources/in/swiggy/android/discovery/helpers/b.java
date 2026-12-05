package in.swiggy.android.discovery.helpers;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends ListingCardEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42002a;

    public b(String str) {
        super(null, null, false, null, 15, null);
        this.f42002a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f42002a, ((b) obj).f42002a);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.f42002a;
    }

    public final int hashCode() {
        return this.f42002a.hashCode();
    }

    public final String toString() {
        return w.D("MinimalRestaurantEntity(data=", this.f42002a, ")");
    }
}
