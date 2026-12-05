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
public final class lq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        VegModeWidget.VegModeType vegModeTypeDecode = VegModeWidget.VegModeType.VEG_MODE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        VegModeWidget.PopupInfo popupInfoDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VegModeWidget(strDecode3, strDecode, vegModeTypeDecode, popupInfoDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    vegModeTypeDecode = VegModeWidget.VegModeType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 4) {
                popupInfoDecode = VegModeWidget.PopupInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VegModeWidget vegModeWidget = (VegModeWidget) obj;
        if (!Intrinsics.e(vegModeWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, vegModeWidget.getWidget_id());
        }
        if (!Intrinsics.e(vegModeWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, vegModeWidget.getTitle());
        }
        if (!Intrinsics.e(vegModeWidget.getVeg_mode_type(), VegModeWidget.VegModeType.VEG_MODE_TYPE_INVALID.INSTANCE)) {
            VegModeWidget.VegModeType.ADAPTER.encodeWithTag(protoWriter, 3, vegModeWidget.getVeg_mode_type());
        }
        if (vegModeWidget.getPopup_info() != null) {
            VegModeWidget.PopupInfo.ADAPTER.encodeWithTag(protoWriter, 4, vegModeWidget.getPopup_info());
        }
        if (!Intrinsics.e(vegModeWidget.getToggle_off_deeplink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, vegModeWidget.getToggle_off_deeplink());
        }
        protoWriter.writeBytes(vegModeWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VegModeWidget vegModeWidget = (VegModeWidget) obj;
        int iE = vegModeWidget.unknownFields().e();
        if (!Intrinsics.e(vegModeWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, vegModeWidget.getWidget_id());
        }
        if (!Intrinsics.e(vegModeWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, vegModeWidget.getTitle());
        }
        if (!Intrinsics.e(vegModeWidget.getVeg_mode_type(), VegModeWidget.VegModeType.VEG_MODE_TYPE_INVALID.INSTANCE)) {
            iE += VegModeWidget.VegModeType.ADAPTER.encodedSizeWithTag(3, vegModeWidget.getVeg_mode_type());
        }
        if (vegModeWidget.getPopup_info() != null) {
            iE += VegModeWidget.PopupInfo.ADAPTER.encodedSizeWithTag(4, vegModeWidget.getPopup_info());
        }
        return !Intrinsics.e(vegModeWidget.getToggle_off_deeplink(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, vegModeWidget.getToggle_off_deeplink()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VegModeWidget vegModeWidget = (VegModeWidget) obj;
        VegModeWidget.PopupInfo popup_info = vegModeWidget.getPopup_info();
        return VegModeWidget.a(vegModeWidget, popup_info != null ? VegModeWidget.PopupInfo.ADAPTER.redact(popup_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VegModeWidget vegModeWidget = (VegModeWidget) obj;
        reverseProtoWriter.writeBytes(vegModeWidget.unknownFields());
        if (!Intrinsics.e(vegModeWidget.getToggle_off_deeplink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, vegModeWidget.getToggle_off_deeplink());
        }
        if (vegModeWidget.getPopup_info() != null) {
            VegModeWidget.PopupInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, vegModeWidget.getPopup_info());
        }
        if (!Intrinsics.e(vegModeWidget.getVeg_mode_type(), VegModeWidget.VegModeType.VEG_MODE_TYPE_INVALID.INSTANCE)) {
            VegModeWidget.VegModeType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, vegModeWidget.getVeg_mode_type());
        }
        if (!Intrinsics.e(vegModeWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, vegModeWidget.getTitle());
        }
        if (Intrinsics.e(vegModeWidget.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, vegModeWidget.getWidget_id());
    }
}
