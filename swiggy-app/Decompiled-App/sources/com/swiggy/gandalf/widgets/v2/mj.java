package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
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
public final class mj extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RecentSearches(strDecode, strDecode2, iIntValue, iIntValue2, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 4) {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(AnyMessage.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RecentSearches recentSearches = (RecentSearches) obj;
        if (!Intrinsics.e(recentSearches.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, recentSearches.getId());
        }
        if (!Intrinsics.e(recentSearches.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, recentSearches.getTitle());
        }
        if (recentSearches.getMin_items_to_display() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(recentSearches.getMin_items_to_display()));
        }
        if (recentSearches.getMax_items_to_display() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(recentSearches.getMax_items_to_display()));
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, recentSearches.getInfo());
        protoWriter.writeBytes(recentSearches.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RecentSearches recentSearches = (RecentSearches) obj;
        int iE = recentSearches.unknownFields().e();
        if (!Intrinsics.e(recentSearches.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, recentSearches.getId());
        }
        if (!Intrinsics.e(recentSearches.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, recentSearches.getTitle());
        }
        if (recentSearches.getMin_items_to_display() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(recentSearches.getMin_items_to_display()));
        }
        if (recentSearches.getMax_items_to_display() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(recentSearches.getMax_items_to_display()));
        }
        return AnyMessage.ADAPTER.asRepeated().encodedSizeWithTag(5, recentSearches.getInfo()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RecentSearches recentSearches = (RecentSearches) obj;
        return RecentSearches.a(recentSearches, Internal.m256redactElements(recentSearches.getInfo(), AnyMessage.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RecentSearches recentSearches = (RecentSearches) obj;
        reverseProtoWriter.writeBytes(recentSearches.unknownFields());
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, recentSearches.getInfo());
        if (recentSearches.getMax_items_to_display() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(recentSearches.getMax_items_to_display()));
        }
        if (recentSearches.getMin_items_to_display() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(recentSearches.getMin_items_to_display()));
        }
        if (!Intrinsics.e(recentSearches.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, recentSearches.getTitle());
        }
        if (Intrinsics.e(recentSearches.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, recentSearches.getId());
    }
}
