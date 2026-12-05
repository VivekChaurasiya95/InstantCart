package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        int iIntValue = 0;
        boolean zBooleanValue2 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ExpectationNotifierIcon(strDecode, zBooleanValue, iIntValue, zBooleanValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ExpectationNotifierIcon expectationNotifierIcon = (ExpectationNotifierIcon) obj;
        if (!Intrinsics.e(expectationNotifierIcon.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, expectationNotifierIcon.getImage_id());
        }
        if (expectationNotifierIcon.getAnimation()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(expectationNotifierIcon.getAnimation()));
        }
        if (expectationNotifierIcon.getAnimation_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(expectationNotifierIcon.getAnimation_count()));
        }
        if (expectationNotifierIcon.getClickable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(expectationNotifierIcon.getClickable()));
        }
        protoWriter.writeBytes(expectationNotifierIcon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ExpectationNotifierIcon expectationNotifierIcon = (ExpectationNotifierIcon) obj;
        int iE = expectationNotifierIcon.unknownFields().e();
        if (!Intrinsics.e(expectationNotifierIcon.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, expectationNotifierIcon.getImage_id());
        }
        if (expectationNotifierIcon.getAnimation()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(expectationNotifierIcon.getAnimation()));
        }
        if (expectationNotifierIcon.getAnimation_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(expectationNotifierIcon.getAnimation_count()));
        }
        return expectationNotifierIcon.getClickable() ? ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(expectationNotifierIcon.getClickable())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ExpectationNotifierIcon.a((ExpectationNotifierIcon) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ExpectationNotifierIcon expectationNotifierIcon = (ExpectationNotifierIcon) obj;
        reverseProtoWriter.writeBytes(expectationNotifierIcon.unknownFields());
        if (expectationNotifierIcon.getClickable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(expectationNotifierIcon.getClickable()));
        }
        if (expectationNotifierIcon.getAnimation_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(expectationNotifierIcon.getAnimation_count()));
        }
        if (expectationNotifierIcon.getAnimation()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(expectationNotifierIcon.getAnimation()));
        }
        if (Intrinsics.e(expectationNotifierIcon.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, expectationNotifierIcon.getImage_id());
    }
}
