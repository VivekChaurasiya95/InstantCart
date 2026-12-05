package in.swiggy.android.dash.orderdetails.refund;

import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dash.l;
import in.swiggy.android.mvvm.services.k;
import java.text.SimpleDateFormat;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements in.swiggy.android.dash.c {
    public static final SimpleDateFormat o = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.order.refund.b.a.C0121b f40868a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f40869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f40870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f40871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f40872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f40873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f40874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f40875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f40876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ColorDrawable f40877k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SpannableString f40878l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f40879m;
    public final boolean n;

    public g(in.swiggy.android.tejas.feature.order.refund.b.a.C0121b c0121b, boolean z, String str, String str2, k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, a aVar, in.swiggy.android.analytics.interfaces.a aVar2, String str3) {
        String strA;
        c0121b.getClass();
        str.getClass();
        kVar.getClass();
        dVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        str3.getClass();
        this.f40868a = c0121b;
        this.b = z;
        this.f40869c = kVar;
        this.f40870d = dVar;
        this.f40871e = aVar;
        this.f40872f = aVar2;
        this.f40873g = str3;
        this.f40874h = "active".equalsIgnoreCase(c0121b.getStatus());
        boolean zEqualsIgnoreCase = "active".equalsIgnoreCase(str2);
        String rrn = c0121b.getRrn();
        this.f40875i = !(rrn == null || StringsKt.T(rrn));
        String timeStamp = c0121b.getTimeStamp();
        String str4 = "";
        timeStamp = timeStamp == null ? "" : timeStamp;
        int length = timeStamp.length();
        SimpleDateFormat simpleDateFormat = o;
        if (length > 0) {
            strA = in.swiggy.android.tejas.utils.d.a("dd MMM, yyyy", Long.valueOf(simpleDateFormat.parse(timeStamp).getTime()));
            strA.getClass();
        } else {
            strA = "";
        }
        this.f40876j = strA;
        this.f40877k = new ColorDrawable(kVar.a(zEqualsIgnoreCase ? in.swiggy.android.dash.e.refund_timeline_active : in.swiggy.android.dash.e.refund_timeline_inactive));
        this.f40878l = a();
        try {
            str4 = kVar.getString(l.last_update) + in.swiggy.android.tejas.utils.d.a("hh:mm aa, dd MMM, yyyy", Long.valueOf(simpleDateFormat.parse(str).getTime()));
        } catch (Exception unused) {
        }
        this.f40879m = str4;
        this.n = this.f40878l.length() > 0;
    }

    public final SpannableString a() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        in.swiggy.android.tejas.feature.order.refund.b.a.C0121b c0121b = this.f40868a;
        String description = c0121b.getDescription();
        if (description == null) {
            description = "";
        }
        SpannableString spannableString = new SpannableString(description);
        int i2 = in.swiggy.android.commonsui.ui.f.blackGrape100_60;
        k kVar = this.f40869c;
        spannableString.setSpan(new ForegroundColorSpan(kVar.a(i2)), 0, spannableString.length(), 33);
        Font font = Font.Regular;
        in.swiggy.android.commonsui.view.fonts.d dVar = this.f40870d;
        spannableString.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(font)), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        String rrn = c0121b.getRrn();
        if (rrn != null && rrn.length() != 0) {
            SpannableString spannableString2 = new SpannableString(c0121b.getRrn());
            spannableString2.setSpan(new ForegroundColorSpan(kVar.a(in.swiggy.android.commonsui.ui.f.dark_peach)), 0, rrn.length(), 33);
            spannableString2.setSpan(new androidx.compose.ui.text.android.style.l(dVar.a(Font.SemiBold)), 0, rrn.length(), 33);
            spannableString2.setSpan(new f(this, rrn), 0, rrn.length(), 17);
            spannableStringBuilder.append((CharSequence) spannableString2);
        }
        return SpannableString.valueOf(spannableStringBuilder);
    }

    @Override // in.swiggy.android.dash.c, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
