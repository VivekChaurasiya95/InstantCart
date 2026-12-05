package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xo extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ViewConfig viewConfigDecode = null;
        float fFloatValue = 0.0f;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextConfig(strDecode, fFloatValue, strDecode2, viewConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                viewConfigDecode = ViewConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextConfig textConfig = (TextConfig) obj;
        if (!Intrinsics.e(textConfig.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, textConfig.getText());
        }
        if (!Float.valueOf(textConfig.getText_size()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(textConfig.getText_size()));
        }
        if (!Intrinsics.e(textConfig.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, textConfig.getText_color());
        }
        if (textConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(protoWriter, 4, textConfig.getView_config());
        }
        protoWriter.writeBytes(textConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextConfig textConfig = (TextConfig) obj;
        int iE = textConfig.unknownFields().e();
        if (!Intrinsics.e(textConfig.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, textConfig.getText());
        }
        if (!Float.valueOf(textConfig.getText_size()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(textConfig.getText_size()));
        }
        if (!Intrinsics.e(textConfig.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, textConfig.getText_color());
        }
        return textConfig.getView_config() != null ? ViewConfig.ADAPTER.encodedSizeWithTag(4, textConfig.getView_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TextConfig textConfig = (TextConfig) obj;
        ViewConfig view_config = textConfig.getView_config();
        return TextConfig.a(textConfig, view_config != null ? ViewConfig.ADAPTER.redact(view_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextConfig textConfig = (TextConfig) obj;
        reverseProtoWriter.writeBytes(textConfig.unknownFields());
        if (textConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, textConfig.getView_config());
        }
        if (!Intrinsics.e(textConfig.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, textConfig.getText_color());
        }
        if (!Float.valueOf(textConfig.getText_size()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(textConfig.getText_size()));
        }
        if (Intrinsics.e(textConfig.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, textConfig.getText());
    }
}
