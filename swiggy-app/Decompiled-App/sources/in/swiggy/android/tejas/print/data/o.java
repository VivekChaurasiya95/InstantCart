package in.swiggy.android.tejas.print.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o {

    @NotNull
    private final String docId;

    @NotNull
    private final String productId;

    @NotNull
    private final String skuId;

    @NotNull
    private final String spinId;

    @NotNull
    private final String storeId;

    public o(String str, String str2, String str3, String str4, String str5) {
        this.docId = str;
        this.skuId = str2;
        this.spinId = str3;
        this.productId = str4;
        this.storeId = str5;
    }

    public final String a() {
        return this.docId;
    }

    public final String b() {
        return this.productId;
    }

    public final String c() {
        return this.skuId;
    }

    public final String d() {
        return this.spinId;
    }

    public final String e() {
        return this.storeId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.docId, oVar.docId) && Intrinsics.e(this.skuId, oVar.skuId) && Intrinsics.e(this.spinId, oVar.spinId) && Intrinsics.e(this.productId, oVar.productId) && Intrinsics.e(this.storeId, oVar.storeId);
    }

    public final int hashCode() {
        return this.storeId.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(this.docId.hashCode() * 31, 31, this.skuId), 31, this.spinId), 31, this.productId);
    }

    public final String toString() {
        String str = this.docId;
        String str2 = this.skuId;
        String str3 = this.spinId;
        String str4 = this.productId;
        String str5 = this.storeId;
        StringBuilder sbW = defpackage.w.w("ItemInfo(docId=", str, ", skuId=", str2, ", spinId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", productId=", str4, ", storeId=");
        return androidx.camera.camera2.internal.l.v(sbW, str5, ")");
    }
}
