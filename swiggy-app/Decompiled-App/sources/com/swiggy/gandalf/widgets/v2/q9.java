package com.swiggy.gandalf.widgets.v2;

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
public final class q9 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26832a;

    public q9(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.GroupedCard", syntax, (Object) null, "swiggy/gandalf/widgets/v2/response.proto");
        this.f26832a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(12));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GroupedCard(linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26832a.getF87262a()).decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GroupedCard groupedCard = (GroupedCard) obj;
        ((ProtoAdapter) this.f26832a.getF87262a()).encodeWithTag(protoWriter, 1, groupedCard.getCard_group_map());
        protoWriter.writeBytes(groupedCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GroupedCard groupedCard = (GroupedCard) obj;
        return ((ProtoAdapter) this.f26832a.getF87262a()).encodedSizeWithTag(1, groupedCard.getCard_group_map()) + groupedCard.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new GroupedCard(Internal.m257redactElements(((GroupedCard) obj).getCard_group_map(), GroupedCardInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GroupedCard groupedCard = (GroupedCard) obj;
        reverseProtoWriter.writeBytes(groupedCard.unknownFields());
        ((ProtoAdapter) this.f26832a.getF87262a()).encodeWithTag(reverseProtoWriter, 1, groupedCard.getCard_group_map());
    }
}
