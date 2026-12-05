package in.swiggy.android.tejas.print.data;

import androidx.appcompat.widget.a1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class x {

    @NotNull
    private final i documentData;

    @NotNull
    private final o itemInfo;

    @NotNull
    private final List<w> printPreviewConfig;

    public x(i iVar, o oVar, ArrayList arrayList) {
        this.documentData = iVar;
        this.itemInfo = oVar;
        this.printPreviewConfig = arrayList;
    }

    public final i a() {
        return this.documentData;
    }

    public final o b() {
        return this.itemInfo;
    }

    public final List c() {
        return this.printPreviewConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.e(this.documentData, xVar.documentData) && Intrinsics.e(this.itemInfo, xVar.itemInfo) && Intrinsics.e(this.printPreviewConfig, xVar.printPreviewConfig);
    }

    public final int hashCode() {
        return this.printPreviewConfig.hashCode() + ((this.itemInfo.hashCode() + (this.documentData.hashCode() * 31)) * 31);
    }

    public final String toString() {
        i iVar = this.documentData;
        o oVar = this.itemInfo;
        List<w> list = this.printPreviewConfig;
        StringBuilder sb = new StringBuilder("PrintPreviewDocument(documentData=");
        sb.append(iVar);
        sb.append(", itemInfo=");
        sb.append(oVar);
        sb.append(", printPreviewConfig=");
        return a1.m(sb, list, ")");
    }
}
