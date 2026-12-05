package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0017\u0018B7\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ItemBanner;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/ItemBanner$ItemScrollConfig;", "scroll_config", "", "text_color", "", "Lcom/swiggy/gandalf/widgets/v2/ItemBanner$Item;", FirebaseAnalytics.Param.ITEMS, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/ItemBanner$ItemScrollConfig;Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ItemBanner$ItemScrollConfig;", "getScroll_config", "()Lcom/swiggy/gandalf/widgets/v2/ItemBanner$ItemScrollConfig;", "Ljava/lang/String;", "getText_color", "()Ljava/lang/String;", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "ItemScrollConfig", "Item", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemBanner extends Message {

    @NotNull
    public static final ProtoAdapter<ItemBanner> ADAPTER = new ec(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemBanner.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ItemBanner", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/item_banner.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ItemBanner$Item#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<Item> items;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ItemBanner$ItemScrollConfig#ADAPTER", jsonName = "scrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final ItemScrollConfig scroll_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text_color;

    public ItemBanner(ItemScrollConfig itemScrollConfig, String str, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : itemScrollConfig, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static ItemBanner a(ItemBanner itemBanner, ItemScrollConfig itemScrollConfig, List list, ByteString byteString) {
        String str = itemBanner.text_color;
        itemBanner.getClass();
        return new ItemBanner(itemScrollConfig, str, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemBanner)) {
            return false;
        }
        ItemBanner itemBanner = (ItemBanner) obj;
        return Intrinsics.e(unknownFields(), itemBanner.unknownFields()) && Intrinsics.e(this.scroll_config, itemBanner.scroll_config) && Intrinsics.e(this.text_color, itemBanner.text_color) && Intrinsics.e(this.items, itemBanner.items);
    }

    @NotNull
    public final List<Item> getItems() {
        return this.items;
    }

    public final ItemScrollConfig getScroll_config() {
        return this.scroll_config;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ItemScrollConfig itemScrollConfig = this.scroll_config;
        int iHashCode2 = this.items.hashCode() + defpackage.w.b((iHashCode + (itemScrollConfig != null ? itemScrollConfig.hashCode() : 0)) * 37, 37, this.text_color);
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
        ItemScrollConfig itemScrollConfig = this.scroll_config;
        if (itemScrollConfig != null) {
            arrayList.add("scroll_config=" + itemScrollConfig);
        }
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        return CollectionsKt.b0(arrayList, ", ", "ItemBanner{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u0004\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ItemBanner$ItemScrollConfig;", "Lcom/squareup/wire/Message;", "", "", "is_scroll_enabled", "", "auto_scroll_duration", "", "num_of_auto_scrolls", "Lokio/ByteString;", "unknownFields", "<init>", "(ZJILokio/ByteString;)V", "Z", "()Z", "J", "getAuto_scroll_duration", "()J", "I", "getNum_of_auto_scrolls", "()I", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ItemScrollConfig extends Message {

        @NotNull
        public static final ProtoAdapter<ItemScrollConfig> ADAPTER = new gc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemScrollConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ItemBanner.ItemScrollConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/item_banner.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "autoScrollDuration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final long auto_scroll_duration;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isScrollEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean is_scroll_enabled;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "numOfAutoScrolls", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int num_of_auto_scrolls;

        public /* synthetic */ ItemScrollConfig(boolean z, long j2, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? 0L : j2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static ItemScrollConfig a(ItemScrollConfig itemScrollConfig, ByteString byteString) {
            boolean z = itemScrollConfig.is_scroll_enabled;
            long j2 = itemScrollConfig.auto_scroll_duration;
            int i2 = itemScrollConfig.num_of_auto_scrolls;
            itemScrollConfig.getClass();
            return new ItemScrollConfig(z, j2, i2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ItemScrollConfig)) {
                return false;
            }
            ItemScrollConfig itemScrollConfig = (ItemScrollConfig) obj;
            return Intrinsics.e(unknownFields(), itemScrollConfig.unknownFields()) && this.is_scroll_enabled == itemScrollConfig.is_scroll_enabled && this.auto_scroll_duration == itemScrollConfig.auto_scroll_duration && this.num_of_auto_scrolls == itemScrollConfig.num_of_auto_scrolls;
        }

        public final long getAuto_scroll_duration() {
            return this.auto_scroll_duration;
        }

        public final int getNum_of_auto_scrolls() {
            return this.num_of_auto_scrolls;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Integer.hashCode(this.num_of_auto_scrolls) + androidx.camera.camera2.internal.l.c(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_scroll_enabled), 37, this.auto_scroll_duration);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        /* JADX INFO: renamed from: is_scroll_enabled, reason: from getter */
        public final boolean getIs_scroll_enabled() {
            return this.is_scroll_enabled;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.appsflyer.internal.k.y("is_scroll_enabled=", arrayList, this.is_scroll_enabled);
            com.google.android.gms.internal.ads.a.o(this.auto_scroll_duration, "auto_scroll_duration=", arrayList);
            com.appsflyer.internal.k.q(this.num_of_auto_scrolls, "num_of_auto_scrolls=", arrayList);
            return CollectionsKt.b0(arrayList, ", ", "ItemScrollConfig{", "}", null, 56);
        }

        public ItemScrollConfig() {
            this(false, 0L, 0, null, 15, null);
        }

        public ItemScrollConfig(boolean z, long j2, int i2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.is_scroll_enabled = z;
            this.auto_scroll_duration = j2;
            this.num_of_auto_scrolls = i2;
        }
    }

    public ItemBanner() {
        this(null, null, null, null, 15, null);
    }

    public ItemBanner(ItemScrollConfig itemScrollConfig, @NotNull String str, @NotNull List<Item> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.scroll_config = itemScrollConfig;
        this.text_color = str;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ItemBanner$Item;", "Lcom/squareup/wire/Message;", "", "", "banner_id", "id", "image_id", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Lokio/ByteString;)V", "Ljava/lang/String;", "getBanner_id", "()Ljava/lang/String;", "getId", "getImage_id", "getText", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Item extends Message {

        @NotNull
        public static final ProtoAdapter<Item> ADAPTER = new fc(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Item.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ItemBanner.Item", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/item_banner.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final ImageInfoLayoutCard.Accessibility accessibility;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Cta action;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bannerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String banner_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String text;

        public /* synthetic */ Item(String str, String str2, String str3, String str4, Cta cta, ImageInfoLayoutCard.Accessibility accessibility, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? null : accessibility, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static Item a(Item item, Cta cta, ImageInfoLayoutCard.Accessibility accessibility, ByteString byteString) {
            String str = item.banner_id;
            String str2 = item.id;
            String str3 = item.image_id;
            String str4 = item.text;
            item.getClass();
            return new Item(str, str2, str3, str4, cta, accessibility, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Item)) {
                return false;
            }
            Item item = (Item) obj;
            return Intrinsics.e(unknownFields(), item.unknownFields()) && Intrinsics.e(this.banner_id, item.banner_id) && Intrinsics.e(this.id, item.id) && Intrinsics.e(this.image_id, item.image_id) && Intrinsics.e(this.text, item.text) && Intrinsics.e(this.action, item.action) && Intrinsics.e(this.accessibility, item.accessibility);
        }

        public final ImageInfoLayoutCard.Accessibility getAccessibility() {
            return this.accessibility;
        }

        public final Cta getAction() {
            return this.action;
        }

        @NotNull
        public final String getBanner_id() {
            return this.banner_id;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.banner_id), 37, this.id), 37, this.image_id), 37, this.text);
            Cta cta = this.action;
            int iHashCode = (iB + (cta != null ? cta.hashCode() : 0)) * 37;
            ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
            int iHashCode2 = iHashCode + (accessibility != null ? accessibility.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("banner_id=", Internal.sanitize(this.banner_id), arrayList);
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            Cta cta = this.action;
            if (cta != null) {
                com.appsflyer.internal.k.u("action=", cta, arrayList);
            }
            ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
            if (accessibility != null) {
                h.y("accessibility=", accessibility, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "Item{", "}", null, 56);
        }

        public Item() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public Item(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, Cta cta, ImageInfoLayoutCard.Accessibility accessibility, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.banner_id = str;
            this.id = str2;
            this.image_id = str3;
            this.text = str4;
            this.action = cta;
            this.accessibility = accessibility;
        }
    }
}
