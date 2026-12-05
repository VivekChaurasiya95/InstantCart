package in.swiggy.android.tejas.feature.timeline.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/timeline/model/PopupInfo;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/feature/timeline/model/Image;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "Lin/swiggy/android/tejas/feature/timeline/model/Image;", "getImage", "()Lin/swiggy/android/tejas/feature/timeline/model/Image;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/feature/timeline/model/PopupLineItem;", "Lkotlin/collections/ArrayList;", "lineItems", "Ljava/util/ArrayList;", "getLineItems", "()Ljava/util/ArrayList;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PopupInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PopupInfo> CREATOR = new a();

    @SerializedName(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)
    private final Image image;

    @SerializedName("line_items")
    @NotNull
    private final ArrayList<PopupLineItem> lineItems;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            Image imageCreateFromParcel = parcel.readInt() == 0 ? null : Image.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            int iA = 0;
            while (iA != i2) {
                iA = h.a(PopupLineItem.CREATOR, parcel, arrayList, iA, 1);
            }
            return new PopupInfo(imageCreateFromParcel, string, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new PopupInfo[i2];
        }
    }

    public PopupInfo(Image image, String str, ArrayList arrayList) {
        this.image = image;
        this.title = str;
        this.lineItems = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopupInfo)) {
            return false;
        }
        PopupInfo popupInfo = (PopupInfo) obj;
        return Intrinsics.e(this.image, popupInfo.image) && Intrinsics.e(this.title, popupInfo.title) && Intrinsics.e(this.lineItems, popupInfo.lineItems);
    }

    public final int hashCode() {
        Image image = this.image;
        int iHashCode = (image == null ? 0 : image.hashCode()) * 31;
        String str = this.title;
        return this.lineItems.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        Image image = this.image;
        String str = this.title;
        ArrayList<PopupLineItem> arrayList = this.lineItems;
        StringBuilder sb = new StringBuilder("PopupInfo(image=");
        sb.append(image);
        sb.append(", title=");
        sb.append(str);
        sb.append(", lineItems=");
        return androidx.activity.a.l(")", sb, arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Image image = this.image;
        if (image == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            image.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.title);
        ArrayList<PopupLineItem> arrayList = this.lineItems;
        parcel.writeInt(arrayList.size());
        Iterator<PopupLineItem> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, i2);
        }
    }
}
