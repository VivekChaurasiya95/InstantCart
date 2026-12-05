package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemTags(strDecode, arrayList, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(SpecialCategoryTag.ADAPTER.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemTags itemTags = (ItemTags) obj;
        if (!Intrinsics.e(itemTags.getExtra_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, itemTags.getExtra_info());
        }
        SpecialCategoryTag.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, itemTags.getOther_tags());
        if (itemTags.getCollapsible()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(itemTags.getCollapsible()));
        }
        protoWriter.writeBytes(itemTags.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemTags itemTags = (ItemTags) obj;
        int iE = itemTags.unknownFields().e();
        if (!Intrinsics.e(itemTags.getExtra_info(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, itemTags.getExtra_info());
        }
        int iEncodedSizeWithTag = SpecialCategoryTag.ADAPTER.asRepeated().encodedSizeWithTag(2, itemTags.getOther_tags()) + iE;
        return itemTags.getCollapsible() ? ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(itemTags.getCollapsible())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemTags itemTags = (ItemTags) obj;
        return ItemTags.a(itemTags, Internal.m256redactElements(itemTags.getOther_tags(), SpecialCategoryTag.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemTags itemTags = (ItemTags) obj;
        reverseProtoWriter.writeBytes(itemTags.unknownFields());
        if (itemTags.getCollapsible()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(itemTags.getCollapsible()));
        }
        SpecialCategoryTag.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, itemTags.getOther_tags());
        if (Intrinsics.e(itemTags.getExtra_info(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, itemTags.getExtra_info());
    }
}
