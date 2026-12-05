package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare;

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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0002\u0004\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/socialshare/ShareRequestPayload;", "Lcom/swiggy/lynx/model/request/f;", "Landroid/os/Parcelable;", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class ShareRequestPayload extends f implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65829a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f65832e;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public static final Parcelable.Creator<ShareRequestPayload> CREATOR = new e(28);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/socialshare/ShareRequestPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/swiggylynxcoreplugin/socialshare/ShareRequestPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return ShareRequestPayload$$serializer.INSTANCE;
        }
    }

    public ShareRequestPayload(int i2, String str, String str2, String str3, String str4, String str5) {
        if ((i2 & 1) == 0) {
            this.f65829a = null;
        } else {
            this.f65829a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f65830c = null;
        } else {
            this.f65830c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f65831d = null;
        } else {
            this.f65831d = str4;
        }
        if ((i2 & 16) == 0) {
            this.f65832e = null;
        } else {
            this.f65832e = str5;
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
        if (!(obj instanceof ShareRequestPayload)) {
            return false;
        }
        ShareRequestPayload shareRequestPayload = (ShareRequestPayload) obj;
        return Intrinsics.e(this.f65829a, shareRequestPayload.f65829a) && Intrinsics.e(this.b, shareRequestPayload.b) && Intrinsics.e(this.f65830c, shareRequestPayload.f65830c) && Intrinsics.e(this.f65831d, shareRequestPayload.f65831d) && Intrinsics.e(this.f65832e, shareRequestPayload.f65832e);
    }

    public final int hashCode() {
        String str = this.f65829a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f65830c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f65831d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f65832e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ShareRequestPayload(message=", this.f65829a, ", title=", this.b, ", platform=");
        androidx.compose.ui.unit.a.z(sbW, this.f65830c, ", url=", this.f65831d, ", image=");
        return l.v(sbW, this.f65832e, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f65829a);
        parcel.writeString(this.b);
        parcel.writeString(this.f65830c);
        parcel.writeString(this.f65831d);
        parcel.writeString(this.f65832e);
    }

    public ShareRequestPayload(String str, String str2, String str3, String str4, String str5) {
        this.f65829a = str;
        this.b = str2;
        this.f65830c = str3;
        this.f65831d = str4;
        this.f65832e = str5;
    }
}
