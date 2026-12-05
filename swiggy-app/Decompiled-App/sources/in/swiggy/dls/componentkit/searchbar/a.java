package in.swiggy.dls.componentkit.searchbar;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f81988a;
    public final in.swiggy.android.discovery.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.a f81989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.searchbar.hint.b f81990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f81991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f81992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.feature.fingerprint.e f81993g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f81994h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f81995i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f81996j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f81997k;

    public a(Function0 function0, in.swiggy.android.discovery.b bVar, in.swiggy.android.dls.a aVar, in.swiggy.dls.componentkit.searchbar.hint.b bVar2, in.swiggy.android.dinersone.ui.scenes.a aVar2, boolean z, in.swiggy.android.feature.fingerprint.e eVar, String str, boolean z2, boolean z3, int i2) {
        z = (i2 & 32) != 0 ? true : z;
        eVar = (i2 & 64) != 0 ? d.b : eVar;
        z2 = (i2 & 256) != 0 ? true : z2;
        z3 = (i2 & 512) != 0 ? false : z3;
        function0.getClass();
        this.f81988a = function0;
        this.b = bVar;
        this.f81989c = aVar;
        this.f81990d = bVar2;
        this.f81991e = aVar2;
        this.f81992f = z;
        this.f81993g = eVar;
        this.f81994h = str;
        this.f81995i = z2;
        this.f81996j = z3;
        this.f81997k = 0;
    }

    public final void a() {
        this.f81990d.a();
    }

    public final String b() {
        return this.f81994h;
    }

    public final in.swiggy.android.dls.a c() {
        return this.f81989c;
    }

    public final Function0 d() {
        return this.f81988a;
    }

    public final int e() {
        return this.f81997k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f81988a, aVar.f81988a) && this.b.equals(aVar.b) && this.f81989c.equals(aVar.f81989c) && this.f81990d.equals(aVar.f81990d) && Intrinsics.e(this.f81991e, aVar.f81991e) && this.f81992f == aVar.f81992f && this.f81993g.equals(aVar.f81993g) && Intrinsics.e(this.f81994h, aVar.f81994h) && this.f81995i == aVar.f81995i && this.f81996j == aVar.f81996j && this.f81997k == aVar.f81997k;
    }

    public final Function1 f() {
        return this.f81991e;
    }

    public final in.swiggy.dls.componentkit.searchbar.hint.b g() {
        return this.f81990d;
    }

    public final in.swiggy.android.feature.fingerprint.e h() {
        return this.f81993g;
    }

    public final int hashCode() {
        int iHashCode = (this.f81990d.hashCode() + ((this.f81989c.hashCode() + ((this.b.hashCode() + (this.f81988a.hashCode() * 31)) * 31)) * 31)) * 31;
        Function1 function1 = this.f81991e;
        int iHashCode2 = (this.f81993g.hashCode() + w.c((iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31, 31, this.f81992f)) * 31;
        String str = this.f81994h;
        return Integer.hashCode(this.f81997k) + w.c(w.c((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f81995i), 31, this.f81996j);
    }

    public final boolean i() {
        return this.f81996j;
    }

    public final boolean j() {
        return this.f81995i;
    }

    public final in.swiggy.android.discovery.b k() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchBarDataModel(searchBarClickListener=");
        sb.append(this.f81988a);
        sb.append(", voiceSearch=");
        sb.append(this.b);
        sb.append(", componentAccessibilityInfo=");
        sb.append(this.f81989c);
        sb.append(", searchQueryHintDataModel=");
        sb.append(this.f81990d);
        sb.append(", searchBarYAxisListener=");
        sb.append(this.f81991e);
        sb.append(", showRightSearchIcon=");
        sb.append(this.f81992f);
        sb.append(", shoppingListState=");
        sb.append(this.f81993g);
        sb.append(", businessLineType=");
        sb.append(this.f81994h);
        sb.append(", showBorder=");
        com.airbnb.lottie.compose.a.A(sb, this.f81995i, ", shouldHideEndAction=", this.f81996j, ", searchBarHeight=");
        return l.r(sb, this.f81997k, ")");
    }
}
