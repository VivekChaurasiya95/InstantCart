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
public final class oc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Layout.AutoScrollConfig.AutoScrollType autoScrollTypeDecode = Layout.AutoScrollConfig.AutoScrollType.AUTO_SCROLL_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Layout.AutoScrollConfig(zBooleanValue, iIntValue, iIntValue2, autoScrollTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    autoScrollTypeDecode = Layout.AutoScrollConfig.AutoScrollType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Layout.AutoScrollConfig autoScrollConfig = (Layout.AutoScrollConfig) obj;
        if (autoScrollConfig.getIs_scroll_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(autoScrollConfig.getIs_scroll_enabled()));
        }
        if (autoScrollConfig.getAuto_scroll_duration() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(autoScrollConfig.getAuto_scroll_duration()));
        }
        if (autoScrollConfig.getAuto_scroll_reset_duration() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(autoScrollConfig.getAuto_scroll_reset_duration()));
        }
        if (!Intrinsics.e(autoScrollConfig.getAuto_scroll_type(), Layout.AutoScrollConfig.AutoScrollType.AUTO_SCROLL_TYPE_INVALID.INSTANCE)) {
            Layout.AutoScrollConfig.AutoScrollType.ADAPTER.encodeWithTag(protoWriter, 4, autoScrollConfig.getAuto_scroll_type());
        }
        protoWriter.writeBytes(autoScrollConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Layout.AutoScrollConfig autoScrollConfig = (Layout.AutoScrollConfig) obj;
        int iE = autoScrollConfig.unknownFields().e();
        if (autoScrollConfig.getIs_scroll_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(autoScrollConfig.getIs_scroll_enabled()));
        }
        if (autoScrollConfig.getAuto_scroll_duration() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(autoScrollConfig.getAuto_scroll_duration()));
        }
        if (autoScrollConfig.getAuto_scroll_reset_duration() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(autoScrollConfig.getAuto_scroll_reset_duration()));
        }
        return !Intrinsics.e(autoScrollConfig.getAuto_scroll_type(), Layout.AutoScrollConfig.AutoScrollType.AUTO_SCROLL_TYPE_INVALID.INSTANCE) ? Layout.AutoScrollConfig.AutoScrollType.ADAPTER.encodedSizeWithTag(4, autoScrollConfig.getAuto_scroll_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Layout.AutoScrollConfig.a((Layout.AutoScrollConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Layout.AutoScrollConfig autoScrollConfig = (Layout.AutoScrollConfig) obj;
        reverseProtoWriter.writeBytes(autoScrollConfig.unknownFields());
        if (!Intrinsics.e(autoScrollConfig.getAuto_scroll_type(), Layout.AutoScrollConfig.AutoScrollType.AUTO_SCROLL_TYPE_INVALID.INSTANCE)) {
            Layout.AutoScrollConfig.AutoScrollType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, autoScrollConfig.getAuto_scroll_type());
        }
        if (autoScrollConfig.getAuto_scroll_reset_duration() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(autoScrollConfig.getAuto_scroll_reset_duration()));
        }
        if (autoScrollConfig.getAuto_scroll_duration() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(autoScrollConfig.getAuto_scroll_duration()));
        }
        if (autoScrollConfig.getIs_scroll_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(autoScrollConfig.getIs_scroll_enabled()));
        }
    }
}
