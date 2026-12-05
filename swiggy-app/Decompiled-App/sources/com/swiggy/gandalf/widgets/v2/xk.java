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
public final class xk extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ScrollAnchorBehaviourType scrollAnchorBehaviourTypeDecode = ScrollAnchorBehaviourType.SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        int iIntValue = 0;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ScrollAnchor(strDecode2, strDecode, zBooleanValue, iIntValue, scrollAnchorBehaviourTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 4) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    scrollAnchorBehaviourTypeDecode = ScrollAnchorBehaviourType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ScrollAnchor scrollAnchor = (ScrollAnchor) obj;
        if (!Intrinsics.e(scrollAnchor.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, scrollAnchor.getId());
        }
        if (!Intrinsics.e(scrollAnchor.getAnchor_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, scrollAnchor.getAnchor_name());
        }
        if (scrollAnchor.getScroll_to_anchor_position()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(scrollAnchor.getScroll_to_anchor_position()));
        }
        if (scrollAnchor.getAnchor_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(scrollAnchor.getAnchor_item_count()));
        }
        if (!Intrinsics.e(scrollAnchor.getBehaviour_type(), ScrollAnchorBehaviourType.SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID.INSTANCE)) {
            ScrollAnchorBehaviourType.ADAPTER.encodeWithTag(protoWriter, 5, scrollAnchor.getBehaviour_type());
        }
        protoWriter.writeBytes(scrollAnchor.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ScrollAnchor scrollAnchor = (ScrollAnchor) obj;
        int iE = scrollAnchor.unknownFields().e();
        if (!Intrinsics.e(scrollAnchor.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, scrollAnchor.getId());
        }
        if (!Intrinsics.e(scrollAnchor.getAnchor_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, scrollAnchor.getAnchor_name());
        }
        if (scrollAnchor.getScroll_to_anchor_position()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(scrollAnchor.getScroll_to_anchor_position()));
        }
        if (scrollAnchor.getAnchor_item_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(scrollAnchor.getAnchor_item_count()));
        }
        return !Intrinsics.e(scrollAnchor.getBehaviour_type(), ScrollAnchorBehaviourType.SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID.INSTANCE) ? ScrollAnchorBehaviourType.ADAPTER.encodedSizeWithTag(5, scrollAnchor.getBehaviour_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ScrollAnchor.a((ScrollAnchor) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ScrollAnchor scrollAnchor = (ScrollAnchor) obj;
        reverseProtoWriter.writeBytes(scrollAnchor.unknownFields());
        if (!Intrinsics.e(scrollAnchor.getBehaviour_type(), ScrollAnchorBehaviourType.SCROLL_ANCHOR_BEHAVIOUR_TYPE_INVALID.INSTANCE)) {
            ScrollAnchorBehaviourType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, scrollAnchor.getBehaviour_type());
        }
        if (scrollAnchor.getAnchor_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(scrollAnchor.getAnchor_item_count()));
        }
        if (scrollAnchor.getScroll_to_anchor_position()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(scrollAnchor.getScroll_to_anchor_position()));
        }
        if (!Intrinsics.e(scrollAnchor.getAnchor_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, scrollAnchor.getAnchor_name());
        }
        if (Intrinsics.e(scrollAnchor.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, scrollAnchor.getId());
    }
}
