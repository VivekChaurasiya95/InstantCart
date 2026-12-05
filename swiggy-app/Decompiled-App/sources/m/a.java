package m;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.security.InvalidParameterException;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f88777a;
    public static final a b = new a("0.0.0");
    public static final Parcelable.Creator<a> CREATOR = new in.swiggy.android.track.v4.deeplink.model.a(11);

    public a(String str) {
        if (str == null) {
            throw new InvalidParameterException("version must not be null");
        }
        String[] strArrSplit = TextUtils.split(str, "\\.");
        this.f88777a = new int[strArrSplit.length];
        int i2 = 0;
        for (String str2 : strArrSplit) {
            try {
                this.f88777a[i2] = Integer.parseInt(str2);
            } catch (NumberFormatException unused) {
                this.f88777a[i2] = 0;
            }
            i2++;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        int i2 = 0;
        while (true) {
            int[] iArr = this.f88777a;
            if (i2 >= iArr.length) {
                return stringBuffer.substring(0, stringBuffer.length() - 1);
            }
            stringBuffer.append(iArr[i2]);
            stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
            i2++;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int[] iArr = this.f88777a;
        int length = iArr.length;
        parcel.writeInt(iArr.length);
        parcel.writeIntArray(iArr);
    }

    public a(Parcel parcel) {
        int[] iArr = new int[parcel.readInt()];
        this.f88777a = iArr;
        parcel.readIntArray(iArr);
        toString();
    }
}
