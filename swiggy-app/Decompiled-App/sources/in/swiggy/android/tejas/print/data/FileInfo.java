package in.swiggy.android.tejas.print.data;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R%\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/print/data/FileInfo;", "Landroid/os/Parcelable;", "", "fileId", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "Landroid/net/Uri;", "uri", "Landroid/net/Uri;", "i", "()Landroid/net/Uri;", HexAttribute.HEX_ATTR_FILENAME, "f", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, "b", "preSignedUrl", "h", "docId", "c", "", "headers", "Ljava/util/Map;", "g", "()Ljava/util/Map;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FileInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<FileInfo> CREATOR = new a();

    @NotNull
    private final String contentType;
    private final String docId;

    @NotNull
    private final String fileId;

    @NotNull
    private final String fileName;
    private final Map<String, String> headers;
    private final String preSignedUrl;

    @NotNull
    private final Uri uri;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            parcel.getClass();
            String string = parcel.readString();
            Uri uri = (Uri) parcel.readParcelable(FileInfo.class.getClassLoader());
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i2 = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readString());
                }
                linkedHashMap = linkedHashMap2;
            }
            return new FileInfo(string, uri, string2, string3, string4, string5, linkedHashMap);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new FileInfo[i2];
        }
    }

    public FileInfo(String str, Uri uri, String str2, String str3, String str4, String str5, Map map) {
        str.getClass();
        uri.getClass();
        str2.getClass();
        str3.getClass();
        this.fileId = str;
        this.uri = uri;
        this.fileName = str2;
        this.contentType = str3;
        this.preSignedUrl = str4;
        this.docId = str5;
        this.headers = map;
    }

    public static FileInfo a(FileInfo fileInfo, String str, String str2, String str3, Map map) {
        Uri uri = fileInfo.uri;
        String str4 = fileInfo.fileName;
        String str5 = fileInfo.contentType;
        fileInfo.getClass();
        str.getClass();
        uri.getClass();
        str4.getClass();
        str5.getClass();
        return new FileInfo(str, uri, str4, str5, str2, str3, map);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDocId() {
        return this.docId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getFileId() {
        return this.fileId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FileInfo)) {
            return false;
        }
        FileInfo fileInfo = (FileInfo) obj;
        return Intrinsics.e(this.fileId, fileInfo.fileId) && Intrinsics.e(this.uri, fileInfo.uri) && Intrinsics.e(this.fileName, fileInfo.fileName) && Intrinsics.e(this.contentType, fileInfo.contentType) && Intrinsics.e(this.preSignedUrl, fileInfo.preSignedUrl) && Intrinsics.e(this.docId, fileInfo.docId) && Intrinsics.e(this.headers, fileInfo.headers);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Map getHeaders() {
        return this.headers;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPreSignedUrl() {
        return this.preSignedUrl;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b((this.uri.hashCode() + (this.fileId.hashCode() * 31)) * 31, 31, this.fileName), 31, this.contentType);
        String str = this.preSignedUrl;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.docId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.headers;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public final String toString() {
        String str = this.fileId;
        Uri uri = this.uri;
        String str2 = this.fileName;
        String str3 = this.contentType;
        String str4 = this.preSignedUrl;
        String str5 = this.docId;
        Map<String, String> map = this.headers;
        StringBuilder sb = new StringBuilder("FileInfo(fileId=");
        sb.append(str);
        sb.append(", uri=");
        sb.append(uri);
        sb.append(", fileName=");
        androidx.compose.ui.unit.a.z(sb, str2, ", contentType=", str3, ", preSignedUrl=");
        androidx.compose.ui.unit.a.z(sb, str4, ", docId=", str5, ", headers=");
        return a1.n(sb, map, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.fileId);
        parcel.writeParcelable(this.uri, i2);
        parcel.writeString(this.fileName);
        parcel.writeString(this.contentType);
        parcel.writeString(this.preSignedUrl);
        parcel.writeString(this.docId);
        Map<String, String> map = this.headers;
        if (map == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }

    public /* synthetic */ FileInfo(Uri uri, String str, String str2, String str3) {
        this(str, uri, str2, str3, null, null, null);
    }
}
