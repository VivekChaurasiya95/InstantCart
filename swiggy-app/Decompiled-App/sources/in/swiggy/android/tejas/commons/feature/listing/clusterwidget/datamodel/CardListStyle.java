package in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/CardListStyle;", "Landroid/os/Parcelable;", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "padding", "Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "e", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Padding;", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "c", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "", "containerWidthPx", "I", "b", "()I", "containerHeightPx", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CardListStyle implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CardListStyle> CREATOR = new a();
    private final int containerHeightPx;
    private final int containerWidthPx;
    private final CornerRadius cornerRadius;
    private final Padding padding;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CardListStyle(parcel.readInt() == 0 ? null : Padding.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? CornerRadius.CREATOR.createFromParcel(parcel) : null, parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new CardListStyle[i2];
        }
    }

    public /* synthetic */ CardListStyle(Padding padding, CornerRadius cornerRadius, int i2, int i3, int i4) {
        this((i4 & 1) != 0 ? null : padding, (i4 & 2) != 0 ? null : cornerRadius, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getContainerHeightPx() {
        return this.containerHeightPx;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getContainerWidthPx() {
        return this.containerWidthPx;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Padding getPadding() {
        return this.padding;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardListStyle)) {
            return false;
        }
        CardListStyle cardListStyle = (CardListStyle) obj;
        return Intrinsics.e(this.padding, cardListStyle.padding) && Intrinsics.e(this.cornerRadius, cardListStyle.cornerRadius) && this.containerWidthPx == cardListStyle.containerWidthPx && this.containerHeightPx == cardListStyle.containerHeightPx;
    }

    public final int hashCode() {
        Padding padding = this.padding;
        int iHashCode = (padding == null ? 0 : padding.hashCode()) * 31;
        CornerRadius cornerRadius = this.cornerRadius;
        return Integer.hashCode(this.containerHeightPx) + l.b(this.containerWidthPx, (iHashCode + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        Padding padding = this.padding;
        CornerRadius cornerRadius = this.cornerRadius;
        int i2 = this.containerWidthPx;
        int i3 = this.containerHeightPx;
        StringBuilder sb = new StringBuilder("CardListStyle(padding=");
        sb.append(padding);
        sb.append(", cornerRadius=");
        sb.append(cornerRadius);
        sb.append(", containerWidthPx=");
        return androidx.compose.ui.unit.a.h(i2, i3, ", containerHeightPx=", ")", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        Padding padding = this.padding;
        if (padding == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            padding.writeToParcel(parcel, i2);
        }
        CornerRadius cornerRadius = this.cornerRadius;
        if (cornerRadius == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cornerRadius.writeToParcel(parcel, i2);
        }
        parcel.writeInt(this.containerWidthPx);
        parcel.writeInt(this.containerHeightPx);
    }

    public CardListStyle(Padding padding, CornerRadius cornerRadius, int i2, int i3) {
        this.padding = padding;
        this.cornerRadius = cornerRadius;
        this.containerWidthPx = i2;
        this.containerHeightPx = i3;
    }

    public CardListStyle() {
        this(null, null, 0, 0, 15);
    }
}
