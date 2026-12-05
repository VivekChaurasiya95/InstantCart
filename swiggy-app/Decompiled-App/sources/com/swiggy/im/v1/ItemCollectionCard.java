package com.swiggy.im.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import com.swiggy.gandalf.widgets.v2.RefreshConfig;
import com.swiggy.gandalf.widgets.v2.ThemeType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0006JKLMNOB±\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00101\u001a\u0004\b2\u00103R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00104\u001a\u0004\b5\u00106R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00107\u001a\u0004\b8\u00109R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010:\u001a\u0004\b;\u0010<R\"\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010=\u0012\u0004\b@\u0010A\u001a\u0004\b>\u0010?R\"\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010B\u0012\u0004\bE\u0010A\u001a\u0004\bC\u0010DR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010F\u001a\u0004\bG\u0010HR \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010F\u001a\u0004\bI\u0010H¨\u0006P"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "view_type", "", "Lcom/swiggy/im/v1/Item;", FirebaseAnalytics.Param.ITEMS, "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "item_style", "Lcom/swiggy/im/v1/ItemCollectionCard$ThemedItemStyle;", "themed_item_style", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "theme_type", "Lcom/swiggy/im/v1/VariantAttributesInfo;", "variant_attributes", "Lcom/swiggy/im/v1/Macro;", "macro", "Lcom/swiggy/im/v1/AnchorTag;", "anchor_tag", "Lcom/swiggy/im/v1/ItemCollectionCard$ItemPlaceholder;", "item_placeholder", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/RefreshConfig;", "refresh_config", "Lcom/swiggy/im/v1/ItemCollectionCard$Callout;", "callout", "Lcom/swiggy/im/v1/ItemCollectionCard$StyleAttributes;", "style_attributes", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/im/v1/ItemCollectionCard$ThemedItemStyle;Lcom/swiggy/gandalf/widgets/v2/ThemeType;Lcom/swiggy/im/v1/VariantAttributesInfo;Ljava/util/List;Lcom/swiggy/im/v1/AnchorTag;Lcom/swiggy/im/v1/ItemCollectionCard$ItemPlaceholder;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/RefreshConfig;Lcom/swiggy/im/v1/ItemCollectionCard$Callout;Lcom/swiggy/im/v1/ItemCollectionCard$StyleAttributes;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "getView_type", "()Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/im/v1/ItemCollectionCard$ThemedItemStyle;", "getThemed_item_style", "()Lcom/swiggy/im/v1/ItemCollectionCard$ThemedItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "getTheme_type", "()Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "Lcom/swiggy/im/v1/VariantAttributesInfo;", "getVariant_attributes", "()Lcom/swiggy/im/v1/VariantAttributesInfo;", "Lcom/swiggy/im/v1/AnchorTag;", "getAnchor_tag", "()Lcom/swiggy/im/v1/AnchorTag;", "Lcom/swiggy/im/v1/ItemCollectionCard$ItemPlaceholder;", "getItem_placeholder", "()Lcom/swiggy/im/v1/ItemCollectionCard$ItemPlaceholder;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/RefreshConfig;", "getRefresh_config", "()Lcom/swiggy/gandalf/widgets/v2/RefreshConfig;", "Lcom/swiggy/im/v1/ItemCollectionCard$Callout;", "getCallout", "()Lcom/swiggy/im/v1/ItemCollectionCard$Callout;", "getCallout$annotations", "()V", "Lcom/swiggy/im/v1/ItemCollectionCard$StyleAttributes;", "getStyle_attributes", "()Lcom/swiggy/im/v1/ItemCollectionCard$StyleAttributes;", "getStyle_attributes$annotations", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getMacro", "ViewType", "Callout", "StyleAttributes", "ThemedItemStyle", "VariantTheme", "ItemPlaceholder", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemCollectionCard extends Message {

    @NotNull
    public static final ProtoAdapter<ItemCollectionCard> ADAPTER = new q1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemCollectionCard.class), "type.googleapis.com/swiggy.im.v1.ItemCollectionCard", Syntax.PROTO_3, null, "swiggy/im/v1/item_collection_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.AnchorTag#ADAPTER", jsonName = "anchorTag", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final AnchorTag anchor_tag;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard$Callout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final Callout callout;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard$ItemPlaceholder#ADAPTER", jsonName = "itemPlaceholder", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final ItemPlaceholder item_placeholder;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ImageInfoLayoutCard.ItemStyle item_style;

    @WireField(adapter = "com.swiggy.im.v1.Item#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Item> items;

    @WireField(adapter = "com.swiggy.im.v1.Macro#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<Macro> macro;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RefreshConfig#ADAPTER", jsonName = "refreshConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final RefreshConfig refresh_config;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard$StyleAttributes#ADAPTER", jsonName = "styleAttributes", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final StyleAttributes style_attributes;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ThemeType#ADAPTER", jsonName = "themeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final ThemeType theme_type;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard$ThemedItemStyle#ADAPTER", jsonName = "themedItemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ThemedItemStyle themed_item_style;

    @WireField(adapter = "com.swiggy.im.v1.VariantAttributesInfo#ADAPTER", jsonName = "variantAttributes", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final VariantAttributesInfo variant_attributes;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final ViewType view_type;

    public ItemCollectionCard(ViewType viewType, List list, ImageInfoLayoutCard.ItemStyle itemStyle, ThemedItemStyle themedItemStyle, ThemeType themeType, VariantAttributesInfo variantAttributesInfo, List list2, AnchorTag anchorTag, ItemPlaceholder itemPlaceholder, Cta cta, RefreshConfig refreshConfig, Callout callout, StyleAttributes styleAttributes, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : itemStyle, (i2 & 8) != 0 ? null : themedItemStyle, (i2 & 16) != 0 ? ThemeType.THEME_TYPE_INVALID.INSTANCE : themeType, (i2 & 32) != 0 ? null : variantAttributesInfo, (i2 & 64) != 0 ? EmptyList.f87280a : list2, (i2 & 128) != 0 ? null : anchorTag, (i2 & 256) != 0 ? null : itemPlaceholder, (i2 & 512) != 0 ? null : cta, (i2 & 1024) != 0 ? null : refreshConfig, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : callout, (i2 & 4096) == 0 ? styleAttributes : null, (i2 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static ItemCollectionCard a(ItemCollectionCard itemCollectionCard, List list, ImageInfoLayoutCard.ItemStyle itemStyle, ThemedItemStyle themedItemStyle, VariantAttributesInfo variantAttributesInfo, List list2, AnchorTag anchorTag, ItemPlaceholder itemPlaceholder, Cta cta, RefreshConfig refreshConfig, Callout callout, StyleAttributes styleAttributes, ByteString byteString) {
        ViewType viewType = itemCollectionCard.view_type;
        ThemeType themeType = itemCollectionCard.theme_type;
        itemCollectionCard.getClass();
        return new ItemCollectionCard(viewType, list, itemStyle, themedItemStyle, themeType, variantAttributesInfo, list2, anchorTag, itemPlaceholder, cta, refreshConfig, callout, styleAttributes, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getCallout$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getStyle_attributes$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemCollectionCard)) {
            return false;
        }
        ItemCollectionCard itemCollectionCard = (ItemCollectionCard) obj;
        return Intrinsics.e(unknownFields(), itemCollectionCard.unknownFields()) && Intrinsics.e(this.view_type, itemCollectionCard.view_type) && Intrinsics.e(this.items, itemCollectionCard.items) && Intrinsics.e(this.item_style, itemCollectionCard.item_style) && Intrinsics.e(this.themed_item_style, itemCollectionCard.themed_item_style) && Intrinsics.e(this.theme_type, itemCollectionCard.theme_type) && Intrinsics.e(this.variant_attributes, itemCollectionCard.variant_attributes) && Intrinsics.e(this.macro, itemCollectionCard.macro) && Intrinsics.e(this.anchor_tag, itemCollectionCard.anchor_tag) && Intrinsics.e(this.item_placeholder, itemCollectionCard.item_placeholder) && Intrinsics.e(this.cta, itemCollectionCard.cta) && Intrinsics.e(this.refresh_config, itemCollectionCard.refresh_config) && Intrinsics.e(this.callout, itemCollectionCard.callout) && Intrinsics.e(this.style_attributes, itemCollectionCard.style_attributes);
    }

    public final AnchorTag getAnchor_tag() {
        return this.anchor_tag;
    }

    public final Callout getCallout() {
        return this.callout;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final ItemPlaceholder getItem_placeholder() {
        return this.item_placeholder;
    }

    public final ImageInfoLayoutCard.ItemStyle getItem_style() {
        return this.item_style;
    }

    @NotNull
    public final List<Item> getItems() {
        return this.items;
    }

    @NotNull
    public final List<Macro> getMacro() {
        return this.macro;
    }

    public final RefreshConfig getRefresh_config() {
        return this.refresh_config;
    }

    public final StyleAttributes getStyle_attributes() {
        return this.style_attributes;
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
        int iD2 = androidx.camera.camera2.internal.l.d((iHashCode2 + (variantAttributesInfo != null ? variantAttributesInfo.hashCode() : 0)) * 37, 37, this.macro);
        AnchorTag anchorTag = this.anchor_tag;
        int iHashCode3 = (iD2 + (anchorTag != null ? anchorTag.hashCode() : 0)) * 37;
        ItemPlaceholder itemPlaceholder = this.item_placeholder;
        int iHashCode4 = (iHashCode3 + (itemPlaceholder != null ? itemPlaceholder.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode5 = (iHashCode4 + (cta != null ? cta.hashCode() : 0)) * 37;
        RefreshConfig refreshConfig = this.refresh_config;
        int iHashCode6 = (iHashCode5 + (refreshConfig != null ? refreshConfig.hashCode() : 0)) * 37;
        Callout callout = this.callout;
        int iHashCode7 = (iHashCode6 + (callout != null ? callout.hashCode() : 0)) * 37;
        StyleAttributes styleAttributes = this.style_attributes;
        int iHashCode8 = iHashCode7 + (styleAttributes != null ? styleAttributes.hashCode() : 0);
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
        if (!this.macro.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("macro=", arrayList, this.macro);
        }
        AnchorTag anchorTag = this.anchor_tag;
        if (anchorTag != null) {
            arrayList.add("anchor_tag=" + anchorTag);
        }
        ItemPlaceholder itemPlaceholder = this.item_placeholder;
        if (itemPlaceholder != null) {
            arrayList.add("item_placeholder=" + itemPlaceholder);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        RefreshConfig refreshConfig = this.refresh_config;
        if (refreshConfig != null) {
            arrayList.add("refresh_config=" + refreshConfig);
        }
        Callout callout = this.callout;
        if (callout != null) {
            arrayList.add("callout=" + callout);
        }
        StyleAttributes styleAttributes = this.style_attributes;
        if (styleAttributes != null) {
            arrayList.add("style_attributes=" + styleAttributes);
        }
        return CollectionsKt.b0(arrayList, ", ", "ItemCollectionCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme;", "Lcom/squareup/wire/Message;", "", "", "background_color", "Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "theme_mode", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode;Lokio/ByteString;)V", "Ljava/lang/String;", "getBackground_color", "()Ljava/lang/String;", "Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "getTheme_mode", "()Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "ThemeMode", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class VariantTheme extends Message {

        @NotNull
        public static final ProtoAdapter<VariantTheme> ADAPTER = new u1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VariantTheme.class), "type.googleapis.com/swiggy.im.v1.ItemCollectionCard.VariantTheme", Syntax.PROTO_3, null, "swiggy/im/v1/item_collection_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String background_color;

        @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard$VariantTheme$ThemeMode#ADAPTER", jsonName = "themeMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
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

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "THEME_MODE_INVALID", "THEME_MODE_LIGHT", "THEME_MODE_DARK", "Unrecognized", "Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode$THEME_MODE_DARK;", "Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode$THEME_MODE_INVALID;", "Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode$THEME_MODE_LIGHT;", "Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class ThemeMode implements WireEnum {

            @NotNull
            public static final ProtoAdapter<ThemeMode> ADAPTER = new v1(kotlin.jvm.internal.q.a(ThemeMode.class), Syntax.PROTO_3, THEME_MODE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26857a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode$THEME_MODE_DARK;", "Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                    return -1160600569;
                }

                public final String toString() {
                    return "THEME_MODE_DARK";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode$THEME_MODE_INVALID;", "Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                    return -446616666;
                }

                public final String toString() {
                    return "THEME_MODE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode$THEME_MODE_LIGHT;", "Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                    return -1611263355;
                }

                public final String toString() {
                    return "THEME_MODE_LIGHT";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode$Unrecognized;", "Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme$ThemeMode;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

                @Override // com.swiggy.im.v1.ItemCollectionCard.VariantTheme.ThemeMode, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF27106a() {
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
                this.f26857a = i2;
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
            public int getF27106a() {
                return this.f26857a;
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

    @Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:$\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001#*+,-./0123456789:;<=>?@ABCDEFGHIJKL¨\u0006M"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_OPEN_ITEM_COLLECTION", "VIEW_TYPE_YGTI", "VIEW_TYPE_FULL_WIDTH", "VIEW_TYPE_OPEN_ITEM_COLLECTION_V2", "VIEW_TYPE_YGTI_V2", "VIEW_TYPE_TOP_N_ITEMS", "VIEW_TYPE_THREE_COLUMN_CARD", "VIEW_TYPE_FULL_WIDTH_V2", "VIEW_TYPE_OPEN_ITEM_COLLECTION_V3", "VIEW_TYPE_OIC_V3_FULL_WIDTH", "VIEW_TYPE_YGTI_V3", "VIEW_TYPE_YGTI_CROSS_SELL", "VIEW_TYPE_SAVE_FOR_LATER", "VIEW_TYPE_YGTI_V4", "VIEW_TYPE_GIFTING_ITEM_SMALL", "VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION", "VIEW_TYPE_YGTI_V5", "VIEW_TYPE_STEAL_DEAL_ITEM", "VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM", "VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2", "VIEW_TYPE_OIC_V4", "VIEW_TYPE_STEAL_DEAL_ITEM_V2", "VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2", "VIEW_TYPE_SAMPLE_ITEM", "VIEW_TYPE_OIC_V4_LITE", "VIEW_TYPE_PASS_ITEM_SELECTION", "VIEW_TYPE_OIC_V4_PRICE_FIRST", "VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2_PRICE_FIRST", "VIEW_TYPE_PASS_ITEM_SELECTION_PRICE_FIRST", "VIEW_TYPE_PASS_ITEM_SELECTION_V2", "VIEW_TYPE_BXGY_FREEBIE", "VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V4_PRICE_FIRST", "VIEW_TYPE_HORIZONTAL_ITEM_TILE", "Unrecognized", "Companion", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$Unrecognized;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_BXGY_FREEBIE;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_FULL_WIDTH;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_FULL_WIDTH_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_GIFTING_ITEM_SMALL;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_HORIZONTAL_ITEM_TILE;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OIC_V3_FULL_WIDTH;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OIC_V4;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OIC_V4_LITE;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OIC_V4_PRICE_FIRST;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OPEN_ITEM_COLLECTION;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OPEN_ITEM_COLLECTION_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OPEN_ITEM_COLLECTION_V3;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_PASS_ITEM_SELECTION;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_PASS_ITEM_SELECTION_PRICE_FIRST;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_PASS_ITEM_SELECTION_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_SAMPLE_ITEM;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_SAVE_FOR_LATER;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_STEAL_DEAL_ITEM;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_STEAL_DEAL_ITEM_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2_PRICE_FIRST;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V4_PRICE_FIRST;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THREE_COLUMN_CARD;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_TOP_N_ITEMS;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_CROSS_SELL;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V3;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V4;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V5;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ViewType> ADAPTER = new w1(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26858a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM.INSTANCE;
                    case 20:
                        return VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2.INSTANCE;
                    case 21:
                        return VIEW_TYPE_OIC_V4.INSTANCE;
                    case 22:
                        return VIEW_TYPE_STEAL_DEAL_ITEM_V2.INSTANCE;
                    case 23:
                        return VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2.INSTANCE;
                    case 24:
                        return VIEW_TYPE_SAMPLE_ITEM.INSTANCE;
                    case 25:
                        return VIEW_TYPE_OIC_V4_LITE.INSTANCE;
                    case 26:
                        return VIEW_TYPE_PASS_ITEM_SELECTION.INSTANCE;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        return VIEW_TYPE_OIC_V4_PRICE_FIRST.INSTANCE;
                    case 28:
                        return VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2_PRICE_FIRST.INSTANCE;
                    case 29:
                        return VIEW_TYPE_PASS_ITEM_SELECTION_PRICE_FIRST.INSTANCE;
                    case 30:
                        return VIEW_TYPE_PASS_ITEM_SELECTION_V2.INSTANCE;
                    case 31:
                        return VIEW_TYPE_BXGY_FREEBIE.INSTANCE;
                    case 32:
                        return VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V4_PRICE_FIRST.INSTANCE;
                    case 33:
                        return VIEW_TYPE_HORIZONTAL_ITEM_TILE.INSTANCE;
                    default:
                        return new Unrecognized(i2);
                }
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$Unrecognized;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

            @Override // com.swiggy.im.v1.ItemCollectionCard.ViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27106a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_BXGY_FREEBIE;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_BXGY_FREEBIE extends ViewType {

            @NotNull
            public static final VIEW_TYPE_BXGY_FREEBIE INSTANCE = new VIEW_TYPE_BXGY_FREEBIE();

            private VIEW_TYPE_BXGY_FREEBIE() {
                super(31, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_BXGY_FREEBIE);
            }

            public final int hashCode() {
                return 1558442942;
            }

            public final String toString() {
                return "VIEW_TYPE_BXGY_FREEBIE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_FULL_WIDTH;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -239405319;
            }

            public final String toString() {
                return "VIEW_TYPE_FULL_WIDTH";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_FULL_WIDTH_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 1816914338;
            }

            public final String toString() {
                return "VIEW_TYPE_FULL_WIDTH_V2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_GIFTING_ITEM_SMALL;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -270415221;
            }

            public final String toString() {
                return "VIEW_TYPE_GIFTING_ITEM_SMALL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_HORIZONTAL_ITEM_TILE;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_HORIZONTAL_ITEM_TILE extends ViewType {

            @NotNull
            public static final VIEW_TYPE_HORIZONTAL_ITEM_TILE INSTANCE = new VIEW_TYPE_HORIZONTAL_ITEM_TILE();

            private VIEW_TYPE_HORIZONTAL_ITEM_TILE() {
                super(33, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_HORIZONTAL_ITEM_TILE);
            }

            public final int hashCode() {
                return 2044009794;
            }

            public final String toString() {
                return "VIEW_TYPE_HORIZONTAL_ITEM_TILE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -731747916;
            }

            public final String toString() {
                return "VIEW_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OIC_V3_FULL_WIDTH;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -1646680481;
            }

            public final String toString() {
                return "VIEW_TYPE_OIC_V3_FULL_WIDTH";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OIC_V4;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_OIC_V4 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_OIC_V4 INSTANCE = new VIEW_TYPE_OIC_V4();

            private VIEW_TYPE_OIC_V4() {
                super(21, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_OIC_V4);
            }

            public final int hashCode() {
                return 1944130935;
            }

            public final String toString() {
                return "VIEW_TYPE_OIC_V4";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OIC_V4_LITE;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_OIC_V4_LITE extends ViewType {

            @NotNull
            public static final VIEW_TYPE_OIC_V4_LITE INSTANCE = new VIEW_TYPE_OIC_V4_LITE();

            private VIEW_TYPE_OIC_V4_LITE() {
                super(25, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_OIC_V4_LITE);
            }

            public final int hashCode() {
                return 1995644534;
            }

            public final String toString() {
                return "VIEW_TYPE_OIC_V4_LITE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OIC_V4_PRICE_FIRST;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_OIC_V4_PRICE_FIRST extends ViewType {

            @NotNull
            public static final VIEW_TYPE_OIC_V4_PRICE_FIRST INSTANCE = new VIEW_TYPE_OIC_V4_PRICE_FIRST();

            private VIEW_TYPE_OIC_V4_PRICE_FIRST() {
                super(27, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_OIC_V4_PRICE_FIRST);
            }

            public final int hashCode() {
                return 1247128882;
            }

            public final String toString() {
                return "VIEW_TYPE_OIC_V4_PRICE_FIRST";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OPEN_ITEM_COLLECTION;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 570394264;
            }

            public final String toString() {
                return "VIEW_TYPE_OPEN_ITEM_COLLECTION";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OPEN_ITEM_COLLECTION_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 1724989859;
            }

            public final String toString() {
                return "VIEW_TYPE_OPEN_ITEM_COLLECTION_V2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_OPEN_ITEM_COLLECTION_V3;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 1724989860;
            }

            public final String toString() {
                return "VIEW_TYPE_OPEN_ITEM_COLLECTION_V3";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_PASS_ITEM_SELECTION;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_PASS_ITEM_SELECTION extends ViewType {

            @NotNull
            public static final VIEW_TYPE_PASS_ITEM_SELECTION INSTANCE = new VIEW_TYPE_PASS_ITEM_SELECTION();

            private VIEW_TYPE_PASS_ITEM_SELECTION() {
                super(26, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_PASS_ITEM_SELECTION);
            }

            public final int hashCode() {
                return -1477981813;
            }

            public final String toString() {
                return "VIEW_TYPE_PASS_ITEM_SELECTION";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_PASS_ITEM_SELECTION_PRICE_FIRST;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_PASS_ITEM_SELECTION_PRICE_FIRST extends ViewType {

            @NotNull
            public static final VIEW_TYPE_PASS_ITEM_SELECTION_PRICE_FIRST INSTANCE = new VIEW_TYPE_PASS_ITEM_SELECTION_PRICE_FIRST();

            private VIEW_TYPE_PASS_ITEM_SELECTION_PRICE_FIRST() {
                super(29, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_PASS_ITEM_SELECTION_PRICE_FIRST);
            }

            public final int hashCode() {
                return 1747641158;
            }

            public final String toString() {
                return "VIEW_TYPE_PASS_ITEM_SELECTION_PRICE_FIRST";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_PASS_ITEM_SELECTION_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_PASS_ITEM_SELECTION_V2 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_PASS_ITEM_SELECTION_V2 INSTANCE = new VIEW_TYPE_PASS_ITEM_SELECTION_V2();

            private VIEW_TYPE_PASS_ITEM_SELECTION_V2() {
                super(30, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_PASS_ITEM_SELECTION_V2);
            }

            public final int hashCode() {
                return 1448621520;
            }

            public final String toString() {
                return "VIEW_TYPE_PASS_ITEM_SELECTION_V2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM extends ViewType {

            @NotNull
            public static final VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM INSTANCE = new VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM();

            private VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM() {
                super(19, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM);
            }

            public final int hashCode() {
                return -2012880628;
            }

            public final String toString() {
                return "VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2 INSTANCE = new VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2();

            private VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2() {
                super(20, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2);
            }

            public final int hashCode() {
                return 606692015;
            }

            public final String toString() {
                return "VIEW_TYPE_RUPEE_X_STORE_DEAL_ITEM_V2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_SAMPLE_ITEM;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_SAMPLE_ITEM extends ViewType {

            @NotNull
            public static final VIEW_TYPE_SAMPLE_ITEM INSTANCE = new VIEW_TYPE_SAMPLE_ITEM();

            private VIEW_TYPE_SAMPLE_ITEM() {
                super(24, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_SAMPLE_ITEM);
            }

            public final int hashCode() {
                return -390598171;
            }

            public final String toString() {
                return "VIEW_TYPE_SAMPLE_ITEM";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_SAVE_FOR_LATER;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -1138063209;
            }

            public final String toString() {
                return "VIEW_TYPE_SAVE_FOR_LATER";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_STEAL_DEAL_ITEM;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -1902362925;
            }

            public final String toString() {
                return "VIEW_TYPE_STEAL_DEAL_ITEM";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_STEAL_DEAL_ITEM_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_STEAL_DEAL_ITEM_V2 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_STEAL_DEAL_ITEM_V2 INSTANCE = new VIEW_TYPE_STEAL_DEAL_ITEM_V2();

            private VIEW_TYPE_STEAL_DEAL_ITEM_V2() {
                super(22, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_STEAL_DEAL_ITEM_V2);
            }

            public final int hashCode() {
                return -1200333944;
            }

            public final String toString() {
                return "VIEW_TYPE_STEAL_DEAL_ITEM_V2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -662342474;
            }

            public final String toString() {
                return "VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2 extends ViewType {

            @NotNull
            public static final VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2 INSTANCE = new VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2();

            private VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2() {
                super(23, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2);
            }

            public final int hashCode() {
                return -764791099;
            }

            public final String toString() {
                return "VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2_PRICE_FIRST;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2_PRICE_FIRST extends ViewType {

            @NotNull
            public static final VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2_PRICE_FIRST INSTANCE = new VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2_PRICE_FIRST();

            private VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2_PRICE_FIRST() {
                super(28, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2_PRICE_FIRST);
            }

            public final int hashCode() {
                return -1289664128;
            }

            public final String toString() {
                return "VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V2_PRICE_FIRST";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V4_PRICE_FIRST;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V4_PRICE_FIRST extends ViewType {

            @NotNull
            public static final VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V4_PRICE_FIRST INSTANCE = new VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V4_PRICE_FIRST();

            private VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V4_PRICE_FIRST() {
                super(32, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V4_PRICE_FIRST);
            }

            public final int hashCode() {
                return -1876470142;
            }

            public final String toString() {
                return "VIEW_TYPE_THEMED_OPEN_ITEM_COLLECTION_V4_PRICE_FIRST";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_THREE_COLUMN_CARD;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -181877579;
            }

            public final String toString() {
                return "VIEW_TYPE_THREE_COLUMN_CARD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_TOP_N_ITEMS;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 1100545218;
            }

            public final String toString() {
                return "VIEW_TYPE_TOP_N_ITEMS";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 1579971398;
            }

            public final String toString() {
                return "VIEW_TYPE_YGTI";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_CROSS_SELL;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return -1403441494;
            }

            public final String toString() {
                return "VIEW_TYPE_YGTI_CROSS_SELL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V2;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 381414965;
            }

            public final String toString() {
                return "VIEW_TYPE_YGTI_V2";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V3;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 381414966;
            }

            public final String toString() {
                return "VIEW_TYPE_YGTI_V3";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V4;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 381414967;
            }

            public final String toString() {
                return "VIEW_TYPE_YGTI_V4";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ViewType$VIEW_TYPE_YGTI_V5;", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 381414968;
            }

            public final String toString() {
                return "VIEW_TYPE_YGTI_V5";
            }
        }

        private ViewType(int i2) {
            this.f26858a = i2;
        }

        @NotNull
        public static final ViewType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27106a() {
            return this.f26858a;
        }

        public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\fB\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$Callout;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/ItemCollectionCard$Callout$SwitchCallout;", "switch_callout", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/ItemCollectionCard$Callout$SwitchCallout;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/ItemCollectionCard$Callout$SwitchCallout;", "getSwitch_callout", "()Lcom/swiggy/im/v1/ItemCollectionCard$Callout$SwitchCallout;", "SwitchCallout", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final class Callout extends Message {

        @NotNull
        public static final ProtoAdapter<Callout> ADAPTER = new o1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Callout.class), "type.googleapis.com/swiggy.im.v1.ItemCollectionCard.Callout", Syntax.PROTO_3, null, "swiggy/im/v1/item_collection_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard$Callout$SwitchCallout#ADAPTER", jsonName = "switchCallout", oneofName = "type", schemaIndex = 0, tag = 1)
        private final SwitchCallout switch_callout;

        public /* synthetic */ Callout(SwitchCallout switchCallout, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : switchCallout, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Callout)) {
                return false;
            }
            Callout callout = (Callout) obj;
            return Intrinsics.e(unknownFields(), callout.unknownFields()) && Intrinsics.e(this.switch_callout, callout.switch_callout);
        }

        public final SwitchCallout getSwitch_callout() {
            return this.switch_callout;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            SwitchCallout switchCallout = this.switch_callout;
            int iHashCode2 = iHashCode + (switchCallout != null ? switchCallout.hashCode() : 0);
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
            SwitchCallout switchCallout = this.switch_callout;
            if (switchCallout != null) {
                arrayList.add("switch_callout=" + switchCallout);
            }
            return CollectionsKt.b0(arrayList, ", ", "Callout{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Callout() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public Callout(SwitchCallout switchCallout, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.switch_callout = switchCallout;
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$Callout$SwitchCallout;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "logo", "", "overlay_image_text", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "image_size", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/MediaConfig;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "getLogo", "()Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "Ljava/lang/String;", "getOverlay_image_text", "()Ljava/lang/String;", "getText", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getImage_size", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getBackground", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        @kotlin.d
        public static final class SwitchCallout extends Message {

            @NotNull
            public static final ProtoAdapter<SwitchCallout> ADAPTER = new p1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SwitchCallout.class), "type.googleapis.com/swiggy.im.v1.ItemCollectionCard.Callout.SwitchCallout", Syntax.PROTO_3, null, "swiggy/im/v1/item_collection_card.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
            private final LinearGradient background;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "imageSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            private final ImageInfoLayoutCard.ItemStyle image_size;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaConfig#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            private final MediaConfig logo;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "overlayImageText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String overlay_image_text;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            @NotNull
            private final String text;

            public /* synthetic */ SwitchCallout(MediaConfig mediaConfig, String str, String str2, ImageInfoLayoutCard.ItemStyle itemStyle, LinearGradient linearGradient, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : mediaConfig, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : itemStyle, (i2 & 16) != 0 ? null : linearGradient, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
            }

            public static SwitchCallout a(SwitchCallout switchCallout, MediaConfig mediaConfig, ImageInfoLayoutCard.ItemStyle itemStyle, LinearGradient linearGradient, ByteString byteString) {
                String str = switchCallout.overlay_image_text;
                String str2 = switchCallout.text;
                switchCallout.getClass();
                return new SwitchCallout(mediaConfig, str, str2, itemStyle, linearGradient, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof SwitchCallout)) {
                    return false;
                }
                SwitchCallout switchCallout = (SwitchCallout) obj;
                return Intrinsics.e(unknownFields(), switchCallout.unknownFields()) && Intrinsics.e(this.logo, switchCallout.logo) && Intrinsics.e(this.overlay_image_text, switchCallout.overlay_image_text) && Intrinsics.e(this.text, switchCallout.text) && Intrinsics.e(this.image_size, switchCallout.image_size) && Intrinsics.e(this.background, switchCallout.background);
            }

            public final LinearGradient getBackground() {
                return this.background;
            }

            public final ImageInfoLayoutCard.ItemStyle getImage_size() {
                return this.image_size;
            }

            public final MediaConfig getLogo() {
                return this.logo;
            }

            @NotNull
            public final String getOverlay_image_text() {
                return this.overlay_image_text;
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
                int iHashCode = unknownFields().hashCode() * 37;
                MediaConfig mediaConfig = this.logo;
                int iB = defpackage.w.b(defpackage.w.b((iHashCode + (mediaConfig != null ? mediaConfig.hashCode() : 0)) * 37, 37, this.overlay_image_text), 37, this.text);
                ImageInfoLayoutCard.ItemStyle itemStyle = this.image_size;
                int iHashCode2 = (iB + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
                LinearGradient linearGradient = this.background;
                int iHashCode3 = iHashCode2 + (linearGradient != null ? linearGradient.hashCode() : 0);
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
                MediaConfig mediaConfig = this.logo;
                if (mediaConfig != null) {
                    arrayList.add("logo=" + mediaConfig);
                }
                com.google.android.gms.internal.ads.a.v("overlay_image_text=", Internal.sanitize(this.overlay_image_text), arrayList);
                com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
                ImageInfoLayoutCard.ItemStyle itemStyle = this.image_size;
                if (itemStyle != null) {
                    com.google.android.gms.internal.ads.a.t("image_size=", itemStyle, arrayList);
                }
                LinearGradient linearGradient = this.background;
                if (linearGradient != null) {
                    com.appsflyer.internal.k.w("background=", linearGradient, arrayList);
                }
                return CollectionsKt.b0(arrayList, ", ", "SwitchCallout{", "}", null, 56);
            }

            public SwitchCallout() {
                this(null, null, null, null, null, null, 63, null);
            }

            public SwitchCallout(MediaConfig mediaConfig, @NotNull String str, @NotNull String str2, ImageInfoLayoutCard.ItemStyle itemStyle, LinearGradient linearGradient, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.logo = mediaConfig;
                this.overlay_image_text = str;
                this.text = str2;
                this.image_size = itemStyle;
                this.background = linearGradient;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$StyleAttributes;", "Lcom/squareup/wire/Message;", "", "", "border_color", "offer_price_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getBorder_color", "()Ljava/lang/String;", "getOffer_price_color", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @kotlin.d
    public static final class StyleAttributes extends Message {

        @NotNull
        public static final ProtoAdapter<StyleAttributes> ADAPTER = new s1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StyleAttributes.class), "type.googleapis.com/swiggy.im.v1.ItemCollectionCard.StyleAttributes", Syntax.PROTO_3, null, "swiggy/im/v1/item_collection_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "borderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String border_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerPriceColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String offer_price_color;

        public /* synthetic */ StyleAttributes(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static StyleAttributes a(StyleAttributes styleAttributes, ByteString byteString) {
            String str = styleAttributes.border_color;
            String str2 = styleAttributes.offer_price_color;
            styleAttributes.getClass();
            return new StyleAttributes(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StyleAttributes)) {
                return false;
            }
            StyleAttributes styleAttributes = (StyleAttributes) obj;
            return Intrinsics.e(unknownFields(), styleAttributes.unknownFields()) && Intrinsics.e(this.border_color, styleAttributes.border_color) && Intrinsics.e(this.offer_price_color, styleAttributes.offer_price_color);
        }

        @NotNull
        public final String getBorder_color() {
            return this.border_color;
        }

        @NotNull
        public final String getOffer_price_color() {
            return this.offer_price_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.offer_price_color.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.border_color);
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
            com.google.android.gms.internal.ads.a.v("border_color=", Internal.sanitize(this.border_color), arrayList);
            com.google.android.gms.internal.ads.a.v("offer_price_color=", Internal.sanitize(this.offer_price_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "StyleAttributes{", "}", null, 56);
        }

        public StyleAttributes() {
            this(null, null, null, 7, null);
        }

        public StyleAttributes(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.border_color = str;
            this.offer_price_color = str2;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ItemPlaceholder;", "Lcom/squareup/wire/Message;", "", "", "asset_id", "", "count", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;JLcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lokio/ByteString;)V", "Ljava/lang/String;", "getAsset_id", "()Ljava/lang/String;", "J", "getCount", "()J", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ItemPlaceholder extends Message {

        @NotNull
        public static final ProtoAdapter<ItemPlaceholder> ADAPTER = new r1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemPlaceholder.class), "type.googleapis.com/swiggy.im.v1.ItemCollectionCard.ItemPlaceholder", Syntax.PROTO_3, null, "swiggy/im/v1/item_collection_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "assetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String asset_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final long count;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Dimension height;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Dimension width;

        public /* synthetic */ ItemPlaceholder(String str, long j2, Dimension dimension, Dimension dimension2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? null : dimension, (i2 & 8) != 0 ? null : dimension2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static ItemPlaceholder a(ItemPlaceholder itemPlaceholder, Dimension dimension, Dimension dimension2, ByteString byteString) {
            String str = itemPlaceholder.asset_id;
            long j2 = itemPlaceholder.count;
            itemPlaceholder.getClass();
            return new ItemPlaceholder(str, j2, dimension, dimension2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ItemPlaceholder)) {
                return false;
            }
            ItemPlaceholder itemPlaceholder = (ItemPlaceholder) obj;
            return Intrinsics.e(unknownFields(), itemPlaceholder.unknownFields()) && Intrinsics.e(this.asset_id, itemPlaceholder.asset_id) && this.count == itemPlaceholder.count && Intrinsics.e(this.width, itemPlaceholder.width) && Intrinsics.e(this.height, itemPlaceholder.height);
        }

        @NotNull
        public final String getAsset_id() {
            return this.asset_id;
        }

        public final long getCount() {
            return this.count;
        }

        public final Dimension getHeight() {
            return this.height;
        }

        public final Dimension getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iC = androidx.camera.camera2.internal.l.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.asset_id), 37, this.count);
            Dimension dimension = this.width;
            int iHashCode = (iC + (dimension != null ? dimension.hashCode() : 0)) * 37;
            Dimension dimension2 = this.height;
            int iHashCode2 = iHashCode + (dimension2 != null ? dimension2.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("asset_id=", Internal.sanitize(this.asset_id), arrayList);
            com.google.android.gms.internal.ads.a.o(this.count, "count=", arrayList);
            Dimension dimension = this.width;
            if (dimension != null) {
                com.swiggy.assure.v1.x0.y("width=", dimension, arrayList);
            }
            Dimension dimension2 = this.height;
            if (dimension2 != null) {
                com.swiggy.assure.v1.x0.y("height=", dimension2, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "ItemPlaceholder{", "}", null, 56);
        }

        public ItemPlaceholder() {
            this(null, 0L, null, null, null, 31, null);
        }

        public ItemPlaceholder(@NotNull String str, long j2, Dimension dimension, Dimension dimension2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.asset_id = str;
            this.count = j2;
            this.width = dimension;
            this.height = dimension2;
        }
    }

    public ItemCollectionCard() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public ItemCollectionCard(@NotNull ViewType viewType, @NotNull List<Item> list, ImageInfoLayoutCard.ItemStyle itemStyle, ThemedItemStyle themedItemStyle, @NotNull ThemeType themeType, VariantAttributesInfo variantAttributesInfo, @NotNull List<Macro> list2, AnchorTag anchorTag, ItemPlaceholder itemPlaceholder, Cta cta, RefreshConfig refreshConfig, Callout callout, StyleAttributes styleAttributes, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.view_type = viewType;
        this.item_style = itemStyle;
        this.themed_item_style = themedItemStyle;
        this.theme_type = themeType;
        this.variant_attributes = variantAttributesInfo;
        this.anchor_tag = anchorTag;
        this.item_placeholder = itemPlaceholder;
        this.cta = cta;
        this.refresh_config = refreshConfig;
        this.callout = callout;
        this.style_attributes = styleAttributes;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
        this.macro = Internal.immutableCopyOf("macro", list2);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B©\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b#\u0010\u001bR\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b$\u0010\u001bR\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b(\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b)\u0010'R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b*\u0010\u001bR\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0019\u001a\u0004\b+\u0010\u001bR\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b,\u0010\u001bR\u001a\u0010\u0014\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010%\u001a\u0004\b-\u0010'¨\u0006."}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionCard$ThemedItemStyle;", "Lcom/squareup/wire/Message;", "", "", "cta_background_color", "cta_border_color", "item_description_color", "mrp_color", "offer_price_color", "Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme;", "variant_theme", "background_image", "cta_icon_color", "", "cta_corner_radius", "item_image_background_color", "item_image_corner_radius", "item_quantity_text_color", "item_quantity_background_color", "item_quantity_stroke_color", "item_quantity_corner_radius", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;FLokio/ByteString;)V", "Ljava/lang/String;", "getCta_background_color", "()Ljava/lang/String;", "getCta_border_color", "getItem_description_color", "getMrp_color", "getOffer_price_color", "Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme;", "getVariant_theme", "()Lcom/swiggy/im/v1/ItemCollectionCard$VariantTheme;", "getBackground_image", "getCta_icon_color", "F", "getCta_corner_radius", "()F", "getItem_image_background_color", "getItem_image_corner_radius", "getItem_quantity_text_color", "getItem_quantity_background_color", "getItem_quantity_stroke_color", "getItem_quantity_corner_radius", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ThemedItemStyle extends Message {

        @NotNull
        public static final ProtoAdapter<ThemedItemStyle> ADAPTER = new t1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ThemedItemStyle.class), "type.googleapis.com/swiggy.im.v1.ItemCollectionCard.ThemedItemStyle", Syntax.PROTO_3, null, "swiggy/im/v1/item_collection_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        @NotNull
        private final String background_image;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String cta_background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaBorderColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String cta_border_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "ctaCornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        private final float cta_corner_radius;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ctaIconColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        @NotNull
        private final String cta_icon_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemDescriptionColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String item_description_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemImageBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        @NotNull
        private final String item_image_background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemImageCornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
        private final float item_image_corner_radius;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemQuantityBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
        @NotNull
        private final String item_quantity_background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemQuantityCornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
        private final float item_quantity_corner_radius;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemQuantityStrokeColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
        @NotNull
        private final String item_quantity_stroke_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemQuantityTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
        @NotNull
        private final String item_quantity_text_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "mrpColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String mrp_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerPriceColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String offer_price_color;

        @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard$VariantTheme#ADAPTER", jsonName = "variantTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final VariantTheme variant_theme;

        public /* synthetic */ ThemedItemStyle(String str, String str2, String str3, String str4, String str5, VariantTheme variantTheme, String str6, String str7, float f2, String str8, float f3, String str9, String str10, String str11, float f4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? null : variantTheme, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? "" : str7, (i2 & 256) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 512) != 0 ? "" : str8, (i2 & 1024) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f3, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str9, (i2 & 4096) != 0 ? "" : str10, (i2 & 8192) == 0 ? str11 : "", (i2 & 16384) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f4, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
        }

        public static ThemedItemStyle a(ThemedItemStyle themedItemStyle, VariantTheme variantTheme, ByteString byteString) {
            String str = themedItemStyle.cta_background_color;
            String str2 = themedItemStyle.cta_border_color;
            String str3 = themedItemStyle.item_description_color;
            String str4 = themedItemStyle.mrp_color;
            String str5 = themedItemStyle.offer_price_color;
            String str6 = themedItemStyle.background_image;
            String str7 = themedItemStyle.cta_icon_color;
            float f2 = themedItemStyle.cta_corner_radius;
            String str8 = themedItemStyle.item_image_background_color;
            float f3 = themedItemStyle.item_image_corner_radius;
            String str9 = themedItemStyle.item_quantity_text_color;
            String str10 = themedItemStyle.item_quantity_background_color;
            String str11 = themedItemStyle.item_quantity_stroke_color;
            float f4 = themedItemStyle.item_quantity_corner_radius;
            themedItemStyle.getClass();
            return new ThemedItemStyle(str, str2, str3, str4, str5, variantTheme, str6, str7, f2, str8, f3, str9, str10, str11, f4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ThemedItemStyle)) {
                return false;
            }
            ThemedItemStyle themedItemStyle = (ThemedItemStyle) obj;
            return Intrinsics.e(unknownFields(), themedItemStyle.unknownFields()) && Intrinsics.e(this.cta_background_color, themedItemStyle.cta_background_color) && Intrinsics.e(this.cta_border_color, themedItemStyle.cta_border_color) && Intrinsics.e(this.item_description_color, themedItemStyle.item_description_color) && Intrinsics.e(this.mrp_color, themedItemStyle.mrp_color) && Intrinsics.e(this.offer_price_color, themedItemStyle.offer_price_color) && Intrinsics.e(this.variant_theme, themedItemStyle.variant_theme) && Intrinsics.e(this.background_image, themedItemStyle.background_image) && Intrinsics.e(this.cta_icon_color, themedItemStyle.cta_icon_color) && this.cta_corner_radius == themedItemStyle.cta_corner_radius && Intrinsics.e(this.item_image_background_color, themedItemStyle.item_image_background_color) && this.item_image_corner_radius == themedItemStyle.item_image_corner_radius && Intrinsics.e(this.item_quantity_text_color, themedItemStyle.item_quantity_text_color) && Intrinsics.e(this.item_quantity_background_color, themedItemStyle.item_quantity_background_color) && Intrinsics.e(this.item_quantity_stroke_color, themedItemStyle.item_quantity_stroke_color) && this.item_quantity_corner_radius == themedItemStyle.item_quantity_corner_radius;
        }

        @NotNull
        public final String getBackground_image() {
            return this.background_image;
        }

        @NotNull
        public final String getCta_background_color() {
            return this.cta_background_color;
        }

        @NotNull
        public final String getCta_border_color() {
            return this.cta_border_color;
        }

        public final float getCta_corner_radius() {
            return this.cta_corner_radius;
        }

        @NotNull
        public final String getCta_icon_color() {
            return this.cta_icon_color;
        }

        @NotNull
        public final String getItem_description_color() {
            return this.item_description_color;
        }

        @NotNull
        public final String getItem_image_background_color() {
            return this.item_image_background_color;
        }

        public final float getItem_image_corner_radius() {
            return this.item_image_corner_radius;
        }

        @NotNull
        public final String getItem_quantity_background_color() {
            return this.item_quantity_background_color;
        }

        public final float getItem_quantity_corner_radius() {
            return this.item_quantity_corner_radius;
        }

        @NotNull
        public final String getItem_quantity_stroke_color() {
            return this.item_quantity_stroke_color;
        }

        @NotNull
        public final String getItem_quantity_text_color() {
            return this.item_quantity_text_color;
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
            int iHashCode = Float.hashCode(this.item_quantity_corner_radius) + defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.appcompat.widget.a1.c(this.item_image_corner_radius, defpackage.w.b(androidx.appcompat.widget.a1.c(this.cta_corner_radius, defpackage.w.b(defpackage.w.b((iB + (variantTheme != null ? variantTheme.hashCode() : 0)) * 37, 37, this.background_image), 37, this.cta_icon_color), 37), 37, this.item_image_background_color), 37), 37, this.item_quantity_text_color), 37, this.item_quantity_background_color), 37, this.item_quantity_stroke_color);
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
            com.google.android.gms.internal.ads.a.v("background_image=", Internal.sanitize(this.background_image), arrayList);
            com.google.android.gms.internal.ads.a.v("cta_icon_color=", Internal.sanitize(this.cta_icon_color), arrayList);
            com.google.android.gms.internal.ads.a.p("cta_corner_radius=", this.cta_corner_radius, arrayList);
            com.google.android.gms.internal.ads.a.v("item_image_background_color=", Internal.sanitize(this.item_image_background_color), arrayList);
            com.google.android.gms.internal.ads.a.p("item_image_corner_radius=", this.item_image_corner_radius, arrayList);
            com.google.android.gms.internal.ads.a.v("item_quantity_text_color=", Internal.sanitize(this.item_quantity_text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("item_quantity_background_color=", Internal.sanitize(this.item_quantity_background_color), arrayList);
            com.google.android.gms.internal.ads.a.v("item_quantity_stroke_color=", Internal.sanitize(this.item_quantity_stroke_color), arrayList);
            com.google.android.gms.internal.ads.a.p("item_quantity_corner_radius=", this.item_quantity_corner_radius, arrayList);
            return CollectionsKt.b0(arrayList, ", ", "ThemedItemStyle{", "}", null, 56);
        }

        public ThemedItemStyle() {
            this(null, null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
        }

        public ThemedItemStyle(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, VariantTheme variantTheme, @NotNull String str6, @NotNull String str7, float f2, @NotNull String str8, float f3, @NotNull String str9, @NotNull String str10, @NotNull String str11, float f4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.cta_background_color = str;
            this.cta_border_color = str2;
            this.item_description_color = str3;
            this.mrp_color = str4;
            this.offer_price_color = str5;
            this.variant_theme = variantTheme;
            this.background_image = str6;
            this.cta_icon_color = str7;
            this.cta_corner_radius = f2;
            this.item_image_background_color = str8;
            this.item_image_corner_radius = f3;
            this.item_quantity_text_color = str9;
            this.item_quantity_background_color = str10;
            this.item_quantity_stroke_color = str11;
            this.item_quantity_corner_radius = f4;
        }
    }
}
