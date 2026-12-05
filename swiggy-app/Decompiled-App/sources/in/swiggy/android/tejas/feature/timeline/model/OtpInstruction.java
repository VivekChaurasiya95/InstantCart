package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/OtpInstruction;", "Landroid/os/Parcelable;", "", "Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", "spans", "Ljava/util/List;", "getSpans", "()Ljava/util/List;", "Lin/swiggy/android/tejas/feature/timeline/model/Image;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lin/swiggy/android/tejas/feature/timeline/model/Image;", "getImage", "()Lin/swiggy/android/tejas/feature/timeline/model/Image;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OtpInstruction implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OtpInstruction> CREATOR = new a();

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    @NotNull
    private final Image image;

    @SerializedName("spans")
    @NotNull
    private final List<TextSpan> spans;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iA = 0;
            while (iA != i2) {
                iA = h.a(TextSpan.CREATOR, parcel, arrayList, iA, 1);
            }
            return new OtpInstruction(arrayList, Image.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new OtpInstruction[i2];
        }
    }

    public OtpInstruction(ArrayList arrayList, Image image) {
        image.getClass();
        this.spans = arrayList;
        this.image = image;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OtpInstruction)) {
            return false;
        }
        OtpInstruction otpInstruction = (OtpInstruction) obj;
        return Intrinsics.e(this.spans, otpInstruction.spans) && Intrinsics.e(this.image, otpInstruction.image);
    }

    public final int hashCode() {
        return this.image.hashCode() + (this.spans.hashCode() * 31);
    }

    public final String toString() {
        return "OtpInstruction(spans=" + this.spans + ", image=" + this.image + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Iterator itR = x0.r(this.spans, parcel);
        while (itR.hasNext()) {
            ((TextSpan) itR.next()).writeToParcel(parcel, i2);
        }
        this.image.writeToParcel(parcel, i2);
    }
}
