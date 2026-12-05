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
public final class s3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CollectionMastheadType.COLLECTION_MASTHEAD_TYPE_INVALID collection_masthead_type_invalid = CollectionMastheadType.COLLECTION_MASTHEAD_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        Cta ctaDecode = null;
        NavBarConfig navBarConfigDecode = null;
        CollectionMastheadType collectionMastheadTypeDecode = collection_masthead_type_invalid;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CollectionMasthead(strDecode6, strDecode, strDecode2, strDecode3, strDecode4, ctaDecode, collectionMastheadTypeDecode, strDecode5, navBarConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 6:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    continue;
                case 7:
                    try {
                        collectionMastheadTypeDecode = CollectionMastheadType.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        strDecode6 = strDecode6;
                        collectionMastheadTypeDecode = collectionMastheadTypeDecode;
                    }
                    break;
                case 8:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 9:
                    navBarConfigDecode = NavBarConfig.ADAPTER.decode(protoReader);
                    continue;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode6 = strDecode6;
            collectionMastheadTypeDecode = collectionMastheadTypeDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CollectionMasthead collectionMasthead = (CollectionMasthead) obj;
        if (!Intrinsics.e(collectionMasthead.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, collectionMasthead.getCollection_id());
        }
        if (!Intrinsics.e(collectionMasthead.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, collectionMasthead.getTitle());
        }
        if (!Intrinsics.e(collectionMasthead.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, collectionMasthead.getDescription());
        }
        if (!Intrinsics.e(collectionMasthead.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, collectionMasthead.getImage_id());
        }
        if (!Intrinsics.e(collectionMasthead.getAspect_ratio(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, collectionMasthead.getAspect_ratio());
        }
        if (collectionMasthead.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 6, collectionMasthead.getCta());
        }
        if (!Intrinsics.e(collectionMasthead.getType(), CollectionMastheadType.COLLECTION_MASTHEAD_TYPE_INVALID.INSTANCE)) {
            CollectionMastheadType.ADAPTER.encodeWithTag(protoWriter, 7, collectionMasthead.getType());
        }
        if (!Intrinsics.e(collectionMasthead.getCount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, collectionMasthead.getCount());
        }
        if (collectionMasthead.getNav_bar_config() != null) {
            NavBarConfig.ADAPTER.encodeWithTag(protoWriter, 9, collectionMasthead.getNav_bar_config());
        }
        protoWriter.writeBytes(collectionMasthead.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CollectionMasthead collectionMasthead = (CollectionMasthead) obj;
        int iE = collectionMasthead.unknownFields().e();
        if (!Intrinsics.e(collectionMasthead.getCollection_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, collectionMasthead.getCollection_id());
        }
        if (!Intrinsics.e(collectionMasthead.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, collectionMasthead.getTitle());
        }
        if (!Intrinsics.e(collectionMasthead.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, collectionMasthead.getDescription());
        }
        if (!Intrinsics.e(collectionMasthead.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, collectionMasthead.getImage_id());
        }
        if (!Intrinsics.e(collectionMasthead.getAspect_ratio(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, collectionMasthead.getAspect_ratio());
        }
        if (collectionMasthead.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(6, collectionMasthead.getCta());
        }
        if (!Intrinsics.e(collectionMasthead.getType(), CollectionMastheadType.COLLECTION_MASTHEAD_TYPE_INVALID.INSTANCE)) {
            iE += CollectionMastheadType.ADAPTER.encodedSizeWithTag(7, collectionMasthead.getType());
        }
        if (!Intrinsics.e(collectionMasthead.getCount(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, collectionMasthead.getCount());
        }
        return collectionMasthead.getNav_bar_config() != null ? NavBarConfig.ADAPTER.encodedSizeWithTag(9, collectionMasthead.getNav_bar_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CollectionMasthead collectionMasthead = (CollectionMasthead) obj;
        Cta cta = collectionMasthead.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        NavBarConfig nav_bar_config = collectionMasthead.getNav_bar_config();
        return CollectionMasthead.a(collectionMasthead, ctaRedact, nav_bar_config != null ? NavBarConfig.ADAPTER.redact(nav_bar_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CollectionMasthead collectionMasthead = (CollectionMasthead) obj;
        reverseProtoWriter.writeBytes(collectionMasthead.unknownFields());
        if (collectionMasthead.getNav_bar_config() != null) {
            NavBarConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 9, collectionMasthead.getNav_bar_config());
        }
        if (!Intrinsics.e(collectionMasthead.getCount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, collectionMasthead.getCount());
        }
        if (!Intrinsics.e(collectionMasthead.getType(), CollectionMastheadType.COLLECTION_MASTHEAD_TYPE_INVALID.INSTANCE)) {
            CollectionMastheadType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, collectionMasthead.getType());
        }
        if (collectionMasthead.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 6, collectionMasthead.getCta());
        }
        if (!Intrinsics.e(collectionMasthead.getAspect_ratio(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, collectionMasthead.getAspect_ratio());
        }
        if (!Intrinsics.e(collectionMasthead.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, collectionMasthead.getImage_id());
        }
        if (!Intrinsics.e(collectionMasthead.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, collectionMasthead.getDescription());
        }
        if (!Intrinsics.e(collectionMasthead.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, collectionMasthead.getTitle());
        }
        if (Intrinsics.e(collectionMasthead.getCollection_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, collectionMasthead.getCollection_id());
    }
}
