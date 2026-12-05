package in.swiggy.android.tejas.im.clustercard.transformers;

import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.StaggeredGrid;
import com.swiggy.gandalf.widgets.v2.ThemeConfig;
import com.swiggy.im.v1.ClusterCard;
import com.swiggy.im.v1.ItemCollectionWithBannerCard;
import com.swiggy.im.v1.StackedItemCollectionWithBannerCard;
import com.swiggy.im.v1.TopPicksCard;
import com.swiggy.im.v1.UserPassWidget;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.model.staggeredgrid.d;
import in.swiggy.android.tejas.im.clustercard.data.b;
import in.swiggy.android.tejas.im.clustercard.data.e;
import in.swiggy.android.tejas.im.clustercard.data.f;
import in.swiggy.android.tejas.im.clustercard.data.g;
import in.swiggy.android.tejas.im.clustercard.data.h;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.im.userpass.UserPassWidgetEntity;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0089\u0001\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0001\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u0001\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u0001\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0001\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001dR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001cR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\n0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001cR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001c¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/im/clustercard/transformers/ClusterCardTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/ClusterCard;", "Lin/swiggy/android/tejas/im/clustercard/data/h;", "Lcom/swiggy/gandalf/widgets/v2/StaggeredGrid;", "Lin/swiggy/android/tejas/feature/home/model/staggeredgrid/d;", "staggeredGridTransformer", "Lin/swiggy/android/tejas/im/clustercard/transformers/ClusterCardMediaLayoutTransformer;", "clusterCardMediaLayoutTransformer", "Lcom/swiggy/im/v1/ItemCollectionWithBannerCard;", "Lin/swiggy/android/tejas/im/itemscard/data/ItemsCollectionCardEntity;", "itemsClusterCardTransformer", "Lcom/swiggy/im/v1/StackedItemCollectionWithBannerCard;", "stackedItemsClusterCardTransformer", "Lcom/swiggy/gandalf/widgets/v2/ThemeConfig;", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarItemThemeConfig;", "themeConfigTransformer", "Lcom/swiggy/im/v1/TopPicksCard;", "Lin/swiggy/android/tejas/im/topPicks/c;", "topPicksTransformer", "Lcom/swiggy/im/v1/UserPassWidget;", "Lin/swiggy/android/tejas/im/userpass/UserPassWidgetEntity;", "userPassWidgetTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/im/clustercard/transformers/ClusterCardMediaLayoutTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/im/v1/ClusterCard;)Lin/swiggy/android/tejas/im/clustercard/data/h;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/im/clustercard/transformers/ClusterCardMediaLayoutTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ClusterCardTransformer implements c {

    @NotNull
    private final ClusterCardMediaLayoutTransformer clusterCardMediaLayoutTransformer;

    @NotNull
    private final c itemsClusterCardTransformer;

    @NotNull
    private final c stackedItemsClusterCardTransformer;

    @NotNull
    private final c staggeredGridTransformer;

    @NotNull
    private final c themeConfigTransformer;

    @NotNull
    private final c topPicksTransformer;

    @NotNull
    private final c userPassWidgetTransformer;

    public ClusterCardTransformer(@NotNull c cVar, @NotNull ClusterCardMediaLayoutTransformer clusterCardMediaLayoutTransformer, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4, @NotNull c cVar5, @NotNull c cVar6) {
        cVar.getClass();
        clusterCardMediaLayoutTransformer.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        cVar5.getClass();
        cVar6.getClass();
        this.staggeredGridTransformer = cVar;
        this.clusterCardMediaLayoutTransformer = clusterCardMediaLayoutTransformer;
        this.itemsClusterCardTransformer = cVar2;
        this.stackedItemsClusterCardTransformer = cVar3;
        this.themeConfigTransformer = cVar4;
        this.topPicksTransformer = cVar5;
        this.userPassWidgetTransformer = cVar6;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public h transform(@NotNull ClusterCard t) {
        g fVar;
        t.getClass();
        if (!t.equals(new ClusterCard(null, null, null, null, null, null, null, null, 255, null))) {
            ThemeConfig theme_config = t.getTheme_config();
            BottomBarItemThemeConfig bottomBarItemThemeConfig = theme_config != null ? (BottomBarItemThemeConfig) this.themeConfigTransformer.transform(theme_config) : null;
            if (t.getStaggered_grid() != null) {
                c cVar = this.staggeredGridTransformer;
                StaggeredGrid staggered_grid = t.getStaggered_grid();
                staggered_grid.getClass();
                d dVar = (d) cVar.transform(staggered_grid);
                if (dVar != null) {
                    fVar = new in.swiggy.android.tejas.im.clustercard.data.d(dVar);
                    return new h(fVar, bottomBarItemThemeConfig);
                }
            } else if (t.getMedia_info_layout_card() != null) {
                ClusterCardMediaLayoutTransformer clusterCardMediaLayoutTransformer = this.clusterCardMediaLayoutTransformer;
                MediaInfoLayoutCard media_info_layout_card = t.getMedia_info_layout_card();
                media_info_layout_card.getClass();
                GridMediaSection gridMediaSectionTransform = clusterCardMediaLayoutTransformer.transform(media_info_layout_card);
                if (gridMediaSectionTransform != null) {
                    fVar = new b(gridMediaSectionTransform);
                    return new h(fVar, bottomBarItemThemeConfig);
                }
            } else if (t.getItem_collection_with_banner_card() != null) {
                c cVar2 = this.itemsClusterCardTransformer;
                ItemCollectionWithBannerCard item_collection_with_banner_card = t.getItem_collection_with_banner_card();
                item_collection_with_banner_card.getClass();
                ItemsCollectionCardEntity itemsCollectionCardEntity = (ItemsCollectionCardEntity) cVar2.transform(item_collection_with_banner_card);
                if (itemsCollectionCardEntity != null) {
                    fVar = new in.swiggy.android.tejas.im.clustercard.data.c(itemsCollectionCardEntity);
                    return new h(fVar, bottomBarItemThemeConfig);
                }
            } else if (t.getStacked_item_collection_with_banner_card() != null) {
                c cVar3 = this.stackedItemsClusterCardTransformer;
                StackedItemCollectionWithBannerCard stacked_item_collection_with_banner_card = t.getStacked_item_collection_with_banner_card();
                stacked_item_collection_with_banner_card.getClass();
                ItemsCollectionCardEntity itemsCollectionCardEntity2 = (ItemsCollectionCardEntity) cVar3.transform(stacked_item_collection_with_banner_card);
                if (itemsCollectionCardEntity2 != null) {
                    fVar = new in.swiggy.android.tejas.im.clustercard.data.c(itemsCollectionCardEntity2);
                    return new h(fVar, bottomBarItemThemeConfig);
                }
            } else if (t.getTop_picks_card() != null) {
                c cVar4 = this.topPicksTransformer;
                TopPicksCard top_picks_card = t.getTop_picks_card();
                top_picks_card.getClass();
                in.swiggy.android.tejas.im.topPicks.c cVar5 = (in.swiggy.android.tejas.im.topPicks.c) cVar4.transform(top_picks_card);
                if (cVar5 != null) {
                    fVar = new e(cVar5);
                    return new h(fVar, bottomBarItemThemeConfig);
                }
            } else if (t.getUser_pass_widget() != null) {
                c cVar6 = this.userPassWidgetTransformer;
                UserPassWidget user_pass_widget = t.getUser_pass_widget();
                user_pass_widget.getClass();
                UserPassWidgetEntity userPassWidgetEntity = (UserPassWidgetEntity) cVar6.transform(user_pass_widget);
                if (userPassWidgetEntity != null) {
                    fVar = new f(userPassWidgetEntity);
                    return new h(fVar, bottomBarItemThemeConfig);
                }
            }
        }
        return null;
    }
}
