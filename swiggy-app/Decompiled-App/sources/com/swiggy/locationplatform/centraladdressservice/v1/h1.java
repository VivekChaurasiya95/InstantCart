package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        AddressCategory addressCategoryDecode = AddressCategory.ADDRESS_CATEGORY_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UserIntent(addressCategoryDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    addressCategoryDecode = AddressCategory.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UserIntent userIntent = (UserIntent) obj;
        if (!Intrinsics.e(userIntent.getAddress_category(), AddressCategory.ADDRESS_CATEGORY_INVALID.INSTANCE)) {
            AddressCategory.ADAPTER.encodeWithTag(protoWriter, 1, userIntent.getAddress_category());
        }
        protoWriter.writeBytes(userIntent.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UserIntent userIntent = (UserIntent) obj;
        int iE = userIntent.unknownFields().e();
        return !Intrinsics.e(userIntent.getAddress_category(), AddressCategory.ADDRESS_CATEGORY_INVALID.INSTANCE) ? AddressCategory.ADAPTER.encodedSizeWithTag(1, userIntent.getAddress_category()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return UserIntent.a((UserIntent) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UserIntent userIntent = (UserIntent) obj;
        reverseProtoWriter.writeBytes(userIntent.unknownFields());
        if (Intrinsics.e(userIntent.getAddress_category(), AddressCategory.ADDRESS_CATEGORY_INVALID.INSTANCE)) {
            return;
        }
        AddressCategory.ADAPTER.encodeWithTag(reverseProtoWriter, 1, userIntent.getAddress_category());
    }
}
