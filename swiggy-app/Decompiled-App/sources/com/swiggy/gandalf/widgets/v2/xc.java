package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Layout.SeparatorConfig.SeparatorStyle separatorStyleDecode = null;
        boolean zBooleanValue = false;
        Layout.SeparatorConfig.SeparatorStyle separatorStyleDecode2 = null;
        Layout.SeparatorConfig.SeparatorStyle separatorStyleDecode3 = null;
        Layout.SeparatorConfig.SeparatorStyle separatorStyleDecode4 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Layout.SeparatorConfig(zBooleanValue, separatorStyleDecode, separatorStyleDecode2, separatorStyleDecode3, separatorStyleDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                separatorStyleDecode = Layout.SeparatorConfig.SeparatorStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                separatorStyleDecode2 = Layout.SeparatorConfig.SeparatorStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                separatorStyleDecode3 = Layout.SeparatorConfig.SeparatorStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                separatorStyleDecode4 = Layout.SeparatorConfig.SeparatorStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Layout.SeparatorConfig separatorConfig = (Layout.SeparatorConfig) obj;
        if (separatorConfig.getIs_separator_visible()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(separatorConfig.getIs_separator_visible()));
        }
        if (separatorConfig.getTop() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(protoWriter, 2, separatorConfig.getTop());
        }
        if (separatorConfig.getBottom() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(protoWriter, 3, separatorConfig.getBottom());
        }
        if (separatorConfig.getLeft() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(protoWriter, 4, separatorConfig.getLeft());
        }
        if (separatorConfig.getRight() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(protoWriter, 5, separatorConfig.getRight());
        }
        protoWriter.writeBytes(separatorConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Layout.SeparatorConfig separatorConfig = (Layout.SeparatorConfig) obj;
        int iE = separatorConfig.unknownFields().e();
        if (separatorConfig.getIs_separator_visible()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(separatorConfig.getIs_separator_visible()));
        }
        if (separatorConfig.getTop() != null) {
            iE += Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodedSizeWithTag(2, separatorConfig.getTop());
        }
        if (separatorConfig.getBottom() != null) {
            iE += Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodedSizeWithTag(3, separatorConfig.getBottom());
        }
        if (separatorConfig.getLeft() != null) {
            iE += Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodedSizeWithTag(4, separatorConfig.getLeft());
        }
        return separatorConfig.getRight() != null ? Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodedSizeWithTag(5, separatorConfig.getRight()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Layout.SeparatorConfig separatorConfig = (Layout.SeparatorConfig) obj;
        Layout.SeparatorConfig.SeparatorStyle top = separatorConfig.getTop();
        Layout.SeparatorConfig.SeparatorStyle separatorStyleRedact = top != null ? Layout.SeparatorConfig.SeparatorStyle.ADAPTER.redact(top) : null;
        Layout.SeparatorConfig.SeparatorStyle bottom = separatorConfig.getBottom();
        Layout.SeparatorConfig.SeparatorStyle separatorStyleRedact2 = bottom != null ? Layout.SeparatorConfig.SeparatorStyle.ADAPTER.redact(bottom) : null;
        Layout.SeparatorConfig.SeparatorStyle left = separatorConfig.getLeft();
        Layout.SeparatorConfig.SeparatorStyle separatorStyleRedact3 = left != null ? Layout.SeparatorConfig.SeparatorStyle.ADAPTER.redact(left) : null;
        Layout.SeparatorConfig.SeparatorStyle right = separatorConfig.getRight();
        return Layout.SeparatorConfig.a(separatorConfig, separatorStyleRedact, separatorStyleRedact2, separatorStyleRedact3, right != null ? Layout.SeparatorConfig.SeparatorStyle.ADAPTER.redact(right) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Layout.SeparatorConfig separatorConfig = (Layout.SeparatorConfig) obj;
        reverseProtoWriter.writeBytes(separatorConfig.unknownFields());
        if (separatorConfig.getRight() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, separatorConfig.getRight());
        }
        if (separatorConfig.getLeft() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, separatorConfig.getLeft());
        }
        if (separatorConfig.getBottom() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, separatorConfig.getBottom());
        }
        if (separatorConfig.getTop() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, separatorConfig.getTop());
        }
        if (separatorConfig.getIs_separator_visible()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(separatorConfig.getIs_separator_visible()));
        }
    }
}
