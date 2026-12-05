package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class pj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RedirectionConfig(zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RedirectionConfig redirectionConfig = (RedirectionConfig) obj;
        if (redirectionConfig.getIs_menu_redirection_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(redirectionConfig.getIs_menu_redirection_disabled()));
        }
        protoWriter.writeBytes(redirectionConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RedirectionConfig redirectionConfig = (RedirectionConfig) obj;
        int iE = redirectionConfig.unknownFields().e();
        return redirectionConfig.getIs_menu_redirection_disabled() ? ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(redirectionConfig.getIs_menu_redirection_disabled())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RedirectionConfig.a((RedirectionConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RedirectionConfig redirectionConfig = (RedirectionConfig) obj;
        reverseProtoWriter.writeBytes(redirectionConfig.unknownFields());
        if (redirectionConfig.getIs_menu_redirection_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(redirectionConfig.getIs_menu_redirection_disabled()));
        }
    }
}
