package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Header.CollapseConfig(zBooleanValue, zBooleanValue2, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Header.CollapseConfig collapseConfig = (Header.CollapseConfig) obj;
        if (collapseConfig.getEnabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(collapseConfig.getEnabled()));
        }
        if (collapseConfig.getIs_collapsed()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(collapseConfig.getIs_collapsed()));
        }
        if (!Intrinsics.e(collapseConfig.getCollapse_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, collapseConfig.getCollapse_icon());
        }
        if (!Intrinsics.e(collapseConfig.getExpand_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, collapseConfig.getExpand_icon());
        }
        protoWriter.writeBytes(collapseConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Header.CollapseConfig collapseConfig = (Header.CollapseConfig) obj;
        int iE = collapseConfig.unknownFields().e();
        if (collapseConfig.getEnabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(collapseConfig.getEnabled()));
        }
        if (collapseConfig.getIs_collapsed()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(collapseConfig.getIs_collapsed()));
        }
        if (!Intrinsics.e(collapseConfig.getCollapse_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, collapseConfig.getCollapse_icon());
        }
        return !Intrinsics.e(collapseConfig.getExpand_icon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, collapseConfig.getExpand_icon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Header.CollapseConfig.a((Header.CollapseConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Header.CollapseConfig collapseConfig = (Header.CollapseConfig) obj;
        reverseProtoWriter.writeBytes(collapseConfig.unknownFields());
        if (!Intrinsics.e(collapseConfig.getExpand_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, collapseConfig.getExpand_icon());
        }
        if (!Intrinsics.e(collapseConfig.getCollapse_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, collapseConfig.getCollapse_icon());
        }
        if (collapseConfig.getIs_collapsed()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(collapseConfig.getIs_collapsed()));
        }
        if (collapseConfig.getEnabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(collapseConfig.getEnabled()));
        }
    }
}
