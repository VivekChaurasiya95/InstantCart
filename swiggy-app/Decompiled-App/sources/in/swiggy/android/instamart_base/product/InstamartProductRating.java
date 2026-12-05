package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0002EDBa\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fBu\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010#\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b(\u0010&J\u0012\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b)\u0010&J\u0012\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b*\u0010&J\u0012\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b+\u0010&J\u0012\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b.\u0010&J\u0012\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b/\u0010&J|\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b2\u0010&J\u0010\u00103\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b3\u0010\u001fJ\u001a\u00107\u001a\u0002062\b\u00105\u001a\u0004\u0018\u000104HÖ\u0003¢\u0006\u0004\b7\u00108R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00109\u001a\u0004\b:\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b;\u0010&R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u00109\u001a\u0004\b<\u0010&R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u00109\u001a\u0004\b=\u0010&R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b>\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u00109\u001a\u0004\b?\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010@\u001a\u0004\bA\u0010-R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\f\u00109\u001a\u0004\bB\u0010&R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\bC\u0010&¨\u0006F"}, d2 = {"Lin/swiggy/android/instamart_base/product/InstamartProductRating;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "itemRating", "itemRatingCount", "backgroundColor", "itemRatingColor", "ratingIconColor", "ratingCountColor", "Lin/swiggy/android/instamart_base/product/BackgroundGradient;", "gradient", "ratingFontName", "ratingCountFontName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/BackgroundGradient;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/BackgroundGradient;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$instamart_base", "(Lin/swiggy/android/instamart_base/product/InstamartProductRating;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Lin/swiggy/android/instamart_base/product/BackgroundGradient;", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/instamart_base/product/BackgroundGradient;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/instamart_base/product/InstamartProductRating;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getItemRating", "getItemRatingCount", "getBackgroundColor", "getItemRatingColor", "getRatingIconColor", "getRatingCountColor", "Lin/swiggy/android/instamart_base/product/BackgroundGradient;", "getGradient", "getRatingFontName", "getRatingCountFontName", "Companion", "$serializer", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartProductRating implements Serializable, Parcelable {
    private final String backgroundColor;
    private final BackgroundGradient gradient;
    private final String itemRating;
    private final String itemRatingColor;
    private final String itemRatingCount;
    private final String ratingCountColor;
    private final String ratingCountFontName;
    private final String ratingFontName;
    private final String ratingIconColor;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<InstamartProductRating> CREATOR = new Creator();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/instamart_base/product/InstamartProductRating$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/instamart_base/product/InstamartProductRating;", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartProductRating$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<InstamartProductRating> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InstamartProductRating createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new InstamartProductRating(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : BackgroundGradient.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InstamartProductRating[] newArray(int i2) {
            return new InstamartProductRating[i2];
        }
    }

    public /* synthetic */ InstamartProductRating(int i2, String str, String str2, String str3, String str4, String str5, String str6, BackgroundGradient backgroundGradient, String str7, String str8, u1 u1Var) {
        if (511 != (i2 & 511)) {
            a2.b(i2, 511, InstamartProductRating$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.itemRating = str;
        this.itemRatingCount = str2;
        this.backgroundColor = str3;
        this.itemRatingColor = str4;
        this.ratingIconColor = str5;
        this.ratingCountColor = str6;
        this.gradient = backgroundGradient;
        this.ratingFontName = str7;
        this.ratingCountFontName = str8;
    }

    public static /* synthetic */ InstamartProductRating copy$default(InstamartProductRating instamartProductRating, String str, String str2, String str3, String str4, String str5, String str6, BackgroundGradient backgroundGradient, String str7, String str8, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = instamartProductRating.itemRating;
        }
        if ((i2 & 2) != 0) {
            str2 = instamartProductRating.itemRatingCount;
        }
        if ((i2 & 4) != 0) {
            str3 = instamartProductRating.backgroundColor;
        }
        if ((i2 & 8) != 0) {
            str4 = instamartProductRating.itemRatingColor;
        }
        if ((i2 & 16) != 0) {
            str5 = instamartProductRating.ratingIconColor;
        }
        if ((i2 & 32) != 0) {
            str6 = instamartProductRating.ratingCountColor;
        }
        if ((i2 & 64) != 0) {
            backgroundGradient = instamartProductRating.gradient;
        }
        if ((i2 & 128) != 0) {
            str7 = instamartProductRating.ratingFontName;
        }
        if ((i2 & 256) != 0) {
            str8 = instamartProductRating.ratingCountFontName;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str6;
        BackgroundGradient backgroundGradient2 = backgroundGradient;
        String str12 = str5;
        String str13 = str3;
        return instamartProductRating.copy(str, str2, str13, str4, str12, str11, backgroundGradient2, str9, str10);
    }

    public static final /* synthetic */ void write$Self$instamart_base(InstamartProductRating self, b output, SerialDescriptor serialDesc) {
        z1 z1Var = z1.f88597a;
        output.i(serialDesc, 0, z1Var, self.itemRating);
        output.i(serialDesc, 1, z1Var, self.itemRatingCount);
        output.i(serialDesc, 2, z1Var, self.backgroundColor);
        output.i(serialDesc, 3, z1Var, self.itemRatingColor);
        output.i(serialDesc, 4, z1Var, self.ratingIconColor);
        output.i(serialDesc, 5, z1Var, self.ratingCountColor);
        output.i(serialDesc, 6, BackgroundGradient$$serializer.INSTANCE, self.gradient);
        output.i(serialDesc, 7, z1Var, self.ratingFontName);
        output.i(serialDesc, 8, z1Var, self.ratingCountFontName);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemRating() {
        return this.itemRating;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemRatingCount() {
        return this.itemRatingCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getItemRatingColor() {
        return this.itemRatingColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRatingIconColor() {
        return this.ratingIconColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRatingCountColor() {
        return this.ratingCountColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final BackgroundGradient getGradient() {
        return this.gradient;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRatingFontName() {
        return this.ratingFontName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRatingCountFontName() {
        return this.ratingCountFontName;
    }

    @NotNull
    public final InstamartProductRating copy(String itemRating, String itemRatingCount, String backgroundColor, String itemRatingColor, String ratingIconColor, String ratingCountColor, BackgroundGradient gradient, String ratingFontName, String ratingCountFontName) {
        return new InstamartProductRating(itemRating, itemRatingCount, backgroundColor, itemRatingColor, ratingIconColor, ratingCountColor, gradient, ratingFontName, ratingCountFontName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartProductRating)) {
            return false;
        }
        InstamartProductRating instamartProductRating = (InstamartProductRating) other;
        return Intrinsics.e(this.itemRating, instamartProductRating.itemRating) && Intrinsics.e(this.itemRatingCount, instamartProductRating.itemRatingCount) && Intrinsics.e(this.backgroundColor, instamartProductRating.backgroundColor) && Intrinsics.e(this.itemRatingColor, instamartProductRating.itemRatingColor) && Intrinsics.e(this.ratingIconColor, instamartProductRating.ratingIconColor) && Intrinsics.e(this.ratingCountColor, instamartProductRating.ratingCountColor) && Intrinsics.e(this.gradient, instamartProductRating.gradient) && Intrinsics.e(this.ratingFontName, instamartProductRating.ratingFontName) && Intrinsics.e(this.ratingCountFontName, instamartProductRating.ratingCountFontName);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final BackgroundGradient getGradient() {
        return this.gradient;
    }

    public final String getItemRating() {
        return this.itemRating;
    }

    public final String getItemRatingColor() {
        return this.itemRatingColor;
    }

    public final String getItemRatingCount() {
        return this.itemRatingCount;
    }

    public final String getRatingCountColor() {
        return this.ratingCountColor;
    }

    public final String getRatingCountFontName() {
        return this.ratingCountFontName;
    }

    public final String getRatingFontName() {
        return this.ratingFontName;
    }

    public final String getRatingIconColor() {
        return this.ratingIconColor;
    }

    public int hashCode() {
        String str = this.itemRating;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.itemRatingCount;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.itemRatingColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ratingIconColor;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ratingCountColor;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        BackgroundGradient backgroundGradient = this.gradient;
        int iHashCode7 = (iHashCode6 + (backgroundGradient == null ? 0 : backgroundGradient.hashCode())) * 31;
        String str7 = this.ratingFontName;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.ratingCountFontName;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.itemRating;
        String str2 = this.itemRatingCount;
        String str3 = this.backgroundColor;
        String str4 = this.itemRatingColor;
        String str5 = this.ratingIconColor;
        String str6 = this.ratingCountColor;
        BackgroundGradient backgroundGradient = this.gradient;
        String str7 = this.ratingFontName;
        String str8 = this.ratingCountFontName;
        StringBuilder sbW = w.w("InstamartProductRating(itemRating=", str, ", itemRatingCount=", str2, ", backgroundColor=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", itemRatingColor=", str4, ", ratingIconColor=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", ratingCountColor=", str6, ", gradient=");
        sbW.append(backgroundGradient);
        sbW.append(", ratingFontName=");
        sbW.append(str7);
        sbW.append(", ratingCountFontName=");
        return l.v(sbW, str8, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.itemRating);
        dest.writeString(this.itemRatingCount);
        dest.writeString(this.backgroundColor);
        dest.writeString(this.itemRatingColor);
        dest.writeString(this.ratingIconColor);
        dest.writeString(this.ratingCountColor);
        BackgroundGradient backgroundGradient = this.gradient;
        if (backgroundGradient == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            backgroundGradient.writeToParcel(dest, flags);
        }
        dest.writeString(this.ratingFontName);
        dest.writeString(this.ratingCountFontName);
    }

    public InstamartProductRating(String str, String str2, String str3, String str4, String str5, String str6, BackgroundGradient backgroundGradient, String str7, String str8) {
        this.itemRating = str;
        this.itemRatingCount = str2;
        this.backgroundColor = str3;
        this.itemRatingColor = str4;
        this.ratingIconColor = str5;
        this.ratingCountColor = str6;
        this.gradient = backgroundGradient;
        this.ratingFontName = str7;
        this.ratingCountFontName = str8;
    }
}
