package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new r(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f18039a;

    public SpliceScheduleCommand(Parcel parcel) {
        int i2 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new d(parcel));
        }
        this.f18039a = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        List list = this.f18039a;
        int size = list.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = (d) list.get(i3);
            parcel.writeLong(dVar.f18047a);
            parcel.writeByte(dVar.b ? (byte) 1 : (byte) 0);
            parcel.writeByte(dVar.f18048c ? (byte) 1 : (byte) 0);
            parcel.writeByte(dVar.f18049d ? (byte) 1 : (byte) 0);
            List list2 = dVar.f18051f;
            int size2 = list2.size();
            parcel.writeInt(size2);
            for (int i4 = 0; i4 < size2; i4++) {
                c cVar = (c) list2.get(i4);
                parcel.writeInt(cVar.f18046a);
                parcel.writeLong(cVar.b);
            }
            parcel.writeLong(dVar.f18050e);
            parcel.writeByte(dVar.f18052g ? (byte) 1 : (byte) 0);
            parcel.writeLong(dVar.f18053h);
            parcel.writeInt(dVar.f18054i);
            parcel.writeInt(dVar.f18055j);
            parcel.writeInt(dVar.f18056k);
        }
    }

    public SpliceScheduleCommand(ArrayList arrayList) {
        this.f18039a = Collections.unmodifiableList(arrayList);
    }
}
