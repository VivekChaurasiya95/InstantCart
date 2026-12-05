package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class yc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Padding paddingDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Layout.SeparatorConfig.SeparatorStyle(strDecode, fFloatValue, paddingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Layout.SeparatorConfig.SeparatorStyle separatorStyle = (Layout.SeparatorConfig.SeparatorStyle) obj;
        if (!Intrinsics.e(separatorStyle.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, separatorStyle.getColor());
        }
        if (!Float.valueOf(separatorStyle.getHeight()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(separatorStyle.getHeight()));
        }
        if (separatorStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 3, separatorStyle.getPadding());
        }
        protoWriter.writeBytes(separatorStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Layout.SeparatorConfig.SeparatorStyle separatorStyle = (Layout.SeparatorConfig.SeparatorStyle) obj;
        int iE = separatorStyle.unknownFields().e();
        if (!Intrinsics.e(separatorStyle.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, separatorStyle.getColor());
        }
        if (!Float.valueOf(separatorStyle.getHeight()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(separatorStyle.getHeight()));
        }
        return separatorStyle.getPadding() != null ? Padding.ADAPTER.encodedSizeWithTag(3, separatorStyle.getPadding()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Layout.SeparatorConfig.SeparatorStyle separatorStyle = (Layout.SeparatorConfig.SeparatorStyle) obj;
        Padding padding = separatorStyle.getPadding();
        return Layout.SeparatorConfig.SeparatorStyle.a(separatorStyle, padding != null ? Padding.ADAPTER.redact(padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Layout.SeparatorConfig.SeparatorStyle separatorStyle = (Layout.SeparatorConfig.SeparatorStyle) obj;
        reverseProtoWriter.writeBytes(separatorStyle.unknownFields());
        if (separatorStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 3, separatorStyle.getPadding());
        }
        if (!Float.valueOf(separatorStyle.getHeight()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(separatorStyle.getHeight()));
        }
        if (Intrinsics.e(separatorStyle.getColor(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, separatorStyle.getColor());
    }
}
