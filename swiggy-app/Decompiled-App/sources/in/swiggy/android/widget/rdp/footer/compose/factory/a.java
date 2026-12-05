package in.swiggy.android.widget.rdp.footer.compose.factory;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListData;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.model.ToolTipInfoEntity;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.u1;
import in.swiggy.android.widget.rdp.footer.compose.kit.c;
import in.swiggy.dls.common_component_kit.model.k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76682a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b2 f76684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f76685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f76686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CTA f76687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CTA f76688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e0 f76689i;

    public a(String str, CtaListData ctaListData, String str2, String str3, in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var, in.swiggy.android.repositories.interfaces.a aVar2, k kVar) {
        ThemeColorMode themeColorMode = ThemeColorMode.Light;
        str3.getClass();
        aVar.getClass();
        b2Var.getClass();
        aVar2.getClass();
        themeColorMode.getClass();
        this.f76682a = str2;
        this.b = str3;
        this.f76683c = aVar;
        this.f76684d = b2Var;
        this.f76685e = aVar2;
        CTA cta = (CTA) CollectionsKt.W(0, ctaListData.getCta());
        this.f76687g = cta;
        CTA cta2 = (CTA) CollectionsKt.W(1, ctaListData.getCta());
        this.f76688h = cta2;
        this.f76689i = i.d(i.a(new c(str, cta != null ? h(cta) : null, cta2 != null ? h(cta2) : null, kVar, themeColorMode)));
    }

    public static in.swiggy.android.widget.rdp.footer.compose.kit.a h(CTA cta) {
        CtaMetaInfo meta = cta.getMeta();
        String lottieUrl = meta != null ? meta.getLottieUrl() : null;
        String str = lottieUrl == null ? "" : lottieUrl;
        String text = cta.getText();
        String str2 = text == null ? "" : text;
        String subText = cta.getSubText();
        String strikethroughText = cta.getStrikethroughText();
        String type = cta.getType();
        boolean z = !Intrinsics.e(cta.getType(), "disabled");
        CtaMetaInfo meta2 = cta.getMeta();
        String ctaImage = meta2 != null ? meta2.getCtaImage() : null;
        String str3 = ctaImage == null ? "" : ctaImage;
        boolean z2 = !StringsKt.T(str);
        String link = cta.getLink();
        ToolTipInfoEntity tooltip = cta.getTooltip();
        return new in.swiggy.android.widget.rdp.footer.compose.kit.a(str2, subText, strikethroughText, type, z, str3, str, z2, link, tooltip != null ? tooltip.getText() : null);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f76689i;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        String text;
        bVar.getClass();
        if (bVar instanceof in.swiggy.android.widget.rdp.footer.compose.kit.b) {
            CTA cta = ((in.swiggy.android.widget.rdp.footer.compose.kit.b) bVar).f76702a == 0 ? this.f76687g : this.f76688h;
            g(cta, false);
            String link = cta != null ? cta.getLink() : null;
            boolean zT = ((f) this.f76685e).T();
            b2 b2Var = this.f76684d;
            if (!zT) {
                b2Var.f69854a.a(new h1("login", null, null, null, null, null, null, null, 254));
                return;
            }
            if (!Intrinsics.e(cta != null ? cta.getType() : null, "disabled")) {
                if (link == null || link.length() == 0) {
                    return;
                }
                b2Var.f69854a.a(new h1("deeplink", link, null, null, null, null, null, null, 252));
                return;
            }
            ToolTipInfoEntity tooltip = cta.getTooltip();
            if (tooltip == null || (text = tooltip.getText()) == null) {
                return;
            }
            String str = StringsKt.T(text) ? null : text;
            if (str != null) {
                b2Var.f69854a.a(new u1(str));
            }
        }
    }

    public final void g(CTA cta, boolean z) {
        in.swiggy.android.analytics.gtm.c cVarF;
        CtaMetaInfo meta;
        String lottieUrl = null;
        String link = cta != null ? cta.getLink() : null;
        if (link == null) {
            link = "";
        }
        boolean zX = x.x(link, "swiggydiners://buydeal", false);
        String str = this.f76682a;
        if (zX) {
            if (cta != null && (meta = cta.getMeta()) != null) {
                lottieUrl = meta.getLottieUrl();
            }
            cVarF = this.f76683c.f(9999, this.b, "book_a_table", "book_a_table".concat(z ? "_view" : "_click"), l.q("{ \"restaurantId\": \"", str, "\", \"dealCategory\": \"", (lottieUrl == null || lottieUrl.length() == 0) ? "reservation" : "peakTimeAccess", "\" }"));
            cVarF.getClass();
        } else {
            if (!x.x(link, "swiggydiners://pay", false)) {
                return;
            }
            cVarF = this.f76683c.f(9999, this.b, "pay_bill_btn", "pay_bill".concat(z ? "_view" : "_click"), w.D("{ \"restaurantId\": \"", str, "\" }"));
            cVarF.getClass();
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f76683c;
        if (z) {
            aVar.a(cVarF);
        } else {
            aVar.d(cVarF);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        if (this.f76686f) {
            return;
        }
        this.f76686f = true;
        g(this.f76687g, true);
        g(this.f76688h, true);
    }
}
