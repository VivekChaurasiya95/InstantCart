package in.swiggy.android.swiggylynx.plugin.restempathy;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.android.material.internal.e;
import com.swiggy.lynx.model.request.f;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0002\u0004\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/restempathy/RestEmpathyResponsePayload;", "Lcom/swiggy/lynx/model/request/f;", "Landroid/os/Parcelable;", "Companion", "$serializer", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class RestEmpathyResponsePayload extends f implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65682a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RestEmpathySharePayload f65684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65687g;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final Parcelable.Creator<RestEmpathyResponsePayload> CREATOR = new e(27);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/restempathy/RestEmpathyResponsePayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/restempathy/RestEmpathyResponsePayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return RestEmpathyResponsePayload$$serializer.INSTANCE;
        }
    }

    public RestEmpathyResponsePayload(String str, String str2, String str3, RestEmpathySharePayload restEmpathySharePayload, String str4, String str5, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        restEmpathySharePayload.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.f65682a = str;
        this.b = str2;
        this.f65683c = str3;
        this.f65684d = restEmpathySharePayload;
        this.f65685e = str4;
        this.f65686f = str5;
        this.f65687g = str6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RestEmpathyResponsePayload)) {
            return false;
        }
        RestEmpathyResponsePayload restEmpathyResponsePayload = (RestEmpathyResponsePayload) obj;
        return Intrinsics.e(this.f65682a, restEmpathyResponsePayload.f65682a) && Intrinsics.e(this.b, restEmpathyResponsePayload.b) && Intrinsics.e(this.f65683c, restEmpathyResponsePayload.f65683c) && Intrinsics.e(this.f65684d, restEmpathyResponsePayload.f65684d) && Intrinsics.e(this.f65685e, restEmpathyResponsePayload.f65685e) && Intrinsics.e(this.f65686f, restEmpathyResponsePayload.f65686f) && Intrinsics.e(this.f65687g, restEmpathyResponsePayload.f65687g);
    }

    public final int hashCode() {
        return this.f65687g.hashCode() + w.b(w.b((this.f65684d.hashCode() + w.b(w.b(this.f65682a.hashCode() * 31, 31, this.b), 31, this.f65683c)) * 31, 31, this.f65685e), 31, this.f65686f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("RestEmpathyResponsePayload(imageId=", this.f65682a, ", header=", this.b, ", message=");
        sbW.append(this.f65683c);
        sbW.append(", share=");
        sbW.append(this.f65684d);
        sbW.append(", userName=");
        androidx.compose.ui.unit.a.z(sbW, this.f65685e, ", restaurantName=", this.f65686f, ", orderId=");
        return l.v(sbW, this.f65687g, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f65682a);
        parcel.writeString(this.b);
        parcel.writeString(this.f65683c);
        this.f65684d.writeToParcel(parcel, i2);
        parcel.writeString(this.f65685e);
        parcel.writeString(this.f65686f);
        parcel.writeString(this.f65687g);
    }

    public RestEmpathyResponsePayload(int i2, String str, String str2, String str3, RestEmpathySharePayload restEmpathySharePayload, String str4, String str5, String str6) {
        if (127 != (i2 & 127)) {
            a2.b(i2, 127, RestEmpathyResponsePayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.f65682a = str;
        this.b = str2;
        this.f65683c = str3;
        this.f65684d = restEmpathySharePayload;
        this.f65685e = str4;
        this.f65686f = str5;
        this.f65687g = str6;
    }
}
