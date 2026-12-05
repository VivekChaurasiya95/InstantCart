package in.swiggy.android.print;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.tejas.print.data.BatchValidateDocument;
import in.swiggy.android.tejas.print.data.FileInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        return new DocumentUploadStatus((FileInfo) parcel.readParcelable(DocumentUploadStatus.class.getClassLoader()), DocumentUploadStatus.Status.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), (BatchValidateDocument) parcel.readParcelable(DocumentUploadStatus.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new DocumentUploadStatus[i2];
    }
}
