package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class oq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VegModeWidget.PopupInfo.Options(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VegModeWidget.PopupInfo.Options options = (VegModeWidget.PopupInfo.Options) obj;
        if (!Intrinsics.e(options.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, options.getText());
        }
        if (!Intrinsics.e(options.getAction_deeplink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, options.getAction_deeplink());
        }
        if (!Intrinsics.e(options.getTransition_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, options.getTransition_asset_id());
        }
        if (!Intrinsics.e(options.getDark_theme_transition_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, options.getDark_theme_transition_asset_id());
        }
        protoWriter.writeBytes(options.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VegModeWidget.PopupInfo.Options options = (VegModeWidget.PopupInfo.Options) obj;
        int iE = options.unknownFields().e();
        if (!Intrinsics.e(options.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, options.getText());
        }
        if (!Intrinsics.e(options.getAction_deeplink(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, options.getAction_deeplink());
        }
        if (!Intrinsics.e(options.getTransition_asset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, options.getTransition_asset_id());
        }
        return !Intrinsics.e(options.getDark_theme_transition_asset_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, options.getDark_theme_transition_asset_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return VegModeWidget.PopupInfo.Options.a((VegModeWidget.PopupInfo.Options) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VegModeWidget.PopupInfo.Options options = (VegModeWidget.PopupInfo.Options) obj;
        reverseProtoWriter.writeBytes(options.unknownFields());
        if (!Intrinsics.e(options.getDark_theme_transition_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, options.getDark_theme_transition_asset_id());
        }
        if (!Intrinsics.e(options.getTransition_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, options.getTransition_asset_id());
        }
        if (!Intrinsics.e(options.getAction_deeplink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, options.getAction_deeplink());
        }
        if (Intrinsics.e(options.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, options.getText());
    }
}
