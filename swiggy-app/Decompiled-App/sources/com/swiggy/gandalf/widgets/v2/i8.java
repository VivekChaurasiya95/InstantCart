package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FooterImage(strDecode, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FooterImage footerImage = (FooterImage) obj;
        if (!Intrinsics.e(footerImage.getAsset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, footerImage.getAsset_id());
        }
        if (!Float.valueOf(footerImage.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(footerImage.getAspect_ratio()));
        }
        protoWriter.writeBytes(footerImage.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FooterImage footerImage = (FooterImage) obj;
        int iE = footerImage.unknownFields().e();
        if (!Intrinsics.e(footerImage.getAsset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, footerImage.getAsset_id());
        }
        return !Float.valueOf(footerImage.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(footerImage.getAspect_ratio())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FooterImage.a((FooterImage) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FooterImage footerImage = (FooterImage) obj;
        reverseProtoWriter.writeBytes(footerImage.unknownFields());
        if (!Float.valueOf(footerImage.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(footerImage.getAspect_ratio()));
        }
        if (Intrinsics.e(footerImage.getAsset_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, footerImage.getAsset_id());
    }
}
