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
public final class u5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        PopUpWidget.CrossButtonPosition crossButtonPositionDecode = PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Padding paddingDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DismissButton(crossButtonPositionDecode, strDecode, paddingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    crossButtonPositionDecode = PopUpWidget.CrossButtonPosition.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DismissButton dismissButton = (DismissButton) obj;
        if (!Intrinsics.e(dismissButton.getPosition(), PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE)) {
            PopUpWidget.CrossButtonPosition.ADAPTER.encodeWithTag(protoWriter, 1, dismissButton.getPosition());
        }
        if (!Intrinsics.e(dismissButton.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dismissButton.getCreative_id());
        }
        if (dismissButton.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 3, dismissButton.getPadding());
        }
        protoWriter.writeBytes(dismissButton.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DismissButton dismissButton = (DismissButton) obj;
        int iE = dismissButton.unknownFields().e();
        if (!Intrinsics.e(dismissButton.getPosition(), PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE)) {
            iE += PopUpWidget.CrossButtonPosition.ADAPTER.encodedSizeWithTag(1, dismissButton.getPosition());
        }
        if (!Intrinsics.e(dismissButton.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dismissButton.getCreative_id());
        }
        return dismissButton.getPadding() != null ? Padding.ADAPTER.encodedSizeWithTag(3, dismissButton.getPadding()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DismissButton dismissButton = (DismissButton) obj;
        Padding padding = dismissButton.getPadding();
        return DismissButton.a(dismissButton, padding != null ? Padding.ADAPTER.redact(padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DismissButton dismissButton = (DismissButton) obj;
        reverseProtoWriter.writeBytes(dismissButton.unknownFields());
        if (dismissButton.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dismissButton.getPadding());
        }
        if (!Intrinsics.e(dismissButton.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dismissButton.getCreative_id());
        }
        if (Intrinsics.e(dismissButton.getPosition(), PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE)) {
            return;
        }
        PopUpWidget.CrossButtonPosition.ADAPTER.encodeWithTag(reverseProtoWriter, 1, dismissButton.getPosition());
    }
}
