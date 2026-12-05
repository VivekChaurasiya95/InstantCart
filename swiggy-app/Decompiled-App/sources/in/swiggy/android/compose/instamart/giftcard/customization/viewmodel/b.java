package in.swiggy.android.compose.instamart.giftcard.customization.viewmodel;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.compose.screen.host.CustomizeItemWidget;
import in.swiggy.android.compose.screen.host.RecipientType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CustomizeItemWidget f33346a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecipientType f33347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f33350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f33351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f33352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f33353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f33354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f33355k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f33356l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f33357m;
    public final String n;
    public final String o;
    public final boolean p;
    public final boolean q;
    public final String r;

    public b(CustomizeItemWidget customizeItemWidget, String str, RecipientType recipientType, String str2, String str3, String str4, boolean z, String str5, String str6, boolean z2, String str7, String str8, boolean z3, String str9, String str10, boolean z4, boolean z5, String str11) {
        customizeItemWidget.getClass();
        str2.getClass();
        this.f33346a = customizeItemWidget;
        this.b = str;
        this.f33347c = recipientType;
        this.f33348d = str2;
        this.f33349e = str3;
        this.f33350f = str4;
        this.f33351g = z;
        this.f33352h = str5;
        this.f33353i = str6;
        this.f33354j = z2;
        this.f33355k = str7;
        this.f33356l = str8;
        this.f33357m = z3;
        this.n = str9;
        this.o = str10;
        this.p = z4;
        this.q = z5;
        this.r = str11;
    }

    public static b a(b bVar, String str, RecipientType recipientType, String str2, String str3, boolean z, String str4, String str5, boolean z2, String str6, String str7, boolean z3, String str8, String str9, boolean z4, boolean z5, String str10, int i2) {
        CustomizeItemWidget customizeItemWidget = bVar.f33346a;
        String str11 = (i2 & 2) != 0 ? bVar.b : str;
        RecipientType recipientType2 = (i2 & 4) != 0 ? bVar.f33347c : recipientType;
        String str12 = bVar.f33348d;
        String str13 = (i2 & 16) != 0 ? bVar.f33349e : str2;
        String str14 = (i2 & 32) != 0 ? bVar.f33350f : str3;
        boolean z6 = (i2 & 64) != 0 ? bVar.f33351g : z;
        String str15 = (i2 & 128) != 0 ? bVar.f33352h : str4;
        String str16 = (i2 & 256) != 0 ? bVar.f33353i : str5;
        boolean z7 = (i2 & 512) != 0 ? bVar.f33354j : z2;
        String str17 = (i2 & 1024) != 0 ? bVar.f33355k : str6;
        String str18 = (i2 & Barcode.FORMAT_PDF417) != 0 ? bVar.f33356l : str7;
        boolean z8 = (i2 & 4096) != 0 ? bVar.f33357m : z3;
        String str19 = (i2 & 8192) != 0 ? bVar.n : str8;
        String str20 = (i2 & 16384) != 0 ? bVar.o : str9;
        boolean z9 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? bVar.p : z4;
        boolean z10 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? bVar.q : z5;
        String str21 = (i2 & 131072) != 0 ? bVar.r : str10;
        bVar.getClass();
        customizeItemWidget.getClass();
        str11.getClass();
        recipientType2.getClass();
        str12.getClass();
        str13.getClass();
        str15.getClass();
        str17.getClass();
        str19.getClass();
        return new b(customizeItemWidget, str11, recipientType2, str12, str13, str14, z6, str15, str16, z7, str17, str18, z8, str19, str20, z9, z10, str21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f33346a, bVar.f33346a) && this.b.equals(bVar.b) && this.f33347c == bVar.f33347c && Intrinsics.e(this.f33348d, bVar.f33348d) && this.f33349e.equals(bVar.f33349e) && Intrinsics.e(this.f33350f, bVar.f33350f) && this.f33351g == bVar.f33351g && this.f33352h.equals(bVar.f33352h) && Intrinsics.e(this.f33353i, bVar.f33353i) && this.f33354j == bVar.f33354j && this.f33355k.equals(bVar.f33355k) && Intrinsics.e(this.f33356l, bVar.f33356l) && this.f33357m == bVar.f33357m && this.n.equals(bVar.n) && Intrinsics.e(this.o, bVar.o) && this.p == bVar.p && this.q == bVar.q && Intrinsics.e(this.r, bVar.r);
    }

    public final int hashCode() {
        int iB = w.b(w.b((this.f33347c.hashCode() + w.b(this.f33346a.hashCode() * 31, 31, this.b)) * 31, 31, this.f33348d), 31, this.f33349e);
        String str = this.f33350f;
        int iB2 = w.b(w.c((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f33351g), 31, this.f33352h);
        String str2 = this.f33353i;
        int iB3 = w.b(w.c((iB2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f33354j), 31, this.f33355k);
        String str3 = this.f33356l;
        int iB4 = w.b(w.c((iB3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f33357m), 31, this.n);
        String str4 = this.o;
        int iC = w.c(w.c((iB4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.p), 31, this.q);
        String str5 = this.r;
        return iC + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Content(widget=");
        sb.append(this.f33346a);
        sb.append(", selectedThemeId=");
        sb.append(this.b);
        sb.append(", recipientType=");
        sb.append(this.f33347c);
        sb.append(", countryCode=");
        sb.append(this.f33348d);
        sb.append(", mobileNumber=");
        androidx.compose.ui.unit.a.z(sb, this.f33349e, ", mobileError=", this.f33350f, ", showMobileError=");
        androidx.compose.ui.unit.a.B(sb, this.f33351g, ", recipientName=", this.f33352h, ", recipientNameError=");
        androidx.compose.ui.unit.a.A(sb, this.f33353i, ", showRecipientNameError=", this.f33354j, ", senderName=");
        androidx.compose.ui.unit.a.z(sb, this.f33355k, ", senderNameError=", this.f33356l, ", showSenderNameError=");
        androidx.compose.ui.unit.a.B(sb, this.f33357m, ", messageText=", this.n, ", selectedMessageId=");
        androidx.compose.ui.unit.a.A(sb, this.o, ", messageFilledFromChip=", this.p, ", isSaving=");
        sb.append(this.q);
        sb.append(", saveError=");
        sb.append(this.r);
        sb.append(")");
        return sb.toString();
    }
}
