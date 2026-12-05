package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Dimension;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Dimension dimensionDecode = null;
        long jLongValue = 0;
        Dimension dimensionDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCollectionCard.ItemPlaceholder(strDecode, jLongValue, dimensionDecode, dimensionDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 3) {
                dimensionDecode = Dimension.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dimensionDecode2 = Dimension.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCollectionCard.ItemPlaceholder itemPlaceholder = (ItemCollectionCard.ItemPlaceholder) obj;
        if (!Intrinsics.e(itemPlaceholder.getAsset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, itemPlaceholder.getAsset_id());
        }
        if (itemPlaceholder.getCount() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(itemPlaceholder.getCount()));
        }
        if (itemPlaceholder.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 3, itemPlaceholder.getWidth());
        }
        if (itemPlaceholder.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 4, itemPlaceholder.getHeight());
        }
        protoWriter.writeBytes(itemPlaceholder.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCollectionCard.ItemPlaceholder itemPlaceholder = (ItemCollectionCard.ItemPlaceholder) obj;
        int iE = itemPlaceholder.unknownFields().e();
        if (!Intrinsics.e(itemPlaceholder.getAsset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, itemPlaceholder.getAsset_id());
        }
        if (itemPlaceholder.getCount() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(itemPlaceholder.getCount()));
        }
        if (itemPlaceholder.getWidth() != null) {
            iE += Dimension.ADAPTER.encodedSizeWithTag(3, itemPlaceholder.getWidth());
        }
        return itemPlaceholder.getHeight() != null ? Dimension.ADAPTER.encodedSizeWithTag(4, itemPlaceholder.getHeight()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCollectionCard.ItemPlaceholder itemPlaceholder = (ItemCollectionCard.ItemPlaceholder) obj;
        Dimension width = itemPlaceholder.getWidth();
        Dimension dimensionRedact = width != null ? Dimension.ADAPTER.redact(width) : null;
        Dimension height = itemPlaceholder.getHeight();
        return ItemCollectionCard.ItemPlaceholder.a(itemPlaceholder, dimensionRedact, height != null ? Dimension.ADAPTER.redact(height) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCollectionCard.ItemPlaceholder itemPlaceholder = (ItemCollectionCard.ItemPlaceholder) obj;
        reverseProtoWriter.writeBytes(itemPlaceholder.unknownFields());
        if (itemPlaceholder.getHeight() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 4, itemPlaceholder.getHeight());
        }
        if (itemPlaceholder.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 3, itemPlaceholder.getWidth());
        }
        if (itemPlaceholder.getCount() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(itemPlaceholder.getCount()));
        }
        if (Intrinsics.e(itemPlaceholder.getAsset_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, itemPlaceholder.getAsset_id());
    }
}
