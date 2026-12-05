package in.swiggy.android.tejas.feature.tracking.model.consumable;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final String bgColor;
    private final Integer etaInMinutes;

    @NotNull
    private final EtaStatus etaStatus;
    private final String text;
    private final in.swiggy.android.tejas.feature.tracking.model.network.c topLabelDetail;

    public a(String str, String str2, Integer num, EtaStatus etaStatus, in.swiggy.android.tejas.feature.tracking.model.network.c cVar) {
        etaStatus.getClass();
        this.text = str;
        this.bgColor = str2;
        this.etaInMinutes = num;
        this.etaStatus = etaStatus;
        this.topLabelDetail = cVar;
    }

    public final String a() {
        return this.bgColor;
    }

    public final Integer b() {
        return this.etaInMinutes;
    }

    public final String c() {
        return this.text;
    }

    public final in.swiggy.android.tejas.feature.tracking.model.network.c d() {
        return this.topLabelDetail;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.bgColor, aVar.bgColor) && Intrinsics.e(this.etaInMinutes, aVar.etaInMinutes) && this.etaStatus == aVar.etaStatus && Intrinsics.e(this.topLabelDetail, aVar.topLabelDetail);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bgColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.etaInMinutes;
        int iHashCode3 = (this.etaStatus.hashCode() + ((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        in.swiggy.android.tejas.feature.tracking.model.network.c cVar = this.topLabelDetail;
        return iHashCode3 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.bgColor;
        Integer num = this.etaInMinutes;
        EtaStatus etaStatus = this.etaStatus;
        in.swiggy.android.tejas.feature.tracking.model.network.c cVar = this.topLabelDetail;
        StringBuilder sbW = w.w("EtaDetailInfo(text=", str, ", bgColor=", str2, ", etaInMinutes=");
        sbW.append(num);
        sbW.append(", etaStatus=");
        sbW.append(etaStatus);
        sbW.append(", topLabelDetail=");
        sbW.append(cVar);
        sbW.append(")");
        return sbW.toString();
    }

    public a() {
        this(null, null, null, EtaStatus.NONE, null);
    }
}
