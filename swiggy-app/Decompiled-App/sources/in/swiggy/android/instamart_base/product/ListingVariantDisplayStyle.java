package in.swiggy.android.instamart_base.product;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nj\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/instamart_base/product/ListingVariantDisplayStyle;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "DISPLAY_STYLE_INVALID", "DISPLAY_STYLE_WITH_TEXT", "DISPLAY_STYLE_SWATCH", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum ListingVariantDisplayStyle implements Serializable, Parcelable {
    DISPLAY_STYLE_INVALID,
    DISPLAY_STYLE_WITH_TEXT,
    DISPLAY_STYLE_SWATCH;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

    @NotNull
    public static final Parcelable.Creator<ListingVariantDisplayStyle> CREATOR = new Parcelable.Creator<ListingVariantDisplayStyle>() { // from class: in.swiggy.android.instamart_base.product.ListingVariantDisplayStyle.Creator
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ListingVariantDisplayStyle createFromParcel(Parcel parcel) {
            parcel.getClass();
            return ListingVariantDisplayStyle.valueOf(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ListingVariantDisplayStyle[] newArray(int i2) {
            return new ListingVariantDisplayStyle[i2];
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
