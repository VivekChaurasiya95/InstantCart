package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/CarouselDescriptionInfo;", "Landroid/os/Parcelable;", "", "Lin/swiggy/android/tejas/feature/timeline/model/TextSpan;", "spans", "Ljava/util/List;", "a", "()Ljava/util/List;", "setSpans", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CarouselDescriptionInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CarouselDescriptionInfo> CREATOR = new a();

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
                ArrayList arrayList2 = new ArrayList(i2);
                int iA = 0;
                while (iA != i2) {
                    iA = h.a(TextSpan.CREATOR, parcel, arrayList2, iA, 1);
                }
                arrayList = arrayList2;
            }
            return new CarouselDescriptionInfo(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new CarouselDescriptionInfo[i2];
        }
    }

    public CarouselDescriptionInfo(ArrayList arrayList) {
        this.spans = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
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
        return (obj instanceof CarouselDescriptionInfo) && Intrinsics.e(this.spans, ((CarouselDescriptionInfo) obj).spans);
    }

    public final int hashCode() {
        List<TextSpan> list = this.spans;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("CarouselDescriptionInfo(spans=", ")", this.spans);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        List<TextSpan> list = this.spans;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        Iterator itN = j4.n(parcel, 1, list);
        while (itN.hasNext()) {
            ((TextSpan) itN.next()).writeToParcel(parcel, i2);
        }
    }

    public CarouselDescriptionInfo() {
        this(null);
    }
}
