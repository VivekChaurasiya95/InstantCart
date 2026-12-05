package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.Label;
import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.container.transformers.ContainerAnimationTransformer;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.tejas.feature.listing.label.transformer.d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c containerAnimationTransformer;

    @NotNull
    private final CtaTransformer ctaTransformer;

    @NotNull
    private final c fontTransformer;

    @NotNull
    private final d labelTransformer;

    public a(d dVar, CtaTransformer ctaTransformer, ContainerAnimationTransformer containerAnimationTransformer, c cVar) {
        cVar.getClass();
        this.labelTransformer = dVar;
        this.ctaTransformer = ctaTransformer;
        this.containerAnimationTransformer = containerAnimationTransformer;
        this.fontTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final FooterEntity transform(Footer footer) {
        CTA ctaTransform;
        FontName text_font;
        Padding padding;
        Padding padding2;
        Padding padding3;
        Padding padding4;
        footer.getClass();
        if (Intrinsics.e(footer.getCta(), new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null)) || footer.getCta() == null) {
            ctaTransform = null;
        } else {
            CtaTransformer ctaTransformer = this.ctaTransformer;
            Cta cta = footer.getCta();
            if (cta == null) {
                cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            ctaTransform = ctaTransformer.transform(cta);
        }
        c cVar = this.containerAnimationTransformer;
        AnimationConfig animation_config = footer.getAnimation_config();
        if (animation_config == null) {
            animation_config = new AnimationConfig(null, 0, 0, null, 0, null, 63, null);
        }
        ContainerAnimation containerAnimation = (ContainerAnimation) cVar.transform(animation_config);
        Footer.FooterStyle footer_styling = footer.getFooter_styling();
        float bottom = b.DEFAULT_ASPECT_RATIO;
        float left = (footer_styling == null || (padding4 = footer_styling.getPadding()) == null) ? 0.0f : padding4.getLeft();
        Footer.FooterStyle footer_styling2 = footer.getFooter_styling();
        float top = (footer_styling2 == null || (padding3 = footer_styling2.getPadding()) == null) ? 0.0f : padding3.getTop();
        Footer.FooterStyle footer_styling3 = footer.getFooter_styling();
        float right = (footer_styling3 == null || (padding2 = footer_styling3.getPadding()) == null) ? 0.0f : padding2.getRight();
        Footer.FooterStyle footer_styling4 = footer.getFooter_styling();
        if (footer_styling4 != null && (padding = footer_styling4.getPadding()) != null) {
            bottom = padding.getBottom();
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Padding padding5 = new in.swiggy.android.tejas.commons.listing.grid.model.Padding(left, top, right, bottom);
        c cVar2 = this.fontTransformer;
        Footer.FooterStyle footer_styling5 = footer.getFooter_styling();
        if (footer_styling5 == null || (text_font = footer_styling5.getText_font()) == null) {
            text_font = FontName.FONT_NAME_INVALID.INSTANCE;
        }
        LabelFont labelFont = (LabelFont) cVar2.transform(text_font);
        AnyMessage label_wrapper = footer.getLabel_wrapper();
        Label label = label_wrapper != null ? (Label) label_wrapper.unpackOrNull(Label.ADAPTER) : null;
        if (label == null) {
            String text = footer.getText();
            Footer.FooterStyle footer_styling6 = footer.getFooter_styling();
            String text_color = footer_styling6 != null ? footer_styling6.getText_color() : null;
            String str = text_color == null ? "" : text_color;
            Footer.FooterStyle footer_styling7 = footer.getFooter_styling();
            return new FooterEntity(null, text, ctaTransform, padding5, str, containerAnimation, footer_styling7 != null ? footer_styling7.getBackground_color() : null, labelFont);
        }
        LabelEntity labelEntityTransform = this.labelTransformer.transform(label);
        if (StringsKt.T(labelEntityTransform.getData().getText()) || labelEntityTransform.getData().getCta() == null) {
            String text2 = footer.getText();
            Footer.FooterStyle footer_styling8 = footer.getFooter_styling();
            String text_color2 = footer_styling8 != null ? footer_styling8.getText_color() : null;
            String str2 = text_color2 == null ? "" : text_color2;
            Footer.FooterStyle footer_styling9 = footer.getFooter_styling();
            return new FooterEntity(null, text2, ctaTransform, padding5, str2, containerAnimation, footer_styling9 != null ? footer_styling9.getBackground_color() : null, labelFont);
        }
        String text3 = footer.getText();
        Footer.FooterStyle footer_styling10 = footer.getFooter_styling();
        String text_color3 = footer_styling10 != null ? footer_styling10.getText_color() : null;
        String str3 = text_color3 == null ? "" : text_color3;
        Footer.FooterStyle footer_styling11 = footer.getFooter_styling();
        return new FooterEntity(labelEntityTransform, text3, ctaTransform, padding5, str3, containerAnimation, footer_styling11 != null ? footer_styling11.getBackground_color() : null, labelFont);
    }
}
