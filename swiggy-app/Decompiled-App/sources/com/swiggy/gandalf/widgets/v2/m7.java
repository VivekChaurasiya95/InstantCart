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
public final class m7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FixedFacetConfig.ViewType viewTypeDecode = FixedFacetConfig.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        C0211Tooltip c0211TooltipDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FixedFacetConfig(viewTypeDecode, c0211TooltipDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    viewTypeDecode = FixedFacetConfig.ViewType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                c0211TooltipDecode = C0211Tooltip.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FixedFacetConfig fixedFacetConfig = (FixedFacetConfig) obj;
        if (!Intrinsics.e(fixedFacetConfig.getView_type(), FixedFacetConfig.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            FixedFacetConfig.ViewType.ADAPTER.encodeWithTag(protoWriter, 1, fixedFacetConfig.getView_type());
        }
        if (fixedFacetConfig.getTooltip() != null) {
            C0211Tooltip.ADAPTER.encodeWithTag(protoWriter, 2, fixedFacetConfig.getTooltip());
        }
        protoWriter.writeBytes(fixedFacetConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FixedFacetConfig fixedFacetConfig = (FixedFacetConfig) obj;
        int iE = fixedFacetConfig.unknownFields().e();
        if (!Intrinsics.e(fixedFacetConfig.getView_type(), FixedFacetConfig.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iE += FixedFacetConfig.ViewType.ADAPTER.encodedSizeWithTag(1, fixedFacetConfig.getView_type());
        }
        return fixedFacetConfig.getTooltip() != null ? C0211Tooltip.ADAPTER.encodedSizeWithTag(2, fixedFacetConfig.getTooltip()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FixedFacetConfig fixedFacetConfig = (FixedFacetConfig) obj;
        C0211Tooltip tooltip = fixedFacetConfig.getTooltip();
        return FixedFacetConfig.a(fixedFacetConfig, tooltip != null ? C0211Tooltip.ADAPTER.redact(tooltip) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FixedFacetConfig fixedFacetConfig = (FixedFacetConfig) obj;
        reverseProtoWriter.writeBytes(fixedFacetConfig.unknownFields());
        if (fixedFacetConfig.getTooltip() != null) {
            C0211Tooltip.ADAPTER.encodeWithTag(reverseProtoWriter, 2, fixedFacetConfig.getTooltip());
        }
        if (Intrinsics.e(fixedFacetConfig.getView_type(), FixedFacetConfig.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            return;
        }
        FixedFacetConfig.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, fixedFacetConfig.getView_type());
    }
}
