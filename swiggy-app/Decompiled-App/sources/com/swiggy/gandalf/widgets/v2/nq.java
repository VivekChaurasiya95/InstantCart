package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class nq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        Cta ctaDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VegModeWidget.PopupInfo(strDecode, strDecode3, ctaDecode, arrayList, arrayList2, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    arrayList.add(VegModeWidget.PopupInfo.Options.ADAPTER.decode(protoReader));
                    break;
                case 5:
                    arrayList2.add(VegModeWidget.PopupInfo.CheckboxOptions.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VegModeWidget.PopupInfo popupInfo = (VegModeWidget.PopupInfo) obj;
        if (!Intrinsics.e(popupInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, popupInfo.getTitle());
        }
        if (!Intrinsics.e(popupInfo.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, popupInfo.getImage());
        }
        if (popupInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, popupInfo.getCta());
        }
        VegModeWidget.PopupInfo.Options.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, popupInfo.getOptions());
        VegModeWidget.PopupInfo.CheckboxOptions.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, popupInfo.getCheckbox_options());
        if (!Intrinsics.e(popupInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, popupInfo.getSubtitle());
        }
        protoWriter.writeBytes(popupInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VegModeWidget.PopupInfo popupInfo = (VegModeWidget.PopupInfo) obj;
        int iE = popupInfo.unknownFields().e();
        if (!Intrinsics.e(popupInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, popupInfo.getTitle());
        }
        if (!Intrinsics.e(popupInfo.getImage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, popupInfo.getImage());
        }
        if (popupInfo.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, popupInfo.getCta());
        }
        int iEncodedSizeWithTag = VegModeWidget.PopupInfo.CheckboxOptions.ADAPTER.asRepeated().encodedSizeWithTag(5, popupInfo.getCheckbox_options()) + VegModeWidget.PopupInfo.Options.ADAPTER.asRepeated().encodedSizeWithTag(4, popupInfo.getOptions()) + iE;
        return !Intrinsics.e(popupInfo.getSubtitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, popupInfo.getSubtitle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VegModeWidget.PopupInfo popupInfo = (VegModeWidget.PopupInfo) obj;
        Cta cta = popupInfo.getCta();
        return VegModeWidget.PopupInfo.a(popupInfo, cta != null ? Cta.ADAPTER.redact(cta) : null, Internal.m256redactElements(popupInfo.getOptions(), VegModeWidget.PopupInfo.Options.ADAPTER), Internal.m256redactElements(popupInfo.getCheckbox_options(), VegModeWidget.PopupInfo.CheckboxOptions.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VegModeWidget.PopupInfo popupInfo = (VegModeWidget.PopupInfo) obj;
        reverseProtoWriter.writeBytes(popupInfo.unknownFields());
        if (!Intrinsics.e(popupInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, popupInfo.getSubtitle());
        }
        VegModeWidget.PopupInfo.CheckboxOptions.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, popupInfo.getCheckbox_options());
        VegModeWidget.PopupInfo.Options.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, popupInfo.getOptions());
        if (popupInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, popupInfo.getCta());
        }
        if (!Intrinsics.e(popupInfo.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, popupInfo.getImage());
        }
        if (Intrinsics.e(popupInfo.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, popupInfo.getTitle());
    }
}
