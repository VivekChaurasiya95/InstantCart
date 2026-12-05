package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class nj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RecentSearchesItem(strDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RecentSearchesItem recentSearchesItem = (RecentSearchesItem) obj;
        if (!Intrinsics.e(recentSearchesItem.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, recentSearchesItem.getText());
        }
        if (recentSearchesItem.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, recentSearchesItem.getCta());
        }
        protoWriter.writeBytes(recentSearchesItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RecentSearchesItem recentSearchesItem = (RecentSearchesItem) obj;
        int iE = recentSearchesItem.unknownFields().e();
        if (!Intrinsics.e(recentSearchesItem.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, recentSearchesItem.getText());
        }
        return recentSearchesItem.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(2, recentSearchesItem.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RecentSearchesItem recentSearchesItem = (RecentSearchesItem) obj;
        Cta cta = recentSearchesItem.getCta();
        return RecentSearchesItem.a(recentSearchesItem, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RecentSearchesItem recentSearchesItem = (RecentSearchesItem) obj;
        reverseProtoWriter.writeBytes(recentSearchesItem.unknownFields());
        if (recentSearchesItem.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, recentSearchesItem.getCta());
        }
        if (Intrinsics.e(recentSearchesItem.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, recentSearchesItem.getText());
    }
}
