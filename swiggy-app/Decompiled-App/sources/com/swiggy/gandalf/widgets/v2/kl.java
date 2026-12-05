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
public final class kl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        SelectionConfig.SelectType selectTypeDecode = SelectionConfig.SelectType.SELECT_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SelectionConfig(selectTypeDecode, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    selectTypeDecode = SelectionConfig.SelectType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.UINT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SelectionConfig selectionConfig = (SelectionConfig) obj;
        if (!Intrinsics.e(selectionConfig.getSelect_type(), SelectionConfig.SelectType.SELECT_TYPE_INVALID.INSTANCE)) {
            SelectionConfig.SelectType.ADAPTER.encodeWithTag(protoWriter, 1, selectionConfig.getSelect_type());
        }
        if (selectionConfig.getMinimum_selection() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 2, Integer.valueOf(selectionConfig.getMinimum_selection()));
        }
        protoWriter.writeBytes(selectionConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SelectionConfig selectionConfig = (SelectionConfig) obj;
        int iE = selectionConfig.unknownFields().e();
        if (!Intrinsics.e(selectionConfig.getSelect_type(), SelectionConfig.SelectType.SELECT_TYPE_INVALID.INSTANCE)) {
            iE += SelectionConfig.SelectType.ADAPTER.encodedSizeWithTag(1, selectionConfig.getSelect_type());
        }
        return selectionConfig.getMinimum_selection() != 0 ? ProtoAdapter.UINT32.encodedSizeWithTag(2, Integer.valueOf(selectionConfig.getMinimum_selection())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SelectionConfig.a((SelectionConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SelectionConfig selectionConfig = (SelectionConfig) obj;
        reverseProtoWriter.writeBytes(selectionConfig.unknownFields());
        if (selectionConfig.getMinimum_selection() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(selectionConfig.getMinimum_selection()));
        }
        if (Intrinsics.e(selectionConfig.getSelect_type(), SelectionConfig.SelectType.SELECT_TYPE_INVALID.INSTANCE)) {
            return;
        }
        SelectionConfig.SelectType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, selectionConfig.getSelect_type());
    }
}
