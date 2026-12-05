package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Layout layoutDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BackgroundLayoutWidget(arrayList, layoutDecode, zBooleanValue, zBooleanValue2, zBooleanValue3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(BackgroundElement.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                layoutDecode = Layout.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 4) {
                zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BackgroundLayoutWidget backgroundLayoutWidget = (BackgroundLayoutWidget) obj;
        BackgroundElement.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, backgroundLayoutWidget.getItems());
        if (backgroundLayoutWidget.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 2, backgroundLayoutWidget.getLayout());
        }
        if (backgroundLayoutWidget.getShow_scale_animation()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(backgroundLayoutWidget.getShow_scale_animation()));
        }
        if (backgroundLayoutWidget.getStop_scale_animation()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(backgroundLayoutWidget.getStop_scale_animation()));
        }
        if (backgroundLayoutWidget.getShow_shimmer_as_loader()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(backgroundLayoutWidget.getShow_shimmer_as_loader()));
        }
        protoWriter.writeBytes(backgroundLayoutWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BackgroundLayoutWidget backgroundLayoutWidget = (BackgroundLayoutWidget) obj;
        int iEncodedSizeWithTag = BackgroundElement.ADAPTER.asRepeated().encodedSizeWithTag(1, backgroundLayoutWidget.getItems()) + backgroundLayoutWidget.unknownFields().e();
        if (backgroundLayoutWidget.getLayout() != null) {
            iEncodedSizeWithTag += Layout.ADAPTER.encodedSizeWithTag(2, backgroundLayoutWidget.getLayout());
        }
        if (backgroundLayoutWidget.getShow_scale_animation()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(backgroundLayoutWidget.getShow_scale_animation()));
        }
        if (backgroundLayoutWidget.getStop_scale_animation()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(backgroundLayoutWidget.getStop_scale_animation()));
        }
        return backgroundLayoutWidget.getShow_shimmer_as_loader() ? ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(backgroundLayoutWidget.getShow_shimmer_as_loader())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BackgroundLayoutWidget backgroundLayoutWidget = (BackgroundLayoutWidget) obj;
        List listM256redactElements = Internal.m256redactElements(backgroundLayoutWidget.getItems(), BackgroundElement.ADAPTER);
        Layout layout = backgroundLayoutWidget.getLayout();
        return BackgroundLayoutWidget.a(backgroundLayoutWidget, listM256redactElements, layout != null ? Layout.ADAPTER.redact(layout) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BackgroundLayoutWidget backgroundLayoutWidget = (BackgroundLayoutWidget) obj;
        reverseProtoWriter.writeBytes(backgroundLayoutWidget.unknownFields());
        if (backgroundLayoutWidget.getShow_shimmer_as_loader()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(backgroundLayoutWidget.getShow_shimmer_as_loader()));
        }
        if (backgroundLayoutWidget.getStop_scale_animation()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(backgroundLayoutWidget.getStop_scale_animation()));
        }
        if (backgroundLayoutWidget.getShow_scale_animation()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(backgroundLayoutWidget.getShow_scale_animation()));
        }
        if (backgroundLayoutWidget.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 2, backgroundLayoutWidget.getLayout());
        }
        BackgroundElement.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, backgroundLayoutWidget.getItems());
    }
}
