package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class fc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        Cta ctaDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemBanner.Item(strDecode, strDecode4, strDecode2, strDecode3, ctaDecode, accessibilityDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemBanner.Item item = (ItemBanner.Item) obj;
        if (!Intrinsics.e(item.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, item.getBanner_id());
        }
        if (!Intrinsics.e(item.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, item.getId());
        }
        if (!Intrinsics.e(item.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, item.getImage_id());
        }
        if (!Intrinsics.e(item.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, item.getText());
        }
        if (item.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, item.getAction());
        }
        if (item.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 6, item.getAccessibility());
        }
        protoWriter.writeBytes(item.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemBanner.Item item = (ItemBanner.Item) obj;
        int iE = item.unknownFields().e();
        if (!Intrinsics.e(item.getBanner_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, item.getBanner_id());
        }
        if (!Intrinsics.e(item.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, item.getId());
        }
        if (!Intrinsics.e(item.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, item.getImage_id());
        }
        if (!Intrinsics.e(item.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, item.getText());
        }
        if (item.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, item.getAction());
        }
        return item.getAccessibility() != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(6, item.getAccessibility()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemBanner.Item item = (ItemBanner.Item) obj;
        Cta action = item.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        ImageInfoLayoutCard.Accessibility accessibility = item.getAccessibility();
        return ItemBanner.Item.a(item, ctaRedact, accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemBanner.Item item = (ItemBanner.Item) obj;
        reverseProtoWriter.writeBytes(item.unknownFields());
        if (item.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 6, item.getAccessibility());
        }
        if (item.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, item.getAction());
        }
        if (!Intrinsics.e(item.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, item.getText());
        }
        if (!Intrinsics.e(item.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, item.getImage_id());
        }
        if (!Intrinsics.e(item.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, item.getId());
        }
        if (Intrinsics.e(item.getBanner_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, item.getBanner_id());
    }
}
