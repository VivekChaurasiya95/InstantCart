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
public final class w1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CustomisationCategory(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(DishCustomisation.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CustomisationCategory customisationCategory = (CustomisationCategory) obj;
        if (!Intrinsics.e(customisationCategory.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, customisationCategory.getTitle());
        }
        DishCustomisation.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, customisationCategory.getCustomisations());
        protoWriter.writeBytes(customisationCategory.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CustomisationCategory customisationCategory = (CustomisationCategory) obj;
        int iE = customisationCategory.unknownFields().e();
        if (!Intrinsics.e(customisationCategory.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, customisationCategory.getTitle());
        }
        return DishCustomisation.ADAPTER.asRepeated().encodedSizeWithTag(2, customisationCategory.getCustomisations()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CustomisationCategory customisationCategory = (CustomisationCategory) obj;
        return CustomisationCategory.a(customisationCategory, Internal.m256redactElements(customisationCategory.getCustomisations(), DishCustomisation.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CustomisationCategory customisationCategory = (CustomisationCategory) obj;
        reverseProtoWriter.writeBytes(customisationCategory.unknownFields());
        DishCustomisation.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, customisationCategory.getCustomisations());
        if (Intrinsics.e(customisationCategory.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, customisationCategory.getTitle());
    }
}
