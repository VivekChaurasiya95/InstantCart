package in.swiggy.android.tejas.feature.tracking.remindNudge.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.facebook.appevents.j;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\b\u0018\u0000 \u000b2\u00020\u0001:\u0002\b\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/tracking/remindNudge/model/HalfCardSectionInfo;", "Landroid/os/Parcelable;", "", "message", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "imageId", "a", "trailingIcon", "c", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class HalfCardSectionInfo implements Parcelable {
    private final String imageId;
    private final String message;
    private final String trailingIcon;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<HalfCardSectionInfo> CREATOR = new c();

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo", aVar, 3);
            l1Var.k("message", true);
            l1Var.k("imageId", true);
            l1Var.k("trailingIcon", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            z1 z1Var = z1.f88597a;
            return new KSerializer[]{j.x(z1Var), j.x(z1Var), j.x(z1Var)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            boolean z = true;
            int i2 = 0;
            String str = null;
            String str2 = null;
            String str3 = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                    i2 |= 1;
                } else if (iO == 1) {
                    str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                    i2 |= 2;
                } else {
                    if (iO != 2) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    str3 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str3);
                    i2 |= 4;
                }
            }
            aVarB.c(serialDescriptor);
            return new HalfCardSectionInfo(i2, str, str2, str3);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            HalfCardSectionInfo halfCardSectionInfo = (HalfCardSectionInfo) obj;
            halfCardSectionInfo.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            HalfCardSectionInfo.e(halfCardSectionInfo, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public static final class c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new HalfCardSectionInfo(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new HalfCardSectionInfo[i2];
        }
    }

    public /* synthetic */ HalfCardSectionInfo(int i2, String str, String str2, String str3) {
        if ((i2 & 1) == 0) {
            this.message = null;
        } else {
            this.message = str;
        }
        if ((i2 & 2) == 0) {
            this.imageId = null;
        } else {
            this.imageId = str2;
        }
        if ((i2 & 4) == 0) {
            this.trailingIcon = null;
        } else {
            this.trailingIcon = str3;
        }
    }

    public static final /* synthetic */ void e(HalfCardSectionInfo halfCardSectionInfo, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        if (bVar.o(serialDescriptor) || halfCardSectionInfo.message != null) {
            bVar.i(serialDescriptor, 0, z1.f88597a, halfCardSectionInfo.message);
        }
        if (bVar.o(serialDescriptor) || halfCardSectionInfo.imageId != null) {
            bVar.i(serialDescriptor, 1, z1.f88597a, halfCardSectionInfo.imageId);
        }
        if (!bVar.o(serialDescriptor) && halfCardSectionInfo.trailingIcon == null) {
            return;
        }
        bVar.i(serialDescriptor, 2, z1.f88597a, halfCardSectionInfo.trailingIcon);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTrailingIcon() {
        return this.trailingIcon;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HalfCardSectionInfo)) {
            return false;
        }
        HalfCardSectionInfo halfCardSectionInfo = (HalfCardSectionInfo) obj;
        return Intrinsics.e(this.message, halfCardSectionInfo.message) && Intrinsics.e(this.imageId, halfCardSectionInfo.imageId) && Intrinsics.e(this.trailingIcon, halfCardSectionInfo.trailingIcon);
    }

    public final int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.trailingIcon;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.message;
        String str2 = this.imageId;
        return l.v(w.w("HalfCardSectionInfo(message=", str, ", imageId=", str2, ", trailingIcon="), this.trailingIcon, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.message);
        parcel.writeString(this.imageId);
        parcel.writeString(this.trailingIcon);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.tracking.remindNudge.model.HalfCardSectionInfo$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public HalfCardSectionInfo(String str, String str2, String str3) {
        this.message = str;
        this.imageId = str2;
        this.trailingIcon = str3;
    }

    public HalfCardSectionInfo() {
        this(null, null, null);
    }
}
