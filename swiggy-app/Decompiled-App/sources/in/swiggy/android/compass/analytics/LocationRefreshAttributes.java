package in.swiggy.android.compass.analytics;

import in.swiggy.koordinates.compass.analytics.c;
import in.swiggy.koordinates.compass.analytics.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/compass/analytics/LocationRefreshAttributes;", "", "Companion", "$serializer", "compass"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class LocationRefreshAttributes {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f33047a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f33048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f33049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f33050e;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/compass/analytics/LocationRefreshAttributes$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/compass/analytics/LocationRefreshAttributes;", "serializer", "()Lkotlinx/serialization/KSerializer;", "compass"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return LocationRefreshAttributes$$serializer.f33051a;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocationRefreshAttributes)) {
            return false;
        }
        LocationRefreshAttributes locationRefreshAttributes = (LocationRefreshAttributes) obj;
        return Intrinsics.e(this.f33047a, locationRefreshAttributes.f33047a) && Intrinsics.e(this.b, locationRefreshAttributes.b) && Intrinsics.e(this.f33048c, locationRefreshAttributes.f33048c) && Intrinsics.e(this.f33049d, locationRefreshAttributes.f33049d) && Intrinsics.e(this.f33050e, locationRefreshAttributes.f33050e);
    }

    public final int hashCode() {
        String str = this.f33047a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        c cVar = this.b;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        l lVar = this.f33048c;
        int iHashCode3 = (iHashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        String str2 = this.f33049d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        c cVar2 = this.f33050e;
        return iHashCode4 + (cVar2 != null ? cVar2.hashCode() : 0);
    }

    public final String toString() {
        return "LocationRefreshAttributes(defaultingInstanceId=" + this.f33047a + ", defaultAddressInfo=" + this.b + ", gpsInfoWhileFetching=" + this.f33048c + ", updatedInstanceId=" + this.f33049d + ", updatedAddressInfo=" + this.f33050e + ")";
    }
}
