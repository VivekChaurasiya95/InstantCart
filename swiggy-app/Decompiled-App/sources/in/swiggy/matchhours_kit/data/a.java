package in.swiggy.matchhours_kit.data;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.d;
import in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f85344a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f85345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f85346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f85347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f85348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f85349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f85350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f85351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f85352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f85353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final IplFloatyWidget.FloatyType f85354l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f85355m;
    public final FrequencyCapping n;

    public a(e eVar, e eVar2, d dVar, String str, Long l2, String str2, String str3, boolean z, String str4, String str5, String str6, IplFloatyWidget.FloatyType floatyType, boolean z2, FrequencyCapping frequencyCapping) {
        this.f85344a = eVar;
        this.b = eVar2;
        this.f85345c = dVar;
        this.f85346d = str;
        this.f85347e = l2;
        this.f85348f = str2;
        this.f85349g = str3;
        this.f85350h = z;
        this.f85351i = str4;
        this.f85352j = str5;
        this.f85353k = str6;
        this.f85354l = floatyType;
        this.f85355m = z2;
        this.n = frequencyCapping;
    }

    public static a a(a aVar, e eVar, e eVar2, d dVar, String str, Long l2, String str2, String str3, String str4, String str5, String str6, IplFloatyWidget.FloatyType floatyType, boolean z, FrequencyCapping frequencyCapping, int i2) {
        e eVar3 = (i2 & 1) != 0 ? aVar.f85344a : eVar;
        e eVar4 = (i2 & 2) != 0 ? aVar.b : eVar2;
        d dVar2 = (i2 & 4) != 0 ? aVar.f85345c : dVar;
        String str7 = (i2 & 8) != 0 ? aVar.f85346d : str;
        Long l3 = (i2 & 16) != 0 ? aVar.f85347e : l2;
        String str8 = (i2 & 32) != 0 ? aVar.f85348f : str2;
        String str9 = (i2 & 64) != 0 ? aVar.f85349g : str3;
        boolean z2 = (i2 & 128) != 0 ? aVar.f85350h : false;
        String str10 = (i2 & 256) != 0 ? aVar.f85351i : str4;
        String str11 = (i2 & 512) != 0 ? aVar.f85352j : str5;
        String str12 = (i2 & 1024) != 0 ? aVar.f85353k : str6;
        IplFloatyWidget.FloatyType floatyType2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? aVar.f85354l : floatyType;
        boolean z3 = (i2 & 4096) != 0 ? aVar.f85355m : z;
        FrequencyCapping frequencyCapping2 = (i2 & 8192) != 0 ? aVar.n : frequencyCapping;
        aVar.getClass();
        return new a(eVar3, eVar4, dVar2, str7, l3, str8, str9, z2, str10, str11, str12, floatyType2, z3, frequencyCapping2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f85344a, aVar.f85344a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f85345c, aVar.f85345c) && Intrinsics.e(this.f85346d, aVar.f85346d) && Intrinsics.e(this.f85347e, aVar.f85347e) && Intrinsics.e(this.f85348f, aVar.f85348f) && Intrinsics.e(this.f85349g, aVar.f85349g) && this.f85350h == aVar.f85350h && Intrinsics.e(this.f85351i, aVar.f85351i) && Intrinsics.e(this.f85352j, aVar.f85352j) && Intrinsics.e(this.f85353k, aVar.f85353k) && Intrinsics.e(this.f85354l, aVar.f85354l) && this.f85355m == aVar.f85355m && Intrinsics.e(this.n, aVar.n);
    }

    public final int hashCode() {
        e eVar = this.f85344a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        e eVar2 = this.b;
        int iHashCode2 = (iHashCode + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        d dVar = this.f85345c;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str = this.f85346d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.f85347e;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.f85348f;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f85349g;
        int iC = w.c((iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f85350h);
        String str4 = this.f85351i;
        int iHashCode7 = (iC + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f85352j;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f85353k;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        IplFloatyWidget.FloatyType floatyType = this.f85354l;
        int iC2 = w.c((iHashCode9 + (floatyType == null ? 0 : floatyType.hashCode())) * 31, 31, this.f85355m);
        FrequencyCapping frequencyCapping = this.n;
        return iC2 + (frequencyCapping != null ? frequencyCapping.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MatchStateData(iplPopupConfig=");
        sb.append(this.f85344a);
        sb.append(", iplMenuPopupConfig=");
        sb.append(this.b);
        sb.append(", iplPollingConfig=");
        sb.append(this.f85345c);
        sb.append(", offerCalloutText=");
        sb.append(this.f85346d);
        sb.append(", endTime=");
        sb.append(this.f85347e);
        sb.append(", backgroundColor=");
        sb.append(this.f85348f);
        sb.append(", anchorIcon=");
        androidx.compose.ui.unit.a.A(sb, this.f85349g, ", shouldExpand=", this.f85350h, ", widgetId=");
        androidx.compose.ui.unit.a.z(sb, this.f85351i, ", ctaActionLink=", this.f85352j, ", bannerId=");
        sb.append(this.f85353k);
        sb.append(", floatyType=");
        sb.append(this.f85354l);
        sb.append(", hideTimer=");
        sb.append(this.f85355m);
        sb.append(", frequencyCapping=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ a(int i2) {
        this(null, null, null, null, null, null, null, true, null, null, null, null, false, null);
    }
}
