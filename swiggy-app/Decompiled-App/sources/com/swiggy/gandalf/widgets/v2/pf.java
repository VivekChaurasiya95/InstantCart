package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class pf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Asset assetDecode = null;
        IconStyle iconStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MuteIcon(assetDecode, iconStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                assetDecode = Asset.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iconStyleDecode = IconStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MuteIcon muteIcon = (MuteIcon) obj;
        if (muteIcon.getIcon_asset() != null) {
            Asset.ADAPTER.encodeWithTag(protoWriter, 1, muteIcon.getIcon_asset());
        }
        if (muteIcon.getIcon_style() != null) {
            IconStyle.ADAPTER.encodeWithTag(protoWriter, 2, muteIcon.getIcon_style());
        }
        protoWriter.writeBytes(muteIcon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MuteIcon muteIcon = (MuteIcon) obj;
        int iE = muteIcon.unknownFields().e();
        if (muteIcon.getIcon_asset() != null) {
            iE += Asset.ADAPTER.encodedSizeWithTag(1, muteIcon.getIcon_asset());
        }
        return muteIcon.getIcon_style() != null ? IconStyle.ADAPTER.encodedSizeWithTag(2, muteIcon.getIcon_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MuteIcon muteIcon = (MuteIcon) obj;
        Asset icon_asset = muteIcon.getIcon_asset();
        Asset assetRedact = icon_asset != null ? Asset.ADAPTER.redact(icon_asset) : null;
        IconStyle icon_style = muteIcon.getIcon_style();
        return new MuteIcon(assetRedact, icon_style != null ? IconStyle.ADAPTER.redact(icon_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MuteIcon muteIcon = (MuteIcon) obj;
        reverseProtoWriter.writeBytes(muteIcon.unknownFields());
        if (muteIcon.getIcon_style() != null) {
            IconStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, muteIcon.getIcon_style());
        }
        if (muteIcon.getIcon_asset() != null) {
            Asset.ADAPTER.encodeWithTag(reverseProtoWriter, 1, muteIcon.getIcon_asset());
        }
    }
}
