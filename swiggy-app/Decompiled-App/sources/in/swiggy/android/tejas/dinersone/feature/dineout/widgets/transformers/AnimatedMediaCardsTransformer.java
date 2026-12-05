package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.AnimatedMediaCards;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.MediaCardDetails;
import com.swiggy.gandalf.widgets.v2.Style;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.AnimatedMediaCardsSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.MediaCardDetailsDataModel;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIcon;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.f0;
import java.util.ArrayList;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u007f\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u0001\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00120\u0001\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001eR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\"\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00120\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001c¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/AnimatedMediaCardsTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/AnimatedMediaCards;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/AnimatedMediaCardsSection;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "textInfoTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;", "mediaTransformer", "Lin/swiggy/android/tejas/feature/listing/grid/transformer/v2/f0;", "overlayIconTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "containerAnimationTransformer", "Lcom/swiggy/gandalf/widgets/v2/Style;", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "styleTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;Lin/swiggy/android/tejas/feature/listing/grid/transformer/v2/f0;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/AnimatedMediaCards;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/AnimatedMediaCardsSection;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/transformers/MediaTransformer;", "Lin/swiggy/android/tejas/feature/listing/grid/transformer/v2/f0;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AnimatedMediaCardsTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c containerAnimationTransformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final MediaTransformer mediaTransformer;

    @NotNull
    private final f0 overlayIconTransformer;

    @NotNull
    private final c styleTransformer;

    @NotNull
    private final c textInfoTransformer;

    public AnimatedMediaCardsTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull MediaTransformer mediaTransformer, @NotNull f0 f0Var, @NotNull c cVar3, @NotNull c cVar4, @NotNull c cVar5) {
        cVar.getClass();
        cVar2.getClass();
        mediaTransformer.getClass();
        f0Var.getClass();
        cVar3.getClass();
        cVar4.getClass();
        cVar5.getClass();
        this.textInfoTransformer = cVar;
        this.ctaTransformer = cVar2;
        this.mediaTransformer = mediaTransformer;
        this.overlayIconTransformer = f0Var;
        this.analyticsTransformer = cVar3;
        this.containerAnimationTransformer = cVar4;
        this.styleTransformer = cVar5;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public AnimatedMediaCardsSection transform(@NotNull AnimatedMediaCards t) {
        Style style;
        FavouriteItemStyle favouriteItemStyle;
        t.getClass();
        if (t.getCards().isEmpty() || (style = t.getStyle()) == null || (favouriteItemStyle = (FavouriteItemStyle) this.styleTransformer.transform(style)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (AnyMessage anyMessage : t.getCards()) {
            ProtoAdapter<MediaCardDetails> protoAdapter = MediaCardDetails.ADAPTER;
            if (anyMessage.unpackOrNull(protoAdapter) != null) {
                MediaCardDetails mediaCardDetails = (MediaCardDetails) anyMessage.unpack(protoAdapter);
                TextInfo primary_info = mediaCardDetails.getPrimary_info();
                TextInfoV2 textInfoV2 = primary_info != null ? (TextInfoV2) this.textInfoTransformer.transform(primary_info) : null;
                TextInfo secondary_info = mediaCardDetails.getSecondary_info();
                TextInfoV2 textInfoV3 = secondary_info != null ? (TextInfoV2) this.textInfoTransformer.transform(secondary_info) : null;
                Media media = mediaCardDetails.getMedia();
                in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media mediaTransform = media != null ? this.mediaTransformer.transform(media) : null;
                Cta cta = mediaCardDetails.getCta();
                CTA cta2 = cta != null ? (CTA) this.ctaTransformer.transform(cta) : null;
                ImageInfoLayoutCard.OverlayIcon icon = mediaCardDetails.getIcon();
                OverlayIcon overlayIconTransform = icon != null ? this.overlayIconTransformer.transform(icon) : null;
                Analytics analytics = mediaCardDetails.getAnalytics();
                arrayList.add(new MediaCardDetailsDataModel(textInfoV2, textInfoV3, mediaTransform, cta2, overlayIconTransform, analytics != null ? (AnalyticsData) this.analyticsTransformer.transform(analytics) : null));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new AnimatedMediaCardsSection(arrayList, favouriteItemStyle, (ContainerAnimation) this.containerAnimationTransformer.transform(t.getAnimation_config()));
    }
}
