package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.presentation.food.v2.CreatorContent;
import com.swiggy.presentation.food.v2.DiscoverCardEntity;
import com.swiggy.presentation.food.v2.DiscoverCardLayout;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import com.swiggy.presentation.food.v2.StoryDiscoverCard;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import in.swiggy.android.tejas.commons.listing.grid.model.GridStoryDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final j creatorContentTransformer;

    public i0(j jVar) {
        this.creatorContentTransformer = jVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String name;
        String name2;
        Layout.CornerRadius cornerRadius;
        ImageInfoLayoutCard.ItemStyle card_style;
        Dimension height;
        Dimension.RelativeDimensionReference reference;
        String name3;
        ImageInfoLayoutCard.ItemStyle card_style2;
        Dimension height2;
        ImageInfoLayoutCard.ItemStyle card_style3;
        Dimension height3;
        Dimension.Type type;
        String name4;
        ImageInfoLayoutCard.ItemStyle card_style4;
        Dimension width;
        Dimension.RelativeDimensionReference reference2;
        ImageInfoLayoutCard.ItemStyle card_style5;
        Dimension width2;
        ImageInfoLayoutCard.ItemStyle card_style6;
        Dimension width3;
        Dimension.Type type2;
        String str;
        List<CreatorContent> creator_contents;
        CreatorContent creatorContent;
        List<CreatorContent> creator_contents2;
        Restaurant restaurant;
        RestaurantInfo info;
        List<CreatorContent> creator_contents3;
        CreatorContent creatorContent2;
        List<CreatorContent> creator_contents4;
        StoryDiscoverCard storyDiscoverCard = (StoryDiscoverCard) obj;
        storyDiscoverCard.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (StoryDiscoverCard.StoryCardInfo storyCardInfo : storyDiscoverCard.getCards()) {
            DiscoverCardEntity entity = storyCardInfo.getEntity();
            in.swiggy.android.tejas.commons.b bVarTransform = null;
            Restaurant restaurant2 = entity != null ? entity.getRestaurant() : null;
            DiscoverCardEntity entity2 = storyCardInfo.getEntity();
            Dish dish = entity2 != null ? entity2.getDish() : null;
            if (restaurant2 != null) {
                RestaurantInfo info2 = restaurant2.getInfo();
                String id = info2 != null ? info2.getId() : null;
                str = id != null ? id : "";
                RestaurantInfo info3 = restaurant2.getInfo();
                boolean promoted = info3 != null ? info3.getPromoted() : false;
                DiscoverCardEntity entity3 = storyCardInfo.getEntity();
                if (entity3 == null || (restaurant = entity3.getRestaurant()) == null || (info = restaurant.getInfo()) == null || (creator_contents = info.getCreator_contents()) == null) {
                    creator_contents = EmptyList.f87280a;
                }
                if (!creator_contents.isEmpty()) {
                    j jVar = this.creatorContentTransformer;
                    RestaurantInfo info4 = restaurant2.getInfo();
                    if (info4 == null || (creator_contents2 = info4.getCreator_contents()) == null || (creatorContent = (CreatorContent) CollectionsKt.W(0, creator_contents2)) == null) {
                        creatorContent = new CreatorContent(null, null, null, null, null, null, 63, null);
                    }
                    bVarTransform = jVar.transform(creatorContent);
                }
                arrayList.add(new in.swiggy.android.tejas.commons.f(str, promoted, bVarTransform));
            } else if (dish != null) {
                DishInfo info5 = dish.getInfo();
                String id2 = info5 != null ? info5.getId() : null;
                if (id2 == null) {
                    id2 = "";
                }
                DishInfo info6 = dish.getInfo();
                String name5 = info6 != null ? info6.getName() : null;
                str = name5 != null ? name5 : "";
                DishInfo info7 = dish.getInfo();
                if (info7 != null && (creator_contents3 = info7.getCreator_contents()) != null && !creator_contents3.isEmpty()) {
                    j jVar2 = this.creatorContentTransformer;
                    DishInfo info8 = dish.getInfo();
                    if (info8 == null || (creator_contents4 = info8.getCreator_contents()) == null || (creatorContent2 = (CreatorContent) CollectionsKt.W(0, creator_contents4)) == null) {
                        creatorContent2 = new CreatorContent(null, null, null, null, null, null, 63, null);
                    }
                    bVarTransform = jVar2.transform(creatorContent2);
                }
                arrayList2.add(new in.swiggy.android.tejas.d(id2, str, bVarTransform));
            }
        }
        DiscoverCardLayout layout = storyDiscoverCard.getLayout();
        String str2 = "TYPE_INVALID";
        if (layout == null || (card_style6 = layout.getCard_style()) == null || (width3 = card_style6.getWidth()) == null || (type2 = width3.getType()) == null || (name = DimensionTypeKt.getName(type2)) == null) {
            name = "TYPE_INVALID";
        }
        DimensionType dimensionTypeValueOf = DimensionType.valueOf(name);
        DiscoverCardLayout layout2 = storyDiscoverCard.getLayout();
        float value_ = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float value_2 = (layout2 == null || (card_style5 = layout2.getCard_style()) == null || (width2 = card_style5.getWidth()) == null) ? 0.0f : width2.getValue_();
        DiscoverCardLayout layout3 = storyDiscoverCard.getLayout();
        String str3 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        if (layout3 == null || (card_style4 = layout3.getCard_style()) == null || (width = card_style4.getWidth()) == null || (reference2 = width.getReference()) == null || (name2 = DimensionTypeKt.getName(reference2)) == null) {
            name2 = "RELATIVE_DIMENSION_REFERENCE_INVALID";
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf, value_2, DimensionReference.valueOf(name2));
        DiscoverCardLayout layout4 = storyDiscoverCard.getLayout();
        if (layout4 != null && (card_style3 = layout4.getCard_style()) != null && (height3 = card_style3.getHeight()) != null && (type = height3.getType()) != null && (name4 = DimensionTypeKt.getName(type)) != null) {
            str2 = name4;
        }
        DimensionType dimensionTypeValueOf2 = DimensionType.valueOf(str2);
        DiscoverCardLayout layout5 = storyDiscoverCard.getLayout();
        if (layout5 != null && (card_style2 = layout5.getCard_style()) != null && (height2 = card_style2.getHeight()) != null) {
            value_ = height2.getValue_();
        }
        DiscoverCardLayout layout6 = storyDiscoverCard.getLayout();
        if (layout6 != null && (card_style = layout6.getCard_style()) != null && (height = card_style.getHeight()) != null && (reference = height.getReference()) != null && (name3 = DimensionTypeKt.getName(reference)) != null) {
            str3 = name3;
        }
        ItemStyle itemStyle = new ItemStyle(dimension, new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(dimensionTypeValueOf2, value_, DimensionReference.valueOf(str3)), null, null, null, null, 60, null);
        DiscoverCardLayout layout7 = storyDiscoverCard.getLayout();
        if (layout7 == null || (cornerRadius = layout7.getCard_corner_radius()) == null) {
            cornerRadius = new Layout.CornerRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        CornerRadius cornerRadius2 = new CornerRadius(cornerRadius.getTop_left(), cornerRadius.getTop_right(), cornerRadius.getBottom_left(), cornerRadius.getBottom_right());
        String collection_id = storyDiscoverCard.getCollection_id();
        return arrayList.isEmpty() ? new GridStoryDiscoveryCardSection(arrayList2, itemStyle, cornerRadius2, collection_id) : new GridStoryDiscoveryCardSection(arrayList, itemStyle, cornerRadius2, collection_id);
    }
}
