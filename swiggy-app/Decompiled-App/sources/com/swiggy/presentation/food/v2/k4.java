package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Filter.FilterType filterTypeDecode = Filter.FilterType.FILTER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        FilterAttributes filterAttributesDecode = null;
        String strDecode = "";
        boolean zBooleanValue = false;
        String strDecode2 = "";
        while (true) {
            FilterAttributes filterAttributes = filterAttributesDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new Filter(filterAttributes, zBooleanValue, strDecode, filterTypeDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag != 1) {
                    if (iNextTag == 2) {
                        zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    } else if (iNextTag == 3) {
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                    } else if (iNextTag == 4) {
                        try {
                            filterTypeDecode = Filter.FilterType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                    } else if (iNextTag != 5) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    }
                }
            }
            filterAttributesDecode = FilterAttributes.ADAPTER.decode(protoReader);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Filter filter = (Filter) obj;
        if (filter.getAttributes() != null) {
            FilterAttributes.ADAPTER.encodeWithTag(protoWriter, 1, filter.getAttributes());
        }
        if (filter.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(filter.getIs_selected()));
        }
        if (!Intrinsics.e(filter.getFilter_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, filter.getFilter_id());
        }
        if (!Intrinsics.e(filter.getFilter_type(), Filter.FilterType.FILTER_TYPE_INVALID.INSTANCE)) {
            Filter.FilterType.ADAPTER.encodeWithTag(protoWriter, 4, filter.getFilter_type());
        }
        if (!Intrinsics.e(filter.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, filter.getDescription());
        }
        protoWriter.writeBytes(filter.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Filter filter = (Filter) obj;
        int iE = filter.unknownFields().e();
        if (filter.getAttributes() != null) {
            iE += FilterAttributes.ADAPTER.encodedSizeWithTag(1, filter.getAttributes());
        }
        if (filter.getIs_selected()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(filter.getIs_selected()));
        }
        if (!Intrinsics.e(filter.getFilter_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, filter.getFilter_id());
        }
        if (!Intrinsics.e(filter.getFilter_type(), Filter.FilterType.FILTER_TYPE_INVALID.INSTANCE)) {
            iE += Filter.FilterType.ADAPTER.encodedSizeWithTag(4, filter.getFilter_type());
        }
        return !Intrinsics.e(filter.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, filter.getDescription()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Filter filter = (Filter) obj;
        FilterAttributes attributes = filter.getAttributes();
        return Filter.a(filter, attributes != null ? FilterAttributes.ADAPTER.redact(attributes) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Filter filter = (Filter) obj;
        reverseProtoWriter.writeBytes(filter.unknownFields());
        if (!Intrinsics.e(filter.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, filter.getDescription());
        }
        if (!Intrinsics.e(filter.getFilter_type(), Filter.FilterType.FILTER_TYPE_INVALID.INSTANCE)) {
            Filter.FilterType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, filter.getFilter_type());
        }
        if (!Intrinsics.e(filter.getFilter_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, filter.getFilter_id());
        }
        if (filter.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(filter.getIs_selected()));
        }
        if (filter.getAttributes() != null) {
            FilterAttributes.ADAPTER.encodeWithTag(reverseProtoWriter, 1, filter.getAttributes());
        }
    }
}
