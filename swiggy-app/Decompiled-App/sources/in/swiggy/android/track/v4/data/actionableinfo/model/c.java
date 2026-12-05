package in.swiggy.android.track.v4.data.actionableinfo.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends ListingCardEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f66430a;

    public c(b bVar) {
        super(null, null, false, null, 15, null);
        this.f66430a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f66430a, ((c) obj).f66430a);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.f66430a;
    }

    public final int hashCode() {
        return this.f66430a.hashCode();
    }

    public final String toString() {
        return "ActionableInfoPanelEntity(data=" + this.f66430a + ")";
    }
}
