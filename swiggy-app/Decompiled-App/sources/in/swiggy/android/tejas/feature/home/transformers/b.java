package in.swiggy.android.tejas.feature.home.transformers;

import androidx.work.impl.model.p;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.ContextTriggerType;
import com.swiggy.gandalf.widgets.v2.ContextTriggerWidget;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.TextBoxV2;
import in.swiggy.android.tejas.commons.feature.home.model.CTType;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final CtaTransformer ctaTransformer;

    public b(CtaTransformer ctaTransformer) {
        this.ctaTransformer = ctaTransformer;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0078  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ContextualTrigger transform(ContextTriggerWidget contextTriggerWidget) {
        String image_url;
        CTType cTType;
        TextBoxV2.TextStyle header_styling;
        TextBoxV2.TextStyle header_styling2;
        TextBoxV2.TextStyle header_styling3;
        contextTriggerWidget.getClass();
        String id = contextTriggerWidget.getId();
        TextBoxV2 title = contextTriggerWidget.getTitle();
        String text = title != null ? title.getText() : null;
        if (text == null) {
            text = "";
        }
        TextBoxV2 sub_title = contextTriggerWidget.getSub_title();
        String text2 = sub_title != null ? sub_title.getText() : null;
        if (text2 == null) {
            text2 = "";
        }
        TextBoxV2 collapsed_title = contextTriggerWidget.getCollapsed_title();
        String text3 = collapsed_title != null ? collapsed_title.getText() : null;
        if (text3 == null) {
            text3 = "";
        }
        int show_after_time = contextTriggerWidget.getShow_after_time();
        String str = text2;
        String str2 = text3;
        int hide_after_some_time = contextTriggerWidget.getHide_after_some_time();
        CtaTransformer ctaTransformer = this.ctaTransformer;
        Cta cta = contextTriggerWidget.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA ctaTransform = ctaTransformer.transform(cta);
        AnyMessage media = contextTriggerWidget.getMedia();
        if (media == null) {
            image_url = "";
        } else {
            ProtoAdapter<ContextTriggerWidget.ContextTriggerLottie> protoAdapter = ContextTriggerWidget.ContextTriggerLottie.ADAPTER;
            if (media.unpackOrNull(protoAdapter) != null) {
                image_url = ((ContextTriggerWidget.ContextTriggerLottie) media.unpack(protoAdapter)).getLottie_url();
            } else {
                AnyMessage media2 = contextTriggerWidget.getMedia();
                if ((media2 != null ? (ContextTriggerWidget.ContextTriggerImage) media2.unpackOrNull(ContextTriggerWidget.ContextTriggerImage.ADAPTER) : null) != null) {
                    image_url = ((ContextTriggerWidget.ContextTriggerImage) media.unpack(ContextTriggerWidget.ContextTriggerImage.ADAPTER)).getImage_url();
                } else {
                    image_url = "";
                }
            }
        }
        AnyMessage media3 = contextTriggerWidget.getMedia();
        boolean z = (media3 != null ? (ContextTriggerWidget.ContextTriggerLottie) media3.unpackOrNull(ContextTriggerWidget.ContextTriggerLottie.ADAPTER) : null) != null;
        String stroke_color = contextTriggerWidget.getStroke_color();
        String str3 = image_url;
        boolean z2 = z;
        String fill_color = contextTriggerWidget.getFill_color();
        String str4 = "";
        String cross_tint_color = contextTriggerWidget.getCross_tint_color();
        TextBoxV2 title2 = contextTriggerWidget.getTitle();
        String text_color = (title2 == null || (header_styling3 = title2.getHeader_styling()) == null) ? null : header_styling3.getText_color();
        if (text_color == null) {
            text_color = str4;
        }
        TextBoxV2 sub_title2 = contextTriggerWidget.getSub_title();
        String text_color2 = (sub_title2 == null || (header_styling2 = sub_title2.getHeader_styling()) == null) ? null : header_styling2.getText_color();
        if (text_color2 == null) {
            text_color2 = str4;
        }
        TextBoxV2 collapsed_title2 = contextTriggerWidget.getCollapsed_title();
        String text_color3 = (collapsed_title2 == null || (header_styling = collapsed_title2.getHeader_styling()) == null) ? null : header_styling.getText_color();
        if (text_color3 == null) {
            text_color3 = str4;
        }
        ImageInfoLayoutCard.Accessibility accessibility = contextTriggerWidget.getAccessibility();
        String alt_text = accessibility != null ? accessibility.getAlt_text() : null;
        String str5 = text;
        String str6 = alt_text == null ? str4 : alt_text;
        ImageInfoLayoutCard.Accessibility accessibility2 = contextTriggerWidget.getAccessibility();
        String alt_text_cta = accessibility2 != null ? accessibility2.getAlt_text_cta() : null;
        AccessibilityData accessibilityData = new AccessibilityData(str6, alt_text_cta != null ? alt_text_cta : "");
        int menu_visits = contextTriggerWidget.getMenu_visits();
        int searches = contextTriggerWidget.getSearches();
        ContextTriggerType type = contextTriggerWidget.getType();
        if (Intrinsics.e(type, ContextTriggerType.CONTEXT_TRIGGER_TYPE_INVALID.INSTANCE)) {
            cTType = CTType.Invalid;
        } else if (Intrinsics.e(type, ContextTriggerType.CONTEXT_TRIGGER_TYPE_MENU_VISITS.INSTANCE)) {
            cTType = CTType.MenuVisits;
        } else if (Intrinsics.e(type, ContextTriggerType.CONTEXT_TRIGGER_TYPE_SEARCHES.INSTANCE)) {
            cTType = CTType.Searches;
        } else if (Intrinsics.e(type, ContextTriggerType.CONTEXT_TRIGGER_TYPE_TIME_BASED.INSTANCE)) {
            cTType = CTType.TimeBased;
        } else {
            if (!(type instanceof ContextTriggerType.Unrecognized)) {
                p.j();
                return null;
            }
            cTType = CTType.Invalid;
        }
        return new ContextualTrigger(id, str5, str, str2, hide_after_some_time, show_after_time, ctaTransform, str3, z2, stroke_color, fill_color, cross_tint_color, text_color, text_color2, text_color3, accessibilityData, menu_visits, searches, cTType, contextTriggerWidget.getHide_cross_icon());
    }
}
