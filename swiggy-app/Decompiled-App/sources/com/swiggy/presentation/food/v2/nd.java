package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class nd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UserLastRatingDetails(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UserLastRatingDetails userLastRatingDetails = (UserLastRatingDetails) obj;
        if (!Intrinsics.e(userLastRatingDetails.getTitle_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, userLastRatingDetails.getTitle_string());
        }
        if (!Intrinsics.e(userLastRatingDetails.getDate(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, userLastRatingDetails.getDate());
        }
        if (!Intrinsics.e(userLastRatingDetails.getRating(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, userLastRatingDetails.getRating());
        }
        protoWriter.writeBytes(userLastRatingDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UserLastRatingDetails userLastRatingDetails = (UserLastRatingDetails) obj;
        int iE = userLastRatingDetails.unknownFields().e();
        if (!Intrinsics.e(userLastRatingDetails.getTitle_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, userLastRatingDetails.getTitle_string());
        }
        if (!Intrinsics.e(userLastRatingDetails.getDate(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, userLastRatingDetails.getDate());
        }
        return !Intrinsics.e(userLastRatingDetails.getRating(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, userLastRatingDetails.getRating()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return UserLastRatingDetails.a((UserLastRatingDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UserLastRatingDetails userLastRatingDetails = (UserLastRatingDetails) obj;
        reverseProtoWriter.writeBytes(userLastRatingDetails.unknownFields());
        if (!Intrinsics.e(userLastRatingDetails.getRating(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, userLastRatingDetails.getRating());
        }
        if (!Intrinsics.e(userLastRatingDetails.getDate(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, userLastRatingDetails.getDate());
        }
        if (Intrinsics.e(userLastRatingDetails.getTitle_string(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, userLastRatingDetails.getTitle_string());
    }
}
