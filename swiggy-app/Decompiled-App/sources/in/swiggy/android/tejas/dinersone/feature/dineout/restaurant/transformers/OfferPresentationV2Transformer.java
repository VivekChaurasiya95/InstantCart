package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.InfoStyle;
import com.swiggy.presentation.dinersone.v1.LogoCtx;
import com.swiggy.presentation.dinersone.v1.OfferPresentationV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferPresentationV2;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/OfferPresentationV2Transformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/OfferPresentationV2;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferPresentationV2;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "fontTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/OfferPresentationV2;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferPresentationV2;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferPresentationV2Transformer implements c {

    @NotNull
    private final c fontTransformer;

    public OfferPresentationV2Transformer(@NotNull c cVar) {
        cVar.getClass();
        this.fontTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public LocalOfferPresentationV2 transform(@NotNull OfferPresentationV2 t) {
        String title;
        FontName font_name;
        FontName font_name2;
        t.getClass();
        if (t.equals(new OfferPresentationV2(null, null, null, null, null, null, null, 127, null)) || (title = t.getTitle()) == null || title.length() == 0) {
            return null;
        }
        String title2 = t.getTitle();
        String subtitle = t.getSubtitle();
        String subtext = t.getSubtext();
        InfoStyle style = t.getStyle();
        String text_colour = style != null ? style.getText_colour() : null;
        InfoStyle style2 = t.getStyle();
        String bg_colour = style2 != null ? style2.getBg_colour() : null;
        c cVar = this.fontTransformer;
        InfoStyle style3 = t.getStyle();
        if (style3 == null || (font_name = style3.getFont_name()) == null) {
            font_name = FontName.FONT_NAME_INVALID.INSTANCE;
        }
        LabelFont labelFont = (LabelFont) cVar.transform(font_name);
        LogoCtx logoCtx = (LogoCtx) CollectionsKt.firstOrNull(t.getOffer_logos());
        String text = logoCtx != null ? logoCtx.getText() : null;
        LogoCtx logoCtx2 = (LogoCtx) CollectionsKt.firstOrNull(t.getOffer_logos());
        String text_color = logoCtx2 != null ? logoCtx2.getText_color() : null;
        LogoCtx logoCtx3 = (LogoCtx) CollectionsKt.firstOrNull(t.getOffer_logos());
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx logoCtx4 = new in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx(text, logoCtx3 != null ? logoCtx3.getLogo() : null, text_color, null, null, 24, null);
        InfoStyle subtext_style = t.getSubtext_style();
        String text_colour2 = subtext_style != null ? subtext_style.getText_colour() : null;
        c cVar2 = this.fontTransformer;
        InfoStyle subtext_style2 = t.getSubtext_style();
        if (subtext_style2 == null || (font_name2 = subtext_style2.getFont_name()) == null) {
            font_name2 = FontName.FONT_NAME_INVALID.INSTANCE;
        }
        LabelFont labelFont2 = (LabelFont) cVar2.transform(font_name2);
        InfoStyle subtext_style3 = t.getSubtext_style();
        return new LocalOfferPresentationV2(title2, subtitle, subtext, logoCtx4, text_colour, bg_colour, labelFont, new TextInfoV2(subtext_style3 != null ? subtext_style3.getIcon() : null, text_colour2, labelFont2, 24));
    }
}
