package com.swiggy.presentation.food.v2;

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
public final class u6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        MastheadPresentation mastheadPresentationDecode = null;
        float fFloatValue2 = 0.0f;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MealInfo(strDecode, arrayList, fFloatValue, fFloatValue2, mastheadPresentationDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(Dish.ADAPTER.decode(protoReader));
            } else if (iNextTag == 4) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag == 5) {
                fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag != 6) {
                protoReader.readUnknownField(iNextTag);
            } else {
                mastheadPresentationDecode = MastheadPresentation.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MealInfo mealInfo = (MealInfo) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!Intrinsics.e(mealInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, mealInfo.getId());
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, mealInfo.getDishes());
        if (!Float.valueOf(mealInfo.getPrice()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, Float.valueOf(mealInfo.getPrice()));
        }
        if (!Float.valueOf(mealInfo.getFinal_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, Float.valueOf(mealInfo.getFinal_price()));
        }
        if (mealInfo.getMasthead_presentation() != null) {
            MastheadPresentation.ADAPTER.encodeWithTag(protoWriter, 6, mealInfo.getMasthead_presentation());
        }
        protoWriter.writeBytes(mealInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MealInfo mealInfo = (MealInfo) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iE = mealInfo.unknownFields().e();
        if (!Intrinsics.e(mealInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, mealInfo.getId());
        }
        int iEncodedSizeWithTag = Dish.ADAPTER.asRepeated().encodedSizeWithTag(3, mealInfo.getDishes()) + iE;
        if (!Float.valueOf(mealInfo.getPrice()).equals(fValueOf)) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(4, Float.valueOf(mealInfo.getPrice()));
        }
        if (!Float.valueOf(mealInfo.getFinal_price()).equals(fValueOf)) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(5, Float.valueOf(mealInfo.getFinal_price()));
        }
        return mealInfo.getMasthead_presentation() != null ? MastheadPresentation.ADAPTER.encodedSizeWithTag(6, mealInfo.getMasthead_presentation()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MealInfo mealInfo = (MealInfo) obj;
        List listM256redactElements = Internal.m256redactElements(mealInfo.getDishes(), Dish.ADAPTER);
        MastheadPresentation masthead_presentation = mealInfo.getMasthead_presentation();
        return MealInfo.a(mealInfo, listM256redactElements, masthead_presentation != null ? MastheadPresentation.ADAPTER.redact(masthead_presentation) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MealInfo mealInfo = (MealInfo) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        reverseProtoWriter.writeBytes(mealInfo.unknownFields());
        if (mealInfo.getMasthead_presentation() != null) {
            MastheadPresentation.ADAPTER.encodeWithTag(reverseProtoWriter, 6, mealInfo.getMasthead_presentation());
        }
        if (!Float.valueOf(mealInfo.getFinal_price()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 5, Float.valueOf(mealInfo.getFinal_price()));
        }
        if (!Float.valueOf(mealInfo.getPrice()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 4, Float.valueOf(mealInfo.getPrice()));
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, mealInfo.getDishes());
        if (Intrinsics.e(mealInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, mealInfo.getId());
    }
}
