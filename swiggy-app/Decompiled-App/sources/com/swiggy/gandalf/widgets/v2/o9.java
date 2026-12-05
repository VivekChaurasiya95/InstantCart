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
public final class o9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        GridWidgetMeta.RenderType renderTypeDecode = GridWidgetMeta.RenderType.RENDER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GridWidgetMeta(zBooleanValue, renderTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    renderTypeDecode = GridWidgetMeta.RenderType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GridWidgetMeta gridWidgetMeta = (GridWidgetMeta) obj;
        if (gridWidgetMeta.getIs_menu_visitable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(gridWidgetMeta.getIs_menu_visitable()));
        }
        if (!Intrinsics.e(gridWidgetMeta.getRender_type(), GridWidgetMeta.RenderType.RENDER_TYPE_INVALID.INSTANCE)) {
            GridWidgetMeta.RenderType.ADAPTER.encodeWithTag(protoWriter, 2, gridWidgetMeta.getRender_type());
        }
        protoWriter.writeBytes(gridWidgetMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GridWidgetMeta gridWidgetMeta = (GridWidgetMeta) obj;
        int iE = gridWidgetMeta.unknownFields().e();
        if (gridWidgetMeta.getIs_menu_visitable()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(gridWidgetMeta.getIs_menu_visitable()));
        }
        return !Intrinsics.e(gridWidgetMeta.getRender_type(), GridWidgetMeta.RenderType.RENDER_TYPE_INVALID.INSTANCE) ? GridWidgetMeta.RenderType.ADAPTER.encodedSizeWithTag(2, gridWidgetMeta.getRender_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return GridWidgetMeta.a((GridWidgetMeta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GridWidgetMeta gridWidgetMeta = (GridWidgetMeta) obj;
        reverseProtoWriter.writeBytes(gridWidgetMeta.unknownFields());
        if (!Intrinsics.e(gridWidgetMeta.getRender_type(), GridWidgetMeta.RenderType.RENDER_TYPE_INVALID.INSTANCE)) {
            GridWidgetMeta.RenderType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, gridWidgetMeta.getRender_type());
        }
        if (gridWidgetMeta.getIs_menu_visitable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(gridWidgetMeta.getIs_menu_visitable()));
        }
    }
}
