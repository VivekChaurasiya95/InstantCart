package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.instamart.config.s;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0003?@>BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rBM\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u000e¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0010\u0010*\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b*\u0010+JJ\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b.\u0010(J\u0010\u0010/\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b/\u0010\u001dJ\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b3\u00104R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b6\u0010$R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00107\u001a\u0004\b8\u0010&R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b:\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u00109\u001a\u0004\b;\u0010(R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010+¨\u0006A"}, d2 = {"Lin/swiggy/android/instamart_base/product/LpgCallout;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "Lin/swiggy/android/instamart_base/product/CalloutMedia;", "logo", "Lin/swiggy/android/instamart_base/product/ViewStyling;", "imageSize", "", EntityTileTextContainer.TITLE, "subTitle", "Lin/swiggy/android/instamart_base/product/LpgCallout$LpgType;", "lpgType", "<init>", "(Lin/swiggy/android/instamart_base/product/CalloutMedia;Lin/swiggy/android/instamart_base/product/ViewStyling;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/LpgCallout$LpgType;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/instamart_base/product/CalloutMedia;Lin/swiggy/android/instamart_base/product/ViewStyling;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/LpgCallout$LpgType;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/LpgCallout;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lin/swiggy/android/instamart_base/product/CalloutMedia;", "component2", "()Lin/swiggy/android/instamart_base/product/ViewStyling;", "component3", "()Ljava/lang/String;", "component4", "component5", "()Lin/swiggy/android/instamart_base/product/LpgCallout$LpgType;", "copy", "(Lin/swiggy/android/instamart_base/product/CalloutMedia;Lin/swiggy/android/instamart_base/product/ViewStyling;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/LpgCallout$LpgType;)Lin/swiggy/android/instamart_base/product/LpgCallout;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/instamart_base/product/CalloutMedia;", "getLogo", "Lin/swiggy/android/instamart_base/product/ViewStyling;", "getImageSize", "Ljava/lang/String;", "getTitle", "getSubTitle", "Lin/swiggy/android/instamart_base/product/LpgCallout$LpgType;", "getLpgType", "Companion", "LpgType", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class LpgCallout implements Serializable, Parcelable {
    private final ViewStyling imageSize;
    private final CalloutMedia logo;

    @NotNull
    private final LpgType lpgType;
    private final String subTitle;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<LpgCallout> CREATOR = new Creator();

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(24))};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/LpgCallout$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/LpgCallout;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return LpgCallout$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<LpgCallout> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LpgCallout createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new LpgCallout(parcel.readInt() == 0 ? null : CalloutMedia.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? ViewStyling.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readString(), LpgType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LpgCallout[] newArray(int i2) {
            return new LpgCallout[i2];
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lin/swiggy/android/instamart_base/product/LpgCallout$LpgType;", "", "<init>", "(Ljava/lang/String;I)V", "LPG_TYPE_INVALID", "LPG_TYPE_NEW", "LPG_TYPE_REFILL", "Companion", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @g
    public enum LpgType {
        LPG_TYPE_INVALID,
        LPG_TYPE_NEW,
        LPG_TYPE_REFILL;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private static final Lazy<KSerializer> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(25));

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/LpgCallout$LpgType$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/LpgCallout$LpgType;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) LpgType.$cachedSerializer$delegate.getF87262a();
            }

            @NotNull
            public final KSerializer serializer() {
                return get$cachedSerializer();
            }

            private Companion() {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final KSerializer _init_$_anonymous_() {
            LpgType[] lpgTypeArrValues = values();
            lpgTypeArrValues.getClass();
            return new b0("in.swiggy.android.instamart_base.product.LpgCallout.LpgType", lpgTypeArrValues);
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ LpgCallout(int i2, CalloutMedia calloutMedia, ViewStyling viewStyling, String str, String str2, LpgType lpgType, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.logo = null;
        } else {
            this.logo = calloutMedia;
        }
        if ((i2 & 2) == 0) {
            this.imageSize = null;
        } else {
            this.imageSize = viewStyling;
        }
        if ((i2 & 4) == 0) {
            this.title = null;
        } else {
            this.title = str;
        }
        if ((i2 & 8) == 0) {
            this.subTitle = null;
        } else {
            this.subTitle = str2;
        }
        if ((i2 & 16) == 0) {
            this.lpgType = LpgType.LPG_TYPE_INVALID;
        } else {
            this.lpgType = lpgType;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return LpgType.INSTANCE.serializer();
    }

    public static /* synthetic */ LpgCallout copy$default(LpgCallout lpgCallout, CalloutMedia calloutMedia, ViewStyling viewStyling, String str, String str2, LpgType lpgType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            calloutMedia = lpgCallout.logo;
        }
        if ((i2 & 2) != 0) {
            viewStyling = lpgCallout.imageSize;
        }
        if ((i2 & 4) != 0) {
            str = lpgCallout.title;
        }
        if ((i2 & 8) != 0) {
            str2 = lpgCallout.subTitle;
        }
        if ((i2 & 16) != 0) {
            lpgType = lpgCallout.lpgType;
        }
        LpgType lpgType2 = lpgType;
        String str3 = str;
        return lpgCallout.copy(calloutMedia, viewStyling, str3, str2, lpgType2);
    }

    public static final /* synthetic */ void write$Self$instamart_base(LpgCallout self, kotlinx.serialization.encoding.b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.logo != null) {
            output.i(serialDesc, 0, CalloutMedia$$serializer.INSTANCE, self.logo);
        }
        if (output.o(serialDesc) || self.imageSize != null) {
            output.i(serialDesc, 1, ViewStyling$$serializer.INSTANCE, self.imageSize);
        }
        if (output.o(serialDesc) || self.title != null) {
            output.i(serialDesc, 2, z1.f88597a, self.title);
        }
        if (output.o(serialDesc) || self.subTitle != null) {
            output.i(serialDesc, 3, z1.f88597a, self.subTitle);
        }
        if (!output.o(serialDesc) && self.lpgType == LpgType.LPG_TYPE_INVALID) {
            return;
        }
        output.C(serialDesc, 4, lazyArr[4].getF87262a(), self.lpgType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CalloutMedia getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ViewStyling getImageSize() {
        return this.imageSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LpgType getLpgType() {
        return this.lpgType;
    }

    @NotNull
    public final LpgCallout copy(CalloutMedia logo, ViewStyling imageSize, String title, String subTitle, @NotNull LpgType lpgType) {
        lpgType.getClass();
        return new LpgCallout(logo, imageSize, title, subTitle, lpgType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LpgCallout)) {
            return false;
        }
        LpgCallout lpgCallout = (LpgCallout) other;
        return Intrinsics.e(this.logo, lpgCallout.logo) && Intrinsics.e(this.imageSize, lpgCallout.imageSize) && Intrinsics.e(this.title, lpgCallout.title) && Intrinsics.e(this.subTitle, lpgCallout.subTitle) && this.lpgType == lpgCallout.lpgType;
    }

    public final ViewStyling getImageSize() {
        return this.imageSize;
    }

    public final CalloutMedia getLogo() {
        return this.logo;
    }

    @NotNull
    public final LpgType getLpgType() {
        return this.lpgType;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        CalloutMedia calloutMedia = this.logo;
        int iHashCode = (calloutMedia == null ? 0 : calloutMedia.hashCode()) * 31;
        ViewStyling viewStyling = this.imageSize;
        int iHashCode2 = (iHashCode + (viewStyling == null ? 0 : viewStyling.hashCode())) * 31;
        String str = this.title;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        return this.lpgType.hashCode() + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        CalloutMedia calloutMedia = this.logo;
        ViewStyling viewStyling = this.imageSize;
        String str = this.title;
        String str2 = this.subTitle;
        LpgType lpgType = this.lpgType;
        StringBuilder sb = new StringBuilder("LpgCallout(logo=");
        sb.append(calloutMedia);
        sb.append(", imageSize=");
        sb.append(viewStyling);
        sb.append(", title=");
        androidx.compose.ui.unit.a.z(sb, str, ", subTitle=", str2, ", lpgType=");
        sb.append(lpgType);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        CalloutMedia calloutMedia = this.logo;
        if (calloutMedia == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            calloutMedia.writeToParcel(dest, flags);
        }
        ViewStyling viewStyling = this.imageSize;
        if (viewStyling == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            viewStyling.writeToParcel(dest, flags);
        }
        dest.writeString(this.title);
        dest.writeString(this.subTitle);
        dest.writeString(this.lpgType.name());
    }

    public LpgCallout() {
        this((CalloutMedia) null, (ViewStyling) null, (String) null, (String) null, (LpgType) null, 31, (DefaultConstructorMarker) null);
    }

    public LpgCallout(CalloutMedia calloutMedia, ViewStyling viewStyling, String str, String str2, @NotNull LpgType lpgType) {
        lpgType.getClass();
        this.logo = calloutMedia;
        this.imageSize = viewStyling;
        this.title = str;
        this.subTitle = str2;
        this.lpgType = lpgType;
    }

    public /* synthetic */ LpgCallout(CalloutMedia calloutMedia, ViewStyling viewStyling, String str, String str2, LpgType lpgType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : calloutMedia, (i2 & 2) != 0 ? null : viewStyling, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? LpgType.LPG_TYPE_INVALID : lpgType);
    }
}
