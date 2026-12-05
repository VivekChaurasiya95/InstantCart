package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import j$.time.Instant;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class df extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        boolean zBooleanValue = false;
        Instant instantDecode = null;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MetaResponse(strDecode, strDecode8, strDecode9, zBooleanValue, strDecode2, instantDecode, strDecode3, strDecode4, strDecode5, strDecode6, strDecode7, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    instantDecode = ProtoAdapter.INSTANT.decode(protoReader);
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MetaResponse metaResponse = (MetaResponse) obj;
        if (!Intrinsics.e(metaResponse.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, metaResponse.getTid());
        }
        if (!Intrinsics.e(metaResponse.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, metaResponse.getSid());
        }
        if (!Intrinsics.e(metaResponse.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, metaResponse.getDevice_id());
        }
        if (metaResponse.getBcp_mode()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(metaResponse.getBcp_mode()));
        }
        if (!Intrinsics.e(metaResponse.getRequest_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, metaResponse.getRequest_id());
        }
        if (metaResponse.getApi_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 6, metaResponse.getApi_time());
        }
        if (!Intrinsics.e(metaResponse.getSource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, metaResponse.getSource());
        }
        if (!Intrinsics.e(metaResponse.getJid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, metaResponse.getJid());
        }
        if (!Intrinsics.e(metaResponse.getEncoded_location_ctx(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, metaResponse.getEncoded_location_ctx());
        }
        if (!Intrinsics.e(metaResponse.getEncoded_loyalty_ctx(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, metaResponse.getEncoded_loyalty_ctx());
        }
        if (!Intrinsics.e(metaResponse.getFirst_psegment_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, metaResponse.getFirst_psegment_id());
        }
        protoWriter.writeBytes(metaResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MetaResponse metaResponse = (MetaResponse) obj;
        int iE = metaResponse.unknownFields().e();
        if (!Intrinsics.e(metaResponse.getTid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, metaResponse.getTid());
        }
        if (!Intrinsics.e(metaResponse.getSid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, metaResponse.getSid());
        }
        if (!Intrinsics.e(metaResponse.getDevice_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, metaResponse.getDevice_id());
        }
        if (metaResponse.getBcp_mode()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(metaResponse.getBcp_mode()));
        }
        if (!Intrinsics.e(metaResponse.getRequest_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, metaResponse.getRequest_id());
        }
        if (metaResponse.getApi_time() != null) {
            iE += ProtoAdapter.INSTANT.encodedSizeWithTag(6, metaResponse.getApi_time());
        }
        if (!Intrinsics.e(metaResponse.getSource(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, metaResponse.getSource());
        }
        if (!Intrinsics.e(metaResponse.getJid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, metaResponse.getJid());
        }
        if (!Intrinsics.e(metaResponse.getEncoded_location_ctx(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, metaResponse.getEncoded_location_ctx());
        }
        if (!Intrinsics.e(metaResponse.getEncoded_loyalty_ctx(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, metaResponse.getEncoded_loyalty_ctx());
        }
        return !Intrinsics.e(metaResponse.getFirst_psegment_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(11, metaResponse.getFirst_psegment_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MetaResponse metaResponse = (MetaResponse) obj;
        Instant api_time = metaResponse.getApi_time();
        return MetaResponse.a(metaResponse, api_time != null ? ProtoAdapter.INSTANT.redact(api_time) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MetaResponse metaResponse = (MetaResponse) obj;
        reverseProtoWriter.writeBytes(metaResponse.unknownFields());
        if (!Intrinsics.e(metaResponse.getFirst_psegment_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, metaResponse.getFirst_psegment_id());
        }
        if (!Intrinsics.e(metaResponse.getEncoded_loyalty_ctx(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, metaResponse.getEncoded_loyalty_ctx());
        }
        if (!Intrinsics.e(metaResponse.getEncoded_location_ctx(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, metaResponse.getEncoded_location_ctx());
        }
        if (!Intrinsics.e(metaResponse.getJid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, metaResponse.getJid());
        }
        if (!Intrinsics.e(metaResponse.getSource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, metaResponse.getSource());
        }
        if (metaResponse.getApi_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 6, metaResponse.getApi_time());
        }
        if (!Intrinsics.e(metaResponse.getRequest_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, metaResponse.getRequest_id());
        }
        if (metaResponse.getBcp_mode()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(metaResponse.getBcp_mode()));
        }
        if (!Intrinsics.e(metaResponse.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, metaResponse.getDevice_id());
        }
        if (!Intrinsics.e(metaResponse.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, metaResponse.getSid());
        }
        if (Intrinsics.e(metaResponse.getTid(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, metaResponse.getTid());
    }
}
