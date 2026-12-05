package in.swiggy.android.tejas.feature.listing;

import com.swiggy.gandalf.widgets.v2.RequestMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final in.swiggy.android.tejas.f listingResponse;

    @NotNull
    private final RequestMode requestMode;

    public b(in.swiggy.android.tejas.f fVar, RequestMode requestMode) {
        fVar.getClass();
        requestMode.getClass();
        this.listingResponse = fVar;
        this.requestMode = requestMode;
    }

    public final in.swiggy.android.tejas.f a() {
        return this.listingResponse;
    }

    public final RequestMode b() {
        return this.requestMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.listingResponse, bVar.listingResponse) && Intrinsics.e(this.requestMode, bVar.requestMode);
    }

    public final int hashCode() {
        return this.requestMode.hashCode() + (this.listingResponse.hashCode() * 31);
    }

    public final String toString() {
        return "FoodListingResponse(listingResponse=" + this.listingResponse + ", requestMode=" + this.requestMode + ")";
    }
}
