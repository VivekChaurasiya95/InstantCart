package in.swiggy.android.tejas.feature.menuprogressbar.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/menuprogressbar/model/InlineImage;", "Landroid/os/Parcelable;", "", PaymentConstants.URL, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "placeholderText", "a", "Lin/swiggy/android/tejas/feature/menuprogressbar/model/InlineImagePosition;", "position", "Lin/swiggy/android/tejas/feature/menuprogressbar/model/InlineImagePosition;", "b", "()Lin/swiggy/android/tejas/feature/menuprogressbar/model/InlineImagePosition;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class InlineImage implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<InlineImage> CREATOR = new a();
    private final String placeholderText;
    private final InlineImagePosition position;
    private final String url;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new InlineImage(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : InlineImagePosition.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new InlineImage[i2];
        }
    }

    public InlineImage(String str, String str2, InlineImagePosition inlineImagePosition) {
        this.url = str;
        this.placeholderText = str2;
        this.position = inlineImagePosition;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getPlaceholderText() {
        return this.placeholderText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final InlineImagePosition getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InlineImage)) {
            return false;
        }
        InlineImage inlineImage = (InlineImage) obj;
        return Intrinsics.e(this.url, inlineImage.url) && Intrinsics.e(this.placeholderText, inlineImage.placeholderText) && this.position == inlineImage.position;
    }

    public final int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.placeholderText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        InlineImagePosition inlineImagePosition = this.position;
        return iHashCode2 + (inlineImagePosition != null ? inlineImagePosition.hashCode() : 0);
    }

    public final String toString() {
        String str = this.url;
        String str2 = this.placeholderText;
        InlineImagePosition inlineImagePosition = this.position;
        StringBuilder sbW = w.w("InlineImage(url=", str, ", placeholderText=", str2, ", position=");
        sbW.append(inlineImagePosition);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.url);
        parcel.writeString(this.placeholderText);
        InlineImagePosition inlineImagePosition = this.position;
        if (inlineImagePosition == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(inlineImagePosition.name());
        }
    }

    public InlineImage() {
        this(null, null, null);
    }
}
