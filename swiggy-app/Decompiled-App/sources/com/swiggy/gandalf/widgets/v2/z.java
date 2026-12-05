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
public final class z extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Asset.Position positionDecode = Asset.Position.POSITION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Margin marginDecode = null;
        BorderStyleV2 borderStyleV2Decode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Asset.AssetStyle(positionDecode, marginDecode, borderStyleV2Decode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    positionDecode = Asset.Position.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                marginDecode = Margin.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                borderStyleV2Decode = BorderStyleV2.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Asset.AssetStyle assetStyle = (Asset.AssetStyle) obj;
        if (!Intrinsics.e(assetStyle.getPosition(), Asset.Position.POSITION_INVALID.INSTANCE)) {
            Asset.Position.ADAPTER.encodeWithTag(protoWriter, 1, assetStyle.getPosition());
        }
        if (assetStyle.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(protoWriter, 2, assetStyle.getMargin());
        }
        if (assetStyle.getBorder_style() != null) {
            BorderStyleV2.ADAPTER.encodeWithTag(protoWriter, 3, assetStyle.getBorder_style());
        }
        protoWriter.writeBytes(assetStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Asset.AssetStyle assetStyle = (Asset.AssetStyle) obj;
        int iE = assetStyle.unknownFields().e();
        if (!Intrinsics.e(assetStyle.getPosition(), Asset.Position.POSITION_INVALID.INSTANCE)) {
            iE += Asset.Position.ADAPTER.encodedSizeWithTag(1, assetStyle.getPosition());
        }
        if (assetStyle.getMargin() != null) {
            iE += Margin.ADAPTER.encodedSizeWithTag(2, assetStyle.getMargin());
        }
        return assetStyle.getBorder_style() != null ? BorderStyleV2.ADAPTER.encodedSizeWithTag(3, assetStyle.getBorder_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Asset.AssetStyle assetStyle = (Asset.AssetStyle) obj;
        Margin margin = assetStyle.getMargin();
        Margin marginRedact = margin != null ? Margin.ADAPTER.redact(margin) : null;
        BorderStyleV2 border_style = assetStyle.getBorder_style();
        return Asset.AssetStyle.a(assetStyle, marginRedact, border_style != null ? BorderStyleV2.ADAPTER.redact(border_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Asset.AssetStyle assetStyle = (Asset.AssetStyle) obj;
        reverseProtoWriter.writeBytes(assetStyle.unknownFields());
        if (assetStyle.getBorder_style() != null) {
            BorderStyleV2.ADAPTER.encodeWithTag(reverseProtoWriter, 3, assetStyle.getBorder_style());
        }
        if (assetStyle.getMargin() != null) {
            Margin.ADAPTER.encodeWithTag(reverseProtoWriter, 2, assetStyle.getMargin());
        }
        if (Intrinsics.e(assetStyle.getPosition(), Asset.Position.POSITION_INVALID.INSTANCE)) {
            return;
        }
        Asset.Position.ADAPTER.encodeWithTag(reverseProtoWriter, 1, assetStyle.getPosition());
    }
}
