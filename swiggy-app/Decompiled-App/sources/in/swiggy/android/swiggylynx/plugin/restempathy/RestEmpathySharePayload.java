package in.swiggy.android.swiggylynx.plugin.restempathy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.android.material.internal.f;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/restempathy/RestEmpathySharePayload;", "Landroid/os/Parcelable;", "Companion", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class RestEmpathySharePayload implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65688a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65691e;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final Parcelable.Creator<RestEmpathySharePayload> CREATOR = new f(27);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/restempathy/RestEmpathySharePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/restempathy/RestEmpathySharePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return RestEmpathySharePayload$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ RestEmpathySharePayload(int i2, String str, String str2, String str3, String str4, String str5) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, RestEmpathySharePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65688a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.f65689c = null;
        } else {
            this.f65689c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f65690d = null;
        } else {
            this.f65690d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f65691e = null;
        } else {
            this.f65691e = str5;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RestEmpathySharePayload)) {
            return false;
        }
        RestEmpathySharePayload restEmpathySharePayload = (RestEmpathySharePayload) obj;
        return Intrinsics.e(this.f65688a, restEmpathySharePayload.f65688a) && Intrinsics.e(this.b, restEmpathySharePayload.b) && Intrinsics.e(this.f65689c, restEmpathySharePayload.f65689c) && Intrinsics.e(this.f65690d, restEmpathySharePayload.f65690d) && Intrinsics.e(this.f65691e, restEmpathySharePayload.f65691e);
    }

    public final int hashCode() {
        int iB = w.b(this.f65688a.hashCode() * 31, 31, this.b);
        String str = this.f65689c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f65690d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f65691e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("RestEmpathySharePayload(buttonText=", this.f65688a, ", header=", this.b, ", message=");
        androidx.compose.ui.unit.a.z(sbW, this.f65689c, ", title=", this.f65690d, ", url=");
        return l.v(sbW, this.f65691e, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f65688a);
        parcel.writeString(this.b);
        parcel.writeString(this.f65689c);
        parcel.writeString(this.f65690d);
        parcel.writeString(this.f65691e);
    }

    public RestEmpathySharePayload(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        this.f65688a = str;
        this.b = str2;
        this.f65689c = str3;
        this.f65690d = str4;
        this.f65691e = str5;
    }
}
