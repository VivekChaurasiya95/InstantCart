package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.StaggeredGrid;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Be\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/swiggy/im/v1/ClusterCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/StaggeredGrid;", "staggered_grid", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "media_info_layout_card", "Lcom/swiggy/im/v1/TopPicksCard;", "top_picks_card", "Lcom/swiggy/im/v1/ItemCollectionWithBannerCard;", "item_collection_with_banner_card", "Lcom/swiggy/im/v1/StackedItemCollectionWithBannerCard;", "stacked_item_collection_with_banner_card", "Lcom/swiggy/im/v1/UserPassWidget;", "user_pass_widget", "Lcom/swiggy/gandalf/widgets/v2/ThemeConfig;", "theme_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/StaggeredGrid;Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;Lcom/swiggy/im/v1/TopPicksCard;Lcom/swiggy/im/v1/ItemCollectionWithBannerCard;Lcom/swiggy/im/v1/StackedItemCollectionWithBannerCard;Lcom/swiggy/im/v1/UserPassWidget;Lcom/swiggy/gandalf/widgets/v2/ThemeConfig;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/StaggeredGrid;", "getStaggered_grid", "()Lcom/swiggy/gandalf/widgets/v2/StaggeredGrid;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "getMedia_info_layout_card", "()Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard;", "Lcom/swiggy/im/v1/TopPicksCard;", "getTop_picks_card", "()Lcom/swiggy/im/v1/TopPicksCard;", "Lcom/swiggy/im/v1/ItemCollectionWithBannerCard;", "getItem_collection_with_banner_card", "()Lcom/swiggy/im/v1/ItemCollectionWithBannerCard;", "Lcom/swiggy/im/v1/StackedItemCollectionWithBannerCard;", "getStacked_item_collection_with_banner_card", "()Lcom/swiggy/im/v1/StackedItemCollectionWithBannerCard;", "Lcom/swiggy/im/v1/UserPassWidget;", "getUser_pass_widget", "()Lcom/swiggy/im/v1/UserPassWidget;", "Lcom/swiggy/gandalf/widgets/v2/ThemeConfig;", "getTheme_config", "()Lcom/swiggy/gandalf/widgets/v2/ThemeConfig;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ClusterCard extends Message {

    @NotNull
    public static final ProtoAdapter<ClusterCard> ADAPTER = new r(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ClusterCard.class), "type.googleapis.com/swiggy.im.v1.ClusterCard", Syntax.PROTO_3, null, "swiggy/im/v1/cluster_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionWithBannerCard#ADAPTER", jsonName = "itemCollectionWithBannerCard", oneofName = "cluster_card", schemaIndex = 3, tag = 4)
    private final ItemCollectionWithBannerCard item_collection_with_banner_card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard#ADAPTER", jsonName = "mediaInfoLayoutCard", oneofName = "cluster_card", schemaIndex = 1, tag = 2)
    private final MediaInfoLayoutCard media_info_layout_card;

    @WireField(adapter = "com.swiggy.im.v1.StackedItemCollectionWithBannerCard#ADAPTER", jsonName = "stackedItemCollectionWithBannerCard", oneofName = "cluster_card", schemaIndex = 4, tag = 6)
    private final StackedItemCollectionWithBannerCard stacked_item_collection_with_banner_card;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StaggeredGrid#ADAPTER", jsonName = "staggeredGrid", oneofName = "cluster_card", schemaIndex = 0, tag = 1)
    private final StaggeredGrid staggered_grid;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ThemeConfig#ADAPTER", jsonName = "themeConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 5)
    private final com.swiggy.gandalf.widgets.v2.ThemeConfig theme_config;

    @WireField(adapter = "com.swiggy.im.v1.TopPicksCard#ADAPTER", jsonName = "topPicksCard", oneofName = "cluster_card", schemaIndex = 2, tag = 3)
    private final TopPicksCard top_picks_card;

    @WireField(adapter = "com.swiggy.im.v1.UserPassWidget#ADAPTER", jsonName = "userPassWidget", oneofName = "cluster_card", schemaIndex = 5, tag = 7)
    private final UserPassWidget user_pass_widget;

    public /* synthetic */ ClusterCard(StaggeredGrid staggeredGrid, MediaInfoLayoutCard mediaInfoLayoutCard, TopPicksCard topPicksCard, ItemCollectionWithBannerCard itemCollectionWithBannerCard, StackedItemCollectionWithBannerCard stackedItemCollectionWithBannerCard, UserPassWidget userPassWidget, com.swiggy.gandalf.widgets.v2.ThemeConfig themeConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : staggeredGrid, (i2 & 2) != 0 ? null : mediaInfoLayoutCard, (i2 & 4) != 0 ? null : topPicksCard, (i2 & 8) != 0 ? null : itemCollectionWithBannerCard, (i2 & 16) != 0 ? null : stackedItemCollectionWithBannerCard, (i2 & 32) != 0 ? null : userPassWidget, (i2 & 64) != 0 ? null : themeConfig, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClusterCard)) {
            return false;
        }
        ClusterCard clusterCard = (ClusterCard) obj;
        return Intrinsics.e(unknownFields(), clusterCard.unknownFields()) && Intrinsics.e(this.staggered_grid, clusterCard.staggered_grid) && Intrinsics.e(this.media_info_layout_card, clusterCard.media_info_layout_card) && Intrinsics.e(this.top_picks_card, clusterCard.top_picks_card) && Intrinsics.e(this.item_collection_with_banner_card, clusterCard.item_collection_with_banner_card) && Intrinsics.e(this.stacked_item_collection_with_banner_card, clusterCard.stacked_item_collection_with_banner_card) && Intrinsics.e(this.user_pass_widget, clusterCard.user_pass_widget) && Intrinsics.e(this.theme_config, clusterCard.theme_config);
    }

    public final ItemCollectionWithBannerCard getItem_collection_with_banner_card() {
        return this.item_collection_with_banner_card;
    }

    public final MediaInfoLayoutCard getMedia_info_layout_card() {
        return this.media_info_layout_card;
    }

    public final StackedItemCollectionWithBannerCard getStacked_item_collection_with_banner_card() {
        return this.stacked_item_collection_with_banner_card;
    }

    public final StaggeredGrid getStaggered_grid() {
        return this.staggered_grid;
    }

    public final com.swiggy.gandalf.widgets.v2.ThemeConfig getTheme_config() {
        return this.theme_config;
    }

    public final TopPicksCard getTop_picks_card() {
        return this.top_picks_card;
    }

    public final UserPassWidget getUser_pass_widget() {
        return this.user_pass_widget;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        StaggeredGrid staggeredGrid = this.staggered_grid;
        int iHashCode2 = (iHashCode + (staggeredGrid != null ? staggeredGrid.hashCode() : 0)) * 37;
        MediaInfoLayoutCard mediaInfoLayoutCard = this.media_info_layout_card;
        int iHashCode3 = (iHashCode2 + (mediaInfoLayoutCard != null ? mediaInfoLayoutCard.hashCode() : 0)) * 37;
        TopPicksCard topPicksCard = this.top_picks_card;
        int iHashCode4 = (iHashCode3 + (topPicksCard != null ? topPicksCard.hashCode() : 0)) * 37;
        ItemCollectionWithBannerCard itemCollectionWithBannerCard = this.item_collection_with_banner_card;
        int iHashCode5 = (iHashCode4 + (itemCollectionWithBannerCard != null ? itemCollectionWithBannerCard.hashCode() : 0)) * 37;
        StackedItemCollectionWithBannerCard stackedItemCollectionWithBannerCard = this.stacked_item_collection_with_banner_card;
        int iHashCode6 = (iHashCode5 + (stackedItemCollectionWithBannerCard != null ? stackedItemCollectionWithBannerCard.hashCode() : 0)) * 37;
        UserPassWidget userPassWidget = this.user_pass_widget;
        int iHashCode7 = (iHashCode6 + (userPassWidget != null ? userPassWidget.hashCode() : 0)) * 37;
        com.swiggy.gandalf.widgets.v2.ThemeConfig themeConfig = this.theme_config;
        int iHashCode8 = iHashCode7 + (themeConfig != null ? themeConfig.hashCode() : 0);
        this.hashCode = iHashCode8;
        return iHashCode8;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        StaggeredGrid staggeredGrid = this.staggered_grid;
        if (staggeredGrid != null) {
            arrayList.add("staggered_grid=" + staggeredGrid);
        }
        MediaInfoLayoutCard mediaInfoLayoutCard = this.media_info_layout_card;
        if (mediaInfoLayoutCard != null) {
            arrayList.add("media_info_layout_card=" + mediaInfoLayoutCard);
        }
        TopPicksCard topPicksCard = this.top_picks_card;
        if (topPicksCard != null) {
            arrayList.add("top_picks_card=" + topPicksCard);
        }
        ItemCollectionWithBannerCard itemCollectionWithBannerCard = this.item_collection_with_banner_card;
        if (itemCollectionWithBannerCard != null) {
            arrayList.add("item_collection_with_banner_card=" + itemCollectionWithBannerCard);
        }
        StackedItemCollectionWithBannerCard stackedItemCollectionWithBannerCard = this.stacked_item_collection_with_banner_card;
        if (stackedItemCollectionWithBannerCard != null) {
            arrayList.add("stacked_item_collection_with_banner_card=" + stackedItemCollectionWithBannerCard);
        }
        UserPassWidget userPassWidget = this.user_pass_widget;
        if (userPassWidget != null) {
            arrayList.add("user_pass_widget=" + userPassWidget);
        }
        com.swiggy.gandalf.widgets.v2.ThemeConfig themeConfig = this.theme_config;
        if (themeConfig != null) {
            arrayList.add("theme_config=" + themeConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "ClusterCard{", "}", null, 56);
    }

    public ClusterCard() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public ClusterCard(StaggeredGrid staggeredGrid, MediaInfoLayoutCard mediaInfoLayoutCard, TopPicksCard topPicksCard, ItemCollectionWithBannerCard itemCollectionWithBannerCard, StackedItemCollectionWithBannerCard stackedItemCollectionWithBannerCard, UserPassWidget userPassWidget, com.swiggy.gandalf.widgets.v2.ThemeConfig themeConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.staggered_grid = staggeredGrid;
        this.media_info_layout_card = mediaInfoLayoutCard;
        this.top_picks_card = topPicksCard;
        this.item_collection_with_banner_card = itemCollectionWithBannerCard;
        this.stacked_item_collection_with_banner_card = stackedItemCollectionWithBannerCard;
        this.user_pass_widget = userPassWidget;
        this.theme_config = themeConfig;
        if (Internal.countNonNull(staggeredGrid, mediaInfoLayoutCard, topPicksCard, itemCollectionWithBannerCard, stackedItemCollectionWithBannerCard, userPassWidget) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of staggered_grid, media_info_layout_card, top_picks_card, item_collection_with_banner_card, stacked_item_collection_with_banner_card, user_pass_widget may be non-null");
        throw null;
    }
}
