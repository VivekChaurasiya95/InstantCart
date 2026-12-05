package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/instamart_base/product/BadgeType;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "BADGE_TYPE_INVALID", "BADGE_TYPE_AD", "BADGE_TYPE_PREVIOUSLY_BOUGHT", "BADGE_TYPE_SOURCE", "BADGE_TYPE_HANDPICKED", "BADGE_TYPE_GOURMET", "BADGE_TYPE_GIFTING", "BADGE_TYPE_BEST_SELLER", "BADGE_TYPE_TRENDING", "BADGE_TYPE_INSTA_UPGRADE", "BADGE_TYPE_DEFAULT", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum BadgeType implements Serializable, Parcelable {
    BADGE_TYPE_INVALID,
    BADGE_TYPE_AD,
    BADGE_TYPE_PREVIOUSLY_BOUGHT,
    BADGE_TYPE_SOURCE,
    BADGE_TYPE_HANDPICKED,
    BADGE_TYPE_GOURMET,
    BADGE_TYPE_GIFTING,
    BADGE_TYPE_BEST_SELLER,
    BADGE_TYPE_TRENDING,
    BADGE_TYPE_INSTA_UPGRADE,
    BADGE_TYPE_DEFAULT;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

    @NotNull
    public static final Parcelable.Creator<BadgeType> CREATOR = new Parcelable.Creator<BadgeType>() { // from class: in.swiggy.android.instamart_base.product.BadgeType.Creator
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BadgeType createFromParcel(Parcel parcel) {
            parcel.getClass();
            return BadgeType.valueOf(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BadgeType[] newArray(int i2) {
            return new BadgeType[i2];
        }
    };

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(name());
    }
}
