package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class fh extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26825a;

    public fh(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.PageOffset", syntax, (Object) null, "swiggy/gandalf/widgets/v2/page_offset.proto");
        this.f26825a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(20));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PageOffset(strDecode, linkedHashMap, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26825a.getF87262a()).decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PageOffset pageOffset = (PageOffset) obj;
        if (!Intrinsics.e(pageOffset.getNext_offset(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, pageOffset.getNext_offset());
        }
        ((ProtoAdapter) this.f26825a.getF87262a()).encodeWithTag(protoWriter, 2, pageOffset.getWidget_offset());
        if (!Intrinsics.e(pageOffset.getNext_end_point(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, pageOffset.getNext_end_point());
        }
        protoWriter.writeBytes(pageOffset.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PageOffset pageOffset = (PageOffset) obj;
        int iE = pageOffset.unknownFields().e();
        if (!Intrinsics.e(pageOffset.getNext_offset(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, pageOffset.getNext_offset());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f26825a.getF87262a()).encodedSizeWithTag(2, pageOffset.getWidget_offset()) + iE;
        return !Intrinsics.e(pageOffset.getNext_end_point(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, pageOffset.getNext_end_point()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return PageOffset.a((PageOffset) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PageOffset pageOffset = (PageOffset) obj;
        reverseProtoWriter.writeBytes(pageOffset.unknownFields());
        if (!Intrinsics.e(pageOffset.getNext_end_point(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, pageOffset.getNext_end_point());
        }
        ((ProtoAdapter) this.f26825a.getF87262a()).encodeWithTag(reverseProtoWriter, 2, pageOffset.getWidget_offset());
        if (Intrinsics.e(pageOffset.getNext_offset(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, pageOffset.getNext_offset());
    }
}
