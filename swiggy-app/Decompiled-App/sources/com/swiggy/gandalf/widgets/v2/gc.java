package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class gc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        boolean zBooleanValue = false;
        int iIntValue = 0;
        while (true) {
            long j2 = jLongValue;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new ItemBanner.ItemScrollConfig(zBooleanValue, j2, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                } else if (iNextTag != 2) {
                    if (iNextTag != 3) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    }
                }
            }
            jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemBanner.ItemScrollConfig itemScrollConfig = (ItemBanner.ItemScrollConfig) obj;
        if (itemScrollConfig.getIs_scroll_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(itemScrollConfig.getIs_scroll_enabled()));
        }
        if (itemScrollConfig.getAuto_scroll_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(itemScrollConfig.getAuto_scroll_duration()));
        }
        if (itemScrollConfig.getNum_of_auto_scrolls() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(itemScrollConfig.getNum_of_auto_scrolls()));
        }
        protoWriter.writeBytes(itemScrollConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemBanner.ItemScrollConfig itemScrollConfig = (ItemBanner.ItemScrollConfig) obj;
        int iE = itemScrollConfig.unknownFields().e();
        if (itemScrollConfig.getIs_scroll_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(itemScrollConfig.getIs_scroll_enabled()));
        }
        if (itemScrollConfig.getAuto_scroll_duration() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(itemScrollConfig.getAuto_scroll_duration()));
        }
        return itemScrollConfig.getNum_of_auto_scrolls() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(itemScrollConfig.getNum_of_auto_scrolls())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ItemBanner.ItemScrollConfig.a((ItemBanner.ItemScrollConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemBanner.ItemScrollConfig itemScrollConfig = (ItemBanner.ItemScrollConfig) obj;
        reverseProtoWriter.writeBytes(itemScrollConfig.unknownFields());
        if (itemScrollConfig.getNum_of_auto_scrolls() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(itemScrollConfig.getNum_of_auto_scrolls()));
        }
        if (itemScrollConfig.getAuto_scroll_duration() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(itemScrollConfig.getAuto_scroll_duration()));
        }
        if (itemScrollConfig.getIs_scroll_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(itemScrollConfig.getIs_scroll_enabled()));
        }
    }
}
