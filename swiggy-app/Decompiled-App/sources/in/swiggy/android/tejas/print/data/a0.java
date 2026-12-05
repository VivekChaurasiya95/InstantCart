package in.swiggy.android.tejas.print.data;

import androidx.appcompat.widget.a1;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 {

    @NotNull
    private final String contentType;

    @NotNull
    private final String fileName;

    @NotNull
    private final String filePath;
    private final Map<String, String> headers;
    private final Function1<Integer, Unit> onProgress;

    @NotNull
    private final String preSignedUrl;
    private final RequestBody requestBody;

    @NotNull
    private final String tid;

    @NotNull
    private final String userId;

    public a0(String str, String str2, String str3, String str4, in.swiggy.android.instamart.print.a aVar, Function1 function1, String str5, String str6, Map map) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str6);
        this.filePath = str;
        this.fileName = str2;
        this.contentType = str3;
        this.preSignedUrl = str4;
        this.requestBody = aVar;
        this.onProgress = function1;
        this.userId = str5;
        this.tid = str6;
        this.headers = map;
    }

    public static a0 a(a0 a0Var, String str, in.swiggy.android.instamart.print.a aVar) {
        String str2 = a0Var.fileName;
        String str3 = a0Var.contentType;
        String str4 = a0Var.preSignedUrl;
        Function1<Integer, Unit> function1 = a0Var.onProgress;
        String str5 = a0Var.userId;
        String str6 = a0Var.tid;
        Map<String, String> map = a0Var.headers;
        a0Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        return new a0(str, str2, str3, str4, aVar, function1, str5, str6, map);
    }

    public final String b() {
        return this.contentType;
    }

    public final String c() {
        return this.filePath;
    }

    public final Map d() {
        return this.headers;
    }

    public final Function1 e() {
        return this.onProgress;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.filePath, a0Var.filePath) && Intrinsics.e(this.fileName, a0Var.fileName) && Intrinsics.e(this.contentType, a0Var.contentType) && Intrinsics.e(this.preSignedUrl, a0Var.preSignedUrl) && Intrinsics.e(this.requestBody, a0Var.requestBody) && Intrinsics.e(this.onProgress, a0Var.onProgress) && Intrinsics.e(this.userId, a0Var.userId) && Intrinsics.e(this.tid, a0Var.tid) && Intrinsics.e(this.headers, a0Var.headers);
    }

    public final String f() {
        return this.preSignedUrl;
    }

    public final RequestBody g() {
        return this.requestBody;
    }

    public final String h() {
        return this.userId;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(this.filePath.hashCode() * 31, 31, this.fileName), 31, this.contentType), 31, this.preSignedUrl);
        RequestBody requestBody = this.requestBody;
        int iHashCode = (iB + (requestBody == null ? 0 : requestBody.hashCode())) * 31;
        Function1<Integer, Unit> function1 = this.onProgress;
        int iB2 = defpackage.w.b(defpackage.w.b((iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31, 31, this.userId), 31, this.tid);
        Map<String, String> map = this.headers;
        return iB2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        String str = this.filePath;
        String str2 = this.fileName;
        String str3 = this.contentType;
        String str4 = this.preSignedUrl;
        RequestBody requestBody = this.requestBody;
        Function1<Integer, Unit> function1 = this.onProgress;
        String str5 = this.userId;
        String str6 = this.tid;
        Map<String, String> map = this.headers;
        StringBuilder sbW = defpackage.w.w("UploadMediaRequest(filePath=", str, ", fileName=", str2, ", contentType=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", preSignedUrl=", str4, ", requestBody=");
        sbW.append(requestBody);
        sbW.append(", onProgress=");
        sbW.append(function1);
        sbW.append(", userId=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", tid=", str6, ", headers=");
        return a1.n(sbW, map, ")");
    }
}
