package in.swiggy.android.swiggylynx.plugin.location.selectedlocation;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.unit.a;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/location/selectedlocation/SelectedLocationPayload;", "", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class SelectedLocationPayload {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f65404a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65408f;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/location/selectedlocation/SelectedLocationPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/location/selectedlocation/SelectedLocationPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return SelectedLocationPayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SelectedLocationPayload(int i2, double d2, double d3, String str, String str2, String str3, String str4) {
        if (63 != (i2 & 63)) {
            a2.b(i2, 63, SelectedLocationPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65404a = d2;
        this.b = d3;
        this.f65405c = str;
        this.f65406d = str2;
        this.f65407e = str3;
        this.f65408f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectedLocationPayload)) {
            return false;
        }
        SelectedLocationPayload selectedLocationPayload = (SelectedLocationPayload) obj;
        return Double.compare(this.f65404a, selectedLocationPayload.f65404a) == 0 && Double.compare(this.b, selectedLocationPayload.b) == 0 && Intrinsics.e(this.f65405c, selectedLocationPayload.f65405c) && Intrinsics.e(this.f65406d, selectedLocationPayload.f65406d) && Intrinsics.e(this.f65407e, selectedLocationPayload.f65407e) && Intrinsics.e(this.f65408f, selectedLocationPayload.f65408f);
    }

    public final int hashCode() {
        return this.f65408f.hashCode() + w.b(w.b(w.b(a1.b(this.b, Double.hashCode(this.f65404a) * 31, 31), 31, this.f65405c), 31, this.f65406d), 31, this.f65407e);
    }

    public final String toString() {
        StringBuilder sbP = a1.p("SelectedLocationPayload(lat=", ", lng=", this.f65404a);
        sbP.append(this.b);
        sbP.append(", addressId=");
        sbP.append(this.f65405c);
        a.z(sbP, ", annotation=", this.f65406d, ", displayableName=", this.f65407e);
        return w.p(sbP, ", addressTag=", this.f65408f, ")");
    }

    public SelectedLocationPayload(double d2, double d3, String str, String str2, String str3, String str4) {
        this.f65404a = d2;
        this.b = d3;
        this.f65405c = str;
        this.f65406d = str2;
        this.f65407e = str3;
        this.f65408f = str4;
    }
}
