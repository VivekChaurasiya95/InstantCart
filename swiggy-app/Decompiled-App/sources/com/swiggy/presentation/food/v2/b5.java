package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        float fFloatValue = 0.0f;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HeaderBanner(strDecode, strDecode2, iIntValue, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HeaderBanner headerBanner = (HeaderBanner) obj;
        if (!Intrinsics.e(headerBanner.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, headerBanner.getImage_id());
        }
        if (!Intrinsics.e(headerBanner.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, headerBanner.getUrl());
        }
        if (headerBanner.getAspect_ratio() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(headerBanner.getAspect_ratio()));
        }
        if (!Float.valueOf(headerBanner.getAspect_ratio_float()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, Float.valueOf(headerBanner.getAspect_ratio_float()));
        }
        protoWriter.writeBytes(headerBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HeaderBanner headerBanner = (HeaderBanner) obj;
        int iE = headerBanner.unknownFields().e();
        if (!Intrinsics.e(headerBanner.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, headerBanner.getImage_id());
        }
        if (!Intrinsics.e(headerBanner.getUrl(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, headerBanner.getUrl());
        }
        if (headerBanner.getAspect_ratio() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(headerBanner.getAspect_ratio()));
        }
        return !Float.valueOf(headerBanner.getAspect_ratio_float()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(4, Float.valueOf(headerBanner.getAspect_ratio_float())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return HeaderBanner.a((HeaderBanner) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HeaderBanner headerBanner = (HeaderBanner) obj;
        reverseProtoWriter.writeBytes(headerBanner.unknownFields());
        if (!Float.valueOf(headerBanner.getAspect_ratio_float()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 4, Float.valueOf(headerBanner.getAspect_ratio_float()));
        }
        if (headerBanner.getAspect_ratio() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(headerBanner.getAspect_ratio()));
        }
        if (!Intrinsics.e(headerBanner.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, headerBanner.getUrl());
        }
        if (Intrinsics.e(headerBanner.getImage_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, headerBanner.getImage_id());
    }
}
