package in.swiggy.android.databinding;

import androidx.databinding.ObservableField;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class l2 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41373a;
    public in.swiggy.android.menupage.widgetviewmodel.c b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String ctaSubTextColor;
        String ctaTextColor;
        String ctaSubTextColor2;
        String ctaTextColor2;
        String str = "violet1";
        switch (this.f41373a) {
            case 0:
                in.swiggy.android.menupage.widgetviewmodel.c cVar = this.b;
                ObservableField observableField = cVar.n;
                ObservableField observableField2 = cVar.f56999k;
                CTA secondaryCta = cVar.f56990a.a().a().getSecondaryCta();
                if (secondaryCta != null) {
                    String text = secondaryCta.getText();
                    if (text == null) {
                        text = "";
                    }
                    observableField2.f(text);
                    ObservableField observableField3 = cVar.f57000l;
                    CtaMetaInfo meta = secondaryCta.getMeta();
                    if (meta != null && (ctaTextColor = meta.getCtaTextColor()) != null) {
                        str = ctaTextColor;
                    }
                    observableField3.f(in.swiggy.android.dlsutils.e.c(str, "text_color_high_emphasis"));
                    String subText = secondaryCta.getSubText();
                    observableField.f(subText != null ? subText : "");
                    ObservableField observableField4 = cVar.o;
                    CtaMetaInfo meta2 = secondaryCta.getMeta();
                    if (meta2 == null || (ctaSubTextColor = meta2.getCtaSubTextColor()) == null) {
                        ctaSubTextColor = "text_color_high_emphasis";
                    }
                    observableField4.f(in.swiggy.android.dlsutils.e.c(ctaSubTextColor, "text_color_high_emphasis"));
                    ObservableField observableField5 = cVar.A;
                    Boolean bool = Boolean.FALSE;
                    observableField5.f(bool);
                    cVar.B.f(bool);
                    cVar.D.f(observableField2.b + " " + observableField.b);
                }
                cVar.F0("click-usefull");
                break;
            default:
                in.swiggy.android.menupage.widgetviewmodel.c cVar2 = this.b;
                ObservableField observableField6 = cVar2.n;
                ObservableField observableField7 = cVar2.f56999k;
                CTA primaryCta = cVar2.f56990a.a().a().getPrimaryCta();
                if (primaryCta != null) {
                    in.swiggy.android.listingkit.handlers.c cVar3 = cVar2.f56996h;
                    if (cVar3 != null) {
                        cVar3.I2(new in.swiggy.android.menupage.widgetviewmodel.a(primaryCta.getLink()), cVar2);
                    }
                    String text2 = primaryCta.getText();
                    if (text2 == null) {
                        text2 = "";
                    }
                    observableField7.f(text2);
                    ObservableField observableField8 = cVar2.f57000l;
                    CtaMetaInfo meta3 = primaryCta.getMeta();
                    if (meta3 != null && (ctaTextColor2 = meta3.getCtaTextColor()) != null) {
                        str = ctaTextColor2;
                    }
                    observableField8.f(in.swiggy.android.dlsutils.e.c(str, "text_color_high_emphasis"));
                    String subText2 = primaryCta.getSubText();
                    observableField6.f(subText2 != null ? subText2 : "");
                    ObservableField observableField9 = cVar2.o;
                    CtaMetaInfo meta4 = primaryCta.getMeta();
                    if (meta4 == null || (ctaSubTextColor2 = meta4.getCtaSubTextColor()) == null) {
                        ctaSubTextColor2 = "text_color_high_emphasis";
                    }
                    observableField9.f(in.swiggy.android.dlsutils.e.c(ctaSubTextColor2, "text_color_high_emphasis"));
                    ObservableField observableField10 = cVar2.A;
                    Boolean bool2 = Boolean.FALSE;
                    observableField10.f(bool2);
                    cVar2.B.f(bool2);
                    cVar2.D.f(observableField7.b + " " + observableField6.b);
                }
                cVar2.F0("click-not-useful");
                break;
        }
        return null;
    }
}
