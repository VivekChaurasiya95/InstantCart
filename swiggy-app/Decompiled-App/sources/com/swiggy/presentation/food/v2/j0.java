package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Bytes.FavouriteEntity(zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Bytes.FavouriteEntity favouriteEntity = (Bytes.FavouriteEntity) obj;
        if (favouriteEntity.getIs_favourite()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(favouriteEntity.getIs_favourite()));
        }
        protoWriter.writeBytes(favouriteEntity.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Bytes.FavouriteEntity favouriteEntity = (Bytes.FavouriteEntity) obj;
        int iE = favouriteEntity.unknownFields().e();
        return favouriteEntity.getIs_favourite() ? ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(favouriteEntity.getIs_favourite())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Bytes.FavouriteEntity.a((Bytes.FavouriteEntity) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Bytes.FavouriteEntity favouriteEntity = (Bytes.FavouriteEntity) obj;
        reverseProtoWriter.writeBytes(favouriteEntity.unknownFields());
        if (favouriteEntity.getIs_favourite()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(favouriteEntity.getIs_favourite()));
        }
    }
}
