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
public final class ui extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        PrimaryFacetWidget.VegModeFacet.VegModeType vegModeTypeDecode = PrimaryFacetWidget.VegModeFacet.VegModeType.VEG_MODE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        PrimaryFacetWidget.VegModeFacet.PopupInfo popupInfoDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PrimaryFacetWidget.VegModeFacet(strDecode3, strDecode, vegModeTypeDecode, popupInfoDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    vegModeTypeDecode = PrimaryFacetWidget.VegModeFacet.VegModeType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 4) {
                popupInfoDecode = PrimaryFacetWidget.VegModeFacet.PopupInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PrimaryFacetWidget.VegModeFacet vegModeFacet = (PrimaryFacetWidget.VegModeFacet) obj;
        if (!Intrinsics.e(vegModeFacet.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, vegModeFacet.getId());
        }
        if (!Intrinsics.e(vegModeFacet.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, vegModeFacet.getTitle());
        }
        if (!Intrinsics.e(vegModeFacet.getVeg_mode_type(), PrimaryFacetWidget.VegModeFacet.VegModeType.VEG_MODE_TYPE_INVALID.INSTANCE)) {
            PrimaryFacetWidget.VegModeFacet.VegModeType.ADAPTER.encodeWithTag(protoWriter, 3, vegModeFacet.getVeg_mode_type());
        }
        if (vegModeFacet.getPopup_info() != null) {
            PrimaryFacetWidget.VegModeFacet.PopupInfo.ADAPTER.encodeWithTag(protoWriter, 4, vegModeFacet.getPopup_info());
        }
        if (!Intrinsics.e(vegModeFacet.getToggle_off_deeplink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, vegModeFacet.getToggle_off_deeplink());
        }
        protoWriter.writeBytes(vegModeFacet.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PrimaryFacetWidget.VegModeFacet vegModeFacet = (PrimaryFacetWidget.VegModeFacet) obj;
        int iE = vegModeFacet.unknownFields().e();
        if (!Intrinsics.e(vegModeFacet.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, vegModeFacet.getId());
        }
        if (!Intrinsics.e(vegModeFacet.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, vegModeFacet.getTitle());
        }
        if (!Intrinsics.e(vegModeFacet.getVeg_mode_type(), PrimaryFacetWidget.VegModeFacet.VegModeType.VEG_MODE_TYPE_INVALID.INSTANCE)) {
            iE += PrimaryFacetWidget.VegModeFacet.VegModeType.ADAPTER.encodedSizeWithTag(3, vegModeFacet.getVeg_mode_type());
        }
        if (vegModeFacet.getPopup_info() != null) {
            iE += PrimaryFacetWidget.VegModeFacet.PopupInfo.ADAPTER.encodedSizeWithTag(4, vegModeFacet.getPopup_info());
        }
        return !Intrinsics.e(vegModeFacet.getToggle_off_deeplink(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, vegModeFacet.getToggle_off_deeplink()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PrimaryFacetWidget.VegModeFacet vegModeFacet = (PrimaryFacetWidget.VegModeFacet) obj;
        PrimaryFacetWidget.VegModeFacet.PopupInfo popup_info = vegModeFacet.getPopup_info();
        return PrimaryFacetWidget.VegModeFacet.a(vegModeFacet, popup_info != null ? PrimaryFacetWidget.VegModeFacet.PopupInfo.ADAPTER.redact(popup_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PrimaryFacetWidget.VegModeFacet vegModeFacet = (PrimaryFacetWidget.VegModeFacet) obj;
        reverseProtoWriter.writeBytes(vegModeFacet.unknownFields());
        if (!Intrinsics.e(vegModeFacet.getToggle_off_deeplink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, vegModeFacet.getToggle_off_deeplink());
        }
        if (vegModeFacet.getPopup_info() != null) {
            PrimaryFacetWidget.VegModeFacet.PopupInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, vegModeFacet.getPopup_info());
        }
        if (!Intrinsics.e(vegModeFacet.getVeg_mode_type(), PrimaryFacetWidget.VegModeFacet.VegModeType.VEG_MODE_TYPE_INVALID.INSTANCE)) {
            PrimaryFacetWidget.VegModeFacet.VegModeType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, vegModeFacet.getVeg_mode_type());
        }
        if (!Intrinsics.e(vegModeFacet.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, vegModeFacet.getTitle());
        }
        if (Intrinsics.e(vegModeFacet.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, vegModeFacet.getId());
    }
}
