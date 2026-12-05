package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        int iIntValue = 0;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FtueConfig(strDecode, strDecode4, strDecode2, iIntValue, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FtueConfig ftueConfig = (FtueConfig) obj;
        if (!Intrinsics.e(ftueConfig.getLottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, ftueConfig.getLottie_url());
        }
        if (!Intrinsics.e(ftueConfig.getFallback_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, ftueConfig.getFallback_asset_id());
        }
        if (!Intrinsics.e(ftueConfig.getCta_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, ftueConfig.getCta_asset_id());
        }
        if (ftueConfig.getFtue_max_frequency() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(ftueConfig.getFtue_max_frequency()));
        }
        if (!Intrinsics.e(ftueConfig.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, ftueConfig.getBackground_color());
        }
        protoWriter.writeBytes(ftueConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FtueConfig ftueConfig = (FtueConfig) obj;
        int iE = ftueConfig.unknownFields().e();
        if (!Intrinsics.e(ftueConfig.getLottie_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, ftueConfig.getLottie_url());
        }
        if (!Intrinsics.e(ftueConfig.getFallback_asset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, ftueConfig.getFallback_asset_id());
        }
        if (!Intrinsics.e(ftueConfig.getCta_asset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, ftueConfig.getCta_asset_id());
        }
        if (ftueConfig.getFtue_max_frequency() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(ftueConfig.getFtue_max_frequency()));
        }
        return !Intrinsics.e(ftueConfig.getBackground_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, ftueConfig.getBackground_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FtueConfig.a((FtueConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FtueConfig ftueConfig = (FtueConfig) obj;
        reverseProtoWriter.writeBytes(ftueConfig.unknownFields());
        if (!Intrinsics.e(ftueConfig.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, ftueConfig.getBackground_color());
        }
        if (ftueConfig.getFtue_max_frequency() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(ftueConfig.getFtue_max_frequency()));
        }
        if (!Intrinsics.e(ftueConfig.getCta_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, ftueConfig.getCta_asset_id());
        }
        if (!Intrinsics.e(ftueConfig.getFallback_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, ftueConfig.getFallback_asset_id());
        }
        if (Intrinsics.e(ftueConfig.getLottie_url(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, ftueConfig.getLottie_url());
    }
}
