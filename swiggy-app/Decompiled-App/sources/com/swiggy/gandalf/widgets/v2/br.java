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
public final class br extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        long jLongValue = 0;
        String strDecode4 = strDecode3;
        while (true) {
            boolean z = zBooleanValue;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new WelcomeWidget.Timer(z, jLongValue, strDecode4, strDecode, strDecode2, fontNameDecode, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        break;
                    case 2:
                        jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                        break;
                    case 3:
                        strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        try {
                            fontNameDecode = FontName.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 7:
                        strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
            zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        WelcomeWidget.Timer timer = (WelcomeWidget.Timer) obj;
        if (timer.getIs_timer_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(timer.getIs_timer_enabled()));
        }
        if (timer.getExpires_in_seconds() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(timer.getExpires_in_seconds()));
        }
        if (!Intrinsics.e(timer.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, timer.getColor());
        }
        if (!Intrinsics.e(timer.getPrefix_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, timer.getPrefix_text());
        }
        if (!Intrinsics.e(timer.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, timer.getBackground_color());
        }
        if (!Intrinsics.e(timer.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 6, timer.getFont());
        }
        if (!Intrinsics.e(timer.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, timer.getIcon());
        }
        protoWriter.writeBytes(timer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        WelcomeWidget.Timer timer = (WelcomeWidget.Timer) obj;
        int iE = timer.unknownFields().e();
        if (timer.getIs_timer_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(timer.getIs_timer_enabled()));
        }
        if (timer.getExpires_in_seconds() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(timer.getExpires_in_seconds()));
        }
        if (!Intrinsics.e(timer.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, timer.getColor());
        }
        if (!Intrinsics.e(timer.getPrefix_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, timer.getPrefix_text());
        }
        if (!Intrinsics.e(timer.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, timer.getBackground_color());
        }
        if (!Intrinsics.e(timer.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(6, timer.getFont());
        }
        return !Intrinsics.e(timer.getIcon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, timer.getIcon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return WelcomeWidget.Timer.a((WelcomeWidget.Timer) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        WelcomeWidget.Timer timer = (WelcomeWidget.Timer) obj;
        reverseProtoWriter.writeBytes(timer.unknownFields());
        if (!Intrinsics.e(timer.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, timer.getIcon());
        }
        if (!Intrinsics.e(timer.getFont(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 6, timer.getFont());
        }
        if (!Intrinsics.e(timer.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, timer.getBackground_color());
        }
        if (!Intrinsics.e(timer.getPrefix_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, timer.getPrefix_text());
        }
        if (!Intrinsics.e(timer.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, timer.getColor());
        }
        if (timer.getExpires_in_seconds() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(timer.getExpires_in_seconds()));
        }
        if (timer.getIs_timer_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(timer.getIs_timer_enabled()));
        }
    }
}
