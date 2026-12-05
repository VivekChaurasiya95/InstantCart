package in.swiggy.android.tejas.commons.oldapi.models.menu;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/menu/DishImageBadge;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "name", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "imageId", "a", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/RelativeSize;", "size", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/RelativeSize;", "e", "()Lin/swiggy/android/tejas/commons/oldapi/models/menu/RelativeSize;", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "padding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "c", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DishImageBadge implements Serializable, Parcelable {

    @NotNull
    public static final Parcelable.Creator<DishImageBadge> CREATOR = new a();

    @NotNull
    private final String imageId;

    @NotNull
    private final String name;
    private final Padding padding;

    @NotNull
    private final RelativeSize size;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DishImageBadge(parcel.readString(), parcel.readString(), RelativeSize.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Padding.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DishImageBadge[i2];
        }
    }

    public DishImageBadge(String str, String str2, RelativeSize relativeSize, Padding padding) {
        str.getClass();
        str2.getClass();
        relativeSize.getClass();
        this.name = str;
        this.imageId = str2;
        this.size = relativeSize;
        this.padding = padding;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Padding getPadding() {
        return this.padding;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final RelativeSize getSize() {
        return this.size;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DishImageBadge)) {
            return false;
        }
        DishImageBadge dishImageBadge = (DishImageBadge) obj;
        return Intrinsics.e(this.name, dishImageBadge.name) && Intrinsics.e(this.imageId, dishImageBadge.imageId) && Intrinsics.e(this.size, dishImageBadge.size) && Intrinsics.e(this.padding, dishImageBadge.padding);
    }

    public final int hashCode() {
        int iHashCode = (this.size.hashCode() + w.b(this.name.hashCode() * 31, 31, this.imageId)) * 31;
        Padding padding = this.padding;
        return iHashCode + (padding == null ? 0 : padding.hashCode());
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.imageId;
        RelativeSize relativeSize = this.size;
        Padding padding = this.padding;
        StringBuilder sbW = w.w("DishImageBadge(name=", str, ", imageId=", str2, ", size=");
        sbW.append(relativeSize);
        sbW.append(", padding=");
        sbW.append(padding);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.name);
        parcel.writeString(this.imageId);
        this.size.writeToParcel(parcel, i2);
        Padding padding = this.padding;
        if (padding == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            padding.writeToParcel(parcel, i2);
        }
    }
}
