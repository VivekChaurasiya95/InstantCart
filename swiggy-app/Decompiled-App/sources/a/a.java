package a;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new r(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f39c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f40d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f41e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f42f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f43g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f44h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f45i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f46j;

    public a(Parcel parcel) {
        this.b = false;
        this.f39c = false;
        this.f40d = false;
        this.f41e = false;
        this.f42f = false;
        this.f45i = 0;
        this.f38a = parcel.readString();
        this.b = parcel.readByte() != 0;
        this.f39c = parcel.readByte() != 0;
        this.f40d = parcel.readByte() != 0;
        this.f41e = parcel.readByte() != 0;
        this.f42f = parcel.readByte() != 0;
        this.f43g = parcel.readString();
        this.f44h = parcel.readString();
        if (parcel.readByte() == 0) {
            this.f45i = null;
        } else {
            this.f45i = Integer.valueOf(parcel.readInt());
        }
        this.f46j = parcel.createStringArrayList();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f38a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f40d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f41e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f42f ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f43g);
        parcel.writeString(this.f44h);
        if (this.f45i == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.f45i.intValue());
        }
        parcel.writeStringList(this.f46j);
    }

    public a(String str, String str2, String str3, List list) {
        this.b = false;
        this.f39c = false;
        this.f40d = false;
        this.f41e = false;
        this.f42f = false;
        this.f45i = 0;
        this.f44h = str2;
        this.f38a = str;
        this.f43g = str3;
        this.f46j = list;
    }
}
