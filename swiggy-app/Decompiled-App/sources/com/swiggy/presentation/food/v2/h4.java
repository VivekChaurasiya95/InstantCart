package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FeaturedSectionInfo(zBooleanValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FeaturedSectionInfo featuredSectionInfo = (FeaturedSectionInfo) obj;
        if (featuredSectionInfo.getFeatured()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(featuredSectionInfo.getFeatured()));
        }
        if (!Intrinsics.e(featuredSectionInfo.getSection_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, featuredSectionInfo.getSection_title());
        }
        protoWriter.writeBytes(featuredSectionInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FeaturedSectionInfo featuredSectionInfo = (FeaturedSectionInfo) obj;
        int iE = featuredSectionInfo.unknownFields().e();
        if (featuredSectionInfo.getFeatured()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(featuredSectionInfo.getFeatured()));
        }
        return !Intrinsics.e(featuredSectionInfo.getSection_title(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, featuredSectionInfo.getSection_title()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return FeaturedSectionInfo.a((FeaturedSectionInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FeaturedSectionInfo featuredSectionInfo = (FeaturedSectionInfo) obj;
        reverseProtoWriter.writeBytes(featuredSectionInfo.unknownFields());
        if (!Intrinsics.e(featuredSectionInfo.getSection_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, featuredSectionInfo.getSection_title());
        }
        if (featuredSectionInfo.getFeatured()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(featuredSectionInfo.getFeatured()));
        }
    }
}
