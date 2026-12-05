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
public final class y7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ButtonStyle buttonStyleDecode = ButtonStyle.BUTTON_STYLE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FloatingProgressButton.ButtonMeta(strDecode, fFloatValue, buttonStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    buttonStyleDecode = ButtonStyle.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FloatingProgressButton.ButtonMeta buttonMeta = (FloatingProgressButton.ButtonMeta) obj;
        if (!Intrinsics.e(buttonMeta.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, buttonMeta.getIcon());
        }
        if (!Float.valueOf(buttonMeta.getDismiss_delay()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(buttonMeta.getDismiss_delay()));
        }
        if (!Intrinsics.e(buttonMeta.getStyle(), ButtonStyle.BUTTON_STYLE_INVALID.INSTANCE)) {
            ButtonStyle.ADAPTER.encodeWithTag(protoWriter, 3, buttonMeta.getStyle());
        }
        protoWriter.writeBytes(buttonMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FloatingProgressButton.ButtonMeta buttonMeta = (FloatingProgressButton.ButtonMeta) obj;
        int iE = buttonMeta.unknownFields().e();
        if (!Intrinsics.e(buttonMeta.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, buttonMeta.getIcon());
        }
        if (!Float.valueOf(buttonMeta.getDismiss_delay()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(buttonMeta.getDismiss_delay()));
        }
        return !Intrinsics.e(buttonMeta.getStyle(), ButtonStyle.BUTTON_STYLE_INVALID.INSTANCE) ? ButtonStyle.ADAPTER.encodedSizeWithTag(3, buttonMeta.getStyle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FloatingProgressButton.ButtonMeta.a((FloatingProgressButton.ButtonMeta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FloatingProgressButton.ButtonMeta buttonMeta = (FloatingProgressButton.ButtonMeta) obj;
        reverseProtoWriter.writeBytes(buttonMeta.unknownFields());
        if (!Intrinsics.e(buttonMeta.getStyle(), ButtonStyle.BUTTON_STYLE_INVALID.INSTANCE)) {
            ButtonStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, buttonMeta.getStyle());
        }
        if (!Float.valueOf(buttonMeta.getDismiss_delay()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(buttonMeta.getDismiss_delay()));
        }
        if (Intrinsics.e(buttonMeta.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, buttonMeta.getIcon());
    }
}
