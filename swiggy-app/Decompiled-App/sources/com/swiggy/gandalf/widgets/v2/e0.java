package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AssetColorAttributes(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AssetColorAttributes assetColorAttributes = (AssetColorAttributes) obj;
        if (!Intrinsics.e(assetColorAttributes.getSelected_asset_title_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, assetColorAttributes.getSelected_asset_title_color());
        }
        if (!Intrinsics.e(assetColorAttributes.getUnselected_asset_title_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, assetColorAttributes.getUnselected_asset_title_color());
        }
        if (!Intrinsics.e(assetColorAttributes.getUnselected_bar_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, assetColorAttributes.getUnselected_bar_color());
        }
        if (!Intrinsics.e(assetColorAttributes.getSelected_asset_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, assetColorAttributes.getSelected_asset_background_color());
        }
        protoWriter.writeBytes(assetColorAttributes.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AssetColorAttributes assetColorAttributes = (AssetColorAttributes) obj;
        int iE = assetColorAttributes.unknownFields().e();
        if (!Intrinsics.e(assetColorAttributes.getSelected_asset_title_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, assetColorAttributes.getSelected_asset_title_color());
        }
        if (!Intrinsics.e(assetColorAttributes.getUnselected_asset_title_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, assetColorAttributes.getUnselected_asset_title_color());
        }
        if (!Intrinsics.e(assetColorAttributes.getUnselected_bar_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, assetColorAttributes.getUnselected_bar_color());
        }
        return !Intrinsics.e(assetColorAttributes.getSelected_asset_background_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, assetColorAttributes.getSelected_asset_background_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AssetColorAttributes.a((AssetColorAttributes) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AssetColorAttributes assetColorAttributes = (AssetColorAttributes) obj;
        reverseProtoWriter.writeBytes(assetColorAttributes.unknownFields());
        if (!Intrinsics.e(assetColorAttributes.getSelected_asset_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, assetColorAttributes.getSelected_asset_background_color());
        }
        if (!Intrinsics.e(assetColorAttributes.getUnselected_bar_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, assetColorAttributes.getUnselected_bar_color());
        }
        if (!Intrinsics.e(assetColorAttributes.getUnselected_asset_title_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, assetColorAttributes.getUnselected_asset_title_color());
        }
        if (Intrinsics.e(assetColorAttributes.getSelected_asset_title_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, assetColorAttributes.getSelected_asset_title_color());
    }
}
