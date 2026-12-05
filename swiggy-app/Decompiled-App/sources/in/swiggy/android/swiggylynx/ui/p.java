package in.swiggy.android.swiggylynx.ui;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66016a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f66016a) {
            case 0:
                parcel.getClass();
                String string = parcel.readString();
                boolean z = true;
                if (parcel.readInt() == 0) {
                    z = false;
                }
                int i2 = parcel.readInt();
                int i3 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                int i5 = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    linkedHashSet.add(parcel.readParcelable(LynxData.class.getClassLoader()));
                }
                Intent intent = (Intent) parcel.readParcelable(LynxData.class.getClassLoader());
                boolean z2 = parcel.readInt() != 0;
                int i7 = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readString());
                }
                return new LynxData(string, z, i2, linkedHashMap, linkedHashSet, intent, z2, linkedHashMap2);
            default:
                parcel.getClass();
                return LynxSource.valueOf(parcel.readString());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f66016a) {
            case 0:
                return new LynxData[i2];
            default:
                return new LynxSource[i2];
        }
    }
}
