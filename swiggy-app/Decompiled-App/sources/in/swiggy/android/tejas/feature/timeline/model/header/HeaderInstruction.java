package in.swiggy.android.tejas.feature.timeline.model.header;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.TextSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/header/HeaderInstruction;", "Landroid/os/Parcelable;", "", "Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", "spans", "Ljava/util/List;", "c", "()Ljava/util/List;", "setSpans", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/feature/timeline/model/Image;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lin/swiggy/android/tejas/feature/timeline/model/Image;", "b", "()Lin/swiggy/android/tejas/feature/timeline/model/Image;", "setImage", "(Lin/swiggy/android/tejas/feature/timeline/model/Image;)V", "", "bgColor", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setBgColor", "(Ljava/lang/String;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HeaderInstruction implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HeaderInstruction> CREATOR = new a();

    @SerializedName("bgColor")
    @NotNull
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
            return new HeaderInstruction(parcel.readInt() != 0 ? Image.CREATOR.createFromParcel(parcel) : null, parcel.readString(), arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new HeaderInstruction[i2];
        }
    }

    public HeaderInstruction(Image image, String str, ArrayList arrayList) {
        str.getClass();
        this.spans = arrayList;
        this.image = image;
        this.bgColor = str;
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
        if (!(obj instanceof HeaderInstruction)) {
            return false;
        }
        HeaderInstruction headerInstruction = (HeaderInstruction) obj;
        return Intrinsics.e(this.spans, headerInstruction.spans) && Intrinsics.e(this.image, headerInstruction.image) && Intrinsics.e(this.bgColor, headerInstruction.bgColor);
    }

    public final int hashCode() {
        List<TextSpan> list = this.spans;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Image image = this.image;
        return this.bgColor.hashCode() + ((iHashCode + (image != null ? image.hashCode() : 0)) * 31);
    }

    public final String toString() {
        List<TextSpan> list = this.spans;
        Image image = this.image;
        String str = this.bgColor;
        StringBuilder sb = new StringBuilder("HeaderInstruction(spans=");
        sb.append(list);
        sb.append(", image=");
        sb.append(image);
        sb.append(", bgColor=");
        return l.v(sb, str, ")");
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
        Image image = this.image;
        if (image == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            image.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.bgColor);
    }
}
