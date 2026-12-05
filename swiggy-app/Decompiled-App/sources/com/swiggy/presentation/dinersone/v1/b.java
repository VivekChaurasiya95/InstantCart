package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ActionButton.Style styleDecode = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ActionButton(strDecode, styleDecode, arrayList, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                styleDecode = ActionButton.Style.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(Cta.ADAPTER.decode(protoReader));
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ActionButton actionButton = (ActionButton) obj;
        if (!Intrinsics.e(actionButton.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, actionButton.getTitle());
        }
        if (actionButton.getStyle() != null) {
            ActionButton.Style.ADAPTER.encodeWithTag(protoWriter, 2, actionButton.getStyle());
        }
        Cta.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, actionButton.getActions());
        if (!Intrinsics.e(actionButton.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, actionButton.getIcon_url());
        }
        protoWriter.writeBytes(actionButton.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ActionButton actionButton = (ActionButton) obj;
        int iE = actionButton.unknownFields().e();
        if (!Intrinsics.e(actionButton.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, actionButton.getTitle());
        }
        if (actionButton.getStyle() != null) {
            iE += ActionButton.Style.ADAPTER.encodedSizeWithTag(2, actionButton.getStyle());
        }
        int iEncodedSizeWithTag = Cta.ADAPTER.asRepeated().encodedSizeWithTag(3, actionButton.getActions()) + iE;
        return !Intrinsics.e(actionButton.getIcon_url(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, actionButton.getIcon_url()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ActionButton actionButton = (ActionButton) obj;
        ActionButton.Style style = actionButton.getStyle();
        return ActionButton.a(actionButton, style != null ? ActionButton.Style.ADAPTER.redact(style) : null, Internal.m256redactElements(actionButton.getActions(), Cta.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ActionButton actionButton = (ActionButton) obj;
        reverseProtoWriter.writeBytes(actionButton.unknownFields());
        if (!Intrinsics.e(actionButton.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, actionButton.getIcon_url());
        }
        Cta.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, actionButton.getActions());
        if (actionButton.getStyle() != null) {
            ActionButton.Style.ADAPTER.encodeWithTag(reverseProtoWriter, 2, actionButton.getStyle());
        }
        if (Intrinsics.e(actionButton.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, actionButton.getTitle());
    }
}
