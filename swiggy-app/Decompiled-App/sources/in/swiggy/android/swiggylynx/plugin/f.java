package in.swiggy.android.swiggylynx.plugin;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        parcel.readInt();
        return SwiggyLynxPluginData.DynamicHeightWebViewPluginData.f64925a;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new SwiggyLynxPluginData.DynamicHeightWebViewPluginData[i2];
    }
}
