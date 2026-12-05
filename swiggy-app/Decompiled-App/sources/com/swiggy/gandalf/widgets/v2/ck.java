package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ck extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FilterType.FILTER_TYPE_INVALID filter_type_invalid = FilterType.FILTER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        FilterType filterTypeDecode = filter_type_invalid;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RemoveFilter(strDecode3, strDecode, strDecode2, ctaDecode, filterTypeDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    try {
                        filterTypeDecode = FilterType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RemoveFilter removeFilter = (RemoveFilter) obj;
        if (!Intrinsics.e(removeFilter.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, removeFilter.getTitle());
        }
        if (!Intrinsics.e(removeFilter.getTitle_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, removeFilter.getTitle_pre_string());
        }
        if (!Intrinsics.e(removeFilter.getTitle_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, removeFilter.getTitle_post_string());
        }
        if (removeFilter.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, removeFilter.getCta());
        }
        if (!Intrinsics.e(removeFilter.getFilter_type(), FilterType.FILTER_TYPE_INVALID.INSTANCE)) {
            FilterType.ADAPTER.encodeWithTag(protoWriter, 5, removeFilter.getFilter_type());
        }
        if (removeFilter.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, removeFilter.getAnalytics());
        }
        protoWriter.writeBytes(removeFilter.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RemoveFilter removeFilter = (RemoveFilter) obj;
        int iE = removeFilter.unknownFields().e();
        if (!Intrinsics.e(removeFilter.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, removeFilter.getTitle());
        }
        if (!Intrinsics.e(removeFilter.getTitle_pre_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, removeFilter.getTitle_pre_string());
        }
        if (!Intrinsics.e(removeFilter.getTitle_post_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, removeFilter.getTitle_post_string());
        }
        if (removeFilter.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, removeFilter.getCta());
        }
        if (!Intrinsics.e(removeFilter.getFilter_type(), FilterType.FILTER_TYPE_INVALID.INSTANCE)) {
            iE += FilterType.ADAPTER.encodedSizeWithTag(5, removeFilter.getFilter_type());
        }
        return removeFilter.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(6, removeFilter.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RemoveFilter removeFilter = (RemoveFilter) obj;
        Cta cta = removeFilter.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = removeFilter.getAnalytics();
        return RemoveFilter.a(removeFilter, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RemoveFilter removeFilter = (RemoveFilter) obj;
        reverseProtoWriter.writeBytes(removeFilter.unknownFields());
        if (removeFilter.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, removeFilter.getAnalytics());
        }
        if (!Intrinsics.e(removeFilter.getFilter_type(), FilterType.FILTER_TYPE_INVALID.INSTANCE)) {
            FilterType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, removeFilter.getFilter_type());
        }
        if (removeFilter.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, removeFilter.getCta());
        }
        if (!Intrinsics.e(removeFilter.getTitle_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, removeFilter.getTitle_post_string());
        }
        if (!Intrinsics.e(removeFilter.getTitle_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, removeFilter.getTitle_pre_string());
        }
        if (Intrinsics.e(removeFilter.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, removeFilter.getTitle());
    }
}
