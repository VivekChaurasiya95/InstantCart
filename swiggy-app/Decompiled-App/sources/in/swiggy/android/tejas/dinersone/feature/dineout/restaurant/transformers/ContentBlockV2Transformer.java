package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ExtendedContentBlock;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TooltipV2;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ContentBlockV2;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/ContentBlockV2Transformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/ExtendedContentBlock;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ContentBlockV2;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/commons/listing/cta/transformer/CtaTransformer;", "ctaTransformer", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;", "mediaTransformer", "Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;", "tooltipV2", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/commons/listing/cta/transformer/CtaTransformer;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/ExtendedContentBlock;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ContentBlockV2;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/commons/listing/cta/transformer/CtaTransformer;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ContentBlockV2Transformer implements c {

    @NotNull
    private final CtaTransformer ctaTransformer;

    @NotNull
    private final MediaTransformer mediaTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    @NotNull
    private final c tooltipV2;

    public ContentBlockV2Transformer(@NotNull g gVar, @NotNull CtaTransformer ctaTransformer, @NotNull MediaTransformer mediaTransformer, @NotNull c cVar) {
        gVar.getClass();
        ctaTransformer.getClass();
        mediaTransformer.getClass();
        cVar.getClass();
        this.textInfoV2Transformer = gVar;
        this.ctaTransformer = ctaTransformer;
        this.mediaTransformer = mediaTransformer;
        this.tooltipV2 = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public ContentBlockV2 transform(@NotNull ExtendedContentBlock t) {
        TextInfo textInfo;
        TextInfo textInfo2;
        Media media;
        Media media2;
        TooltipV2 tooltipV2;
        t.getClass();
        if (Intrinsics.e(t, new ExtendedContentBlock(null, null, null, null, null, 31, null))) {
            return null;
        }
        com.swiggy.gandalf.widgets.v2.ContentBlockV2 content_block = t.getContent_block();
        List<TextInfo> text_info_list = t.getText_info_list();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = text_info_list.iterator();
        while (it.hasNext()) {
            TextInfoV2 textInfoV2Transform = this.textInfoV2Transformer.transform((TextInfo) it.next());
            if (textInfoV2Transform != null) {
                arrayList.add(textInfoV2Transform);
            }
        }
        g gVar = this.textInfoV2Transformer;
        if (content_block == null || (textInfo = content_block.getText()) == null) {
            textInfo = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform2 = gVar.transform(textInfo);
        g gVar2 = this.textInfoV2Transformer;
        if (content_block == null || (textInfo2 = content_block.getSubtext()) == null) {
            textInfo2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform3 = gVar2.transform(textInfo2);
        CtaTransformer ctaTransformer = this.ctaTransformer;
        Cta cta = t.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA ctaTransform = ctaTransformer.transform(cta);
        MediaTransformer mediaTransformer = this.mediaTransformer;
        if (content_block == null || (media = content_block.getIcon()) == null) {
            media = new Media(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media mediaTransform = mediaTransformer.transform(media);
        MediaTransformer mediaTransformer2 = this.mediaTransformer;
        if (content_block == null || (media2 = content_block.getSubtext_icon()) == null) {
            media2 = new Media(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media mediaTransform2 = mediaTransformer2.transform(media2);
        Boolean boolValueOf = content_block != null ? Boolean.valueOf(content_block.getText_icon_separator()) : null;
        c cVar = this.tooltipV2;
        if (content_block == null || (tooltipV2 = content_block.getTooltip()) == null) {
            tooltipV2 = new TooltipV2(null, null, null, null, null, null, null, null, 255, null);
        }
        DynamicTooltipV2Entity dynamicTooltipV2Entity = (DynamicTooltipV2Entity) cVar.transform(tooltipV2);
        List<com.swiggy.gandalf.widgets.v2.ContentBlockV2> content_block_list = t.getContent_block_list();
        ArrayList arrayList2 = new ArrayList();
        for (com.swiggy.gandalf.widgets.v2.ContentBlockV2 contentBlockV2 : content_block_list) {
            com.swiggy.gandalf.widgets.v2.ContentBlockV2 contentBlockV3 = !Intrinsics.e(contentBlockV2, new com.swiggy.gandalf.widgets.v2.ContentBlockV2(null, null, null, null, null, null, null, false, null, null, 1023, null)) ? contentBlockV2 : null;
            ContentBlockV2 contentBlockV2Transform = contentBlockV3 != null ? transform(new ExtendedContentBlock(contentBlockV3, null, null, null, null, 30, null)) : null;
            if (contentBlockV2Transform != null) {
                arrayList2.add(contentBlockV2Transform);
            }
        }
        return new ContentBlockV2(textInfoV2Transform2, textInfoV2Transform3, mediaTransform, null, null, arrayList, ctaTransform, mediaTransform2, boolValueOf, dynamicTooltipV2Entity, !arrayList2.isEmpty() ? arrayList2 : null, 24, null);
    }
}
