package in.swiggy.android.swiggylynx.plugin;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        parcel.readInt();
        return SwiggyLynxPluginData.MenuListPluginData.f64930a;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new SwiggyLynxPluginData.MenuListPluginData[i2];
    }
}
