package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        CreatorContent.ContentCreative contentCreativeDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        CreatorDetails creatorDetailsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CreatorContent(contentCreativeDecode, strDecode, strDecode2, strDecode3, creatorDetailsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                contentCreativeDecode = CreatorContent.ContentCreative.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                creatorDetailsDecode = CreatorDetails.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CreatorContent creatorContent = (CreatorContent) obj;
        if (creatorContent.getCreative() != null) {
            CreatorContent.ContentCreative.ADAPTER.encodeWithTag(protoWriter, 1, creatorContent.getCreative());
        }
        if (!Intrinsics.e(creatorContent.getTestimonial(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, creatorContent.getTestimonial());
        }
        if (!Intrinsics.e(creatorContent.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, creatorContent.getTitle());
        }
        if (!Intrinsics.e(creatorContent.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, creatorContent.getSubtitle());
        }
        if (creatorContent.getCreator() != null) {
            CreatorDetails.ADAPTER.encodeWithTag(protoWriter, 5, creatorContent.getCreator());
        }
        protoWriter.writeBytes(creatorContent.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CreatorContent creatorContent = (CreatorContent) obj;
        int iE = creatorContent.unknownFields().e();
        if (creatorContent.getCreative() != null) {
            iE += CreatorContent.ContentCreative.ADAPTER.encodedSizeWithTag(1, creatorContent.getCreative());
        }
        if (!Intrinsics.e(creatorContent.getTestimonial(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, creatorContent.getTestimonial());
        }
        if (!Intrinsics.e(creatorContent.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, creatorContent.getTitle());
        }
        if (!Intrinsics.e(creatorContent.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, creatorContent.getSubtitle());
        }
        return creatorContent.getCreator() != null ? CreatorDetails.ADAPTER.encodedSizeWithTag(5, creatorContent.getCreator()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CreatorContent creatorContent = (CreatorContent) obj;
        CreatorContent.ContentCreative creative = creatorContent.getCreative();
        CreatorContent.ContentCreative contentCreativeRedact = creative != null ? CreatorContent.ContentCreative.ADAPTER.redact(creative) : null;
        CreatorDetails creator = creatorContent.getCreator();
        return CreatorContent.a(creatorContent, contentCreativeRedact, creator != null ? CreatorDetails.ADAPTER.redact(creator) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CreatorContent creatorContent = (CreatorContent) obj;
        reverseProtoWriter.writeBytes(creatorContent.unknownFields());
        if (creatorContent.getCreator() != null) {
            CreatorDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 5, creatorContent.getCreator());
        }
        if (!Intrinsics.e(creatorContent.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, creatorContent.getSubtitle());
        }
        if (!Intrinsics.e(creatorContent.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, creatorContent.getTitle());
        }
        if (!Intrinsics.e(creatorContent.getTestimonial(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, creatorContent.getTestimonial());
        }
        if (creatorContent.getCreative() != null) {
            CreatorContent.ContentCreative.ADAPTER.encodeWithTag(reverseProtoWriter, 1, creatorContent.getCreative());
        }
    }
}
