package in.swiggy.android.track.v4.data.statuswidget.model;

import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.gradient.b f66594a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextInfoV2 f66595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextInfoV2 f66596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66597e;

    public a(in.swiggy.android.tejas.commons.gradient.b bVar, String str, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, String str2) {
        this.f66594a = bVar;
        this.b = str;
        this.f66595c = textInfoV2;
        this.f66596d = textInfoV3;
        this.f66597e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f66594a, aVar.f66594a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f66595c, aVar.f66595c) && Intrinsics.e(this.f66596d, aVar.f66596d) && Intrinsics.e(this.f66597e, aVar.f66597e);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.commons.gradient.b bVar = this.f66594a;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TextInfoV2 textInfoV2 = this.f66595c;
        int iHashCode3 = (iHashCode2 + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.f66596d;
        int iHashCode4 = (iHashCode3 + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        String str2 = this.f66597e;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollapsedStateSection(gradient=");
        sb.append(this.f66594a);
        sb.append(", leadingIconId=");
        sb.append(this.b);
        sb.append(", leadingText=");
        sb.append(this.f66595c);
        sb.append(", trailingText=");
        sb.append(this.f66596d);
        sb.append(", headerTextColor=");
        return androidx.camera.camera2.internal.l.v(sb, this.f66597e, ")");
    }
}
