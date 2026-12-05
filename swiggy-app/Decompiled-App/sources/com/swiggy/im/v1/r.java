package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.StaggeredGrid;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StaggeredGrid staggeredGridDecode = null;
        MediaInfoLayoutCard mediaInfoLayoutCardDecode = null;
        TopPicksCard topPicksCardDecode = null;
        ItemCollectionWithBannerCard itemCollectionWithBannerCardDecode = null;
        StackedItemCollectionWithBannerCard stackedItemCollectionWithBannerCardDecode = null;
        UserPassWidget userPassWidgetDecode = null;
        com.swiggy.gandalf.widgets.v2.ThemeConfig themeConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ClusterCard(staggeredGridDecode, mediaInfoLayoutCardDecode, topPicksCardDecode, itemCollectionWithBannerCardDecode, stackedItemCollectionWithBannerCardDecode, userPassWidgetDecode, themeConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    staggeredGridDecode = StaggeredGrid.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    mediaInfoLayoutCardDecode = MediaInfoLayoutCard.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    topPicksCardDecode = TopPicksCard.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    itemCollectionWithBannerCardDecode = ItemCollectionWithBannerCard.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    themeConfigDecode = com.swiggy.gandalf.widgets.v2.ThemeConfig.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    stackedItemCollectionWithBannerCardDecode = StackedItemCollectionWithBannerCard.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    userPassWidgetDecode = UserPassWidget.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ClusterCard clusterCard = (ClusterCard) obj;
        if (clusterCard.getTheme_config() != null) {
            com.swiggy.gandalf.widgets.v2.ThemeConfig.ADAPTER.encodeWithTag(protoWriter, 5, clusterCard.getTheme_config());
        }
        StaggeredGrid.ADAPTER.encodeWithTag(protoWriter, 1, clusterCard.getStaggered_grid());
        MediaInfoLayoutCard.ADAPTER.encodeWithTag(protoWriter, 2, clusterCard.getMedia_info_layout_card());
        TopPicksCard.ADAPTER.encodeWithTag(protoWriter, 3, clusterCard.getTop_picks_card());
        ItemCollectionWithBannerCard.ADAPTER.encodeWithTag(protoWriter, 4, clusterCard.getItem_collection_with_banner_card());
        StackedItemCollectionWithBannerCard.ADAPTER.encodeWithTag(protoWriter, 6, clusterCard.getStacked_item_collection_with_banner_card());
        UserPassWidget.ADAPTER.encodeWithTag(protoWriter, 7, clusterCard.getUser_pass_widget());
        protoWriter.writeBytes(clusterCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ClusterCard clusterCard = (ClusterCard) obj;
        int iEncodedSizeWithTag = UserPassWidget.ADAPTER.encodedSizeWithTag(7, clusterCard.getUser_pass_widget()) + StackedItemCollectionWithBannerCard.ADAPTER.encodedSizeWithTag(6, clusterCard.getStacked_item_collection_with_banner_card()) + ItemCollectionWithBannerCard.ADAPTER.encodedSizeWithTag(4, clusterCard.getItem_collection_with_banner_card()) + TopPicksCard.ADAPTER.encodedSizeWithTag(3, clusterCard.getTop_picks_card()) + MediaInfoLayoutCard.ADAPTER.encodedSizeWithTag(2, clusterCard.getMedia_info_layout_card()) + StaggeredGrid.ADAPTER.encodedSizeWithTag(1, clusterCard.getStaggered_grid()) + clusterCard.unknownFields().e();
        return clusterCard.getTheme_config() != null ? com.swiggy.gandalf.widgets.v2.ThemeConfig.ADAPTER.encodedSizeWithTag(5, clusterCard.getTheme_config()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ClusterCard clusterCard = (ClusterCard) obj;
        StaggeredGrid staggered_grid = clusterCard.getStaggered_grid();
        StaggeredGrid staggeredGridRedact = staggered_grid != null ? StaggeredGrid.ADAPTER.redact(staggered_grid) : null;
        MediaInfoLayoutCard media_info_layout_card = clusterCard.getMedia_info_layout_card();
        MediaInfoLayoutCard mediaInfoLayoutCardRedact = media_info_layout_card != null ? MediaInfoLayoutCard.ADAPTER.redact(media_info_layout_card) : null;
        TopPicksCard top_picks_card = clusterCard.getTop_picks_card();
        TopPicksCard topPicksCardRedact = top_picks_card != null ? TopPicksCard.ADAPTER.redact(top_picks_card) : null;
        ItemCollectionWithBannerCard item_collection_with_banner_card = clusterCard.getItem_collection_with_banner_card();
        ItemCollectionWithBannerCard itemCollectionWithBannerCardRedact = item_collection_with_banner_card != null ? ItemCollectionWithBannerCard.ADAPTER.redact(item_collection_with_banner_card) : null;
        StackedItemCollectionWithBannerCard stacked_item_collection_with_banner_card = clusterCard.getStacked_item_collection_with_banner_card();
        StackedItemCollectionWithBannerCard stackedItemCollectionWithBannerCardRedact = stacked_item_collection_with_banner_card != null ? StackedItemCollectionWithBannerCard.ADAPTER.redact(stacked_item_collection_with_banner_card) : null;
        UserPassWidget user_pass_widget = clusterCard.getUser_pass_widget();
        UserPassWidget userPassWidgetRedact = user_pass_widget != null ? UserPassWidget.ADAPTER.redact(user_pass_widget) : null;
        com.swiggy.gandalf.widgets.v2.ThemeConfig theme_config = clusterCard.getTheme_config();
        return new ClusterCard(staggeredGridRedact, mediaInfoLayoutCardRedact, topPicksCardRedact, itemCollectionWithBannerCardRedact, stackedItemCollectionWithBannerCardRedact, userPassWidgetRedact, theme_config != null ? com.swiggy.gandalf.widgets.v2.ThemeConfig.ADAPTER.redact(theme_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ClusterCard clusterCard = (ClusterCard) obj;
        reverseProtoWriter.writeBytes(clusterCard.unknownFields());
        UserPassWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 7, clusterCard.getUser_pass_widget());
        StackedItemCollectionWithBannerCard.ADAPTER.encodeWithTag(reverseProtoWriter, 6, clusterCard.getStacked_item_collection_with_banner_card());
        ItemCollectionWithBannerCard.ADAPTER.encodeWithTag(reverseProtoWriter, 4, clusterCard.getItem_collection_with_banner_card());
        TopPicksCard.ADAPTER.encodeWithTag(reverseProtoWriter, 3, clusterCard.getTop_picks_card());
        MediaInfoLayoutCard.ADAPTER.encodeWithTag(reverseProtoWriter, 2, clusterCard.getMedia_info_layout_card());
        StaggeredGrid.ADAPTER.encodeWithTag(reverseProtoWriter, 1, clusterCard.getStaggered_grid());
        if (clusterCard.getTheme_config() != null) {
            com.swiggy.gandalf.widgets.v2.ThemeConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, clusterCard.getTheme_config());
        }
    }
}
