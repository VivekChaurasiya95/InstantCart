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
public final class n2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        PopUpWidget.CrossButtonPosition crossButtonPositionDecode = PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Padding paddingDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            String str = strDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new CPPopupWidget.CrossButtonInfo(crossButtonPositionDecode, str, iIntValue, iIntValue2, paddingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    try {
                        crossButtonPositionDecode = PopUpWidget.CrossButtonPosition.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag != 2) {
                    if (iNextTag == 3) {
                        iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    } else if (iNextTag == 4) {
                        iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    } else if (iNextTag != 5) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        paddingDecode = Padding.ADAPTER.decode(protoReader);
                    }
                }
            }
            strDecode = ProtoAdapter.STRING.decode(protoReader);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CPPopupWidget.CrossButtonInfo crossButtonInfo = (CPPopupWidget.CrossButtonInfo) obj;
        if (!Intrinsics.e(crossButtonInfo.getPosition(), PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE)) {
            PopUpWidget.CrossButtonPosition.ADAPTER.encodeWithTag(protoWriter, 1, crossButtonInfo.getPosition());
        }
        if (!Intrinsics.e(crossButtonInfo.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, crossButtonInfo.getCreative_id());
        }
        if (crossButtonInfo.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(crossButtonInfo.getWidth()));
        }
        if (crossButtonInfo.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(crossButtonInfo.getHeight()));
        }
        if (crossButtonInfo.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 5, crossButtonInfo.getPadding());
        }
        protoWriter.writeBytes(crossButtonInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CPPopupWidget.CrossButtonInfo crossButtonInfo = (CPPopupWidget.CrossButtonInfo) obj;
        int iE = crossButtonInfo.unknownFields().e();
        if (!Intrinsics.e(crossButtonInfo.getPosition(), PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE)) {
            iE += PopUpWidget.CrossButtonPosition.ADAPTER.encodedSizeWithTag(1, crossButtonInfo.getPosition());
        }
        if (!Intrinsics.e(crossButtonInfo.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, crossButtonInfo.getCreative_id());
        }
        if (crossButtonInfo.getWidth() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(crossButtonInfo.getWidth()));
        }
        if (crossButtonInfo.getHeight() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(crossButtonInfo.getHeight()));
        }
        return crossButtonInfo.getPadding() != null ? Padding.ADAPTER.encodedSizeWithTag(5, crossButtonInfo.getPadding()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CPPopupWidget.CrossButtonInfo crossButtonInfo = (CPPopupWidget.CrossButtonInfo) obj;
        Padding padding = crossButtonInfo.getPadding();
        return CPPopupWidget.CrossButtonInfo.a(crossButtonInfo, padding != null ? Padding.ADAPTER.redact(padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CPPopupWidget.CrossButtonInfo crossButtonInfo = (CPPopupWidget.CrossButtonInfo) obj;
        reverseProtoWriter.writeBytes(crossButtonInfo.unknownFields());
        if (crossButtonInfo.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 5, crossButtonInfo.getPadding());
        }
        if (crossButtonInfo.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(crossButtonInfo.getHeight()));
        }
        if (crossButtonInfo.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(crossButtonInfo.getWidth()));
        }
        if (!Intrinsics.e(crossButtonInfo.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, crossButtonInfo.getCreative_id());
        }
        if (Intrinsics.e(crossButtonInfo.getPosition(), PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE)) {
            return;
        }
        PopUpWidget.CrossButtonPosition.ADAPTER.encodeWithTag(reverseProtoWriter, 1, crossButtonInfo.getPosition());
    }
}
