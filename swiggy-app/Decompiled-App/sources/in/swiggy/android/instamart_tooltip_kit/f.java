package in.swiggy.android.instamart_tooltip_kit;

import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Boolean boolValueOf;
        parcel.getClass();
        float f2 = parcel.readFloat();
        float f3 = parcel.readFloat();
        String string = parcel.readString();
        boolean z = false;
        if (parcel.readInt() != 0) {
            z = true;
        }
        RectF rectF = (RectF) parcel.readParcelable(FinalPriceTooltipConfig.class.getClassLoader());
        Boolean boolValueOf2 = null;
        Float fValueOf = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
        Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
        if (parcel.readInt() == 0) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(parcel.readInt() != 0 ? true : z);
        }
        Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
        Float fValueOf2 = parcel.readInt() == 0 ? null : Float.valueOf(parcel.readFloat());
        if (parcel.readInt() != 0) {
            boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
        }
        return new FinalPriceTooltipConfig(f2, f3, string, z, rectF, fValueOf, numValueOf, boolValueOf, numValueOf2, fValueOf2, boolValueOf2);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new FinalPriceTooltipConfig[i2];
    }
}
