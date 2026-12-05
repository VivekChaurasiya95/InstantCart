package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class hj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Rating.RatingStyle.RATING_STYLE_INVALID rating_style_invalid = Rating.RatingStyle.RATING_STYLE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        int iIntValue = 0;
        Rating.RatingStyle ratingStyleDecode = rating_style_invalid;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Rating(strDecode4, strDecode, iIntValue, strDecode2, strDecode3, ratingStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    try {
                        ratingStyleDecode = Rating.RatingStyle.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Rating rating = (Rating) obj;
        if (!Intrinsics.e(rating.getValue_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, rating.getValue_());
        }
        if (!Intrinsics.e(rating.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, rating.getDescription());
        }
        if (rating.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(rating.getCount()));
        }
        if (!Intrinsics.e(rating.getCount_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, rating.getCount_description());
        }
        if (!Intrinsics.e(rating.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, rating.getIcon());
        }
        if (!Intrinsics.e(rating.getStyle(), Rating.RatingStyle.RATING_STYLE_INVALID.INSTANCE)) {
            Rating.RatingStyle.ADAPTER.encodeWithTag(protoWriter, 6, rating.getStyle());
        }
        protoWriter.writeBytes(rating.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Rating rating = (Rating) obj;
        int iE = rating.unknownFields().e();
        if (!Intrinsics.e(rating.getValue_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, rating.getValue_());
        }
        if (!Intrinsics.e(rating.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, rating.getDescription());
        }
        if (rating.getCount() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(rating.getCount()));
        }
        if (!Intrinsics.e(rating.getCount_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, rating.getCount_description());
        }
        if (!Intrinsics.e(rating.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, rating.getIcon());
        }
        return !Intrinsics.e(rating.getStyle(), Rating.RatingStyle.RATING_STYLE_INVALID.INSTANCE) ? Rating.RatingStyle.ADAPTER.encodedSizeWithTag(6, rating.getStyle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Rating.a((Rating) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Rating rating = (Rating) obj;
        reverseProtoWriter.writeBytes(rating.unknownFields());
        if (!Intrinsics.e(rating.getStyle(), Rating.RatingStyle.RATING_STYLE_INVALID.INSTANCE)) {
            Rating.RatingStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 6, rating.getStyle());
        }
        if (!Intrinsics.e(rating.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, rating.getIcon());
        }
        if (!Intrinsics.e(rating.getCount_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, rating.getCount_description());
        }
        if (rating.getCount() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(rating.getCount()));
        }
        if (!Intrinsics.e(rating.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, rating.getDescription());
        }
        if (Intrinsics.e(rating.getValue_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, rating.getValue_());
    }
}
