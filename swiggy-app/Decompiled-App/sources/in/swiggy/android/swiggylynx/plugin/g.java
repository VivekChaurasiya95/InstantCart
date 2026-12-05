package in.swiggy.android.swiggylynx.plugin;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.swiggylynx.plugin.restempathy.RestEmpathyResponsePayload;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        return new SwiggyLynxPluginData.EmpathyLynxPluginData(RestEmpathyResponsePayload.CREATOR.createFromParcel(parcel));
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new SwiggyLynxPluginData.EmpathyLynxPluginData[i2];
    }
}
