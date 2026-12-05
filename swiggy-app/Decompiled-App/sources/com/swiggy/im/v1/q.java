package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Cta ctaDecode = null;
        TextStyleInfo textStyleInfoDecode = null;
        TextStyleInfo textStyleInfoDecode2 = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CategoryCollectionInfo(strDecode, arrayList, ctaDecode, textStyleInfoDecode, textStyleInfoDecode2, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    textStyleInfoDecode = TextStyleInfo.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    textStyleInfoDecode2 = TextStyleInfo.ADAPTER.decode(protoReader);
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
        CategoryCollectionInfo categoryCollectionInfo = (CategoryCollectionInfo) obj;
        if (!Intrinsics.e(categoryCollectionInfo.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, categoryCollectionInfo.getCollection_id());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, categoryCollectionInfo.getImages());
        if (categoryCollectionInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, categoryCollectionInfo.getAction());
        }
        if (categoryCollectionInfo.getCount_text_info() != null) {
            TextStyleInfo.ADAPTER.encodeWithTag(protoWriter, 4, categoryCollectionInfo.getCount_text_info());
        }
        if (categoryCollectionInfo.getTitle_text_info() != null) {
            TextStyleInfo.ADAPTER.encodeWithTag(protoWriter, 5, categoryCollectionInfo.getTitle_text_info());
        }
        if (categoryCollectionInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, categoryCollectionInfo.getAnalytics());
        }
        protoWriter.writeBytes(categoryCollectionInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CategoryCollectionInfo categoryCollectionInfo = (CategoryCollectionInfo) obj;
        int iE = categoryCollectionInfo.unknownFields().e();
        if (!Intrinsics.e(categoryCollectionInfo.getCollection_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, categoryCollectionInfo.getCollection_id());
        }
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, categoryCollectionInfo.getImages()) + iE;
        if (categoryCollectionInfo.getAction() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(3, categoryCollectionInfo.getAction());
        }
        if (categoryCollectionInfo.getCount_text_info() != null) {
            iEncodedSizeWithTag += TextStyleInfo.ADAPTER.encodedSizeWithTag(4, categoryCollectionInfo.getCount_text_info());
        }
        if (categoryCollectionInfo.getTitle_text_info() != null) {
            iEncodedSizeWithTag += TextStyleInfo.ADAPTER.encodedSizeWithTag(5, categoryCollectionInfo.getTitle_text_info());
        }
        return categoryCollectionInfo.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(6, categoryCollectionInfo.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CategoryCollectionInfo categoryCollectionInfo = (CategoryCollectionInfo) obj;
        Cta action = categoryCollectionInfo.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        TextStyleInfo count_text_info = categoryCollectionInfo.getCount_text_info();
        TextStyleInfo textStyleInfoRedact = count_text_info != null ? TextStyleInfo.ADAPTER.redact(count_text_info) : null;
        TextStyleInfo title_text_info = categoryCollectionInfo.getTitle_text_info();
        TextStyleInfo textStyleInfoRedact2 = title_text_info != null ? TextStyleInfo.ADAPTER.redact(title_text_info) : null;
        Analytics analytics = categoryCollectionInfo.getAnalytics();
        return CategoryCollectionInfo.a(categoryCollectionInfo, ctaRedact, textStyleInfoRedact, textStyleInfoRedact2, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CategoryCollectionInfo categoryCollectionInfo = (CategoryCollectionInfo) obj;
        reverseProtoWriter.writeBytes(categoryCollectionInfo.unknownFields());
        if (categoryCollectionInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, categoryCollectionInfo.getAnalytics());
        }
        if (categoryCollectionInfo.getTitle_text_info() != null) {
            TextStyleInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, categoryCollectionInfo.getTitle_text_info());
        }
        if (categoryCollectionInfo.getCount_text_info() != null) {
            TextStyleInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, categoryCollectionInfo.getCount_text_info());
        }
        if (categoryCollectionInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, categoryCollectionInfo.getAction());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, categoryCollectionInfo.getImages());
        if (Intrinsics.e(categoryCollectionInfo.getCollection_id(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, categoryCollectionInfo.getCollection_id());
    }
}
