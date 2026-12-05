package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l9 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27140a;

    public l9(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.food.v2.Record", syntax, (Object) null, "swiggy/presentation/food/v2/restaurant.proto");
        this.f27140a = LazyKt.lazy(new cp(24));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        RecordInfo recordInfoDecode = null;
        RecordInfo recordInfoDecode2 = null;
        RecordInfo recordInfoDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Record(recordInfoDecode, recordInfoDecode2, recordInfoDecode3, linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                recordInfoDecode = RecordInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                recordInfoDecode2 = RecordInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                recordInfoDecode3 = RecordInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27140a.getF87262a()).decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Record record = (Record) obj;
        if (record.getName() != null) {
            RecordInfo.ADAPTER.encodeWithTag(protoWriter, 1, record.getName());
        }
        if (record.getDesignation() != null) {
            RecordInfo.ADAPTER.encodeWithTag(protoWriter, 2, record.getDesignation());
        }
        if (record.getReading() != null) {
            RecordInfo.ADAPTER.encodeWithTag(protoWriter, 3, record.getReading());
        }
        ((ProtoAdapter) this.f27140a.getF87262a()).encodeWithTag(protoWriter, 4, record.getRecord_info_map());
        protoWriter.writeBytes(record.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Record record = (Record) obj;
        int iE = record.unknownFields().e();
        if (record.getName() != null) {
            iE += RecordInfo.ADAPTER.encodedSizeWithTag(1, record.getName());
        }
        if (record.getDesignation() != null) {
            iE += RecordInfo.ADAPTER.encodedSizeWithTag(2, record.getDesignation());
        }
        if (record.getReading() != null) {
            iE += RecordInfo.ADAPTER.encodedSizeWithTag(3, record.getReading());
        }
        return ((ProtoAdapter) this.f27140a.getF87262a()).encodedSizeWithTag(4, record.getRecord_info_map()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Record record = (Record) obj;
        RecordInfo name = record.getName();
        RecordInfo recordInfoRedact = name != null ? RecordInfo.ADAPTER.redact(name) : null;
        RecordInfo designation = record.getDesignation();
        RecordInfo recordInfoRedact2 = designation != null ? RecordInfo.ADAPTER.redact(designation) : null;
        RecordInfo reading = record.getReading();
        return new Record(recordInfoRedact, recordInfoRedact2, reading != null ? RecordInfo.ADAPTER.redact(reading) : null, Internal.m257redactElements(record.getRecord_info_map(), RecordInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Record record = (Record) obj;
        reverseProtoWriter.writeBytes(record.unknownFields());
        ((ProtoAdapter) this.f27140a.getF87262a()).encodeWithTag(reverseProtoWriter, 4, record.getRecord_info_map());
        if (record.getReading() != null) {
            RecordInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, record.getReading());
        }
        if (record.getDesignation() != null) {
            RecordInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, record.getDesignation());
        }
        if (record.getName() != null) {
            RecordInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, record.getName());
        }
    }
}
