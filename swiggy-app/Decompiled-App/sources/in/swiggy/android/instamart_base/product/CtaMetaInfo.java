package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 82\u00020\u00012\u00020\u0002:\u000298BC\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b$\u0010\"J\u0012\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b%\u0010\"J\u0012\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b&\u0010'JL\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b*\u0010\"J\u0010\u0010+\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b+\u0010\u001bJ\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b/\u00100R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00101\u001a\u0004\b2\u0010\"R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00101\u001a\u0004\b3\u0010\"R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b4\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b5\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u0010'¨\u0006:"}, d2 = {"Lin/swiggy/android/instamart_base/product/CtaMetaInfo;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "ctaBgColor", "ctaTextColor", "ctaImage", "borderColor", "Lin/swiggy/android/instamart_base/product/CtaCornerRadius;", "cornerRadius", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/CtaCornerRadius;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/CtaCornerRadius;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/CtaMetaInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lin/swiggy/android/instamart_base/product/CtaCornerRadius;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/CtaCornerRadius;)Lin/swiggy/android/instamart_base/product/CtaMetaInfo;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCtaBgColor", "getCtaTextColor", "getCtaImage", "getBorderColor", "Lin/swiggy/android/instamart_base/product/CtaCornerRadius;", "getCornerRadius", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CtaMetaInfo implements Serializable, Parcelable {
    private final String borderColor;
    private final CtaCornerRadius cornerRadius;
    private final String ctaBgColor;
    private final String ctaImage;
    private final String ctaTextColor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<CtaMetaInfo> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/CtaMetaInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/CtaMetaInfo;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CtaMetaInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<CtaMetaInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CtaMetaInfo createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CtaMetaInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : CtaCornerRadius.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CtaMetaInfo[] newArray(int i2) {
            return new CtaMetaInfo[i2];
        }
    }

    public /* synthetic */ CtaMetaInfo(int i2, String str, String str2, String str3, String str4, CtaCornerRadius ctaCornerRadius, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.ctaBgColor = null;
        } else {
            this.ctaBgColor = str;
        }
        if ((i2 & 2) == 0) {
            this.ctaTextColor = null;
        } else {
            this.ctaTextColor = str2;
        }
        if ((i2 & 4) == 0) {
            this.ctaImage = null;
        } else {
            this.ctaImage = str3;
        }
        if ((i2 & 8) == 0) {
            this.borderColor = null;
        } else {
            this.borderColor = str4;
        }
        if ((i2 & 16) == 0) {
            this.cornerRadius = null;
        } else {
            this.cornerRadius = ctaCornerRadius;
        }
    }

    public static /* synthetic */ CtaMetaInfo copy$default(CtaMetaInfo ctaMetaInfo, String str, String str2, String str3, String str4, CtaCornerRadius ctaCornerRadius, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = ctaMetaInfo.ctaBgColor;
        }
        if ((i2 & 2) != 0) {
            str2 = ctaMetaInfo.ctaTextColor;
        }
        if ((i2 & 4) != 0) {
            str3 = ctaMetaInfo.ctaImage;
        }
        if ((i2 & 8) != 0) {
            str4 = ctaMetaInfo.borderColor;
        }
        if ((i2 & 16) != 0) {
            ctaCornerRadius = ctaMetaInfo.cornerRadius;
        }
        CtaCornerRadius ctaCornerRadius2 = ctaCornerRadius;
        String str5 = str3;
        return ctaMetaInfo.copy(str, str2, str5, str4, ctaCornerRadius2);
    }

    public static final /* synthetic */ void write$Self$instamart_base(CtaMetaInfo self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.ctaBgColor != null) {
            output.i(serialDesc, 0, z1.f88597a, self.ctaBgColor);
        }
        if (output.o(serialDesc) || self.ctaTextColor != null) {
            output.i(serialDesc, 1, z1.f88597a, self.ctaTextColor);
        }
        if (output.o(serialDesc) || self.ctaImage != null) {
            output.i(serialDesc, 2, z1.f88597a, self.ctaImage);
        }
        if (output.o(serialDesc) || self.borderColor != null) {
            output.i(serialDesc, 3, z1.f88597a, self.borderColor);
        }
        if (!output.o(serialDesc) && self.cornerRadius == null) {
            return;
        }
        output.i(serialDesc, 4, CtaCornerRadius$$serializer.INSTANCE, self.cornerRadius);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCtaBgColor() {
        return this.ctaBgColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCtaTextColor() {
        return this.ctaTextColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCtaImage() {
        return this.ctaImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBorderColor() {
        return this.borderColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CtaCornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    @NotNull
    public final CtaMetaInfo copy(String ctaBgColor, String ctaTextColor, String ctaImage, String borderColor, CtaCornerRadius cornerRadius) {
        return new CtaMetaInfo(ctaBgColor, ctaTextColor, ctaImage, borderColor, cornerRadius);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CtaMetaInfo)) {
            return false;
        }
        CtaMetaInfo ctaMetaInfo = (CtaMetaInfo) other;
        return Intrinsics.e(this.ctaBgColor, ctaMetaInfo.ctaBgColor) && Intrinsics.e(this.ctaTextColor, ctaMetaInfo.ctaTextColor) && Intrinsics.e(this.ctaImage, ctaMetaInfo.ctaImage) && Intrinsics.e(this.borderColor, ctaMetaInfo.borderColor) && Intrinsics.e(this.cornerRadius, ctaMetaInfo.cornerRadius);
    }

    public final String getBorderColor() {
        return this.borderColor;
    }

    public final CtaCornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    public final String getCtaBgColor() {
        return this.ctaBgColor;
    }

    public final String getCtaImage() {
        return this.ctaImage;
    }

    public final String getCtaTextColor() {
        return this.ctaTextColor;
    }

    public int hashCode() {
        String str = this.ctaBgColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ctaTextColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ctaImage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.borderColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CtaCornerRadius ctaCornerRadius = this.cornerRadius;
        return iHashCode4 + (ctaCornerRadius != null ? ctaCornerRadius.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.ctaBgColor;
        String str2 = this.ctaTextColor;
        String str3 = this.ctaImage;
        String str4 = this.borderColor;
        CtaCornerRadius ctaCornerRadius = this.cornerRadius;
        StringBuilder sbW = w.w("CtaMetaInfo(ctaBgColor=", str, ", ctaTextColor=", str2, ", ctaImage=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", borderColor=", str4, ", cornerRadius=");
        sbW.append(ctaCornerRadius);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.ctaBgColor);
        dest.writeString(this.ctaTextColor);
        dest.writeString(this.ctaImage);
        dest.writeString(this.borderColor);
        CtaCornerRadius ctaCornerRadius = this.cornerRadius;
        if (ctaCornerRadius == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            ctaCornerRadius.writeToParcel(dest, flags);
        }
    }

    public CtaMetaInfo() {
        this((String) null, (String) null, (String) null, (String) null, (CtaCornerRadius) null, 31, (DefaultConstructorMarker) null);
    }

    public CtaMetaInfo(String str, String str2, String str3, String str4, CtaCornerRadius ctaCornerRadius) {
        this.ctaBgColor = str;
        this.ctaTextColor = str2;
        this.ctaImage = str3;
        this.borderColor = str4;
        this.cornerRadius = ctaCornerRadius;
    }

    public /* synthetic */ CtaMetaInfo(String str, String str2, String str3, String str4, CtaCornerRadius ctaCornerRadius, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : ctaCornerRadius);
    }
}
