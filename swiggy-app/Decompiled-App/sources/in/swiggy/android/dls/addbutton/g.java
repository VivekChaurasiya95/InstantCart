package in.swiggy.android.dls.addbutton;

import androidx.appcompat.widget.a1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f43953a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f43954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f43955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f43956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f43957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f43958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ItemEmphasis f43959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f43960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AddItemButtonV2Variant f43961j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ThemeType f43962k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f43963l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f43964m;
    public final Integer n;
    public final Integer o;
    public final n p;
    public final TextColor q;

    public /* synthetic */ g(w wVar, Function0 function0, Function0 function1, Function0 function2, String str, int i2, Integer num, ItemEmphasis itemEmphasis, a aVar, AddItemButtonV2Variant addItemButtonV2Variant, ThemeType themeType, String str2, Integer num2, Integer num3, Integer num4, n nVar, TextColor textColor, int i3) {
        this(wVar, function0, function1, function2, str, (i3 & 32) != 0 ? 0 : i2, (i3 & 64) != 0 ? null : num, (i3 & 128) != 0 ? ItemEmphasis.HIGH : itemEmphasis, (i3 & 512) != 0 ? null : aVar, (i3 & 1024) != 0 ? AddItemButtonV2Variant.DEFAULT : addItemButtonV2Variant, (i3 & Barcode.FORMAT_PDF417) != 0 ? ThemeType.DEFAULT : themeType, (i3 & 4096) != 0 ? null : str2, (i3 & 8192) != 0 ? null : num2, (i3 & 16384) != 0 ? null : num3, (32768 & i3) != 0 ? null : num4, (65536 & i3) != 0 ? null : nVar, (i3 & 131072) != 0 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : textColor);
    }

    public static g a(g gVar, in.swiggy.android.widget.cart.crouton.compose.p pVar, int i2, AddItemButtonV2Variant addItemButtonV2Variant, int i3) {
        w wVar = gVar.f43953a;
        Function0 function0 = (i3 & 2) != 0 ? gVar.b : pVar;
        Function0 function1 = gVar.f43954c;
        Function0 function2 = function0;
        Function0 function3 = gVar.f43955d;
        String str = (i3 & 16) != 0 ? gVar.f43956e : null;
        int i4 = (i3 & 32) != 0 ? gVar.f43957f : i2;
        Integer num = (i3 & 64) != 0 ? gVar.f43958g : null;
        String str2 = str;
        int i5 = i4;
        ItemEmphasis itemEmphasis = gVar.f43959h;
        gVar.getClass();
        a aVar = gVar.f43960i;
        AddItemButtonV2Variant addItemButtonV2Variant2 = (i3 & 1024) != 0 ? gVar.f43961j : addItemButtonV2Variant;
        ThemeType themeType = gVar.f43962k;
        String str3 = gVar.f43963l;
        Integer num2 = gVar.f43964m;
        Integer num3 = gVar.n;
        Integer num4 = gVar.o;
        AddItemButtonV2Variant addItemButtonV2Variant3 = addItemButtonV2Variant2;
        n nVar = gVar.p;
        TextColor textColor = gVar.q;
        gVar.getClass();
        wVar.getClass();
        function2.getClass();
        function1.getClass();
        itemEmphasis.getClass();
        themeType.getClass();
        textColor.getClass();
        return new g(wVar, function2, function1, function3, str2, i5, num, itemEmphasis, aVar, addItemButtonV2Variant3, themeType, str3, num2, num3, num4, nVar, textColor);
    }

    public final w b() {
        return this.f43953a;
    }

    public final String c() {
        return this.f43963l;
    }

    public final Integer d() {
        return this.f43964m;
    }

    public final Integer e() {
        return this.n;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f43953a, gVar.f43953a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f43954c, gVar.f43954c) && Intrinsics.e(this.f43955d, gVar.f43955d) && Intrinsics.e(this.f43956e, gVar.f43956e) && this.f43957f == gVar.f43957f && Intrinsics.e(this.f43958g, gVar.f43958g) && this.f43959h == gVar.f43959h && Intrinsics.e(this.f43960i, gVar.f43960i) && this.f43961j == gVar.f43961j && this.f43962k == gVar.f43962k && Intrinsics.e(this.f43963l, gVar.f43963l) && Intrinsics.e(this.f43964m, gVar.f43964m) && Intrinsics.e(this.n, gVar.n) && Intrinsics.e(this.o, gVar.o) && Intrinsics.e(this.p, gVar.p) && this.q == gVar.q;
    }

    public final String f() {
        return this.f43956e;
    }

    public final int g() {
        return this.f43957f;
    }

    public final Function0 h() {
        return this.f43955d;
    }

    public final int hashCode() {
        int iE = androidx.activity.a.e(this.f43954c, androidx.activity.a.e(this.b, this.f43953a.hashCode() * 31, 31), 31);
        Function0 function0 = this.f43955d;
        int iHashCode = (iE + (function0 == null ? 0 : function0.hashCode())) * 31;
        String str = this.f43956e;
        int iB = androidx.camera.camera2.internal.l.b(this.f43957f, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        Integer num = this.f43958g;
        int iC = defpackage.w.c((this.f43959h.hashCode() + ((iB + (num == null ? 0 : num.hashCode())) * 31)) * 31, 31, false);
        a aVar = this.f43960i;
        int iHashCode2 = (iC + (aVar == null ? 0 : aVar.hashCode())) * 31;
        AddItemButtonV2Variant addItemButtonV2Variant = this.f43961j;
        int iHashCode3 = (this.f43962k.hashCode() + ((iHashCode2 + (addItemButtonV2Variant == null ? 0 : addItemButtonV2Variant.hashCode())) * 31)) * 31;
        String str2 = this.f43963l;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.f43964m;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.n;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.o;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        n nVar = this.p;
        return this.q.hashCode() + ((iHashCode7 + (nVar != null ? nVar.hashCode() : 0)) * 31);
    }

    public final Function0 i() {
        return this.f43954c;
    }

    public final Function0 j() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AddItemButtonDataModelV2(addButtonSize=");
        sb.append(this.f43953a);
        sb.append(", onIncrementClick=");
        sb.append(this.b);
        sb.append(", onDecrementClick=");
        x0.C(sb, this.f43954c, ", onCartClick=", this.f43955d, ", helperText=");
        androidx.compose.ui.unit.a.y(sb, this.f43956e, ", initialValue=", this.f43957f, ", totalOptions=");
        sb.append(this.f43958g);
        sb.append(", emphasis=");
        sb.append(this.f43959h);
        sb.append(", isQuantityChangeDisabled=false, lottieData=");
        sb.append(this.f43960i);
        sb.append(", buttonVariant=");
        sb.append(this.f43961j);
        sb.append(", buttonTheme=");
        sb.append(this.f43962k);
        sb.append(", defaultText=");
        sb.append(this.f43963l);
        sb.append(", endIcon=");
        a1.A(sb, this.f43964m, ", endIconPadding=", this.n, ", buttonIcon=");
        sb.append(this.o);
        sb.append(", claimableConfig=");
        sb.append(this.p);
        sb.append(", helperTextColor=");
        return o6.p(sb, this.q, ")");
    }

    public g(w wVar, Function0 function0, Function0 function1, Function0 function2, String str, int i2, Integer num, ItemEmphasis itemEmphasis, a aVar, AddItemButtonV2Variant addItemButtonV2Variant, ThemeType themeType, String str2, Integer num2, Integer num3, Integer num4, n nVar, TextColor textColor) {
        wVar.getClass();
        function0.getClass();
        function1.getClass();
        itemEmphasis.getClass();
        themeType.getClass();
        textColor.getClass();
        this.f43953a = wVar;
        this.b = function0;
        this.f43954c = function1;
        this.f43955d = function2;
        this.f43956e = str;
        this.f43957f = i2;
        this.f43958g = num;
        this.f43959h = itemEmphasis;
        this.f43960i = aVar;
        this.f43961j = addItemButtonV2Variant;
        this.f43962k = themeType;
        this.f43963l = str2;
        this.f43964m = num2;
        this.n = num3;
        this.o = num4;
        this.p = nVar;
        this.q = textColor;
    }
}
