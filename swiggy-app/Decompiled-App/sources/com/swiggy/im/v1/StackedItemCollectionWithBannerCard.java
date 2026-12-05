package com.swiggy.im.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fBU\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001e\u0010\u001d¨\u0006 "}, d2 = {"Lcom/swiggy/im/v1/StackedItemCollectionWithBannerCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "media_config", "", "Lcom/swiggy/im/v1/StackedItemCollectionWithBannerCard$Tab;", "tabs", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "border_style", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "dynamic_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/MediaConfig;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "getMedia_config", "()Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "getBorder_style", "()Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "Ljava/util/List;", "getTabs", "()Ljava/util/List;", "getDynamic_info", "Tab", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedItemCollectionWithBannerCard extends Message {

    @NotNull
    public static final ProtoAdapter<StackedItemCollectionWithBannerCard> ADAPTER = new y4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedItemCollectionWithBannerCard.class), "type.googleapis.com/swiggy.im.v1.StackedItemCollectionWithBannerCard", Syntax.PROTO_3, null, "swiggy/im/v1/stacked_item_collection_with_banner_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", jsonName = "borderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final BorderStyle border_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfoV2#ADAPTER", jsonName = "dynamicInfo", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<DynamicInfoV2> dynamic_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaConfig#ADAPTER", jsonName = "mediaConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final MediaConfig media_config;

    @WireField(adapter = "com.swiggy.im.v1.StackedItemCollectionWithBannerCard$Tab#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Tab> tabs;

    public StackedItemCollectionWithBannerCard(MediaConfig mediaConfig, List list, Analytics analytics, BorderStyle borderStyle, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : mediaConfig, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : analytics, (i2 & 8) != 0 ? null : borderStyle, (i2 & 16) != 0 ? EmptyList.f87280a : list2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackedItemCollectionWithBannerCard)) {
            return false;
        }
        StackedItemCollectionWithBannerCard stackedItemCollectionWithBannerCard = (StackedItemCollectionWithBannerCard) obj;
        return Intrinsics.e(unknownFields(), stackedItemCollectionWithBannerCard.unknownFields()) && Intrinsics.e(this.media_config, stackedItemCollectionWithBannerCard.media_config) && Intrinsics.e(this.tabs, stackedItemCollectionWithBannerCard.tabs) && Intrinsics.e(this.analytics, stackedItemCollectionWithBannerCard.analytics) && Intrinsics.e(this.border_style, stackedItemCollectionWithBannerCard.border_style) && Intrinsics.e(this.dynamic_info, stackedItemCollectionWithBannerCard.dynamic_info);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final BorderStyle getBorder_style() {
        return this.border_style;
    }

    @NotNull
    public final List<DynamicInfoV2> getDynamic_info() {
        return this.dynamic_info;
    }

    public final MediaConfig getMedia_config() {
        return this.media_config;
    }

    @NotNull
    public final List<Tab> getTabs() {
        return this.tabs;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        MediaConfig mediaConfig = this.media_config;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (mediaConfig != null ? mediaConfig.hashCode() : 0)) * 37, 37, this.tabs);
        Analytics analytics = this.analytics;
        int iHashCode2 = (iD + (analytics != null ? analytics.hashCode() : 0)) * 37;
        BorderStyle borderStyle = this.border_style;
        int iHashCode3 = this.dynamic_info.hashCode() + ((iHashCode2 + (borderStyle != null ? borderStyle.hashCode() : 0)) * 37);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        MediaConfig mediaConfig = this.media_config;
        if (mediaConfig != null) {
            arrayList.add("media_config=" + mediaConfig);
        }
        if (!this.tabs.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("tabs=", arrayList, this.tabs);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        BorderStyle borderStyle = this.border_style;
        if (borderStyle != null) {
            arrayList.add("border_style=" + borderStyle);
        }
        if (!this.dynamic_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dynamic_info=", arrayList, this.dynamic_info);
        }
        return CollectionsKt.b0(arrayList, ", ", "StackedItemCollectionWithBannerCard{", "}", null, 56);
    }

    public StackedItemCollectionWithBannerCard() {
        this(null, null, null, null, null, null, 63, null);
    }

    public StackedItemCollectionWithBannerCard(MediaConfig mediaConfig, @NotNull List<Tab> list, Analytics analytics, BorderStyle borderStyle, @NotNull List<DynamicInfoV2> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.media_config = mediaConfig;
        this.analytics = analytics;
        this.border_style = borderStyle;
        this.tabs = Internal.immutableCopyOf("tabs", list);
        this.dynamic_info = Internal.immutableCopyOf("dynamic_info", list2);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B]\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/swiggy/im/v1/StackedItemCollectionWithBannerCard$Tab;", "Lcom/squareup/wire/Message;", "", "", "id", "", "selected", "name", "Lcom/swiggy/im/v1/TabStyle;", ComposeSessionReplayConstants.CSS.STYLE, "deep_link", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/im/v1/ItemCollectionWithBannerCard;", FirebaseAnalytics.Param.CONTENT, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lcom/swiggy/im/v1/TabStyle;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/im/v1/ItemCollectionWithBannerCard;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Z", "getSelected", "()Z", "getName", "Lcom/swiggy/im/v1/TabStyle;", "getStyle", "()Lcom/swiggy/im/v1/TabStyle;", "getDeep_link", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/im/v1/ItemCollectionWithBannerCard;", "getContent", "()Lcom/swiggy/im/v1/ItemCollectionWithBannerCard;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Tab extends Message {

        @NotNull
        public static final ProtoAdapter<Tab> ADAPTER = new z4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Tab.class), "type.googleapis.com/swiggy.im.v1.StackedItemCollectionWithBannerCard.Tab", Syntax.PROTO_3, null, "swiggy/im/v1/stacked_item_collection_with_banner_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Analytics analytics;

        @WireField(adapter = "com.swiggy.im.v1.ItemCollectionWithBannerCard#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final ItemCollectionWithBannerCard content;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "deepLink", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String deep_link;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final boolean selected;

        @WireField(adapter = "com.swiggy.im.v1.TabStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final TabStyle style;

        public /* synthetic */ Tab(String str, boolean z, String str2, TabStyle tabStyle, String str3, Analytics analytics, ItemCollectionWithBannerCard itemCollectionWithBannerCard, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : tabStyle, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? null : itemCollectionWithBannerCard, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
        }

        public static Tab a(Tab tab, TabStyle tabStyle, Analytics analytics, ItemCollectionWithBannerCard itemCollectionWithBannerCard, ByteString byteString) {
            String str = tab.id;
            boolean z = tab.selected;
            String str2 = tab.name;
            String str3 = tab.deep_link;
            tab.getClass();
            return new Tab(str, z, str2, tabStyle, str3, analytics, itemCollectionWithBannerCard, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Tab)) {
                return false;
            }
            Tab tab = (Tab) obj;
            return Intrinsics.e(unknownFields(), tab.unknownFields()) && Intrinsics.e(this.id, tab.id) && this.selected == tab.selected && Intrinsics.e(this.name, tab.name) && Intrinsics.e(this.style, tab.style) && Intrinsics.e(this.deep_link, tab.deep_link) && Intrinsics.e(this.analytics, tab.analytics) && Intrinsics.e(this.content, tab.content);
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public final ItemCollectionWithBannerCard getContent() {
            return this.content;
        }

        @NotNull
        public final String getDeep_link() {
            return this.deep_link;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        public final TabStyle getStyle() {
            return this.style;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.selected), 37, this.name);
            TabStyle tabStyle = this.style;
            int iB2 = defpackage.w.b((iB + (tabStyle != null ? tabStyle.hashCode() : 0)) * 37, 37, this.deep_link);
            Analytics analytics = this.analytics;
            int iHashCode = (iB2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
            ItemCollectionWithBannerCard itemCollectionWithBannerCard = this.content;
            int iHashCode2 = iHashCode + (itemCollectionWithBannerCard != null ? itemCollectionWithBannerCard.hashCode() : 0);
            this.hashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.appsflyer.internal.k.y("selected=", arrayList, this.selected);
            com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
            TabStyle tabStyle = this.style;
            if (tabStyle != null) {
                arrayList.add("style=" + tabStyle);
            }
            com.google.android.gms.internal.ads.a.v("deep_link=", Internal.sanitize(this.deep_link), arrayList);
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            ItemCollectionWithBannerCard itemCollectionWithBannerCard = this.content;
            if (itemCollectionWithBannerCard != null) {
                arrayList.add("content=" + itemCollectionWithBannerCard);
            }
            return CollectionsKt.b0(arrayList, ", ", "Tab{", "}", null, 56);
        }

        public Tab() {
            this(null, false, null, null, null, null, null, null, 255, null);
        }

        public Tab(@NotNull String str, boolean z, @NotNull String str2, TabStyle tabStyle, @NotNull String str3, Analytics analytics, ItemCollectionWithBannerCard itemCollectionWithBannerCard, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.id = str;
            this.selected = z;
            this.name = str2;
            this.style = tabStyle;
            this.deep_link = str3;
            this.analytics = analytics;
            this.content = itemCollectionWithBannerCard;
        }
    }
}
