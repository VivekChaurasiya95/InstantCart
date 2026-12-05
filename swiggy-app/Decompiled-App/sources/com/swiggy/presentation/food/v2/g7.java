package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MenuScrollConfig(zBooleanValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MenuScrollConfig menuScrollConfig = (MenuScrollConfig) obj;
        if (menuScrollConfig.getDisable_scroll()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(menuScrollConfig.getDisable_scroll()));
        }
        if (!Intrinsics.e(menuScrollConfig.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, menuScrollConfig.getScroll_identifier());
        }
        protoWriter.writeBytes(menuScrollConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MenuScrollConfig menuScrollConfig = (MenuScrollConfig) obj;
        int iE = menuScrollConfig.unknownFields().e();
        if (menuScrollConfig.getDisable_scroll()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(menuScrollConfig.getDisable_scroll()));
        }
        return !Intrinsics.e(menuScrollConfig.getScroll_identifier(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, menuScrollConfig.getScroll_identifier()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return MenuScrollConfig.a((MenuScrollConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MenuScrollConfig menuScrollConfig = (MenuScrollConfig) obj;
        reverseProtoWriter.writeBytes(menuScrollConfig.unknownFields());
        if (!Intrinsics.e(menuScrollConfig.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, menuScrollConfig.getScroll_identifier());
        }
        if (menuScrollConfig.getDisable_scroll()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(menuScrollConfig.getDisable_scroll()));
        }
    }
}
