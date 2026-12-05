package in.swiggy.android.tejas.print.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    @NotNull
    private final String docId;

    @NotNull
    private final String docName;

    @NotNull
    private final o itemInfo;
    private final int pageCount;
    private final String thumbnailUrl;

    public i(String str, String str2, String str3, o oVar, int i2) {
        this.docId = str;
        this.thumbnailUrl = str2;
        this.docName = str3;
        this.itemInfo = oVar;
        this.pageCount = i2;
    }

    public static i a(i iVar, String str) {
        String str2 = iVar.docId;
        String str3 = iVar.docName;
        o oVar = iVar.itemInfo;
        int i2 = iVar.pageCount;
        iVar.getClass();
        str2.getClass();
        str3.getClass();
        oVar.getClass();
        return new i(str2, str, str3, oVar, i2);
    }

    public final String b() {
        return this.docId;
    }

    public final String c() {
        return this.docName;
    }

    public final o d() {
        return this.itemInfo;
    }

    public final int e() {
        return this.pageCount;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.docId, iVar.docId) && Intrinsics.e(this.thumbnailUrl, iVar.thumbnailUrl) && Intrinsics.e(this.docName, iVar.docName) && Intrinsics.e(this.itemInfo, iVar.itemInfo) && this.pageCount == iVar.pageCount;
    }

    public final String f() {
        return this.thumbnailUrl;
    }

    public final int hashCode() {
        int iHashCode = this.docId.hashCode() * 31;
        String str = this.thumbnailUrl;
        return Integer.hashCode(this.pageCount) + ((this.itemInfo.hashCode() + defpackage.w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.docName)) * 31);
    }

    public final String toString() {
        String str = this.docId;
        String str2 = this.thumbnailUrl;
        String str3 = this.docName;
        o oVar = this.itemInfo;
        int i2 = this.pageCount;
        StringBuilder sbW = defpackage.w.w("DocPreviewData(docId=", str, ", thumbnailUrl=", str2, ", docName=");
        sbW.append(str3);
        sbW.append(", itemInfo=");
        sbW.append(oVar);
        sbW.append(", pageCount=");
        return androidx.camera.camera2.internal.l.r(sbW, i2, ")");
    }
}
