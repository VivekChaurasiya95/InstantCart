package rmqfk;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public final class gvumm extends rmqfk {
    public static final Parcelable.Creator<gvumm> CREATOR = new irjuc();

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public double f90949chmha;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public double f90950jmjou;

    public class irjuc implements Parcelable.Creator<gvumm> {
        @Override // android.os.Parcelable.Creator
        public final gvumm createFromParcel(Parcel parcel) {
            return new gvumm(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final gvumm[] newArray(int i2) {
            return new gvumm[i2];
        }
    }

    public gvumm(Parcel parcel) {
        super(parcel);
        this.f90949chmha = parcel.readDouble();
        this.f90950jmjou = parcel.readDouble();
    }

    @Override // rmqfk.rmqfk, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeDouble(this.f90949chmha);
        parcel.writeDouble(this.f90950jmjou);
    }

    public gvumm() {
    }
}
