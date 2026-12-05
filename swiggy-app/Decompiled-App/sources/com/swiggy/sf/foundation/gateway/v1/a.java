package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27160a;

    public a(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.sf.foundation.gateway.v1.ABExperimentResponse", syntax, (Object) null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
        this.f27160a = LazyKt.lazy(new com.swiggy.sand.badges.v1.a(2));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ABExperimentResponse(linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27160a.getF87262a()).decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ABExperimentResponse aBExperimentResponse = (ABExperimentResponse) obj;
        ((ProtoAdapter) this.f27160a.getF87262a()).encodeWithTag(protoWriter, 1, aBExperimentResponse.getExperiments());
        protoWriter.writeBytes(aBExperimentResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ABExperimentResponse aBExperimentResponse = (ABExperimentResponse) obj;
        return ((ProtoAdapter) this.f27160a.getF87262a()).encodedSizeWithTag(1, aBExperimentResponse.getExperiments()) + aBExperimentResponse.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new ABExperimentResponse(Internal.m257redactElements(((ABExperimentResponse) obj).getExperiments(), ABExperimentResult.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ABExperimentResponse aBExperimentResponse = (ABExperimentResponse) obj;
        reverseProtoWriter.writeBytes(aBExperimentResponse.unknownFields());
        ((ProtoAdapter) this.f27160a.getF87262a()).encodeWithTag(reverseProtoWriter, 1, aBExperimentResponse.getExperiments());
    }
}
