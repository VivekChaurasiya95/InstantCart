package in.swiggy.android.tejas.feature.listing;

import com.swiggy.gandalf.widgets.v2.Response;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class m {
    private final String edgeCacheError;

    @NotNull
    private final Response gandalfResponse;

    @NotNull
    private final l listingResponse;

    public m(l lVar, Response response) {
        response.getClass();
        this.listingResponse = lVar;
        this.gandalfResponse = response;
        this.edgeCacheError = null;
    }

    public final l a() {
        return this.listingResponse;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.listingResponse, mVar.listingResponse) && Intrinsics.e(this.gandalfResponse, mVar.gandalfResponse) && Intrinsics.e(this.edgeCacheError, mVar.edgeCacheError);
    }

    public final int hashCode() {
        int iHashCode = (this.gandalfResponse.hashCode() + (this.listingResponse.hashCode() * 31)) * 31;
        String str = this.edgeCacheError;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        l lVar = this.listingResponse;
        Response response = this.gandalfResponse;
        String str = this.edgeCacheError;
        StringBuilder sb = new StringBuilder("ListingResponseWithGandalfResponse(listingResponse=");
        sb.append(lVar);
        sb.append(", gandalfResponse=");
        sb.append(response);
        sb.append(", edgeCacheError=");
        return androidx.camera.camera2.internal.l.v(sb, str, ")");
    }
}
