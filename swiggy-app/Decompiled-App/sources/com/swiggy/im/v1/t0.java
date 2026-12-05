package com.swiggy.im.v1;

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
public final class t0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GiftCardTheme(strDecode, strDecode2, strDecode3, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                arrayList.add(ThemeMessage.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GiftCardTheme giftCardTheme = (GiftCardTheme) obj;
        if (!Intrinsics.e(giftCardTheme.getTheme_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, giftCardTheme.getTheme_id());
        }
        if (!Intrinsics.e(giftCardTheme.getThumbnail_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, giftCardTheme.getThumbnail_url());
        }
        if (!Intrinsics.e(giftCardTheme.getCreative_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, giftCardTheme.getCreative_url());
        }
        ThemeMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, giftCardTheme.getMessages());
        protoWriter.writeBytes(giftCardTheme.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GiftCardTheme giftCardTheme = (GiftCardTheme) obj;
        int iE = giftCardTheme.unknownFields().e();
        if (!Intrinsics.e(giftCardTheme.getTheme_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, giftCardTheme.getTheme_id());
        }
        if (!Intrinsics.e(giftCardTheme.getThumbnail_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, giftCardTheme.getThumbnail_url());
        }
        if (!Intrinsics.e(giftCardTheme.getCreative_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, giftCardTheme.getCreative_url());
        }
        return ThemeMessage.ADAPTER.asRepeated().encodedSizeWithTag(4, giftCardTheme.getMessages()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GiftCardTheme giftCardTheme = (GiftCardTheme) obj;
        return GiftCardTheme.a(giftCardTheme, Internal.m256redactElements(giftCardTheme.getMessages(), ThemeMessage.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GiftCardTheme giftCardTheme = (GiftCardTheme) obj;
        reverseProtoWriter.writeBytes(giftCardTheme.unknownFields());
        ThemeMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, giftCardTheme.getMessages());
        if (!Intrinsics.e(giftCardTheme.getCreative_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, giftCardTheme.getCreative_url());
        }
        if (!Intrinsics.e(giftCardTheme.getThumbnail_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, giftCardTheme.getThumbnail_url());
        }
        if (Intrinsics.e(giftCardTheme.getTheme_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, giftCardTheme.getTheme_id());
    }
}
