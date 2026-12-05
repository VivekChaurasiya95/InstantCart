package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Limiter;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a4 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27062a;

    public a4(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.dinersone.v1.TimeSlot", syntax, (Object) null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        this.f27062a = LazyKt.lazy(new cp(16));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        RichText richTextDecode = null;
        ContentBlock contentBlockDecode = null;
        Limiter limiterDecode = null;
        String strDecode2 = "";
        long jLongValue = 0;
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TimeSlot(strDecode, iIntValue, jLongValue, richTextDecode, iIntValue2, linkedHashMap, strDecode2, contentBlockDecode, limiterDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                case 3:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    continue;
                case 4:
                    richTextDecode = RichText.ADAPTER.decode(protoReader);
                    continue;
                case 5:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                case 6:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27062a.getF87262a()).decode(protoReader));
                    continue;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    contentBlockDecode = ContentBlock.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    limiterDecode = Limiter.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TimeSlot timeSlot = (TimeSlot) obj;
        if (!Intrinsics.e(timeSlot.getTime(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, timeSlot.getTime());
        }
        if (timeSlot.getAvailable_inventory_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(timeSlot.getAvailable_inventory_count()));
        }
        if (timeSlot.getSlot_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(timeSlot.getSlot_time()));
        }
        if (timeSlot.getGender_ratio_detail() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 4, timeSlot.getGender_ratio_detail());
        }
        if (timeSlot.getId() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(timeSlot.getId()));
        }
        ((ProtoAdapter) this.f27062a.getF87262a()).encodeWithTag(protoWriter, 6, timeSlot.getTicket_id_ctx());
        if (!Intrinsics.e(timeSlot.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, timeSlot.getSub_text());
        }
        if (timeSlot.getTitle() != null) {
            ContentBlock.ADAPTER.encodeWithTag(protoWriter, 8, timeSlot.getTitle());
        }
        if (timeSlot.getLimiter() != null) {
            Limiter.ADAPTER.encodeWithTag(protoWriter, 9, timeSlot.getLimiter());
        }
        if (timeSlot.getIs_default_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(timeSlot.getIs_default_selected()));
        }
        protoWriter.writeBytes(timeSlot.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TimeSlot timeSlot = (TimeSlot) obj;
        int iE = timeSlot.unknownFields().e();
        if (!Intrinsics.e(timeSlot.getTime(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, timeSlot.getTime());
        }
        if (timeSlot.getAvailable_inventory_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(timeSlot.getAvailable_inventory_count()));
        }
        if (timeSlot.getSlot_time() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(timeSlot.getSlot_time()));
        }
        if (timeSlot.getGender_ratio_detail() != null) {
            iE += RichText.ADAPTER.encodedSizeWithTag(4, timeSlot.getGender_ratio_detail());
        }
        if (timeSlot.getId() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(timeSlot.getId()));
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f27062a.getF87262a()).encodedSizeWithTag(6, timeSlot.getTicket_id_ctx()) + iE;
        if (!Intrinsics.e(timeSlot.getSub_text(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, timeSlot.getSub_text());
        }
        if (timeSlot.getTitle() != null) {
            iEncodedSizeWithTag += ContentBlock.ADAPTER.encodedSizeWithTag(8, timeSlot.getTitle());
        }
        if (timeSlot.getLimiter() != null) {
            iEncodedSizeWithTag += Limiter.ADAPTER.encodedSizeWithTag(9, timeSlot.getLimiter());
        }
        return timeSlot.getIs_default_selected() ? ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(timeSlot.getIs_default_selected())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TimeSlot timeSlot = (TimeSlot) obj;
        RichText gender_ratio_detail = timeSlot.getGender_ratio_detail();
        RichText richTextRedact = gender_ratio_detail != null ? RichText.ADAPTER.redact(gender_ratio_detail) : null;
        Map mapM257redactElements = Internal.m257redactElements(timeSlot.getTicket_id_ctx(), SlotInfo.ADAPTER);
        ContentBlock title = timeSlot.getTitle();
        ContentBlock contentBlockRedact = title != null ? ContentBlock.ADAPTER.redact(title) : null;
        Limiter limiter = timeSlot.getLimiter();
        return TimeSlot.a(timeSlot, richTextRedact, mapM257redactElements, contentBlockRedact, limiter != null ? Limiter.ADAPTER.redact(limiter) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TimeSlot timeSlot = (TimeSlot) obj;
        reverseProtoWriter.writeBytes(timeSlot.unknownFields());
        if (timeSlot.getIs_default_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(timeSlot.getIs_default_selected()));
        }
        if (timeSlot.getLimiter() != null) {
            Limiter.ADAPTER.encodeWithTag(reverseProtoWriter, 9, timeSlot.getLimiter());
        }
        if (timeSlot.getTitle() != null) {
            ContentBlock.ADAPTER.encodeWithTag(reverseProtoWriter, 8, timeSlot.getTitle());
        }
        if (!Intrinsics.e(timeSlot.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, timeSlot.getSub_text());
        }
        ((ProtoAdapter) this.f27062a.getF87262a()).encodeWithTag(reverseProtoWriter, 6, timeSlot.getTicket_id_ctx());
        if (timeSlot.getId() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(timeSlot.getId()));
        }
        if (timeSlot.getGender_ratio_detail() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 4, timeSlot.getGender_ratio_detail());
        }
        if (timeSlot.getSlot_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 3, Long.valueOf(timeSlot.getSlot_time()));
        }
        if (timeSlot.getAvailable_inventory_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(timeSlot.getAvailable_inventory_count()));
        }
        if (Intrinsics.e(timeSlot.getTime(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, timeSlot.getTime());
    }
}
