package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        TabConfig.TabStyle tabStyleDecode = TabConfig.TabStyle.TAB_STYLE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TabConfig(tabStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    tabStyleDecode = TabConfig.TabStyle.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TabConfig tabConfig = (TabConfig) obj;
        if (!Intrinsics.e(tabConfig.getTab_style(), TabConfig.TabStyle.TAB_STYLE_INVALID.INSTANCE)) {
            TabConfig.TabStyle.ADAPTER.encodeWithTag(protoWriter, 1, tabConfig.getTab_style());
        }
        protoWriter.writeBytes(tabConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TabConfig tabConfig = (TabConfig) obj;
        int iE = tabConfig.unknownFields().e();
        return !Intrinsics.e(tabConfig.getTab_style(), TabConfig.TabStyle.TAB_STYLE_INVALID.INSTANCE) ? TabConfig.TabStyle.ADAPTER.encodedSizeWithTag(1, tabConfig.getTab_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TabConfig.a((TabConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TabConfig tabConfig = (TabConfig) obj;
        reverseProtoWriter.writeBytes(tabConfig.unknownFields());
        if (Intrinsics.e(tabConfig.getTab_style(), TabConfig.TabStyle.TAB_STYLE_INVALID.INSTANCE)) {
            return;
        }
        TabConfig.TabStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 1, tabConfig.getTab_style());
    }
}
