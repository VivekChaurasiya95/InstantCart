package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.InfoStyle;
import com.swiggy.presentation.food.v2.StackedWidgetLogoCtx;
import com.swiggy.presentation.food.v2.StackedWidgetOfferPresentationV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferPresentationV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/StackedWidgetOfferPresentationV2Transformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentationV2;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferPresentationV2;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "fontTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentationV2;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferPresentationV2;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetOfferPresentationV2Transformer implements c {

    @NotNull
    private final c fontTransformer;

    public StackedWidgetOfferPresentationV2Transformer(@NotNull c cVar) {
        cVar.getClass();
        this.fontTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public LocalOfferPresentationV2 transform(@NotNull StackedWidgetOfferPresentationV2 t) {
        FontName font_name;
        FontName font_name2;
        t.getClass();
        if (t.equals(new StackedWidgetOfferPresentationV2(null, null, null, null, null, null, null, 127, null)) || t.getTitle().length() == 0) {
            return null;
        }
        String title = t.getTitle();
        String subtitle = t.getSubtitle();
        String subtext = t.getSubtext();
        InfoStyle style = t.getStyle();
        String text_colour = style != null ? style.getText_colour() : null;
        String str = text_colour == null ? "" : text_colour;
        InfoStyle style2 = t.getStyle();
        String bg_colour = style2 != null ? style2.getBg_colour() : null;
        String str2 = bg_colour == null ? "" : bg_colour;
        c cVar = this.fontTransformer;
        InfoStyle style3 = t.getStyle();
        if (style3 == null || (font_name = style3.getFont_name()) == null) {
            font_name = FontName.FONT_NAME_INVALID.INSTANCE;
        }
        LabelFont labelFont = (LabelFont) cVar.transform(font_name);
        StackedWidgetLogoCtx stackedWidgetLogoCtx = (StackedWidgetLogoCtx) CollectionsKt.firstOrNull(t.getOffer_logos());
        String text = stackedWidgetLogoCtx != null ? stackedWidgetLogoCtx.getText() : null;
        StackedWidgetLogoCtx stackedWidgetLogoCtx2 = (StackedWidgetLogoCtx) CollectionsKt.firstOrNull(t.getOffer_logos());
        String logo = stackedWidgetLogoCtx2 != null ? stackedWidgetLogoCtx2.getLogo() : null;
        StackedWidgetLogoCtx stackedWidgetLogoCtx3 = (StackedWidgetLogoCtx) CollectionsKt.firstOrNull(t.getOffer_logos());
        LogoCtx logoCtx = new LogoCtx(text, logo, stackedWidgetLogoCtx3 != null ? stackedWidgetLogoCtx3.getText_color() : null, null, null, 24, null);
        InfoStyle subtext_style = t.getSubtext_style();
        String text_colour2 = subtext_style != null ? subtext_style.getText_colour() : null;
        String str3 = text_colour2 != null ? text_colour2 : "";
        c cVar2 = this.fontTransformer;
        InfoStyle subtext_style2 = t.getSubtext_style();
        if (subtext_style2 == null || (font_name2 = subtext_style2.getFont_name()) == null) {
            font_name2 = FontName.FONT_NAME_INVALID.INSTANCE;
        }
        LabelFont labelFont2 = (LabelFont) cVar2.transform(font_name2);
        InfoStyle subtext_style3 = t.getSubtext_style();
        return new LocalOfferPresentationV2(title, subtitle, subtext, logoCtx, str, str2, labelFont, new TextInfoV2(subtext_style3 != null ? subtext_style3.getIcon() : null, str3, labelFont2, 24));
    }
}
