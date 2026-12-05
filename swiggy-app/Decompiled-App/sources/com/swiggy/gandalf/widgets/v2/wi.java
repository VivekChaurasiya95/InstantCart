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
public final class wi extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Cta ctaDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PrimaryFacetWidget.VegModeFacet.PopupInfo(strDecode, strDecode2, ctaDecode, arrayList, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                arrayList.add(PrimaryFacetWidget.VegModeFacet.PopupInfo.Options.ADAPTER.decode(protoReader));
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList2.add(PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PrimaryFacetWidget.VegModeFacet.PopupInfo popupInfo = (PrimaryFacetWidget.VegModeFacet.PopupInfo) obj;
        if (!Intrinsics.e(popupInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, popupInfo.getTitle());
        }
        if (!Intrinsics.e(popupInfo.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, popupInfo.getImage());
        }
        if (popupInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, popupInfo.getCta());
        }
        PrimaryFacetWidget.VegModeFacet.PopupInfo.Options.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, popupInfo.getOptions());
        PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, popupInfo.getCheckbox_options());
        protoWriter.writeBytes(popupInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PrimaryFacetWidget.VegModeFacet.PopupInfo popupInfo = (PrimaryFacetWidget.VegModeFacet.PopupInfo) obj;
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
        return PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions.ADAPTER.asRepeated().encodedSizeWithTag(5, popupInfo.getCheckbox_options()) + PrimaryFacetWidget.VegModeFacet.PopupInfo.Options.ADAPTER.asRepeated().encodedSizeWithTag(4, popupInfo.getOptions()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PrimaryFacetWidget.VegModeFacet.PopupInfo popupInfo = (PrimaryFacetWidget.VegModeFacet.PopupInfo) obj;
        Cta cta = popupInfo.getCta();
        return PrimaryFacetWidget.VegModeFacet.PopupInfo.a(popupInfo, cta != null ? Cta.ADAPTER.redact(cta) : null, Internal.m256redactElements(popupInfo.getOptions(), PrimaryFacetWidget.VegModeFacet.PopupInfo.Options.ADAPTER), Internal.m256redactElements(popupInfo.getCheckbox_options(), PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PrimaryFacetWidget.VegModeFacet.PopupInfo popupInfo = (PrimaryFacetWidget.VegModeFacet.PopupInfo) obj;
        reverseProtoWriter.writeBytes(popupInfo.unknownFields());
        PrimaryFacetWidget.VegModeFacet.PopupInfo.CheckboxOptions.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, popupInfo.getCheckbox_options());
        PrimaryFacetWidget.VegModeFacet.PopupInfo.Options.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, popupInfo.getOptions());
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
