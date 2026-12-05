package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/TextGifInfo;", "Landroid/os/Parcelable;", "", "Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", "spans", "Ljava/util/List;", "c", "()Ljava/util/List;", "setSpans", "(Ljava/util/List;)V", "", "bgColor", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setBgColor", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/feature/timeline/model/Image;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lin/swiggy/android/tejas/feature/timeline/model/Image;", "b", "()Lin/swiggy/android/tejas/feature/timeline/model/Image;", "setImage", "(Lin/swiggy/android/tejas/feature/timeline/model/Image;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextGifInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TextGifInfo> CREATOR = new a();

    @SerializedName("bgColor")
    private String bgColor;

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    private Image image;

    @SerializedName("spans")
    private List<TextSpan> spans;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = h.a(TextSpan.CREATOR, parcel, arrayList, iA, 1);
                }
            }
            return new TextGifInfo(parcel.readInt() != 0 ? Image.CREATOR.createFromParcel(parcel) : null, parcel.readString(), arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new TextGifInfo[i2];
        }
    }

    public TextGifInfo(Image image, String str, ArrayList arrayList) {
        this.spans = arrayList;
        this.bgColor = str;
        this.image = image;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBgColor() {
        return this.bgColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Image getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getSpans() {
        return this.spans;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextGifInfo)) {
            return false;
        }
        TextGifInfo textGifInfo = (TextGifInfo) obj;
        return Intrinsics.e(this.spans, textGifInfo.spans) && Intrinsics.e(this.bgColor, textGifInfo.bgColor) && Intrinsics.e(this.image, textGifInfo.image);
    }

    public final int hashCode() {
        List<TextSpan> list = this.spans;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.bgColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Image image = this.image;
        return iHashCode2 + (image != null ? image.hashCode() : 0);
    }

    public final String toString() {
        List<TextSpan> list = this.spans;
        String str = this.bgColor;
        Image image = this.image;
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("TextGifInfo(spans=", ", bgColor=", str, list, ", image=");
        sbK.append(image);
        sbK.append(")");
        return sbK.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        List<TextSpan> list = this.spans;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((TextSpan) itN.next()).writeToParcel(parcel, i2);
            }
        }
        parcel.writeString(this.bgColor);
        Image image = this.image;
        if (image == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            image.writeToParcel(parcel, i2);
        }
    }

    public TextGifInfo() {
        this(null, null, null);
    }
}
