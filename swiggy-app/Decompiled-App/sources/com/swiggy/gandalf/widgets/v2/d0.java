package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CreativeType.CREATIVE_TYPE_INVALID creative_type_invalid = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        AssetColorAttributes assetColorAttributesDecode = null;
        AssetConfig assetConfigDecode = null;
        AssetConfig assetConfigDecode2 = null;
        ThemeDropWidget themeDropWidgetDecode = null;
        CreativeType creativeTypeDecode = creative_type_invalid;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AssetAttributes(strDecode6, strDecode, strDecode2, creativeTypeDecode, strDecode3, strDecode4, assetColorAttributesDecode, assetConfigDecode, assetConfigDecode2, strDecode5, themeDropWidgetDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 4:
                    try {
                        creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        creativeTypeDecode = creativeTypeDecode;
                        strDecode6 = strDecode6;
                        strDecode = strDecode;
                    }
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 7:
                    assetColorAttributesDecode = AssetColorAttributes.ADAPTER.decode(protoReader);
                    continue;
                case 8:
                    assetConfigDecode = AssetConfig.ADAPTER.decode(protoReader);
                    continue;
                case 9:
                    assetConfigDecode2 = AssetConfig.ADAPTER.decode(protoReader);
                    continue;
                case 10:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 11:
                    themeDropWidgetDecode = ThemeDropWidget.ADAPTER.decode(protoReader);
                    continue;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            creativeTypeDecode = creativeTypeDecode;
            strDecode6 = strDecode6;
            strDecode = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AssetAttributes assetAttributes = (AssetAttributes) obj;
        if (!Intrinsics.e(assetAttributes.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, assetAttributes.getTitle());
        }
        if (!Intrinsics.e(assetAttributes.getUnselected_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, assetAttributes.getUnselected_asset_id());
        }
        if (!Intrinsics.e(assetAttributes.getSelected_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, assetAttributes.getSelected_asset_id());
        }
        if (!Intrinsics.e(assetAttributes.getAsset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 4, assetAttributes.getAsset_media_type());
        }
        if (!Intrinsics.e(assetAttributes.getSelected_asset_placeholder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, assetAttributes.getSelected_asset_placeholder_id());
        }
        if (!Intrinsics.e(assetAttributes.getUnselected_asset_placeholder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, assetAttributes.getUnselected_asset_placeholder_id());
        }
        if (assetAttributes.getAsset_color_attributes() != null) {
            AssetColorAttributes.ADAPTER.encodeWithTag(protoWriter, 7, assetAttributes.getAsset_color_attributes());
        }
        if (assetAttributes.getSelected_asset() != null) {
            AssetConfig.ADAPTER.encodeWithTag(protoWriter, 8, assetAttributes.getSelected_asset());
        }
        if (assetAttributes.getUnselected_asset() != null) {
            AssetConfig.ADAPTER.encodeWithTag(protoWriter, 9, assetAttributes.getUnselected_asset());
        }
        if (!Intrinsics.e(assetAttributes.getSelected_pathway_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, assetAttributes.getSelected_pathway_color());
        }
        if (assetAttributes.getTheme_drop() != null) {
            ThemeDropWidget.ADAPTER.encodeWithTag(protoWriter, 11, assetAttributes.getTheme_drop());
        }
        protoWriter.writeBytes(assetAttributes.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AssetAttributes assetAttributes = (AssetAttributes) obj;
        int iE = assetAttributes.unknownFields().e();
        if (!Intrinsics.e(assetAttributes.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, assetAttributes.getTitle());
        }
        if (!Intrinsics.e(assetAttributes.getUnselected_asset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, assetAttributes.getUnselected_asset_id());
        }
        if (!Intrinsics.e(assetAttributes.getSelected_asset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, assetAttributes.getSelected_asset_id());
        }
        if (!Intrinsics.e(assetAttributes.getAsset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += CreativeType.ADAPTER.encodedSizeWithTag(4, assetAttributes.getAsset_media_type());
        }
        if (!Intrinsics.e(assetAttributes.getSelected_asset_placeholder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, assetAttributes.getSelected_asset_placeholder_id());
        }
        if (!Intrinsics.e(assetAttributes.getUnselected_asset_placeholder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, assetAttributes.getUnselected_asset_placeholder_id());
        }
        if (assetAttributes.getAsset_color_attributes() != null) {
            iE += AssetColorAttributes.ADAPTER.encodedSizeWithTag(7, assetAttributes.getAsset_color_attributes());
        }
        if (assetAttributes.getSelected_asset() != null) {
            iE += AssetConfig.ADAPTER.encodedSizeWithTag(8, assetAttributes.getSelected_asset());
        }
        if (assetAttributes.getUnselected_asset() != null) {
            iE += AssetConfig.ADAPTER.encodedSizeWithTag(9, assetAttributes.getUnselected_asset());
        }
        if (!Intrinsics.e(assetAttributes.getSelected_pathway_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, assetAttributes.getSelected_pathway_color());
        }
        return assetAttributes.getTheme_drop() != null ? ThemeDropWidget.ADAPTER.encodedSizeWithTag(11, assetAttributes.getTheme_drop()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AssetAttributes assetAttributes = (AssetAttributes) obj;
        AssetColorAttributes asset_color_attributes = assetAttributes.getAsset_color_attributes();
        AssetColorAttributes assetColorAttributesRedact = asset_color_attributes != null ? AssetColorAttributes.ADAPTER.redact(asset_color_attributes) : null;
        AssetConfig selected_asset = assetAttributes.getSelected_asset();
        AssetConfig assetConfigRedact = selected_asset != null ? AssetConfig.ADAPTER.redact(selected_asset) : null;
        AssetConfig unselected_asset = assetAttributes.getUnselected_asset();
        AssetConfig assetConfigRedact2 = unselected_asset != null ? AssetConfig.ADAPTER.redact(unselected_asset) : null;
        ThemeDropWidget theme_drop = assetAttributes.getTheme_drop();
        return AssetAttributes.a(assetAttributes, assetColorAttributesRedact, assetConfigRedact, assetConfigRedact2, theme_drop != null ? ThemeDropWidget.ADAPTER.redact(theme_drop) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AssetAttributes assetAttributes = (AssetAttributes) obj;
        reverseProtoWriter.writeBytes(assetAttributes.unknownFields());
        if (assetAttributes.getTheme_drop() != null) {
            ThemeDropWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 11, assetAttributes.getTheme_drop());
        }
        if (!Intrinsics.e(assetAttributes.getSelected_pathway_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, assetAttributes.getSelected_pathway_color());
        }
        if (assetAttributes.getUnselected_asset() != null) {
            AssetConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 9, assetAttributes.getUnselected_asset());
        }
        if (assetAttributes.getSelected_asset() != null) {
            AssetConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 8, assetAttributes.getSelected_asset());
        }
        if (assetAttributes.getAsset_color_attributes() != null) {
            AssetColorAttributes.ADAPTER.encodeWithTag(reverseProtoWriter, 7, assetAttributes.getAsset_color_attributes());
        }
        if (!Intrinsics.e(assetAttributes.getUnselected_asset_placeholder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, assetAttributes.getUnselected_asset_placeholder_id());
        }
        if (!Intrinsics.e(assetAttributes.getSelected_asset_placeholder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, assetAttributes.getSelected_asset_placeholder_id());
        }
        if (!Intrinsics.e(assetAttributes.getAsset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, assetAttributes.getAsset_media_type());
        }
        if (!Intrinsics.e(assetAttributes.getSelected_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, assetAttributes.getSelected_asset_id());
        }
        if (!Intrinsics.e(assetAttributes.getUnselected_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, assetAttributes.getUnselected_asset_id());
        }
        if (Intrinsics.e(assetAttributes.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, assetAttributes.getTitle());
    }
}
