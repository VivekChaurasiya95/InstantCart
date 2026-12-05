package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.im.v1.DynamicCard;
import com.swiggy.im.v1.ItemCollectionCard;
import com.swiggy.im.v1.MultiCategoryCard;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class qb extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0025. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyleDecode;
        long jBeginMessage = protoReader.beginMessage();
        FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle = null;
        ImageInfoLayoutCard imageInfoLayoutCardDecode = null;
        SimilarCartCollection similarCartCollectionDecode = null;
        StackedWidgetDinersoneRestaurants stackedWidgetDinersoneRestaurantsDecode = null;
        MediaInfoLayoutCard mediaInfoLayoutCardDecode = null;
        ItemCollectionCard itemCollectionCardDecode = null;
        DishCollection dishCollectionDecode = null;
        ProductItemCard productItemCardDecode = null;
        com.swiggy.assure.v1.ItemCollectionCard itemCollectionCardDecode2 = null;
        MultiCategoryCard multiCategoryCardDecode = null;
        SkuCollections skuCollectionsDecode = null;
        com.swiggy.just.v1.ItemCollectionCard itemCollectionCardDecode3 = null;
        com.swiggy.just.v1.MultiCategoryCard multiCategoryCardDecode2 = null;
        com.swiggy.assure.v1.MultiCategoryCard multiCategoryCardDecode3 = null;
        DynamicContentList dynamicContentListDecode = null;
        DynamicCard dynamicCardDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            ImageInfoLayoutCard imageInfoLayoutCard = imageInfoLayoutCardDecode;
            if (iNextTag == -1) {
                return new StackedWidget.StackedDetails(favouriteRestaurantInfoWithStyle, imageInfoLayoutCard, similarCartCollectionDecode, stackedWidgetDinersoneRestaurantsDecode, mediaInfoLayoutCardDecode, itemCollectionCardDecode, dishCollectionDecode, productItemCardDecode, itemCollectionCardDecode2, multiCategoryCardDecode, skuCollectionsDecode, itemCollectionCardDecode3, multiCategoryCardDecode2, multiCategoryCardDecode3, dynamicContentListDecode, dynamicCardDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    favouriteRestaurantInfoWithStyleDecode = FavouriteRestaurantInfoWithStyle.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    break;
                case 2:
                    imageInfoLayoutCardDecode = ImageInfoLayoutCard.ADAPTER.decode(protoReader);
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 3:
                    similarCartCollectionDecode = SimilarCartCollection.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 4:
                    stackedWidgetDinersoneRestaurantsDecode = StackedWidgetDinersoneRestaurants.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 5:
                    mediaInfoLayoutCardDecode = MediaInfoLayoutCard.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 6:
                    itemCollectionCardDecode = ItemCollectionCard.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 7:
                    dishCollectionDecode = DishCollection.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 8:
                    productItemCardDecode = ProductItemCard.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 9:
                    itemCollectionCardDecode2 = com.swiggy.assure.v1.ItemCollectionCard.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 10:
                    multiCategoryCardDecode = MultiCategoryCard.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 11:
                    skuCollectionsDecode = SkuCollections.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 12:
                    itemCollectionCardDecode3 = com.swiggy.just.v1.ItemCollectionCard.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 13:
                    multiCategoryCardDecode2 = com.swiggy.just.v1.MultiCategoryCard.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 14:
                    multiCategoryCardDecode3 = com.swiggy.assure.v1.MultiCategoryCard.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 15:
                    dynamicContentListDecode = DynamicContentList.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                case 16:
                    dynamicCardDecode = DynamicCard.ADAPTER.decode(protoReader);
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    favouriteRestaurantInfoWithStyleDecode = favouriteRestaurantInfoWithStyle;
                    imageInfoLayoutCardDecode = imageInfoLayoutCard;
                    break;
            }
            favouriteRestaurantInfoWithStyle = favouriteRestaurantInfoWithStyleDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidget.StackedDetails stackedDetails = (StackedWidget.StackedDetails) obj;
        FavouriteRestaurantInfoWithStyle.ADAPTER.encodeWithTag(protoWriter, 1, stackedDetails.getFav_restaurant_info_card());
        ImageInfoLayoutCard.ADAPTER.encodeWithTag(protoWriter, 2, stackedDetails.getImage_info_card());
        SimilarCartCollection.ADAPTER.encodeWithTag(protoWriter, 3, stackedDetails.getDiscovery_cart_collection());
        StackedWidgetDinersoneRestaurants.ADAPTER.encodeWithTag(protoWriter, 4, stackedDetails.getDineout_restaurants());
        MediaInfoLayoutCard.ADAPTER.encodeWithTag(protoWriter, 5, stackedDetails.getMedia_info_card());
        ItemCollectionCard.ADAPTER.encodeWithTag(protoWriter, 6, stackedDetails.getItem_collection_card());
        DishCollection.ADAPTER.encodeWithTag(protoWriter, 7, stackedDetails.getDish_collection());
        ProductItemCard.ADAPTER.encodeWithTag(protoWriter, 8, stackedDetails.getProduct_item_card());
        com.swiggy.assure.v1.ItemCollectionCard.ADAPTER.encodeWithTag(protoWriter, 9, stackedDetails.getAssure_item_collection_card());
        MultiCategoryCard.ADAPTER.encodeWithTag(protoWriter, 10, stackedDetails.getMulti_category_card());
        SkuCollections.ADAPTER.encodeWithTag(protoWriter, 11, stackedDetails.getVoucher_sku());
        com.swiggy.just.v1.ItemCollectionCard.ADAPTER.encodeWithTag(protoWriter, 12, stackedDetails.getJust_item_collection_card());
        com.swiggy.just.v1.MultiCategoryCard.ADAPTER.encodeWithTag(protoWriter, 13, stackedDetails.getJust_multi_category_card());
        com.swiggy.assure.v1.MultiCategoryCard.ADAPTER.encodeWithTag(protoWriter, 14, stackedDetails.getAssure_multi_category_card());
        DynamicContentList.ADAPTER.encodeWithTag(protoWriter, 15, stackedDetails.getDineout_dynamic_list());
        DynamicCard.ADAPTER.encodeWithTag(protoWriter, 16, stackedDetails.getDynamic_card());
        protoWriter.writeBytes(stackedDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidget.StackedDetails stackedDetails = (StackedWidget.StackedDetails) obj;
        return DynamicCard.ADAPTER.encodedSizeWithTag(16, stackedDetails.getDynamic_card()) + DynamicContentList.ADAPTER.encodedSizeWithTag(15, stackedDetails.getDineout_dynamic_list()) + com.swiggy.assure.v1.MultiCategoryCard.ADAPTER.encodedSizeWithTag(14, stackedDetails.getAssure_multi_category_card()) + com.swiggy.just.v1.MultiCategoryCard.ADAPTER.encodedSizeWithTag(13, stackedDetails.getJust_multi_category_card()) + com.swiggy.just.v1.ItemCollectionCard.ADAPTER.encodedSizeWithTag(12, stackedDetails.getJust_item_collection_card()) + SkuCollections.ADAPTER.encodedSizeWithTag(11, stackedDetails.getVoucher_sku()) + MultiCategoryCard.ADAPTER.encodedSizeWithTag(10, stackedDetails.getMulti_category_card()) + com.swiggy.assure.v1.ItemCollectionCard.ADAPTER.encodedSizeWithTag(9, stackedDetails.getAssure_item_collection_card()) + ProductItemCard.ADAPTER.encodedSizeWithTag(8, stackedDetails.getProduct_item_card()) + DishCollection.ADAPTER.encodedSizeWithTag(7, stackedDetails.getDish_collection()) + ItemCollectionCard.ADAPTER.encodedSizeWithTag(6, stackedDetails.getItem_collection_card()) + MediaInfoLayoutCard.ADAPTER.encodedSizeWithTag(5, stackedDetails.getMedia_info_card()) + StackedWidgetDinersoneRestaurants.ADAPTER.encodedSizeWithTag(4, stackedDetails.getDineout_restaurants()) + SimilarCartCollection.ADAPTER.encodedSizeWithTag(3, stackedDetails.getDiscovery_cart_collection()) + ImageInfoLayoutCard.ADAPTER.encodedSizeWithTag(2, stackedDetails.getImage_info_card()) + FavouriteRestaurantInfoWithStyle.ADAPTER.encodedSizeWithTag(1, stackedDetails.getFav_restaurant_info_card()) + stackedDetails.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidget.StackedDetails stackedDetails = (StackedWidget.StackedDetails) obj;
        FavouriteRestaurantInfoWithStyle fav_restaurant_info_card = stackedDetails.getFav_restaurant_info_card();
        FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyleRedact = fav_restaurant_info_card != null ? FavouriteRestaurantInfoWithStyle.ADAPTER.redact(fav_restaurant_info_card) : null;
        ImageInfoLayoutCard image_info_card = stackedDetails.getImage_info_card();
        ImageInfoLayoutCard imageInfoLayoutCardRedact = image_info_card != null ? ImageInfoLayoutCard.ADAPTER.redact(image_info_card) : null;
        SimilarCartCollection discovery_cart_collection = stackedDetails.getDiscovery_cart_collection();
        SimilarCartCollection similarCartCollectionRedact = discovery_cart_collection != null ? SimilarCartCollection.ADAPTER.redact(discovery_cart_collection) : null;
        StackedWidgetDinersoneRestaurants dineout_restaurants = stackedDetails.getDineout_restaurants();
        StackedWidgetDinersoneRestaurants stackedWidgetDinersoneRestaurantsRedact = dineout_restaurants != null ? StackedWidgetDinersoneRestaurants.ADAPTER.redact(dineout_restaurants) : null;
        MediaInfoLayoutCard media_info_card = stackedDetails.getMedia_info_card();
        MediaInfoLayoutCard mediaInfoLayoutCardRedact = media_info_card != null ? MediaInfoLayoutCard.ADAPTER.redact(media_info_card) : null;
        ItemCollectionCard item_collection_card = stackedDetails.getItem_collection_card();
        ItemCollectionCard itemCollectionCardRedact = item_collection_card != null ? ItemCollectionCard.ADAPTER.redact(item_collection_card) : null;
        DishCollection dish_collection = stackedDetails.getDish_collection();
        DishCollection dishCollectionRedact = dish_collection != null ? DishCollection.ADAPTER.redact(dish_collection) : null;
        ProductItemCard product_item_card = stackedDetails.getProduct_item_card();
        ProductItemCard productItemCardRedact = product_item_card != null ? ProductItemCard.ADAPTER.redact(product_item_card) : null;
        com.swiggy.assure.v1.ItemCollectionCard assure_item_collection_card = stackedDetails.getAssure_item_collection_card();
        com.swiggy.assure.v1.ItemCollectionCard itemCollectionCardRedact2 = assure_item_collection_card != null ? com.swiggy.assure.v1.ItemCollectionCard.ADAPTER.redact(assure_item_collection_card) : null;
        MultiCategoryCard multi_category_card = stackedDetails.getMulti_category_card();
        MultiCategoryCard multiCategoryCardRedact = multi_category_card != null ? MultiCategoryCard.ADAPTER.redact(multi_category_card) : null;
        SkuCollections voucher_sku = stackedDetails.getVoucher_sku();
        SkuCollections skuCollectionsRedact = voucher_sku != null ? SkuCollections.ADAPTER.redact(voucher_sku) : null;
        com.swiggy.just.v1.ItemCollectionCard just_item_collection_card = stackedDetails.getJust_item_collection_card();
        com.swiggy.just.v1.ItemCollectionCard itemCollectionCardRedact3 = just_item_collection_card != null ? com.swiggy.just.v1.ItemCollectionCard.ADAPTER.redact(just_item_collection_card) : null;
        com.swiggy.just.v1.MultiCategoryCard just_multi_category_card = stackedDetails.getJust_multi_category_card();
        com.swiggy.just.v1.MultiCategoryCard multiCategoryCardRedact2 = just_multi_category_card != null ? com.swiggy.just.v1.MultiCategoryCard.ADAPTER.redact(just_multi_category_card) : null;
        com.swiggy.assure.v1.MultiCategoryCard assure_multi_category_card = stackedDetails.getAssure_multi_category_card();
        com.swiggy.assure.v1.MultiCategoryCard multiCategoryCardRedact3 = assure_multi_category_card != null ? com.swiggy.assure.v1.MultiCategoryCard.ADAPTER.redact(assure_multi_category_card) : null;
        DynamicContentList dineout_dynamic_list = stackedDetails.getDineout_dynamic_list();
        DynamicContentList dynamicContentListRedact = dineout_dynamic_list != null ? DynamicContentList.ADAPTER.redact(dineout_dynamic_list) : null;
        DynamicCard dynamic_card = stackedDetails.getDynamic_card();
        return new StackedWidget.StackedDetails(favouriteRestaurantInfoWithStyleRedact, imageInfoLayoutCardRedact, similarCartCollectionRedact, stackedWidgetDinersoneRestaurantsRedact, mediaInfoLayoutCardRedact, itemCollectionCardRedact, dishCollectionRedact, productItemCardRedact, itemCollectionCardRedact2, multiCategoryCardRedact, skuCollectionsRedact, itemCollectionCardRedact3, multiCategoryCardRedact2, multiCategoryCardRedact3, dynamicContentListRedact, dynamic_card != null ? DynamicCard.ADAPTER.redact(dynamic_card) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidget.StackedDetails stackedDetails = (StackedWidget.StackedDetails) obj;
        reverseProtoWriter.writeBytes(stackedDetails.unknownFields());
        DynamicCard.ADAPTER.encodeWithTag(reverseProtoWriter, 16, stackedDetails.getDynamic_card());
        DynamicContentList.ADAPTER.encodeWithTag(reverseProtoWriter, 15, stackedDetails.getDineout_dynamic_list());
        com.swiggy.assure.v1.MultiCategoryCard.ADAPTER.encodeWithTag(reverseProtoWriter, 14, stackedDetails.getAssure_multi_category_card());
        com.swiggy.just.v1.MultiCategoryCard.ADAPTER.encodeWithTag(reverseProtoWriter, 13, stackedDetails.getJust_multi_category_card());
        com.swiggy.just.v1.ItemCollectionCard.ADAPTER.encodeWithTag(reverseProtoWriter, 12, stackedDetails.getJust_item_collection_card());
        SkuCollections.ADAPTER.encodeWithTag(reverseProtoWriter, 11, stackedDetails.getVoucher_sku());
        MultiCategoryCard.ADAPTER.encodeWithTag(reverseProtoWriter, 10, stackedDetails.getMulti_category_card());
        com.swiggy.assure.v1.ItemCollectionCard.ADAPTER.encodeWithTag(reverseProtoWriter, 9, stackedDetails.getAssure_item_collection_card());
        ProductItemCard.ADAPTER.encodeWithTag(reverseProtoWriter, 8, stackedDetails.getProduct_item_card());
        DishCollection.ADAPTER.encodeWithTag(reverseProtoWriter, 7, stackedDetails.getDish_collection());
        ItemCollectionCard.ADAPTER.encodeWithTag(reverseProtoWriter, 6, stackedDetails.getItem_collection_card());
        MediaInfoLayoutCard.ADAPTER.encodeWithTag(reverseProtoWriter, 5, stackedDetails.getMedia_info_card());
        StackedWidgetDinersoneRestaurants.ADAPTER.encodeWithTag(reverseProtoWriter, 4, stackedDetails.getDineout_restaurants());
        SimilarCartCollection.ADAPTER.encodeWithTag(reverseProtoWriter, 3, stackedDetails.getDiscovery_cart_collection());
        ImageInfoLayoutCard.ADAPTER.encodeWithTag(reverseProtoWriter, 2, stackedDetails.getImage_info_card());
        FavouriteRestaurantInfoWithStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 1, stackedDetails.getFav_restaurant_info_card());
    }
}
