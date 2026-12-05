package in.swiggy.android.swiggylynx.plugin;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        Intent intent = (Intent) parcel.readParcelable(SwiggyLynxPluginData.SwiggyLynxCorePluginData.class.getClassLoader());
        int i2 = parcel.readInt();
        LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
        for (int i3 = 0; i3 != i2; i3++) {
            linkedHashMap.put(parcel.readString(), parcel.readString());
        }
        return new SwiggyLynxPluginData.SwiggyLynxCorePluginData(intent, linkedHashMap);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new SwiggyLynxPluginData.SwiggyLynxCorePluginData[i2];
    }
}
