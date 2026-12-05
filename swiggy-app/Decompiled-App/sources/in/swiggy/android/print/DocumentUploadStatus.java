package in.swiggy.android.print;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.tejas.print.data.BatchValidateDocument;
import in.swiggy.android.tejas.print.data.FileInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/android/print/DocumentUploadStatus;", "Landroid/os/Parcelable;", "Status", "instamart-print"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DocumentUploadStatus implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DocumentUploadStatus> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileInfo f62249a;
    public final Status b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f62250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f62251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BatchValidateDocument f62252e;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/print/DocumentUploadStatus$Status;", "", "<init>", "(Ljava/lang/String;I)V", "UPLOADING", "UPLOADED", "VALIDATING", "SUCCESS", "ERROR", "instamart-print"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum Status {
        UPLOADING,
        UPLOADED,
        VALIDATING,
        SUCCESS,
        ERROR;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ DocumentUploadStatus(FileInfo fileInfo, Status status, String str, int i2) {
        this(fileInfo, status, (i2 & 4) != 0 ? null : str, (i2 & 8) == 0 ? "size" : null, null);
    }

    public static DocumentUploadStatus a(DocumentUploadStatus documentUploadStatus, FileInfo fileInfo, Status status, String str, String str2, BatchValidateDocument batchValidateDocument, int i2) {
        if ((i2 & 1) != 0) {
            fileInfo = documentUploadStatus.f62249a;
        }
        FileInfo fileInfo2 = fileInfo;
        if ((i2 & 2) != 0) {
            status = documentUploadStatus.b;
        }
        Status status2 = status;
        if ((i2 & 4) != 0) {
            str = documentUploadStatus.f62250c;
        }
        String str3 = str;
        if ((i2 & 8) != 0) {
            str2 = documentUploadStatus.f62251d;
        }
        String str4 = str2;
        if ((i2 & 16) != 0) {
            batchValidateDocument = documentUploadStatus.f62252e;
        }
        fileInfo2.getClass();
        status2.getClass();
        return new DocumentUploadStatus(fileInfo2, status2, str3, str4, batchValidateDocument);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DocumentUploadStatus)) {
            return false;
        }
        DocumentUploadStatus documentUploadStatus = (DocumentUploadStatus) obj;
        return Intrinsics.e(this.f62249a, documentUploadStatus.f62249a) && this.b == documentUploadStatus.b && Intrinsics.e(this.f62250c, documentUploadStatus.f62250c) && Intrinsics.e(this.f62251d, documentUploadStatus.f62251d) && Intrinsics.e(this.f62252e, documentUploadStatus.f62252e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f62249a.hashCode() * 31)) * 31;
        String str = this.f62250c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f62251d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        BatchValidateDocument batchValidateDocument = this.f62252e;
        return iHashCode3 + (batchValidateDocument != null ? batchValidateDocument.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DocumentUploadStatus(fileInfo=");
        sb.append(this.f62249a);
        sb.append(", status=");
        sb.append(this.b);
        sb.append(", errorMessage=");
        androidx.compose.ui.unit.a.z(sb, this.f62250c, ", errorType=", this.f62251d, ", validationDocumentItem=");
        sb.append(this.f62252e);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeParcelable(this.f62249a, i2);
        parcel.writeString(this.b.name());
        parcel.writeString(this.f62250c);
        parcel.writeString(this.f62251d);
        parcel.writeParcelable(this.f62252e, i2);
    }

    public DocumentUploadStatus(FileInfo fileInfo, Status status, String str, String str2, BatchValidateDocument batchValidateDocument) {
        fileInfo.getClass();
        status.getClass();
        this.f62249a = fileInfo;
        this.b = status;
        this.f62250c = str;
        this.f62251d = str2;
        this.f62252e = batchValidateDocument;
    }
}
