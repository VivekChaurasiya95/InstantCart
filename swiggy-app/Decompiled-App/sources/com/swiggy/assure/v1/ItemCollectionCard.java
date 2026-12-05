package com.swiggy.assure.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.ThemeType;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0003&'(BY\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "view_type", "", "Lcom/swiggy/assure/v1/Item;", FirebaseAnalytics.Param.ITEMS, "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "item_style", "Lcom/swiggy/assure/v1/ItemCollectionCard$ThemedItemStyle;", "themed_item_style", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "theme_type", "Lcom/swiggy/assure/v1/VariantAttributesInfo;", "variant_attributes", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/assure/v1/ItemCollectionCard$ThemedItemStyle;Lcom/swiggy/gandalf/widgets/v2/ThemeType;Lcom/swiggy/assure/v1/VariantAttributesInfo;Lokio/ByteString;)V", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "getView_type", "()Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ThemedItemStyle;", "getThemed_item_style", "()Lcom/swiggy/assure/v1/ItemCollectionCard$ThemedItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "getTheme_type", "()Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "Lcom/swiggy/assure/v1/VariantAttributesInfo;", "getVariant_attributes", "()Lcom/swiggy/assure/v1/VariantAttributesInfo;", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "ViewType", "ThemedItemStyle", "VariantTheme", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemCollectionCard extends Message {

    @NotNull
    public static final ProtoAdapter<ItemCollectionCard> ADAPTER = new j(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemCollectionCard.class), "type.googleapis.com/swiggy.assure.v1.ItemCollectionCard", Syntax.PROTO_3, null, "swiggy/assure/v1/item_collection_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ImageInfoLayoutCard.ItemStyle item_style;

    @WireField(adapter = "com.swiggy.assure.v1.Item#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Item> items;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ThemeType#ADAPTER", jsonName = "themeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final ThemeType theme_type;

    @WireField(adapter = "com.swiggy.assure.v1.ItemCollectionCard$ThemedItemStyle#ADAPTER", jsonName = "themedItemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ThemedItemStyle themed_item_style;

    @WireField(adapter = "com.swiggy.assure.v1.VariantAttributesInfo#ADAPTER", jsonName = "variantAttributes", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final VariantAttributesInfo variant_attributes;

    @WireField(adapter = "com.swiggy.assure.v1.ItemCollectionCard$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final ViewType view_type;

    public ItemCollectionCard(ViewType viewType, List list, ImageInfoLayoutCard.ItemStyle itemStyle, ThemedItemStyle themedItemStyle, ThemeType themeType, VariantAttributesInfo variantAttributesInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : itemStyle, (i2 & 8) != 0 ? null : themedItemStyle, (i2 & 16) != 0 ? ThemeType.THEME_TYPE_INVALID.INSTANCE : themeType, (i2 & 32) != 0 ? null : variantAttributesInfo, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static ItemCollectionCard a(ItemCollectionCard itemCollectionCard, List list, ImageInfoLayoutCard.ItemStyle itemStyle, ThemedItemStyle themedItemStyle, VariantAttributesInfo variantAttributesInfo, ByteString byteString) {
        ViewType viewType = itemCollectionCard.view_type;
        ThemeType themeType = itemCollectionCard.theme_type;
        itemCollectionCard.getClass();
        return new ItemCollectionCard(viewType, list, itemStyle, themedItemStyle, themeType, variantAttributesInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemCollectionCard)) {
            return false;
        }
        ItemCollectionCard itemCollectionCard = (ItemCollectionCard) obj;
        return Intrinsics.e(unknownFields(), itemCollectionCard.unknownFields()) && Intrinsics.e(this.view_type, itemCollectionCard.view_type) && Intrinsics.e(this.items, itemCollectionCard.items) && Intrinsics.e(this.item_style, itemCollectionCard.item_style) && Intrinsics.e(this.themed_item_style, itemCollectionCard.themed_item_style) && Intrinsics.e(this.theme_type, itemCollectionCard.theme_type) && Intrinsics.e(this.variant_attributes, itemCollectionCard.variant_attributes);
    }

    public final ImageInfoLayoutCard.ItemStyle getItem_style() {
        return this.item_style;
    }

    @NotNull
    public final List<Item> getItems() {
        return this.items;
    }

    @NotNull
    public final ThemeType getTheme_type() {
        return this.theme_type;
    }

    public final ThemedItemStyle getThemed_item_style() {
        return this.themed_item_style;
    }

    public final VariantAttributesInfo getVariant_attributes() {
        return this.variant_attributes;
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
        int iD = androidx.camera.camera2.internal.l.d((this.view_type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.items);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        int iHashCode = (iD + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
        ThemedItemStyle themedItemStyle = this.themed_item_style;
        int iHashCode2 = (this.theme_type.hashCode() + ((iHashCode + (themedItemStyle != null ? themedItemStyle.hashCode() : 0)) * 37)) * 37;
        VariantAttributesInfo variantAttributesInfo = this.variant_attributes;
        int iHashCode3 = iHashCode2 + (variantAttributesInfo != null ? variantAttributesInfo.hashCode() : 0);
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
        arrayList.add("view_type=" + this.view_type);
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        ImageInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("item_style=", itemStyle, arrayList);
        }
        ThemedItemStyle themedItemStyle = this.themed_item_style;
        if (themedItemStyle != null) {
            arrayList.add("themed_item_style=" + themedItemStyle);
        }
        arrayList.add("theme_type=" + this.theme_type);
        VariantAttributesInfo variantAttributesInfo = this.variant_attributes;
        if (variantAttributesInfo != null) {
            arrayList.add("variant_attributes=" + variantAttributesInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "ItemCollectionCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme;", "Lcom/squareup/wire/Message;", "", "", "background_color", "Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "theme_mode", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode;Lokio/ByteString;)V", "Ljava/lang/String;", "getBackground_color", "()Ljava/lang/String;", "Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "getTheme_mode", "()Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "ThemeMode", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class VariantTheme extends Message {

        @NotNull
        public static final ProtoAdapter<VariantTheme> ADAPTER = new l(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VariantTheme.class), "type.googleapis.com/swiggy.assure.v1.ItemCollectionCard.VariantTheme", Syntax.PROTO_3, null, "swiggy/assure/v1/item_collection_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.swiggy.assure.v1.ItemCollectionCard$VariantTheme$ThemeMode#ADAPTER", jsonName = "themeMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final ThemeMode theme_mode;

        public /* synthetic */ VariantTheme(String str, ThemeMode themeMode, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? ThemeMode.THEME_MODE_INVALID.INSTANCE : themeMode, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static VariantTheme a(VariantTheme variantTheme, ByteString byteString) {
            String str = variantTheme.background_color;
            ThemeMode themeMode = variantTheme.theme_mode;
            variantTheme.getClass();
            return new VariantTheme(str, themeMode, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof VariantTheme)) {
                return false;
            }
            VariantTheme variantTheme = (VariantTheme) obj;
            return Intrinsics.e(unknownFields(), variantTheme.unknownFields()) && Intrinsics.e(this.background_color, variantTheme.background_color) && Intrinsics.e(this.theme_mode, variantTheme.theme_mode);
        }

        @NotNull
        public final String getBackground_color() {
            return this.background_color;
        }

        @NotNull
        public final ThemeMode getTheme_mode() {
            return this.theme_mode;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.theme_mode.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.background_color);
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
            com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
            arrayList.add("theme_mode=" + this.theme_mode);
            return CollectionsKt.b0(arrayList, ", ", "VariantTheme{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "THEME_MODE_INVALID", "THEME_MODE_LIGHT", "THEME_MODE_DARK", "Unrecognized", "Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode$THEME_MODE_DARK;", "Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode$THEME_MODE_INVALID;", "Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode$THEME_MODE_LIGHT;", "Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode$Unrecognized;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class ThemeMode implements WireEnum {

            @NotNull
            public static final ProtoAdapter<ThemeMode> ADAPTER = new m(kotlin.jvm.internal.q.a(ThemeMode.class), Syntax.PROTO_3, THEME_MODE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26642a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode$THEME_MODE_DARK;", "Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class THEME_MODE_DARK extends ThemeMode {

                @NotNull
                public static final THEME_MODE_DARK INSTANCE = new THEME_MODE_DARK();

                private THEME_MODE_DARK() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof THEME_MODE_DARK);
                }

                public final int hashCode() {
                    return -1090436284;
                }

                public final String toString() {
                    return "THEME_MODE_DARK";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode$THEME_MODE_INVALID;", "Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class THEME_MODE_INVALID extends ThemeMode {

                @NotNull
                public static final THEME_MODE_INVALID INSTANCE = new THEME_MODE_INVALID();

                private THEME_MODE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof THEME_MODE_INVALID);
                }

                public final int hashCode() {
                    return -1831475383;
                }

                public final String toString() {
                    return "THEME_MODE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode$THEME_MODE_LIGHT;", "Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class THEME_MODE_LIGHT extends ThemeMode {

                @NotNull
                public static final THEME_MODE_LIGHT INSTANCE = new THEME_MODE_LIGHT();

                private THEME_MODE_LIGHT() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof THEME_MODE_LIGHT);
                }

                public final int hashCode() {
                    return 563829480;
                }

                public final String toString() {
                    return "THEME_MODE_LIGHT";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode$Unrecognized;", "Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "", "value", "<init>", "(I)V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends ThemeMode {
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

                @Override // com.swiggy.assure.v1.ItemCollectionCard.VariantTheme.ThemeMode, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26643a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private ThemeMode(int i2) {
                this.f26642a = i2;
            }

            @NotNull
            public static final ThemeMode fromValue(int i2) {
                if (i2 == 0) {
                    return THEME_MODE_INVALID.INSTANCE;
                }
                if (i2 != 1) {
                    return i2 != 2 ? new Unrecognized(i2) : THEME_MODE_DARK.INSTANCE;
                }
                return THEME_MODE_LIGHT.INSTANCE;
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26643a() {
                return this.f26642a;
            }

            public /* synthetic */ ThemeMode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public VariantTheme() {
            this(null, null, null, 7, null);
        }

        public VariantTheme(@NotNull String str, @NotNull ThemeMode themeMode, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.background_color = str;
            this.theme_mode = themeMode;
        }
    }

    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0015\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001aB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0014\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-.¨\u0006/"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_OPEN_ITEM_COLLECTION", "VIEW_TYPE_YGTI", "VIEW_TYPE_FULL_WIDTH", "VIEW_TYPE_OPEN_ITEM_COLLECTION_V2", "VIEW_TYPE_YGTI_V2", "VIEW_TYPE_TOP_N_ITEMS", "VIEW_TYPE_THREE_COLUMN_CARD", "VIEW_TYPE_FULL_WIDTH_V2", "VIEW_TYPE_OPEN_ITEM_COLLECTION_V3", "VIEW_TYPE_OIC_V3_FULL_WIDTH", "VIEW_TYPE_YGTI_V3", "VIEW_TYPE_YGTI_CROSS_SELL", "VIEW_TYPE_SAVE_FOR_LATER", "VIEW_TYPE_YGTI_V4", "VIEW_TYPE_GIFTING_ITEM_SMALL", "VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION", "VIEW_TYPE_YGTI_V5", "VIEW_TYPE_STEAL_DEAL_ITEM", "Unrecognized", "Companion", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$Unrecognized;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_FULL_WIDTH;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_FULL_WIDTH_V2;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_GIFTING_ITEM_SMALL;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OIC_V3_FULL_WIDTH;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OPEN_ITEM_COLLECTION;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OPEN_ITEM_COLLECTION_V2;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OPEN_ITEM_COLLECTION_V3;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_SAVE_FOR_LATER;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_STEAL_DEAL_ITEM;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THREE_COLUMN_CARD;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_TOP_N_ITEMS;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_CROSS_SELL;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V2;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V3;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V4;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V5;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ViewType> ADAPTER = new n(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26643a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static ViewType a(int i2) {
                switch (i2) {
                    case 0:
                        return VIEW_TYPE_INVALID.INSTANCE;
                    case 1:
                        return VIEW_TYPE_OPEN_ITEM_COLLECTION.INSTANCE;
                    case 2:
                        return VIEW_TYPE_YGTI.INSTANCE;
                    case 3:
                        return VIEW_TYPE_FULL_WIDTH.INSTANCE;
                    case 4:
                        return VIEW_TYPE_OPEN_ITEM_COLLECTION_V2.INSTANCE;
                    case 5:
                        return VIEW_TYPE_YGTI_V2.INSTANCE;
                    case 6:
                        return VIEW_TYPE_TOP_N_ITEMS.INSTANCE;
                    case 7:
                        return VIEW_TYPE_THREE_COLUMN_CARD.INSTANCE;
                    case 8:
                        return VIEW_TYPE_FULL_WIDTH_V2.INSTANCE;
                    case 9:
                        return VIEW_TYPE_OPEN_ITEM_COLLECTION_V3.INSTANCE;
                    case 10:
                        return VIEW_TYPE_OIC_V3_FULL_WIDTH.INSTANCE;
                    case 11:
                        return VIEW_TYPE_YGTI_V3.INSTANCE;
                    case 12:
                        return VIEW_TYPE_YGTI_CROSS_SELL.INSTANCE;
                    case 13:
                        return VIEW_TYPE_SAVE_FOR_LATER.INSTANCE;
                    case 14:
                        return VIEW_TYPE_YGTI_V4.INSTANCE;
                    case 15:
                        return VIEW_TYPE_GIFTING_ITEM_SMALL.INSTANCE;
                    case 16:
                        return VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION.INSTANCE;
                    case 17:
                        return VIEW_TYPE_YGTI_V5.INSTANCE;
                    case 18:
                        return VIEW_TYPE_STEAL_DEAL_ITEM.INSTANCE;
                    default:
                        return new Unrecognized(i2);
                }
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$Unrecognized;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "", "value", "<init>", "(I)V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

            @Override // com.swiggy.assure.v1.ItemCollectionCard.ViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26643a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_FULL_WIDTH;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_FULL_WIDTH extends ViewType {

            @NotNull
            public static final VIEW_TYPE_FULL_WIDTH INSTANCE = new VIEW_TYPE_FULL_WIDTH();

            private VIEW_TYPE_FULL_WIDTH() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_FULL_WIDTH);
            }

            public final int hashCode() {
                return -1698050276;
            }

            public final String toString() {
                return "VIEW_TYPE_FULL_WIDTH";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_FULL_WIDTH_V2;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_FULL_WIDTH_V2 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_FULL_WIDTH_V2 INSTANCE = new VIEW_TYPE_FULL_WIDTH_V2();

            private VIEW_TYPE_FULL_WIDTH_V2() {
                super(8, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_FULL_WIDTH_V2);
            }

            public final int hashCode() {
                return -490866017;
            }

            public final String toString() {
                return "VIEW_TYPE_FULL_WIDTH_V2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_GIFTING_ITEM_SMALL;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_GIFTING_ITEM_SMALL extends ViewType {

            @NotNull
            public static final VIEW_TYPE_GIFTING_ITEM_SMALL INSTANCE = new VIEW_TYPE_GIFTING_ITEM_SMALL();

            private VIEW_TYPE_GIFTING_ITEM_SMALL() {
                super(15, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_GIFTING_ITEM_SMALL);
            }

            public final int hashCode() {
                return -1376530514;
            }

            public final String toString() {
                return "VIEW_TYPE_GIFTING_ITEM_SMALL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -905954191;
            }

            public final String toString() {
                return "VIEW_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OIC_V3_FULL_WIDTH;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_OIC_V3_FULL_WIDTH extends ViewType {

            @NotNull
            public static final VIEW_TYPE_OIC_V3_FULL_WIDTH INSTANCE = new VIEW_TYPE_OIC_V3_FULL_WIDTH();

            private VIEW_TYPE_OIC_V3_FULL_WIDTH() {
                super(10, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_OIC_V3_FULL_WIDTH);
            }

            public final int hashCode() {
                return 2058416348;
            }

            public final String toString() {
                return "VIEW_TYPE_OIC_V3_FULL_WIDTH";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OPEN_ITEM_COLLECTION;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_OPEN_ITEM_COLLECTION extends ViewType {

            @NotNull
            public static final VIEW_TYPE_OPEN_ITEM_COLLECTION INSTANCE = new VIEW_TYPE_OPEN_ITEM_COLLECTION();

            private VIEW_TYPE_OPEN_ITEM_COLLECTION() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_OPEN_ITEM_COLLECTION);
            }

            public final int hashCode() {
                return -1549480197;
            }

            public final String toString() {
                return "VIEW_TYPE_OPEN_ITEM_COLLECTION";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OPEN_ITEM_COLLECTION_V2;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_OPEN_ITEM_COLLECTION_V2 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_OPEN_ITEM_COLLECTION_V2 INSTANCE = new VIEW_TYPE_OPEN_ITEM_COLLECTION_V2();

            private VIEW_TYPE_OPEN_ITEM_COLLECTION_V2() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_OPEN_ITEM_COLLECTION_V2);
            }

            public final int hashCode() {
                return 1744042592;
            }

            public final String toString() {
                return "VIEW_TYPE_OPEN_ITEM_COLLECTION_V2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OPEN_ITEM_COLLECTION_V3;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_OPEN_ITEM_COLLECTION_V3 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_OPEN_ITEM_COLLECTION_V3 INSTANCE = new VIEW_TYPE_OPEN_ITEM_COLLECTION_V3();

            private VIEW_TYPE_OPEN_ITEM_COLLECTION_V3() {
                super(9, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_OPEN_ITEM_COLLECTION_V3);
            }

            public final int hashCode() {
                return 1744042593;
            }

            public final String toString() {
                return "VIEW_TYPE_OPEN_ITEM_COLLECTION_V3";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_SAVE_FOR_LATER;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_SAVE_FOR_LATER extends ViewType {

            @NotNull
            public static final VIEW_TYPE_SAVE_FOR_LATER INSTANCE = new VIEW_TYPE_SAVE_FOR_LATER();

            private VIEW_TYPE_SAVE_FOR_LATER() {
                super(13, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_SAVE_FOR_LATER);
            }

            public final int hashCode() {
                return 335189818;
            }

            public final String toString() {
                return "VIEW_TYPE_SAVE_FOR_LATER";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_STEAL_DEAL_ITEM;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_STEAL_DEAL_ITEM extends ViewType {

            @NotNull
            public static final VIEW_TYPE_STEAL_DEAL_ITEM INSTANCE = new VIEW_TYPE_STEAL_DEAL_ITEM();

            private VIEW_TYPE_STEAL_DEAL_ITEM() {
                super(18, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_STEAL_DEAL_ITEM);
            }

            public final int hashCode() {
                return 818807952;
            }

            public final String toString() {
                return "VIEW_TYPE_STEAL_DEAL_ITEM";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION extends ViewType {

            @NotNull
            public static final VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION INSTANCE = new VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION();

            private VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION() {
                super(16, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION);
            }

            public final int hashCode() {
                return -1544321293;
            }

            public final String toString() {
                return "VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THREE_COLUMN_CARD;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_THREE_COLUMN_CARD extends ViewType {

            @NotNull
            public static final VIEW_TYPE_THREE_COLUMN_CARD INSTANCE = new VIEW_TYPE_THREE_COLUMN_CARD();

            private VIEW_TYPE_THREE_COLUMN_CARD() {
                super(7, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_THREE_COLUMN_CARD);
            }

            public final int hashCode() {
                return -771748046;
            }

            public final String toString() {
                return "VIEW_TYPE_THREE_COLUMN_CARD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_TOP_N_ITEMS;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_TOP_N_ITEMS extends ViewType {

            @NotNull
            public static final VIEW_TYPE_TOP_N_ITEMS INSTANCE = new VIEW_TYPE_TOP_N_ITEMS();

            private VIEW_TYPE_TOP_N_ITEMS() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_TOP_N_ITEMS);
            }

            public final int hashCode() {
                return -1167775489;
            }

            public final String toString() {
                return "VIEW_TYPE_TOP_N_ITEMS";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_YGTI extends ViewType {

            @NotNull
            public static final VIEW_TYPE_YGTI INSTANCE = new VIEW_TYPE_YGTI();

            private VIEW_TYPE_YGTI() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_YGTI);
            }

            public final int hashCode() {
                return -792927831;
            }

            public final String toString() {
                return "VIEW_TYPE_YGTI";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_CROSS_SELL;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_YGTI_CROSS_SELL extends ViewType {

            @NotNull
            public static final VIEW_TYPE_YGTI_CROSS_SELL INSTANCE = new VIEW_TYPE_YGTI_CROSS_SELL();

            private VIEW_TYPE_YGTI_CROSS_SELL() {
                super(12, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_YGTI_CROSS_SELL);
            }

            public final int hashCode() {
                return 1317729383;
            }

            public final String toString() {
                return "VIEW_TYPE_YGTI_CROSS_SELL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V2;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_YGTI_V2 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_YGTI_V2 INSTANCE = new VIEW_TYPE_YGTI_V2();

            private VIEW_TYPE_YGTI_V2() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_YGTI_V2);
            }

            public final int hashCode() {
                return 207208690;
            }

            public final String toString() {
                return "VIEW_TYPE_YGTI_V2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V3;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_YGTI_V3 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_YGTI_V3 INSTANCE = new VIEW_TYPE_YGTI_V3();

            private VIEW_TYPE_YGTI_V3() {
                super(11, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_YGTI_V3);
            }

            public final int hashCode() {
                return 207208691;
            }

            public final String toString() {
                return "VIEW_TYPE_YGTI_V3";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V4;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_YGTI_V4 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_YGTI_V4 INSTANCE = new VIEW_TYPE_YGTI_V4();

            private VIEW_TYPE_YGTI_V4() {
                super(14, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_YGTI_V4);
            }

            public final int hashCode() {
                return 207208692;
            }

            public final String toString() {
                return "VIEW_TYPE_YGTI_V4";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V5;", "Lcom/swiggy/assure/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_YGTI_V5 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_YGTI_V5 INSTANCE = new VIEW_TYPE_YGTI_V5();

            private VIEW_TYPE_YGTI_V5() {
                super(17, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_YGTI_V5);
            }

            public final int hashCode() {
                return 207208693;
            }

            public final String toString() {
                return "VIEW_TYPE_YGTI_V5";
            }
        }

        private ViewType(int i2) {
            this.f26643a = i2;
        }

        @NotNull
        public static final ViewType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26643a() {
            return this.f26643a;
        }

        public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/swiggy/assure/v1/ItemCollectionCard$ThemedItemStyle;", "Lcom/squareup/wire/Message;", "", "", "cta_background_color", "cta_border_color", "item_description_color", "mrp_color", "offer_price_color", "Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme;", "variant_theme", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme;Lokio/ByteString;)V", "Ljava/lang/String;", "getCta_background_color", "()Ljava/lang/String;", "getCta_border_color", "getItem_description_color", "getMrp_color", "getOffer_price_color", "Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme;", "getVariant_theme", "()Lcom/swiggy/assure/v1/ItemCollectionCard$VariantTheme;", "assure"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ThemedItemStyle extends Message {

        @NotNull
        public static final ProtoAdapter<ThemedItemStyle> ADAPTER = new k(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ThemedItemStyle.class), "type.googleapis.com/swiggy.assure.v1.ItemCollectionCard.ThemedItemStyle", Syntax.PROTO_3, null, "swiggy/assure/v1/item_collection_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String cta_background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaBorderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String cta_border_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemDescriptionColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String item_description_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "mrpColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String mrp_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerPriceColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String offer_price_color;

        @WireField(adapter = "com.swiggy.assure.v1.ItemCollectionCard$VariantTheme#ADAPTER", jsonName = "variantTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final VariantTheme variant_theme;

        public /* synthetic */ ThemedItemStyle(String str, String str2, String str3, String str4, String str5, VariantTheme variantTheme, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? null : variantTheme, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static ThemedItemStyle a(ThemedItemStyle themedItemStyle, VariantTheme variantTheme, ByteString byteString) {
            String str = themedItemStyle.cta_background_color;
            String str2 = themedItemStyle.cta_border_color;
            String str3 = themedItemStyle.item_description_color;
            String str4 = themedItemStyle.mrp_color;
            String str5 = themedItemStyle.offer_price_color;
            themedItemStyle.getClass();
            return new ThemedItemStyle(str, str2, str3, str4, str5, variantTheme, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ThemedItemStyle)) {
                return false;
            }
            ThemedItemStyle themedItemStyle = (ThemedItemStyle) obj;
            return Intrinsics.e(unknownFields(), themedItemStyle.unknownFields()) && Intrinsics.e(this.cta_background_color, themedItemStyle.cta_background_color) && Intrinsics.e(this.cta_border_color, themedItemStyle.cta_border_color) && Intrinsics.e(this.item_description_color, themedItemStyle.item_description_color) && Intrinsics.e(this.mrp_color, themedItemStyle.mrp_color) && Intrinsics.e(this.offer_price_color, themedItemStyle.offer_price_color) && Intrinsics.e(this.variant_theme, themedItemStyle.variant_theme);
        }

        @NotNull
        public final String getCta_background_color() {
            return this.cta_background_color;
        }

        @NotNull
        public final String getCta_border_color() {
            return this.cta_border_color;
        }

        @NotNull
        public final String getItem_description_color() {
            return this.item_description_color;
        }

        @NotNull
        public final String getMrp_color() {
            return this.mrp_color;
        }

        @NotNull
        public final String getOffer_price_color() {
            return this.offer_price_color;
        }

        public final VariantTheme getVariant_theme() {
            return this.variant_theme;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.cta_background_color), 37, this.cta_border_color), 37, this.item_description_color), 37, this.mrp_color), 37, this.offer_price_color);
            VariantTheme variantTheme = this.variant_theme;
            int iHashCode = iB + (variantTheme != null ? variantTheme.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("cta_background_color=", Internal.sanitize(this.cta_background_color), arrayList);
            com.google.android.gms.internal.ads.a.v("cta_border_color=", Internal.sanitize(this.cta_border_color), arrayList);
            com.google.android.gms.internal.ads.a.v("item_description_color=", Internal.sanitize(this.item_description_color), arrayList);
            com.google.android.gms.internal.ads.a.v("mrp_color=", Internal.sanitize(this.mrp_color), arrayList);
            com.google.android.gms.internal.ads.a.v("offer_price_color=", Internal.sanitize(this.offer_price_color), arrayList);
            VariantTheme variantTheme = this.variant_theme;
            if (variantTheme != null) {
                arrayList.add("variant_theme=" + variantTheme);
            }
            return CollectionsKt.b0(arrayList, ", ", "ThemedItemStyle{", "}", null, 56);
        }

        public ThemedItemStyle() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public ThemedItemStyle(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, VariantTheme variantTheme, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.cta_background_color = str;
            this.cta_border_color = str2;
            this.item_description_color = str3;
            this.mrp_color = str4;
            this.offer_price_color = str5;
            this.variant_theme = variantTheme;
        }
    }

    public ItemCollectionCard() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public ItemCollectionCard(@NotNull ViewType viewType, @NotNull List<Item> list, ImageInfoLayoutCard.ItemStyle itemStyle, ThemedItemStyle themedItemStyle, @NotNull ThemeType themeType, VariantAttributesInfo variantAttributesInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.view_type = viewType;
        this.item_style = itemStyle;
        this.themed_item_style = themedItemStyle;
        this.theme_type = themeType;
        this.variant_attributes = variantAttributesInfo;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
    }
}
