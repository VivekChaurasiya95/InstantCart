package in.swiggy.android.payment.view;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
class ProgressWheel$WheelSavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<ProgressWheel$WheelSavedState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f61821a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f61822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f61823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f61825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f61826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f61827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f61828i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f61829j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f61830k;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeFloat(this.f61821a);
        parcel.writeFloat(this.b);
        parcel.writeByte(this.f61822c ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.f61823d);
        parcel.writeInt(this.f61824e);
        parcel.writeInt(this.f61825f);
        parcel.writeInt(this.f61826g);
        parcel.writeInt(this.f61827h);
        parcel.writeInt(this.f61828i);
        parcel.writeByte(this.f61829j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f61830k ? (byte) 1 : (byte) 0);
    }
}
