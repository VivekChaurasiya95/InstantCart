package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class vl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        Analytics analyticsDecode = null;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SortConfig(strDecode, strDecode3, zBooleanValue, zBooleanValue2, analyticsDecode, strDecode4, strDecode2, zBooleanValue3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 4:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SortConfig sortConfig = (SortConfig) obj;
        if (!Intrinsics.e(sortConfig.getKey(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, sortConfig.getKey());
        }
        if (!Intrinsics.e(sortConfig.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, sortConfig.getTitle());
        }
        if (sortConfig.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(sortConfig.getSelected()));
        }
        if (sortConfig.getDefault_selection()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(sortConfig.getDefault_selection()));
        }
        if (sortConfig.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, sortConfig.getAnalytics());
        }
        if (!Intrinsics.e(sortConfig.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, sortConfig.getIcon());
        }
        if (!Intrinsics.e(sortConfig.getOpen_sort_label(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, sortConfig.getOpen_sort_label());
        }
        if (sortConfig.getOpen_sort()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(sortConfig.getOpen_sort()));
        }
        protoWriter.writeBytes(sortConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SortConfig sortConfig = (SortConfig) obj;
        int iE = sortConfig.unknownFields().e();
        if (!Intrinsics.e(sortConfig.getKey(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, sortConfig.getKey());
        }
        if (!Intrinsics.e(sortConfig.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, sortConfig.getTitle());
        }
        if (sortConfig.getSelected()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(sortConfig.getSelected()));
        }
        if (sortConfig.getDefault_selection()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(sortConfig.getDefault_selection()));
        }
        if (sortConfig.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(5, sortConfig.getAnalytics());
        }
        if (!Intrinsics.e(sortConfig.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, sortConfig.getIcon());
        }
        if (!Intrinsics.e(sortConfig.getOpen_sort_label(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, sortConfig.getOpen_sort_label());
        }
        return sortConfig.getOpen_sort() ? ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(sortConfig.getOpen_sort())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SortConfig sortConfig = (SortConfig) obj;
        Analytics analytics = sortConfig.getAnalytics();
        return SortConfig.a(sortConfig, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SortConfig sortConfig = (SortConfig) obj;
        reverseProtoWriter.writeBytes(sortConfig.unknownFields());
        if (sortConfig.getOpen_sort()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(sortConfig.getOpen_sort()));
        }
        if (!Intrinsics.e(sortConfig.getOpen_sort_label(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, sortConfig.getOpen_sort_label());
        }
        if (!Intrinsics.e(sortConfig.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, sortConfig.getIcon());
        }
        if (sortConfig.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, sortConfig.getAnalytics());
        }
        if (sortConfig.getDefault_selection()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(sortConfig.getDefault_selection()));
        }
        if (sortConfig.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(sortConfig.getSelected()));
        }
        if (!Intrinsics.e(sortConfig.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, sortConfig.getTitle());
        }
        if (Intrinsics.e(sortConfig.getKey(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, sortConfig.getKey());
    }
}
