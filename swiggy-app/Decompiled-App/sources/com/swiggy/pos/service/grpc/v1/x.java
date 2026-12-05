package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.LotteCardInfo;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27041a;

    public x(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.pos.service.grpc.v1.Messages", syntax, (Object) null, "swiggy/pos/service/grpc/v1/track_order.proto");
        this.f27041a = LazyKt.lazy(new cp(9));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        long jLongValue = 0;
        LotteCardInfo lotteCardInfoDecode = null;
        HalfCardInfo halfCardInfoDecode = null;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Messages(strDecode, strDecode2, strDecode3, strDecode4, jLongValue, linkedHashMap, lotteCardInfoDecode, arrayList, halfCardInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 4:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 5:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    continue;
                case 6:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27041a.getF87262a()).decode(protoReader));
                    continue;
                case 7:
                    lotteCardInfoDecode = LotteCardInfo.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    arrayList.add(Button.ADAPTER.decode(protoReader));
                    break;
                case 9:
                    halfCardInfoDecode = HalfCardInfo.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Messages messages = (Messages) obj;
        if (!Intrinsics.e(messages.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, messages.getType());
        }
        if (!Intrinsics.e(messages.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, messages.getTitle());
        }
        if (!Intrinsics.e(messages.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, messages.getDescription());
        }
        if (!Intrinsics.e(messages.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, messages.getIcon());
        }
        if (messages.getPriority() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 5, Long.valueOf(messages.getPriority()));
        }
        ((ProtoAdapter) this.f27041a.getF87262a()).encodeWithTag(protoWriter, 6, messages.getMeta());
        if (messages.getLottie_info() != null) {
            LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 7, messages.getLottie_info());
        }
        Button.ADAPTER.asRepeated().encodeWithTag(protoWriter, 8, messages.getButtons());
        if (messages.getHalf_card_info() != null) {
            HalfCardInfo.ADAPTER.encodeWithTag(protoWriter, 9, messages.getHalf_card_info());
        }
        protoWriter.writeBytes(messages.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Messages messages = (Messages) obj;
        int iE = messages.unknownFields().e();
        if (!Intrinsics.e(messages.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, messages.getType());
        }
        if (!Intrinsics.e(messages.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, messages.getTitle());
        }
        if (!Intrinsics.e(messages.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, messages.getDescription());
        }
        if (!Intrinsics.e(messages.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, messages.getIcon());
        }
        if (messages.getPriority() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(5, Long.valueOf(messages.getPriority()));
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f27041a.getF87262a()).encodedSizeWithTag(6, messages.getMeta()) + iE;
        if (messages.getLottie_info() != null) {
            iEncodedSizeWithTag += LotteCardInfo.ADAPTER.encodedSizeWithTag(7, messages.getLottie_info());
        }
        int iEncodedSizeWithTag2 = Button.ADAPTER.asRepeated().encodedSizeWithTag(8, messages.getButtons()) + iEncodedSizeWithTag;
        return messages.getHalf_card_info() != null ? HalfCardInfo.ADAPTER.encodedSizeWithTag(9, messages.getHalf_card_info()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Messages messages = (Messages) obj;
        LotteCardInfo lottie_info = messages.getLottie_info();
        LotteCardInfo lotteCardInfoRedact = lottie_info != null ? LotteCardInfo.ADAPTER.redact(lottie_info) : null;
        List listM256redactElements = Internal.m256redactElements(messages.getButtons(), Button.ADAPTER);
        HalfCardInfo half_card_info = messages.getHalf_card_info();
        return Messages.a(messages, lotteCardInfoRedact, listM256redactElements, half_card_info != null ? HalfCardInfo.ADAPTER.redact(half_card_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Messages messages = (Messages) obj;
        reverseProtoWriter.writeBytes(messages.unknownFields());
        if (messages.getHalf_card_info() != null) {
            HalfCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 9, messages.getHalf_card_info());
        }
        Button.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 8, messages.getButtons());
        if (messages.getLottie_info() != null) {
            LotteCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 7, messages.getLottie_info());
        }
        ((ProtoAdapter) this.f27041a.getF87262a()).encodeWithTag(reverseProtoWriter, 6, messages.getMeta());
        if (messages.getPriority() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 5, Long.valueOf(messages.getPriority()));
        }
        if (!Intrinsics.e(messages.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, messages.getIcon());
        }
        if (!Intrinsics.e(messages.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, messages.getDescription());
        }
        if (!Intrinsics.e(messages.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, messages.getTitle());
        }
        if (Intrinsics.e(messages.getType(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, messages.getType());
    }
}
