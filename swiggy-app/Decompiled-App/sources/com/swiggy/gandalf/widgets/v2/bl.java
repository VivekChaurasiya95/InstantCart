package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class bl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Padding paddingDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        Layout.CornerRadius cornerRadiusDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ScrollIndicatorConfig(paddingDecode, cornerRadiusDecode, strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ScrollIndicatorConfig scrollIndicatorConfig = (ScrollIndicatorConfig) obj;
        if (scrollIndicatorConfig.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 1, scrollIndicatorConfig.getPadding());
        }
        if (scrollIndicatorConfig.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 2, scrollIndicatorConfig.getCorner_radius());
        }
        if (!Intrinsics.e(scrollIndicatorConfig.getPill_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, scrollIndicatorConfig.getPill_background_color());
        }
        if (!Intrinsics.e(scrollIndicatorConfig.getPill_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, scrollIndicatorConfig.getPill_text_color());
        }
        if (!Intrinsics.e(scrollIndicatorConfig.getBackground(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, scrollIndicatorConfig.getBackground());
        }
        protoWriter.writeBytes(scrollIndicatorConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ScrollIndicatorConfig scrollIndicatorConfig = (ScrollIndicatorConfig) obj;
        int iE = scrollIndicatorConfig.unknownFields().e();
        if (scrollIndicatorConfig.getPadding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(1, scrollIndicatorConfig.getPadding());
        }
        if (scrollIndicatorConfig.getCorner_radius() != null) {
            iE += Layout.CornerRadius.ADAPTER.encodedSizeWithTag(2, scrollIndicatorConfig.getCorner_radius());
        }
        if (!Intrinsics.e(scrollIndicatorConfig.getPill_background_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, scrollIndicatorConfig.getPill_background_color());
        }
        if (!Intrinsics.e(scrollIndicatorConfig.getPill_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, scrollIndicatorConfig.getPill_text_color());
        }
        return !Intrinsics.e(scrollIndicatorConfig.getBackground(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, scrollIndicatorConfig.getBackground()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ScrollIndicatorConfig scrollIndicatorConfig = (ScrollIndicatorConfig) obj;
        Padding padding = scrollIndicatorConfig.getPadding();
        Padding paddingRedact = padding != null ? Padding.ADAPTER.redact(padding) : null;
        Layout.CornerRadius corner_radius = scrollIndicatorConfig.getCorner_radius();
        return ScrollIndicatorConfig.a(scrollIndicatorConfig, paddingRedact, corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(corner_radius) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ScrollIndicatorConfig scrollIndicatorConfig = (ScrollIndicatorConfig) obj;
        reverseProtoWriter.writeBytes(scrollIndicatorConfig.unknownFields());
        if (!Intrinsics.e(scrollIndicatorConfig.getBackground(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, scrollIndicatorConfig.getBackground());
        }
        if (!Intrinsics.e(scrollIndicatorConfig.getPill_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, scrollIndicatorConfig.getPill_text_color());
        }
        if (!Intrinsics.e(scrollIndicatorConfig.getPill_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, scrollIndicatorConfig.getPill_background_color());
        }
        if (scrollIndicatorConfig.getCorner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 2, scrollIndicatorConfig.getCorner_radius());
        }
        if (scrollIndicatorConfig.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 1, scrollIndicatorConfig.getPadding());
        }
    }
}
