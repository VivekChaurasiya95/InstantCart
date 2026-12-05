package in.swiggy.android.composer.feature.onboarding.data;

import defpackage.w;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38109a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f38111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f38113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f38114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f38115h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f38116i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f38117j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function2 f38118k;

    public c(String str, String str2, String str3, String str4, String str5, d dVar, e eVar, a aVar, b bVar, String str6, Function2 function2) {
        this.f38109a = str;
        this.b = str2;
        this.f38110c = str3;
        this.f38111d = str4;
        this.f38112e = str5;
        this.f38113f = dVar;
        this.f38114g = eVar;
        this.f38115h = aVar;
        this.f38116i = bVar;
        this.f38117j = str6;
        this.f38118k = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f38109a, cVar.f38109a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f38110c, cVar.f38110c) && Intrinsics.e(this.f38111d, cVar.f38111d) && Intrinsics.e(this.f38112e, cVar.f38112e) && this.f38113f.equals(cVar.f38113f) && this.f38114g.equals(cVar.f38114g) && this.f38115h.equals(cVar.f38115h) && this.f38116i.equals(cVar.f38116i) && Intrinsics.e(this.f38117j, cVar.f38117j) && this.f38118k.equals(cVar.f38118k);
    }

    public final int hashCode() {
        String str = this.f38109a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f38110c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f38111d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f38112e;
        int iHashCode5 = (this.f38116i.hashCode() + ((this.f38115h.hashCode() + ((this.f38114g.hashCode() + ((this.f38113f.hashCode() + ((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31;
        String str6 = this.f38117j;
        return this.f38118k.hashCode() + ((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("GiftRevealDataModel(widgetId=", this.f38109a, ", bannerId=", this.b, ", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f38110c, ", subTitle=", this.f38111d, ", inlineErrorMsg=");
        sbW.append(this.f38112e);
        sbW.append(", offer=");
        sbW.append(this.f38113f);
        sbW.append(", timer=");
        sbW.append(this.f38114g);
        sbW.append(", accessibility=");
        sbW.append(this.f38115h);
        sbW.append(", action=");
        sbW.append(this.f38116i);
        sbW.append(", lottieId=");
        sbW.append(this.f38117j);
        sbW.append(", logImpressionEventForBanner=");
        sbW.append(this.f38118k);
        sbW.append(")");
        return sbW.toString();
    }
}
