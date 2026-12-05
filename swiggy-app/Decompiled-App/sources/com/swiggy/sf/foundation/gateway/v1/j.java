package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        FoodLaunchInfo foodLaunchInfoDecode = null;
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Food(foodLaunchInfoDecode, strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                foodLaunchInfoDecode = FoodLaunchInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Food food = (Food) obj;
        if (food.getInfo() != null) {
            FoodLaunchInfo.ADAPTER.encodeWithTag(protoWriter, 1, food.getInfo());
        }
        if (!Intrinsics.e(food.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, food.getTid());
        }
        if (!Intrinsics.e(food.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, food.getSid());
        }
        if (!Intrinsics.e(food.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, food.getDevice_id());
        }
        protoWriter.writeBytes(food.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Food food = (Food) obj;
        int iE = food.unknownFields().e();
        if (food.getInfo() != null) {
            iE += FoodLaunchInfo.ADAPTER.encodedSizeWithTag(1, food.getInfo());
        }
        if (!Intrinsics.e(food.getTid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, food.getTid());
        }
        if (!Intrinsics.e(food.getSid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, food.getSid());
        }
        return !Intrinsics.e(food.getDevice_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, food.getDevice_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Food food = (Food) obj;
        FoodLaunchInfo info = food.getInfo();
        return Food.a(food, info != null ? FoodLaunchInfo.ADAPTER.redact(info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Food food = (Food) obj;
        reverseProtoWriter.writeBytes(food.unknownFields());
        if (!Intrinsics.e(food.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, food.getDevice_id());
        }
        if (!Intrinsics.e(food.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, food.getSid());
        }
        if (!Intrinsics.e(food.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, food.getTid());
        }
        if (food.getInfo() != null) {
            FoodLaunchInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, food.getInfo());
        }
    }
}
