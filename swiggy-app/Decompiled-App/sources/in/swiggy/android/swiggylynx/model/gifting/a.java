package in.swiggy.android.swiggylynx.model.gifting;

import android.os.Parcel;
import android.os.Parcelable;
import com.swiggy.gandalf.widgets.v2.h;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        String string = parcel.readString();
        int i2 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i2);
        int iA = 0;
        while (iA != i2) {
            iA = h.a(GiftingProfilingMetaData.Value.CREATOR, parcel, arrayList, iA, 1);
        }
        return new GiftingProfilingMetaData.Answer(string, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new GiftingProfilingMetaData.Answer[i2];
    }
}
