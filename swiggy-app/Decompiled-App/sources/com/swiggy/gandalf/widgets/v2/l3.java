package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        TextInfo textInfoDecode = null;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CategoryParentTypeMapper.CategoryInfo(strDecode, strDecode3, textInfoDecode, strDecode2, ctaDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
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
        CategoryParentTypeMapper.CategoryInfo categoryInfo = (CategoryParentTypeMapper.CategoryInfo) obj;
        if (!Intrinsics.e(categoryInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, categoryInfo.getId());
        }
        if (!Intrinsics.e(categoryInfo.getParent_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, categoryInfo.getParent_id());
        }
        if (categoryInfo.getName() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, categoryInfo.getName());
        }
        if (!Intrinsics.e(categoryInfo.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, categoryInfo.getImage_url());
        }
        if (categoryInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, categoryInfo.getCta());
        }
        if (categoryInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, categoryInfo.getAnalytics());
        }
        protoWriter.writeBytes(categoryInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CategoryParentTypeMapper.CategoryInfo categoryInfo = (CategoryParentTypeMapper.CategoryInfo) obj;
        int iE = categoryInfo.unknownFields().e();
        if (!Intrinsics.e(categoryInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, categoryInfo.getId());
        }
        if (!Intrinsics.e(categoryInfo.getParent_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, categoryInfo.getParent_id());
        }
        if (categoryInfo.getName() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, categoryInfo.getName());
        }
        if (!Intrinsics.e(categoryInfo.getImage_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, categoryInfo.getImage_url());
        }
        if (categoryInfo.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, categoryInfo.getCta());
        }
        return categoryInfo.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(6, categoryInfo.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CategoryParentTypeMapper.CategoryInfo categoryInfo = (CategoryParentTypeMapper.CategoryInfo) obj;
        TextInfo name = categoryInfo.getName();
        TextInfo textInfoRedact = name != null ? TextInfo.ADAPTER.redact(name) : null;
        Cta cta = categoryInfo.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = categoryInfo.getAnalytics();
        return CategoryParentTypeMapper.CategoryInfo.a(categoryInfo, textInfoRedact, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CategoryParentTypeMapper.CategoryInfo categoryInfo = (CategoryParentTypeMapper.CategoryInfo) obj;
        reverseProtoWriter.writeBytes(categoryInfo.unknownFields());
        if (categoryInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, categoryInfo.getAnalytics());
        }
        if (categoryInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, categoryInfo.getCta());
        }
        if (!Intrinsics.e(categoryInfo.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, categoryInfo.getImage_url());
        }
        if (categoryInfo.getName() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, categoryInfo.getName());
        }
        if (!Intrinsics.e(categoryInfo.getParent_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, categoryInfo.getParent_id());
        }
        if (Intrinsics.e(categoryInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, categoryInfo.getId());
    }
}
