package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FavouriteRestaurantInfoWithStyle.Explore(arrayList, strDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FavouriteRestaurantInfoWithStyle.Explore explore = (FavouriteRestaurantInfoWithStyle.Explore) obj;
        reverseProtoWriter.writeBytes(explore.unknownFields());
        if (explore.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, explore.getCta());
        }
        if (!Intrinsics.e(explore.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, explore.getText());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 1, explore.getImage_ids());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FavouriteRestaurantInfoWithStyle.Explore explore = (FavouriteRestaurantInfoWithStyle.Explore) obj;
        int iE = explore.unknownFields().e();
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(1, explore.getImage_ids()) + iE;
        if (!Intrinsics.e(explore.getText(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(2, explore.getText());
        }
        return explore.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(3, explore.getCta()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FavouriteRestaurantInfoWithStyle.Explore explore = (FavouriteRestaurantInfoWithStyle.Explore) obj;
        Cta cta = explore.getCta();
        return FavouriteRestaurantInfoWithStyle.Explore.a(explore, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FavouriteRestaurantInfoWithStyle.Explore explore = (FavouriteRestaurantInfoWithStyle.Explore) obj;
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, explore.getImage_ids());
        if (!Intrinsics.e(explore.getText(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 2, explore.getText());
        }
        if (explore.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, explore.getCta());
        }
        protoWriter.writeBytes(explore.unknownFields());
    }
}
