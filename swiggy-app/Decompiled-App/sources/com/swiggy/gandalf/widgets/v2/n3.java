package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        TextInfo textInfoDecode = null;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CategoryParentTypeMapper.ParentType(strDecode, textInfoDecode, arrayList, ctaDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(CategoryParentTypeMapper.CategoryInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag == 4) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CategoryParentTypeMapper.ParentType parentType = (CategoryParentTypeMapper.ParentType) obj;
        if (!Intrinsics.e(parentType.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, parentType.getId());
        }
        if (parentType.getName() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, parentType.getName());
        }
        CategoryParentTypeMapper.CategoryInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, parentType.getCategories());
        if (parentType.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, parentType.getCta());
        }
        if (parentType.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, parentType.getAnalytics());
        }
        protoWriter.writeBytes(parentType.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CategoryParentTypeMapper.ParentType parentType = (CategoryParentTypeMapper.ParentType) obj;
        int iE = parentType.unknownFields().e();
        if (!Intrinsics.e(parentType.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, parentType.getId());
        }
        if (parentType.getName() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, parentType.getName());
        }
        int iEncodedSizeWithTag = CategoryParentTypeMapper.CategoryInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, parentType.getCategories()) + iE;
        if (parentType.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(4, parentType.getCta());
        }
        return parentType.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, parentType.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CategoryParentTypeMapper.ParentType parentType = (CategoryParentTypeMapper.ParentType) obj;
        TextInfo name = parentType.getName();
        TextInfo textInfoRedact = name != null ? TextInfo.ADAPTER.redact(name) : null;
        List listM256redactElements = Internal.m256redactElements(parentType.getCategories(), CategoryParentTypeMapper.CategoryInfo.ADAPTER);
        Cta cta = parentType.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = parentType.getAnalytics();
        return CategoryParentTypeMapper.ParentType.a(parentType, textInfoRedact, listM256redactElements, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CategoryParentTypeMapper.ParentType parentType = (CategoryParentTypeMapper.ParentType) obj;
        reverseProtoWriter.writeBytes(parentType.unknownFields());
        if (parentType.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, parentType.getAnalytics());
        }
        if (parentType.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, parentType.getCta());
        }
        CategoryParentTypeMapper.CategoryInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, parentType.getCategories());
        if (parentType.getName() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, parentType.getName());
        }
        if (Intrinsics.e(parentType.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, parentType.getId());
    }
}
