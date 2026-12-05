package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0087\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b \u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b'\u0010&R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b(\u0010\u0019R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AssetAttributes;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "unselected_asset_id", "selected_asset_id", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "asset_media_type", "selected_asset_placeholder_id", "unselected_asset_placeholder_id", "Lcom/swiggy/gandalf/widgets/v2/AssetColorAttributes;", "asset_color_attributes", "Lcom/swiggy/gandalf/widgets/v2/AssetConfig;", "selected_asset", "unselected_asset", "selected_pathway_color", "Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget;", "theme_drop", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CreativeType;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/AssetColorAttributes;Lcom/swiggy/gandalf/widgets/v2/AssetConfig;Lcom/swiggy/gandalf/widgets/v2/AssetConfig;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getUnselected_asset_id", "getSelected_asset_id", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getAsset_media_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getSelected_asset_placeholder_id", "getUnselected_asset_placeholder_id", "Lcom/swiggy/gandalf/widgets/v2/AssetColorAttributes;", "getAsset_color_attributes", "()Lcom/swiggy/gandalf/widgets/v2/AssetColorAttributes;", "Lcom/swiggy/gandalf/widgets/v2/AssetConfig;", "getSelected_asset", "()Lcom/swiggy/gandalf/widgets/v2/AssetConfig;", "getUnselected_asset", "getSelected_pathway_color", "Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget;", "getTheme_drop", "()Lcom/swiggy/gandalf/widgets/v2/ThemeDropWidget;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AssetAttributes extends Message {

    @NotNull
    public static final ProtoAdapter<AssetAttributes> ADAPTER = new d0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AssetAttributes.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.AssetAttributes", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/pathway.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AssetColorAttributes#ADAPTER", jsonName = "assetColorAttributes", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final AssetColorAttributes asset_color_attributes;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "assetMediaType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final CreativeType asset_media_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AssetConfig#ADAPTER", jsonName = "selectedAsset", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final AssetConfig selected_asset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String selected_asset_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedAssetPlaceholderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String selected_asset_placeholder_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedPathwayColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String selected_pathway_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ThemeDropWidget#ADAPTER", jsonName = "themeDrop", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final ThemeDropWidget theme_drop;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AssetConfig#ADAPTER", jsonName = "unselectedAsset", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final AssetConfig unselected_asset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String unselected_asset_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedAssetPlaceholderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String unselected_asset_placeholder_id;

    public /* synthetic */ AssetAttributes(String str, String str2, String str3, CreativeType creativeType, String str4, String str5, AssetColorAttributes assetColorAttributes, AssetConfig assetConfig, AssetConfig assetConfig2, String str6, ThemeDropWidget themeDropWidget, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? null : assetColorAttributes, (i2 & 128) != 0 ? null : assetConfig, (i2 & 256) != 0 ? null : assetConfig2, (i2 & 512) == 0 ? str6 : "", (i2 & 1024) == 0 ? themeDropWidget : null, (i2 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static AssetAttributes a(AssetAttributes assetAttributes, AssetColorAttributes assetColorAttributes, AssetConfig assetConfig, AssetConfig assetConfig2, ThemeDropWidget themeDropWidget, ByteString byteString) {
        String str = assetAttributes.title;
        String str2 = assetAttributes.unselected_asset_id;
        String str3 = assetAttributes.selected_asset_id;
        CreativeType creativeType = assetAttributes.asset_media_type;
        String str4 = assetAttributes.selected_asset_placeholder_id;
        String str5 = assetAttributes.unselected_asset_placeholder_id;
        String str6 = assetAttributes.selected_pathway_color;
        assetAttributes.getClass();
        return new AssetAttributes(str, str2, str3, creativeType, str4, str5, assetColorAttributes, assetConfig, assetConfig2, str6, themeDropWidget, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AssetAttributes)) {
            return false;
        }
        AssetAttributes assetAttributes = (AssetAttributes) obj;
        return Intrinsics.e(unknownFields(), assetAttributes.unknownFields()) && Intrinsics.e(this.title, assetAttributes.title) && Intrinsics.e(this.unselected_asset_id, assetAttributes.unselected_asset_id) && Intrinsics.e(this.selected_asset_id, assetAttributes.selected_asset_id) && Intrinsics.e(this.asset_media_type, assetAttributes.asset_media_type) && Intrinsics.e(this.selected_asset_placeholder_id, assetAttributes.selected_asset_placeholder_id) && Intrinsics.e(this.unselected_asset_placeholder_id, assetAttributes.unselected_asset_placeholder_id) && Intrinsics.e(this.asset_color_attributes, assetAttributes.asset_color_attributes) && Intrinsics.e(this.selected_asset, assetAttributes.selected_asset) && Intrinsics.e(this.unselected_asset, assetAttributes.unselected_asset) && Intrinsics.e(this.selected_pathway_color, assetAttributes.selected_pathway_color) && Intrinsics.e(this.theme_drop, assetAttributes.theme_drop);
    }

    public final AssetColorAttributes getAsset_color_attributes() {
        return this.asset_color_attributes;
    }

    @NotNull
    public final CreativeType getAsset_media_type() {
        return this.asset_media_type;
    }

    public final AssetConfig getSelected_asset() {
        return this.selected_asset;
    }

    @NotNull
    public final String getSelected_asset_id() {
        return this.selected_asset_id;
    }

    @NotNull
    public final String getSelected_asset_placeholder_id() {
        return this.selected_asset_placeholder_id;
    }

    @NotNull
    public final String getSelected_pathway_color() {
        return this.selected_pathway_color;
    }

    public final ThemeDropWidget getTheme_drop() {
        return this.theme_drop;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final AssetConfig getUnselected_asset() {
        return this.unselected_asset;
    }

    @NotNull
    public final String getUnselected_asset_id() {
        return this.unselected_asset_id;
    }

    @NotNull
    public final String getUnselected_asset_placeholder_id() {
        return this.unselected_asset_placeholder_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b((this.asset_media_type.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.unselected_asset_id), 37, this.selected_asset_id)) * 37, 37, this.selected_asset_placeholder_id), 37, this.unselected_asset_placeholder_id);
        AssetColorAttributes assetColorAttributes = this.asset_color_attributes;
        int iHashCode = (iB + (assetColorAttributes != null ? assetColorAttributes.hashCode() : 0)) * 37;
        AssetConfig assetConfig = this.selected_asset;
        int iHashCode2 = (iHashCode + (assetConfig != null ? assetConfig.hashCode() : 0)) * 37;
        AssetConfig assetConfig2 = this.unselected_asset;
        int iB2 = defpackage.w.b((iHashCode2 + (assetConfig2 != null ? assetConfig2.hashCode() : 0)) * 37, 37, this.selected_pathway_color);
        ThemeDropWidget themeDropWidget = this.theme_drop;
        int iHashCode3 = iB2 + (themeDropWidget != null ? themeDropWidget.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_asset_id=", Internal.sanitize(this.unselected_asset_id), arrayList);
        com.google.android.gms.internal.ads.a.v("selected_asset_id=", Internal.sanitize(this.selected_asset_id), arrayList);
        arrayList.add("asset_media_type=" + this.asset_media_type);
        com.google.android.gms.internal.ads.a.v("selected_asset_placeholder_id=", Internal.sanitize(this.selected_asset_placeholder_id), arrayList);
        com.google.android.gms.internal.ads.a.v("unselected_asset_placeholder_id=", Internal.sanitize(this.unselected_asset_placeholder_id), arrayList);
        AssetColorAttributes assetColorAttributes = this.asset_color_attributes;
        if (assetColorAttributes != null) {
            arrayList.add("asset_color_attributes=" + assetColorAttributes);
        }
        AssetConfig assetConfig = this.selected_asset;
        if (assetConfig != null) {
            arrayList.add("selected_asset=" + assetConfig);
        }
        AssetConfig assetConfig2 = this.unselected_asset;
        if (assetConfig2 != null) {
            arrayList.add("unselected_asset=" + assetConfig2);
        }
        com.google.android.gms.internal.ads.a.v("selected_pathway_color=", Internal.sanitize(this.selected_pathway_color), arrayList);
        ThemeDropWidget themeDropWidget = this.theme_drop;
        if (themeDropWidget != null) {
            arrayList.add("theme_drop=" + themeDropWidget);
        }
        return CollectionsKt.b0(arrayList, ", ", "AssetAttributes{", "}", null, 56);
    }

    public AssetAttributes() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public AssetAttributes(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull CreativeType creativeType, @NotNull String str4, @NotNull String str5, AssetColorAttributes assetColorAttributes, AssetConfig assetConfig, AssetConfig assetConfig2, @NotNull String str6, ThemeDropWidget themeDropWidget, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.unselected_asset_id = str2;
        this.selected_asset_id = str3;
        this.asset_media_type = creativeType;
        this.selected_asset_placeholder_id = str4;
        this.unselected_asset_placeholder_id = str5;
        this.asset_color_attributes = assetColorAttributes;
        this.selected_asset = assetConfig;
        this.unselected_asset = assetConfig2;
        this.selected_pathway_color = str6;
        this.theme_drop = themeDropWidget;
    }
}
