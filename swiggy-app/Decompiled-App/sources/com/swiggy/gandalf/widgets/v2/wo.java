package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class wo extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        TextChart.ChartType chartTypeDecode = TextChart.ChartType.CHART_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextChart(strDecode, arrayList, chartTypeDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag == 3) {
                try {
                    chartTypeDecode = TextChart.ChartType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 4) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextChart textChart = (TextChart) obj;
        reverseProtoWriter.writeBytes(textChart.unknownFields());
        if (!Intrinsics.e(textChart.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, textChart.getTheme());
        }
        if (!Intrinsics.e(textChart.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, textChart.getSubtitle());
        }
        if (!Intrinsics.e(textChart.getType(), TextChart.ChartType.CHART_TYPE_INVALID.INSTANCE)) {
            TextChart.ChartType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, textChart.getType());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, textChart.getElement());
        if (Intrinsics.e(textChart.getTitle(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, textChart.getTitle());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextChart textChart = (TextChart) obj;
        int iE = textChart.unknownFields().e();
        if (!Intrinsics.e(textChart.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, textChart.getTitle());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(2, textChart.getElement()) + iE;
        if (!Intrinsics.e(textChart.getType(), TextChart.ChartType.CHART_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += TextChart.ChartType.ADAPTER.encodedSizeWithTag(3, textChart.getType());
        }
        if (!Intrinsics.e(textChart.getSubtitle(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(4, textChart.getSubtitle());
        }
        return !Intrinsics.e(textChart.getTheme(), "") ? protoAdapter.encodedSizeWithTag(5, textChart.getTheme()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TextChart.a((TextChart) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextChart textChart = (TextChart) obj;
        if (!Intrinsics.e(textChart.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, textChart.getTitle());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, textChart.getElement());
        if (!Intrinsics.e(textChart.getType(), TextChart.ChartType.CHART_TYPE_INVALID.INSTANCE)) {
            TextChart.ChartType.ADAPTER.encodeWithTag(protoWriter, 3, textChart.getType());
        }
        if (!Intrinsics.e(textChart.getSubtitle(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 4, textChart.getSubtitle());
        }
        if (!Intrinsics.e(textChart.getTheme(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 5, textChart.getTheme());
        }
        protoWriter.writeBytes(textChart.unknownFields());
    }
}
