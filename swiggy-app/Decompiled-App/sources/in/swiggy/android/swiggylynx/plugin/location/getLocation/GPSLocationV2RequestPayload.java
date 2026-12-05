package in.swiggy.android.swiggylynx.plugin.location.getLocation;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import com.swiggy.lynx.model.request.f;
import defpackage.w;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/location/getLocation/GPSLocationV2RequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class GPSLocationV2RequestPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f65401a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65402c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/location/getLocation/GPSLocationV2RequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/location/getLocation/GPSLocationV2RequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return GPSLocationV2RequestPayload$$serializer.INSTANCE;
        }
    }

    public GPSLocationV2RequestPayload(int i2, int i3, boolean z, boolean z2) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, GPSLocationV2RequestPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65401a = z;
        this.b = z2;
        this.f65402c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GPSLocationV2RequestPayload)) {
            return false;
        }
        GPSLocationV2RequestPayload gPSLocationV2RequestPayload = (GPSLocationV2RequestPayload) obj;
        return this.f65401a == gPSLocationV2RequestPayload.f65401a && this.b == gPSLocationV2RequestPayload.b && this.f65402c == gPSLocationV2RequestPayload.f65402c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f65402c) + w.c(Boolean.hashCode(this.f65401a) * 31, 31, this.b);
    }

    public final String toString() {
        return l.r(x0.q("GPSLocationV2RequestPayload(permissionRequired=", ", accurateLocationRequired=", ", accuracyLevel=", this.f65401a, this.b), this.f65402c, ")");
    }
}
