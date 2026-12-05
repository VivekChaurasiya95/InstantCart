package in.swiggy.android.dodigitalmenu.model.contextTrigger;

import defpackage.w;
import in.swiggy.android.dls.imageloading.e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f45968a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f45970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f45973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f45974h;

    public a(e eVar, String str, String str2, boolean z, String str3, String str4, String str5, Function0 function0) {
        this.f45968a = eVar;
        this.b = str;
        this.f45969c = str2;
        this.f45970d = z;
        this.f45971e = str3;
        this.f45972f = str4;
        this.f45973g = str5;
        this.f45974h = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f45968a, aVar.f45968a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f45969c, aVar.f45969c) && this.f45970d == aVar.f45970d && Intrinsics.e(this.f45971e, aVar.f45971e) && Intrinsics.e(this.f45972f, aVar.f45972f) && Intrinsics.e(this.f45973g, aVar.f45973g) && this.f45974h.equals(aVar.f45974h);
    }

    public final int hashCode() {
        e eVar = this.f45968a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f45969c;
        int iC = w.c((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f45970d);
        String str3 = this.f45971e;
        int iHashCode3 = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f45972f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f45973g;
        return this.f45974h.hashCode() + ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextTriggerUiModel(iconImageData=");
        sb.append(this.f45968a);
        sb.append(", iconUrl=");
        sb.append(this.b);
        sb.append(", lottieUrl=");
        androidx.compose.ui.unit.a.A(sb, this.f45969c, ", isLottie=", this.f45970d, ", ctaLink=");
        androidx.compose.ui.unit.a.z(sb, this.f45971e, ", ctaText=", this.f45972f, ", actionText=");
        sb.append(this.f45973g);
        sb.append(", onTriggerClick=");
        sb.append(this.f45974h);
        sb.append(")");
        return sb.toString();
    }
}
