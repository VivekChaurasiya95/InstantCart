package in.swiggy.android.tejas.im.clustercard.transformers;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.PageOffset;
import com.swiggy.im.v1.ClusterCard;
import com.swiggy.im.v1.ClusterCardContainer;
import in.swiggy.android.tejas.commons.feature.listing.grid.transformer.ProtoDimensionUtil;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.tejas.feature.listing.pagination.model.a;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
import in.swiggy.android.tejas.im.clustercard.data.h;
import in.swiggy.android.tejas.network.utils.i;
import in.swiggy.android.tejas.network.utils.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001Bm\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u0004\u0018\u00010\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010!R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010!¨\u0006\""}, d2 = {"Lin/swiggy/android/tejas/im/clustercard/transformers/ClusterCardContainerTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/ClusterCardContainer;", "Lin/swiggy/android/tejas/im/clustercard/data/ClusterCardContainerEntity;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "layoutTransformer", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "dimensionTransformer", "Lcom/swiggy/gandalf/widgets/v2/PageOffset;", "Lin/swiggy/android/tejas/feature/listing/pagination/model/a;", "pageOffsetTransformer", "Lcom/swiggy/im/v1/ClusterCard;", "Lin/swiggy/android/tejas/im/clustercard/data/h;", "clusterCardTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "Lcom/squareup/wire/AnyMessage;", "card", "unpackClusterCard", "(Lcom/squareup/wire/AnyMessage;)Lcom/swiggy/im/v1/ClusterCard;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "getItemStyle", "(Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$ItemStyle;)Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "t", "transform", "(Lcom/swiggy/im/v1/ClusterCardContainer;)Lin/swiggy/android/tejas/im/clustercard/data/ClusterCardContainerEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ClusterCardContainerTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c clusterCardTransformer;

    @NotNull
    private final c dimensionTransformer;

    @NotNull
    private final c layoutTransformer;

    @NotNull
    private final c pageOffsetTransformer;

    public ClusterCardContainerTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4, @NotNull c cVar5) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        cVar5.getClass();
        this.analyticsTransformer = cVar;
        this.layoutTransformer = cVar2;
        this.dimensionTransformer = cVar3;
        this.pageOffsetTransformer = cVar4;
        this.clusterCardTransformer = cVar5;
    }

    private final ItemStyle getItemStyle(MediaInfoLayoutCard.ItemStyle style) {
        if (Intrinsics.e(style, new MediaInfoLayoutCard.ItemStyle(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        c cVar = this.dimensionTransformer;
        Dimension width = style.getWidth();
        if (width == null) {
            width = new Dimension(null, b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar.transform(width);
        c cVar2 = this.dimensionTransformer;
        Dimension height = style.getHeight();
        if (height == null) {
            height = new Dimension(null, b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension2 = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar2.transform(height);
        if (dimension != null && dimension2 != null) {
            ProtoDimensionUtil protoDimensionUtil = ProtoDimensionUtil.INSTANCE;
            if (!protoDimensionUtil.isTypeInvalid(dimension, dimension2) && !protoDimensionUtil.isRelativeInvalid(dimension, dimension2) && !protoDimensionUtil.isRelativeLoop(dimension, dimension2)) {
                BorderStyle border_style = style.getBorder_style();
                if (border_style == null) {
                    border_style = new BorderStyle(null, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, null, 255, null);
                }
                WidgetBorder widgetBorder = new WidgetBorder(border_style.getColor(), border_style.getHeight());
                CornerRadius corner_radius = style.getCorner_radius();
                if (corner_radius == null) {
                    corner_radius = new CornerRadius(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, null, 31, null);
                }
                return new ItemStyle(dimension, dimension2, widgetBorder, new in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right()), null, null, 48, null);
            }
        }
        return null;
    }

    private final ClusterCard unpackClusterCard(AnyMessage card) throws Exception {
        if (card == null) {
            return null;
        }
        try {
            return (ClusterCard) card.unpackOrNull(ClusterCard.ADAPTER);
        } catch (Exception e2) {
            if (i.imCardRecoveryEnabled) {
                j.INSTANCE.getClass();
                if (j.a(e2)) {
                    j.b(card.getTypeUrl(), e2);
                    return null;
                }
            }
            throw e2;
        }
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public ClusterCardContainerEntity transform(@NotNull ClusterCardContainer t) throws Exception {
        t.getClass();
        if (t.equals(new ClusterCardContainer(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        List<Card> cards = t.getCards();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = cards.iterator();
        while (it.hasNext()) {
            ClusterCard clusterCardUnpackClusterCard = unpackClusterCard(((Card) it.next()).getCard());
            h hVar = clusterCardUnpackClusterCard == null ? null : (h) this.clusterCardTransformer.transform(clusterCardUnpackClusterCard);
            if (hVar != null) {
                arrayList.add(hVar);
            }
        }
        String id = t.getId();
        Layout layout = t.getLayout();
        GridLayout gridLayout = layout != null ? (GridLayout) this.layoutTransformer.transform(layout) : null;
        MediaInfoLayoutCard.ItemStyle item_style = t.getItem_style();
        ItemStyle itemStyle = item_style != null ? getItemStyle(item_style) : null;
        PageOffset next_offset = t.getNext_offset();
        a aVar = next_offset != null ? (a) this.pageOffsetTransformer.transform(next_offset) : null;
        c cVar = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new ClusterCardContainerEntity(t.getId(), new in.swiggy.android.tejas.im.clustercard.data.a(id, gridLayout, itemStyle, aVar, arrayList, (AnalyticsData) cVar.transform(analytics)));
    }
}
