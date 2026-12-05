package in.swiggy.android.feature.search.clearfilter;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import androidx.compose.ui.text.android.style.l;
import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.Cta;
import defpackage.w;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dls.span.e;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.removefilter.model.b;
import in.swiggy.android.tejas.feature.listing.removefilter.model.c;
import in.swiggy.android.tejas.feature.listing.removefilter.model.d;
import in.swiggy.android.tejas.feature.listing.removefilter.model.h;
import in.swiggy.android.tejas.feature.listing.removefilter.model.i;
import java.net.URLEncoder;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.searchresults.removefilter.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f50185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AnalyticsData f50186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public e f50187m;
    public String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(i iVar, AnalyticsData analyticsData) {
        super(iVar, analyticsData);
        iVar.getClass();
        this.f50185k = iVar;
        this.f50186l = analyticsData;
        this.n = "";
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        i iVar = this.f64097a;
        for (h hVar : iVar.a().d()) {
            int i2 = g.font_18sp;
            int length = spannableStringBuilder.length();
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                spannableStringBuilder.setSpan(new l(a().a(Font.Regular), 2), length, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(b().a(f.blackGrape90)), length, spannableStringBuilder.length(), 18);
            } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                spannableStringBuilder.setSpan(new l(a().a(Font.Bold), 2), length, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(b().a(f.blackGrape90)), length, spannableStringBuilder.length(), 18);
            } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.f) {
                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.f) hVar).a());
                spannableStringBuilder.setSpan(new l(a().a(Font.Bold), 2), length, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(b().a(f.dark_peach)), length, spannableStringBuilder.length(), 18);
            } else if (hVar instanceof b) {
                spannableStringBuilder.append((CharSequence) ((b) hVar).a());
                spannableStringBuilder.setSpan(new l(a().a(Font.Regular), 2), length, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(b().a(f.charcoalGrey80)), length, spannableStringBuilder.length(), 18);
            } else if (!(hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.g) && !(hVar instanceof c) && !(hVar instanceof d)) {
                p.j();
                return;
            }
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(b().n(i2)), length, spannableStringBuilder.length(), 18);
        }
        this.f64102g = spannableStringBuilder;
        Cta ctaB = iVar.a().b();
        if (ctaB != null) {
            this.f64104i = ctaB.getLink();
            String text = ctaB.getText();
            Locale locale = Locale.getDefault();
            locale.getClass();
            String upperCase = text.toUpperCase(locale);
            upperCase.getClass();
            this.f64103h.f(upperCase);
        }
        e eVar = new e();
        i iVar2 = this.f50185k;
        for (h hVar2 : iVar2.a().d()) {
            if (hVar2 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar2).a());
                eVar.g(TextStyle.BODY2_REGULAR);
                eVar.b(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            } else if (hVar2 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar2).a());
                eVar.g(TextStyle.BODY2_BOLD);
                eVar.b(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            }
        }
        this.f50187m = eVar;
        Cta ctaB2 = iVar2.a().b();
        if (ctaB2 != null) {
            this.n = ctaB2.getText();
        }
    }

    @Override // in.swiggy.android.searchresults.removefilter.a, in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f50186l;
    }

    @Override // in.swiggy.android.searchresults.removefilter.a, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        String link;
        this.f64105j.invoke();
        Cta ctaB = this.f50185k.a().b();
        if (ctaB == null || (link = ctaB.getLink()) == null) {
            link = "";
        }
        String strK = w.k("swiggy://search?query=", URLEncoder.encode(link));
        k kVar = this.f64101f;
        if (kVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        k.v(kVar, "deeplink", strK, null, 4);
        super.onClick();
    }
}
