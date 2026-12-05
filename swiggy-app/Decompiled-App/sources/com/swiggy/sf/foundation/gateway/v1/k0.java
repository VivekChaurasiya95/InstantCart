package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k0 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27162a;

    public k0(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.sf.foundation.gateway.v1.RatingDispositions", syntax, (Object) null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
        this.f27162a = LazyKt.lazy(new com.swiggy.sand.badges.v1.a(6));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RatingDispositions(iIntValue, strDecode, strDecode2, linkedHashMap, strDecode3, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27162a.getF87262a()).decode(protoReader));
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    arrayList.add(Dispositions.ADAPTER.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RatingDispositions ratingDispositions = (RatingDispositions) obj;
        if (ratingDispositions.getType_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(ratingDispositions.getType_id()));
        }
        if (!Intrinsics.e(ratingDispositions.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, ratingDispositions.getType());
        }
        if (!Intrinsics.e(ratingDispositions.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, ratingDispositions.getTitle());
        }
        ((ProtoAdapter) this.f27162a.getF87262a()).encodeWithTag(protoWriter, 4, ratingDispositions.getDisposition_title());
        if (!Intrinsics.e(ratingDispositions.getEmpty_action_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, ratingDispositions.getEmpty_action_title());
        }
        Dispositions.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, ratingDispositions.getDispositions());
        protoWriter.writeBytes(ratingDispositions.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RatingDispositions ratingDispositions = (RatingDispositions) obj;
        int iE = ratingDispositions.unknownFields().e();
        if (ratingDispositions.getType_id() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(ratingDispositions.getType_id()));
        }
        if (!Intrinsics.e(ratingDispositions.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, ratingDispositions.getType());
        }
        if (!Intrinsics.e(ratingDispositions.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, ratingDispositions.getTitle());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f27162a.getF87262a()).encodedSizeWithTag(4, ratingDispositions.getDisposition_title()) + iE;
        if (!Intrinsics.e(ratingDispositions.getEmpty_action_title(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, ratingDispositions.getEmpty_action_title());
        }
        return Dispositions.ADAPTER.asRepeated().encodedSizeWithTag(6, ratingDispositions.getDispositions()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RatingDispositions ratingDispositions = (RatingDispositions) obj;
        return RatingDispositions.a(ratingDispositions, Internal.m256redactElements(ratingDispositions.getDispositions(), Dispositions.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RatingDispositions ratingDispositions = (RatingDispositions) obj;
        reverseProtoWriter.writeBytes(ratingDispositions.unknownFields());
        Dispositions.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, ratingDispositions.getDispositions());
        if (!Intrinsics.e(ratingDispositions.getEmpty_action_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, ratingDispositions.getEmpty_action_title());
        }
        ((ProtoAdapter) this.f27162a.getF87262a()).encodeWithTag(reverseProtoWriter, 4, ratingDispositions.getDisposition_title());
        if (!Intrinsics.e(ratingDispositions.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, ratingDispositions.getTitle());
        }
        if (!Intrinsics.e(ratingDispositions.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, ratingDispositions.getType());
        }
        if (ratingDispositions.getType_id() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(ratingDispositions.getType_id()));
        }
    }
}
