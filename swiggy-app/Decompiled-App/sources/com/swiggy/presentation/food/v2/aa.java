package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class aa extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27135a;

    public aa(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.food.v2.RestaurantCtaWithParams", syntax, (Object) null, "swiggy/presentation/food/v2/restaurant.proto");
        this.f27135a = LazyKt.lazy(new cp(25));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantCtaWithParams(strDecode, strDecode2, strDecode3, linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27135a.getF87262a()).decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantCtaWithParams restaurantCtaWithParams = (RestaurantCtaWithParams) obj;
        if (!Intrinsics.e(restaurantCtaWithParams.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantCtaWithParams.getLink());
        }
        if (!Intrinsics.e(restaurantCtaWithParams.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantCtaWithParams.getText());
        }
        if (!Intrinsics.e(restaurantCtaWithParams.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, restaurantCtaWithParams.getType());
        }
        ((ProtoAdapter) this.f27135a.getF87262a()).encodeWithTag(protoWriter, 4, restaurantCtaWithParams.getParams());
        protoWriter.writeBytes(restaurantCtaWithParams.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantCtaWithParams restaurantCtaWithParams = (RestaurantCtaWithParams) obj;
        int iE = restaurantCtaWithParams.unknownFields().e();
        if (!Intrinsics.e(restaurantCtaWithParams.getLink(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantCtaWithParams.getLink());
        }
        if (!Intrinsics.e(restaurantCtaWithParams.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantCtaWithParams.getText());
        }
        if (!Intrinsics.e(restaurantCtaWithParams.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, restaurantCtaWithParams.getType());
        }
        return ((ProtoAdapter) this.f27135a.getF87262a()).encodedSizeWithTag(4, restaurantCtaWithParams.getParams()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RestaurantCtaWithParams.a((RestaurantCtaWithParams) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantCtaWithParams restaurantCtaWithParams = (RestaurantCtaWithParams) obj;
        reverseProtoWriter.writeBytes(restaurantCtaWithParams.unknownFields());
        ((ProtoAdapter) this.f27135a.getF87262a()).encodeWithTag(reverseProtoWriter, 4, restaurantCtaWithParams.getParams());
        if (!Intrinsics.e(restaurantCtaWithParams.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, restaurantCtaWithParams.getType());
        }
        if (!Intrinsics.e(restaurantCtaWithParams.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantCtaWithParams.getText());
        }
        if (Intrinsics.e(restaurantCtaWithParams.getLink(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, restaurantCtaWithParams.getLink());
    }
}
