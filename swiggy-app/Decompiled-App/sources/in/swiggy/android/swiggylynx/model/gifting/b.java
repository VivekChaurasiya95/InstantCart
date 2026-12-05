package in.swiggy.android.swiggylynx.model.gifting;

import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.gandalf.widgets.v2.h;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        LinkedHashMap linkedHashMap;
        parcel.getClass();
        String string = parcel.readString();
        int iA = 0;
        ArrayList arrayList = null;
        if (parcel.readInt() == 0) {
            linkedHashMap = null;
        } else {
            int i2 = parcel.readInt();
            linkedHashMap = new LinkedHashMap(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
        }
        if (parcel.readInt() != 0) {
            int i4 = parcel.readInt();
            arrayList = new ArrayList(i4);
            while (iA != i4) {
                iA = h.a(GiftingProfilingMetaData.Answer.CREATOR, parcel, arrayList, iA, 1);
            }
        }
        return new GiftingProfilingMetaData(string, linkedHashMap, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new GiftingProfilingMetaData[i2];
    }
}
