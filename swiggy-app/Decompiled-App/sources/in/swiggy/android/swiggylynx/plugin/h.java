package in.swiggy.android.swiggylynx.plugin;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        parcel.readInt();
        return SwiggyLynxPluginData.FileUploadPluginData.f64927a;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new SwiggyLynxPluginData.FileUploadPluginData[i2];
    }
}
