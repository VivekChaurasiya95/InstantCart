package com.swiggy.im.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0017\u0018\u0019B7\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/swiggy/im/v1/TopPicksCard;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/im/v1/TopPicksCard$TopPicksInfoCard;", "cards", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/im/v1/TopPicksCard$ViewType;", "view_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/im/v1/TopPicksCard$ViewType;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/im/v1/TopPicksCard$ViewType;", "getView_type", "()Lcom/swiggy/im/v1/TopPicksCard$ViewType;", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "TopPicksInfoCard", "ViewType", "Tag", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TopPicksCard extends Message {

    @NotNull
    public static final ProtoAdapter<TopPicksCard> ADAPTER = new t5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TopPicksCard.class), "type.googleapis.com/swiggy.im.v1.TopPicksCard", Syntax.PROTO_3, null, "swiggy/im/v1/top_picks_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.TopPicksCard$TopPicksInfoCard#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<TopPicksInfoCard> cards;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ImageInfoLayoutCard.ItemStyle style;

    @WireField(adapter = "com.swiggy.im.v1.TopPicksCard$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final ViewType view_type;

    public TopPicksCard(List list, ImageInfoLayoutCard.ItemStyle itemStyle, ViewType viewType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : itemStyle, (i2 & 4) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static TopPicksCard a(TopPicksCard topPicksCard, List list, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString) {
        ViewType viewType = topPicksCard.view_type;
        topPicksCard.getClass();
        return new TopPicksCard(list, itemStyle, viewType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TopPicksCard)) {
            return false;
        }
        TopPicksCard topPicksCard = (TopPicksCard) obj;
        return Intrinsics.e(unknownFields(), topPicksCard.unknownFields()) && Intrinsics.e(this.cards, topPicksCard.cards) && Intrinsics.e(this.style, topPicksCard.style) && Intrinsics.e(this.view_type, topPicksCard.view_type);
    }

    @NotNull
    public final List<TopPicksInfoCard> getCards() {
        return this.cards;
    }

    public final ImageInfoLayoutCard.ItemStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final ViewType getView_type() {
        return this.view_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.cards);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        int iHashCode = this.view_type.hashCode() + ((iD + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.cards.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("cards=", arrayList, this.cards);
        }
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("style=", itemStyle, arrayList);
        }
        arrayList.add("view_type=" + this.view_type);
        return CollectionsKt.b0(arrayList, ", ", "TopPicksCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/TopPicksCard$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_TOP_PICKS_CARD_V1", "VIEW_TYPE_TOP_PICKS_CARD_V2", "Unrecognized", "Lcom/swiggy/im/v1/TopPicksCard$ViewType$Unrecognized;", "Lcom/swiggy/im/v1/TopPicksCard$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/im/v1/TopPicksCard$ViewType$VIEW_TYPE_TOP_PICKS_CARD_V1;", "Lcom/swiggy/im/v1/TopPicksCard$ViewType$VIEW_TYPE_TOP_PICKS_CARD_V2;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ViewType> ADAPTER = new x5(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26876a;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/TopPicksCard$ViewType$Unrecognized;", "Lcom/swiggy/im/v1/TopPicksCard$ViewType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends ViewType {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.im.v1.TopPicksCard.ViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27061a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/TopPicksCard$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/im/v1/TopPicksCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_INVALID extends ViewType {

            @NotNull
            public static final VIEW_TYPE_INVALID INSTANCE = new VIEW_TYPE_INVALID();

            private VIEW_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_INVALID);
            }

            public final int hashCode() {
                return -32181848;
            }

            public final String toString() {
                return "VIEW_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/TopPicksCard$ViewType$VIEW_TYPE_TOP_PICKS_CARD_V1;", "Lcom/swiggy/im/v1/TopPicksCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_TOP_PICKS_CARD_V1 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_TOP_PICKS_CARD_V1 INSTANCE = new VIEW_TYPE_TOP_PICKS_CARD_V1();

            private VIEW_TYPE_TOP_PICKS_CARD_V1() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_TOP_PICKS_CARD_V1);
            }

            public final int hashCode() {
                return -832299964;
            }

            public final String toString() {
                return "VIEW_TYPE_TOP_PICKS_CARD_V1";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/TopPicksCard$ViewType$VIEW_TYPE_TOP_PICKS_CARD_V2;", "Lcom/swiggy/im/v1/TopPicksCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_TOP_PICKS_CARD_V2 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_TOP_PICKS_CARD_V2 INSTANCE = new VIEW_TYPE_TOP_PICKS_CARD_V2();

            private VIEW_TYPE_TOP_PICKS_CARD_V2() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_TOP_PICKS_CARD_V2);
            }

            public final int hashCode() {
                return -832299963;
            }

            public final String toString() {
                return "VIEW_TYPE_TOP_PICKS_CARD_V2";
            }
        }

        private ViewType(int i2) {
            this.f26876a = i2;
        }

        @NotNull
        public static final ViewType fromValue(int i2) {
            if (i2 == 0) {
                return VIEW_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : VIEW_TYPE_TOP_PICKS_CARD_V2.INSTANCE;
            }
            return VIEW_TYPE_TOP_PICKS_CARD_V1.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27061a() {
            return this.f26876a;
        }

        public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 BK\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/swiggy/im/v1/TopPicksCard$TopPicksInfoCard;", "Lcom/squareup/wire/Message;", "", "", "image_id", "Lcom/swiggy/im/v1/Item;", "item", "Lcom/swiggy/im/v1/TopPicksCard$Tag;", "tag", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "media", "Lcom/swiggy/im/v1/TopPicksCard$TopPicksInfoCard$TopPicksThemeConfig;", "top_picks_theme_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/im/v1/Item;Lcom/swiggy/im/v1/TopPicksCard$Tag;Lcom/swiggy/gandalf/widgets/v2/MediaConfig;Lcom/swiggy/im/v1/TopPicksCard$TopPicksInfoCard$TopPicksThemeConfig;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "Lcom/swiggy/im/v1/Item;", "getItem", "()Lcom/swiggy/im/v1/Item;", "Lcom/swiggy/im/v1/TopPicksCard$Tag;", "getTag", "()Lcom/swiggy/im/v1/TopPicksCard$Tag;", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "getMedia", "()Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "Lcom/swiggy/im/v1/TopPicksCard$TopPicksInfoCard$TopPicksThemeConfig;", "getTop_picks_theme_config", "()Lcom/swiggy/im/v1/TopPicksCard$TopPicksInfoCard$TopPicksThemeConfig;", "TopPicksThemeConfig", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TopPicksInfoCard extends Message {

        @NotNull
        public static final ProtoAdapter<TopPicksInfoCard> ADAPTER = new v5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TopPicksInfoCard.class), "type.googleapis.com/swiggy.im.v1.TopPicksCard.TopPicksInfoCard", Syntax.PROTO_3, null, "swiggy/im/v1/top_picks_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.swiggy.im.v1.Item#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Item item;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaConfig#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final MediaConfig media;

        @WireField(adapter = "com.swiggy.im.v1.TopPicksCard$Tag#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Tag tag;

        @WireField(adapter = "com.swiggy.im.v1.TopPicksCard$TopPicksInfoCard$TopPicksThemeConfig#ADAPTER", jsonName = "topPicksThemeConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final TopPicksThemeConfig top_picks_theme_config;

        public /* synthetic */ TopPicksInfoCard(String str, Item item, Tag tag, MediaConfig mediaConfig, TopPicksThemeConfig topPicksThemeConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : item, (i2 & 4) != 0 ? null : tag, (i2 & 8) != 0 ? null : mediaConfig, (i2 & 16) != 0 ? null : topPicksThemeConfig, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static TopPicksInfoCard a(TopPicksInfoCard topPicksInfoCard, Item item, Tag tag, MediaConfig mediaConfig, TopPicksThemeConfig topPicksThemeConfig, ByteString byteString) {
            String str = topPicksInfoCard.image_id;
            topPicksInfoCard.getClass();
            return new TopPicksInfoCard(str, item, tag, mediaConfig, topPicksThemeConfig, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TopPicksInfoCard)) {
                return false;
            }
            TopPicksInfoCard topPicksInfoCard = (TopPicksInfoCard) obj;
            return Intrinsics.e(unknownFields(), topPicksInfoCard.unknownFields()) && Intrinsics.e(this.image_id, topPicksInfoCard.image_id) && Intrinsics.e(this.item, topPicksInfoCard.item) && Intrinsics.e(this.tag, topPicksInfoCard.tag) && Intrinsics.e(this.media, topPicksInfoCard.media) && Intrinsics.e(this.top_picks_theme_config, topPicksInfoCard.top_picks_theme_config);
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        public final Item getItem() {
            return this.item;
        }

        public final MediaConfig getMedia() {
            return this.media;
        }

        public final Tag getTag() {
            return this.tag;
        }

        public final TopPicksThemeConfig getTop_picks_theme_config() {
            return this.top_picks_theme_config;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image_id);
            Item item = this.item;
            int iHashCode = (iB + (item != null ? item.hashCode() : 0)) * 37;
            Tag tag = this.tag;
            int iHashCode2 = (iHashCode + (tag != null ? tag.hashCode() : 0)) * 37;
            MediaConfig mediaConfig = this.media;
            int iHashCode3 = (iHashCode2 + (mediaConfig != null ? mediaConfig.hashCode() : 0)) * 37;
            TopPicksThemeConfig topPicksThemeConfig = this.top_picks_theme_config;
            int iHashCode4 = iHashCode3 + (topPicksThemeConfig != null ? topPicksThemeConfig.hashCode() : 0);
            this.hashCode = iHashCode4;
            return iHashCode4;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            Item item = this.item;
            if (item != null) {
                arrayList.add("item=" + item);
            }
            Tag tag = this.tag;
            if (tag != null) {
                arrayList.add("tag=" + tag);
            }
            MediaConfig mediaConfig = this.media;
            if (mediaConfig != null) {
                arrayList.add("media=" + mediaConfig);
            }
            TopPicksThemeConfig topPicksThemeConfig = this.top_picks_theme_config;
            if (topPicksThemeConfig != null) {
                arrayList.add("top_picks_theme_config=" + topPicksThemeConfig);
            }
            return CollectionsKt.b0(arrayList, ", ", "TopPicksInfoCard{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/im/v1/TopPicksCard$TopPicksInfoCard$TopPicksThemeConfig;", "Lcom/squareup/wire/Message;", "", "", "title_color", "offer_price_color", "mrp_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle_color", "()Ljava/lang/String;", "getOffer_price_color", "getMrp_color", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class TopPicksThemeConfig extends Message {

            @NotNull
            public static final ProtoAdapter<TopPicksThemeConfig> ADAPTER = new w5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TopPicksThemeConfig.class), "type.googleapis.com/swiggy.im.v1.TopPicksCard.TopPicksInfoCard.TopPicksThemeConfig", Syntax.PROTO_3, null, "swiggy/im/v1/top_picks_card.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "mrpColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String mrp_color;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerPriceColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String offer_price_color;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String title_color;

            public /* synthetic */ TopPicksThemeConfig(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
            }

            public static TopPicksThemeConfig a(TopPicksThemeConfig topPicksThemeConfig, ByteString byteString) {
                String str = topPicksThemeConfig.title_color;
                String str2 = topPicksThemeConfig.offer_price_color;
                String str3 = topPicksThemeConfig.mrp_color;
                topPicksThemeConfig.getClass();
                return new TopPicksThemeConfig(str, str2, str3, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof TopPicksThemeConfig)) {
                    return false;
                }
                TopPicksThemeConfig topPicksThemeConfig = (TopPicksThemeConfig) obj;
                return Intrinsics.e(unknownFields(), topPicksThemeConfig.unknownFields()) && Intrinsics.e(this.title_color, topPicksThemeConfig.title_color) && Intrinsics.e(this.offer_price_color, topPicksThemeConfig.offer_price_color) && Intrinsics.e(this.mrp_color, topPicksThemeConfig.mrp_color);
            }

            @NotNull
            public final String getMrp_color() {
                return this.mrp_color;
            }

            @NotNull
            public final String getOffer_price_color() {
                return this.offer_price_color;
            }

            @NotNull
            public final String getTitle_color() {
                return this.title_color;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = this.mrp_color.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title_color), 37, this.offer_price_color);
                this.hashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.squareup.wire.Message
            public final /* synthetic */ Message.Builder newBuilder() {
                throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
            }

            @Override // com.squareup.wire.Message
            public final String toString() {
                ArrayList arrayList = new ArrayList();
                com.google.android.gms.internal.ads.a.v("title_color=", Internal.sanitize(this.title_color), arrayList);
                com.google.android.gms.internal.ads.a.v("offer_price_color=", Internal.sanitize(this.offer_price_color), arrayList);
                com.google.android.gms.internal.ads.a.v("mrp_color=", Internal.sanitize(this.mrp_color), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "TopPicksThemeConfig{", "}", null, 56);
            }

            public TopPicksThemeConfig() {
                this(null, null, null, null, 15, null);
            }

            public TopPicksThemeConfig(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.title_color = str;
                this.offer_price_color = str2;
                this.mrp_color = str3;
            }
        }

        public TopPicksInfoCard() {
            this(null, null, null, null, null, null, 63, null);
        }

        public TopPicksInfoCard(@NotNull String str, Item item, Tag tag, MediaConfig mediaConfig, TopPicksThemeConfig topPicksThemeConfig, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.image_id = str;
            this.item = item;
            this.tag = tag;
            this.media = mediaConfig;
            this.top_picks_theme_config = topPicksThemeConfig;
        }
    }

    public TopPicksCard(@NotNull List<TopPicksInfoCard> list, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull ViewType viewType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.style = itemStyle;
        this.view_type = viewType;
        this.cards = Internal.immutableCopyOf("cards", list);
    }

    public TopPicksCard() {
        this(null, null, null, null, 15, null);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/swiggy/im/v1/TopPicksCard$Tag;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "text_color", "text_style", "background_color", "border_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText_color", "getText_style", "getBackground_color", "getBorder_color", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Tag extends Message {

        @NotNull
        public static final ProtoAdapter<Tag> ADAPTER = new u5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Tag.class), "type.googleapis.com/swiggy.im.v1.TopPicksCard.Tag", Syntax.PROTO_3, null, "swiggy/im/v1/top_picks_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "borderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String border_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String text_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String text_style;

        public /* synthetic */ Tag(String str, String str2, String str3, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static Tag a(Tag tag, ByteString byteString) {
            String str = tag.text;
            String str2 = tag.text_color;
            String str3 = tag.text_style;
            String str4 = tag.background_color;
            String str5 = tag.border_color;
            tag.getClass();
            return new Tag(str, str2, str3, str4, str5, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Tag)) {
                return false;
            }
            Tag tag = (Tag) obj;
            return Intrinsics.e(unknownFields(), tag.unknownFields()) && Intrinsics.e(this.text, tag.text) && Intrinsics.e(this.text_color, tag.text_color) && Intrinsics.e(this.text_style, tag.text_style) && Intrinsics.e(this.background_color, tag.background_color) && Intrinsics.e(this.border_color, tag.border_color);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        @NotNull
        public final String getBorder_color() {
            return this.border_color;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        @NotNull
        public final String getText_style() {
            return this.text_style;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.border_color.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.text_color), 37, this.text_style), 37, this.background_color);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("text_style=", Internal.sanitize(this.text_style), arrayList);
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            com.google.android.gms.internal.ads.a.v("border_color=", Internal.sanitize(this.border_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Tag{", "}", null, 56);
        }

        public Tag() {
            this(null, null, null, null, null, null, 63, null);
        }

        public Tag(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = str;
            this.text_color = str2;
            this.text_style = str3;
            this.background_color = str4;
            this.border_color = str5;
        }
    }
}
