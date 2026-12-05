package in.swiggy.android.searchsuggestion;

import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class m0 implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThemeType f64198a;
    public in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f64199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f64200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f64201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f64202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SearchEntryPoint f64203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f64204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f64205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f64206j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.search.suggestionstooltip.model.a f64207k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.dls.span.e f64208l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f64209m;

    public m0(in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b bVar, ThemeType themeType) {
        bVar.getClass();
        themeType.getClass();
        this.f64198a = themeType;
        this.f64201e = "";
        this.f64202f = "";
        this.f64203g = SearchEntryPoint.FOOD;
        this.f64204h = new ObservableField("");
        this.f64205i = new ObservableInt(0);
        this.f64206j = new ObservableInt(0);
        this.f64207k = bVar.a();
        this.f64208l = new in.swiggy.android.dls.span.e("");
        this.f64209m = new ObservableField();
    }

    public final String a() {
        String str = this.f64202f;
        String str2 = this.f64201e;
        String strName = this.f64203g.name();
        String str3 = (String) this.f64204h.b;
        if (str3 == null) {
            str3 = "";
        }
        return in.swiggy.android.dish.dishviewmodels.h0.q(new in.swiggy.android.searchsuggestion.commons.e(str, str2, null, strName, null, str3, null, null, null, null, 960));
    }

    public final in.swiggy.android.mvvm.services.k b() {
        in.swiggy.android.mvvm.services.k kVar = this.b;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        CtaMetaInfo meta;
        CtaMetaInfo meta2;
        this.f64209m.f(Integer.valueOf(b().a(in.swiggy.android.menu.header.s.w(this.f64198a) ? in.swiggy.dls.componentkit.d.dls_ck_dark_button_background_tertiary_low : in.swiggy.android.dls.g.slate05)));
        in.swiggy.android.tejas.utils.g gVar = in.swiggy.android.tejas.utils.g.INSTANCE;
        in.swiggy.android.tejas.feature.search.suggestionstooltip.model.a aVar = this.f64207k;
        ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayListC = in.swiggy.android.tejas.utils.g.c(gVar, aVar.b(), "{{", "}}");
        this.f64208l = new in.swiggy.android.dls.span.e("");
        for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar : arrayListC) {
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                this.f64208l.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a());
                this.f64208l.g(TextStyle.BODY2_REGULAR);
                in.swiggy.android.dls.span.e eVar = this.f64208l;
                String strF = in.swiggy.android.commons.utils.p.f(aVar.c());
                eVar.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF != null ? strF : "text_color_high_emphasis", "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
            } else if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                this.f64208l.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar).a());
                this.f64208l.g(TextStyle.BODY2_BOLD);
                in.swiggy.android.dls.span.e eVar2 = this.f64208l;
                String strF2 = in.swiggy.android.commons.utils.p.f(aVar.c());
                eVar2.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF2 != null ? strF2 : "text_color_high_emphasis", "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
            }
        }
        StringBuilder sb = new StringBuilder("  ");
        CTA ctaA = aVar.a();
        sb.append(ctaA != null ? ctaA.getText() : null);
        sb.append(" ");
        this.f64208l.i(sb.toString());
        this.f64208l.g(TextStyle.BODY2_MEDIUM);
        in.swiggy.android.dls.span.e eVar3 = this.f64208l;
        CTA ctaA2 = aVar.a();
        String strF3 = in.swiggy.android.commons.utils.p.f((ctaA2 == null || (meta2 = ctaA2.getMeta()) == null) ? null : meta2.getCtaTextColor());
        if (strF3 == null) {
            strF3 = "text_color_button_secondary";
        }
        int iF = in.swiggy.android.dlsutils.e.f(strF3, "button_background_primary");
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        eVar3.b(in.swiggy.android.dlsutils.e.g(iF, textColor));
        Drawable drawableF = b().f(i.right_chevron_orange);
        drawableF.setBounds(0, 0, b().n(in.swiggy.android.commonsui.ui.g.dimen_6dp), b().n(in.swiggy.android.commonsui.ui.g.dimen_10dp));
        in.swiggy.android.commonsui.ui.view.f fVar = new in.swiggy.android.commonsui.ui.view.f(drawableF, 1);
        this.f64208l.i(" ");
        in.swiggy.android.dls.span.e eVar4 = this.f64208l;
        CTA ctaA3 = aVar.a();
        String strF4 = in.swiggy.android.commons.utils.p.f((ctaA3 == null || (meta = ctaA3.getMeta()) == null) ? null : meta.getCtaTextColor());
        com.payu.otpparser.d.O(eVar4, fVar, in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF4 != null ? strF4 : "text_color_button_secondary", "button_background_primary"), textColor), 4);
        int i2 = this.f64205i.b;
        this.f64206j.f(i2 == 0 ? b().n(in.swiggy.android.commonsui.ui.g.dimen_16dp) : i2 == 1 ? b().n(in.swiggy.android.commonsui.ui.g.dimen_98dp) : b().n(in.swiggy.android.commonsui.ui.g.dimen_184dp));
        String strA = a();
        int i3 = l0.f64197a[this.f64203g.ordinal()];
        String str = i3 != 1 ? i3 != 2 ? "presearch" : "DO-presearch" : "DO-Event-presearch";
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f64199c;
        if (aVar2 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVar2.f(9999, str, "impression-as-tooltip", aVar.b(), strA);
        in.swiggy.android.analytics.interfaces.a aVar3 = this.f64199c;
        if (aVar3 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        aVar3.a(cVarF);
    }
}
