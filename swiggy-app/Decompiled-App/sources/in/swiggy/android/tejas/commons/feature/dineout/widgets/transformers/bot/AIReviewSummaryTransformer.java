package in.swiggy.android.tejas.commons.feature.dineout.widgets.transformers.bot;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.MediaCard;
import com.swiggy.gandalf.widgets.v2.ReviewSummary;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.bot.AIReviewSummaryData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.bot.AIReviewSummaryEntity;
import in.swiggy.android.tejas.commons.gradient.b;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorData;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001Ba\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/transformers/bot/AIReviewSummaryTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/ReviewSummary;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/bot/AIReviewSummaryEntity;", "Lcom/swiggy/gandalf/widgets/v2/MediaCard;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardEntity;", "mediaCardEntityTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Lin/swiggy/android/tejas/commons/gradient/b;", "linearGradientTransformer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "itemStyleTransformer", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/ScrollAnchorTransformer;", "scrollAnchorTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/ScrollAnchorTransformer;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/ReviewSummary;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/bot/AIReviewSummaryEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/ScrollAnchorTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AIReviewSummaryTransformer implements c {

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c itemStyleTransformer;

    @NotNull
    private final c linearGradientTransformer;

    @NotNull
    private final c mediaCardEntityTransformer;

    @NotNull
    private final ScrollAnchorTransformer scrollAnchorTransformer;

    public AIReviewSummaryTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4, @NotNull ScrollAnchorTransformer scrollAnchorTransformer) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        scrollAnchorTransformer.getClass();
        this.mediaCardEntityTransformer = cVar;
        this.ctaTransformer = cVar2;
        this.linearGradientTransformer = cVar3;
        this.itemStyleTransformer = cVar4;
        this.scrollAnchorTransformer = scrollAnchorTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public AIReviewSummaryEntity transform(@NotNull ReviewSummary t) {
        t.getClass();
        if (Intrinsics.e(t, new ReviewSummary(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null))) {
            return null;
        }
        ScrollAnchorTransformer scrollAnchorTransformer = this.scrollAnchorTransformer;
        ScrollAnchor scroll_anchor = t.getScroll_anchor();
        if (scroll_anchor == null) {
            scroll_anchor = new ScrollAnchor(null, null, false, 0, null, null, 63, null);
        }
        ScrollAnchorData scrollAnchorDataTransform = scrollAnchorTransformer.transform(scroll_anchor);
        String title = t.getTitle();
        String title_logo = t.getTitle_logo();
        String rating_image_id = t.getRating_image_id();
        String summary = t.getSummary();
        c cVar = this.mediaCardEntityTransformer;
        MediaCard media_card = t.getMedia_card();
        if (media_card == null) {
            media_card = new MediaCard(null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, 32767, null);
        }
        MediaCardEntity mediaCardEntity = (MediaCardEntity) cVar.transform(media_card);
        c cVar2 = this.itemStyleTransformer;
        ImageInfoLayoutCard.ItemStyle item_style = t.getItem_style();
        if (item_style == null) {
            item_style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
        }
        ItemStyle itemStyle = (ItemStyle) cVar2.transform(item_style);
        c cVar3 = this.ctaTransformer;
        Cta cta = t.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar3.transform(cta);
        c cVar4 = this.linearGradientTransformer;
        LinearGradient background_gradient = t.getBackground_gradient();
        if (background_gradient == null) {
            background_gradient = new LinearGradient(null, null, null, null, 15, null);
        }
        b bVar = (b) cVar4.transform(background_gradient);
        c cVar5 = this.linearGradientTransformer;
        LinearGradient cta_gradient = t.getCta_gradient();
        if (cta_gradient == null) {
            cta_gradient = new LinearGradient(null, null, null, null, 15, null);
        }
        return new AIReviewSummaryEntity(new AIReviewSummaryData(title, title_logo, rating_image_id, summary, mediaCardEntity, itemStyle, cta2, bVar, (b) cVar5.transform(cta_gradient), CollectionsKt.E0(t.getTitle_logos())), scrollAnchorDataTransform.getScrollAnchorId());
    }
}
