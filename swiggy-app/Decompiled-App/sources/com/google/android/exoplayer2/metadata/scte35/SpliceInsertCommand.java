package com.google.android.exoplayer2.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new r(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18027a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f18029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f18032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f18033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f18034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f18035j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f18036k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f18037l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f18038m;

    public SpliceInsertCommand(Parcel parcel) {
        this.f18027a = parcel.readLong();
        this.b = parcel.readByte() == 1;
        this.f18028c = parcel.readByte() == 1;
        this.f18029d = parcel.readByte() == 1;
        this.f18030e = parcel.readByte() == 1;
        this.f18031f = parcel.readLong();
        this.f18032g = parcel.readLong();
        int i2 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(new b(parcel.readInt(), parcel.readLong(), parcel.readLong()));
        }
        this.f18033h = Collections.unmodifiableList(arrayList);
        this.f18034i = parcel.readByte() == 1;
        this.f18035j = parcel.readLong();
        this.f18036k = parcel.readInt();
        this.f18037l = parcel.readInt();
        this.f18038m = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f18027a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18028c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18029d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18030e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f18031f);
        parcel.writeLong(this.f18032g);
        List list = this.f18033h;
        int size = list.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            b bVar = (b) list.get(i3);
            parcel.writeInt(bVar.f18044a);
            parcel.writeLong(bVar.b);
            parcel.writeLong(bVar.f18045c);
        }
        parcel.writeByte(this.f18034i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f18035j);
        parcel.writeInt(this.f18036k);
        parcel.writeInt(this.f18037l);
        parcel.writeInt(this.f18038m);
    }

    public SpliceInsertCommand(long j2, boolean z, boolean z2, boolean z3, boolean z4, long j3, long j4, List list, boolean z5, long j5, int i2, int i3, int i4) {
        this.f18027a = j2;
        this.b = z;
        this.f18028c = z2;
        this.f18029d = z3;
        this.f18030e = z4;
        this.f18031f = j3;
        this.f18032g = j4;
        this.f18033h = Collections.unmodifiableList(list);
        this.f18034i = z5;
        this.f18035j = j5;
        this.f18036k = i2;
        this.f18037l = i3;
        this.f18038m = i4;
    }
}
