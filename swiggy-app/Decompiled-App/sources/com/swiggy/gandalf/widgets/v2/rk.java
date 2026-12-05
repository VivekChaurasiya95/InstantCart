package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class rk extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        RibbonAsset ribbonAssetDecode = null;
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RibbonUiMeta(ribbonAssetDecode, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                ribbonAssetDecode = RibbonAsset.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RibbonUiMeta ribbonUiMeta = (RibbonUiMeta) obj;
        if (ribbonUiMeta.getAsset() != null) {
            RibbonAsset.ADAPTER.encodeWithTag(protoWriter, 1, ribbonUiMeta.getAsset());
        }
        if (!Intrinsics.e(ribbonUiMeta.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, ribbonUiMeta.getBackground_color());
        }
        if (!Intrinsics.e(ribbonUiMeta.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, ribbonUiMeta.getText_color());
        }
        protoWriter.writeBytes(ribbonUiMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RibbonUiMeta ribbonUiMeta = (RibbonUiMeta) obj;
        int iE = ribbonUiMeta.unknownFields().e();
        if (ribbonUiMeta.getAsset() != null) {
            iE += RibbonAsset.ADAPTER.encodedSizeWithTag(1, ribbonUiMeta.getAsset());
        }
        if (!Intrinsics.e(ribbonUiMeta.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, ribbonUiMeta.getBackground_color());
        }
        return !Intrinsics.e(ribbonUiMeta.getText_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, ribbonUiMeta.getText_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RibbonUiMeta ribbonUiMeta = (RibbonUiMeta) obj;
        RibbonAsset asset = ribbonUiMeta.getAsset();
        return RibbonUiMeta.a(ribbonUiMeta, asset != null ? RibbonAsset.ADAPTER.redact(asset) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RibbonUiMeta ribbonUiMeta = (RibbonUiMeta) obj;
        reverseProtoWriter.writeBytes(ribbonUiMeta.unknownFields());
        if (!Intrinsics.e(ribbonUiMeta.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, ribbonUiMeta.getText_color());
        }
        if (!Intrinsics.e(ribbonUiMeta.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, ribbonUiMeta.getBackground_color());
        }
        if (ribbonUiMeta.getAsset() != null) {
            RibbonAsset.ADAPTER.encodeWithTag(reverseProtoWriter, 1, ribbonUiMeta.getAsset());
        }
    }
}
