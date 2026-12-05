package com.swiggy.assure.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Badge.BadgeType badgeTypeDecode = Badge.BadgeType.BADGE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        Badge.Icon iconDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Badge(badgeTypeDecode, strDecode3, strDecode, strDecode2, iconDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    badgeTypeDecode = Badge.BadgeType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iconDecode = Badge.Icon.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Badge badge = (Badge) obj;
        if (!Intrinsics.e(badge.getType(), Badge.BadgeType.BADGE_TYPE_INVALID.INSTANCE)) {
            Badge.BadgeType.ADAPTER.encodeWithTag(protoWriter, 1, badge.getType());
        }
        if (!Intrinsics.e(badge.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, badge.getText());
        }
        if (!Intrinsics.e(badge.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, badge.getBackground_color());
        }
        if (!Intrinsics.e(badge.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, badge.getText_color());
        }
        if (badge.getIcon() != null) {
            Badge.Icon.ADAPTER.encodeWithTag(protoWriter, 5, badge.getIcon());
        }
        protoWriter.writeBytes(badge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Badge badge = (Badge) obj;
        int iE = badge.unknownFields().e();
        if (!Intrinsics.e(badge.getType(), Badge.BadgeType.BADGE_TYPE_INVALID.INSTANCE)) {
            iE += Badge.BadgeType.ADAPTER.encodedSizeWithTag(1, badge.getType());
        }
        if (!Intrinsics.e(badge.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, badge.getText());
        }
        if (!Intrinsics.e(badge.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, badge.getBackground_color());
        }
        if (!Intrinsics.e(badge.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, badge.getText_color());
        }
        return badge.getIcon() != null ? Badge.Icon.ADAPTER.encodedSizeWithTag(5, badge.getIcon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Badge badge = (Badge) obj;
        Badge.Icon icon = badge.getIcon();
        return Badge.a(badge, icon != null ? Badge.Icon.ADAPTER.redact(icon) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Badge badge = (Badge) obj;
        reverseProtoWriter.writeBytes(badge.unknownFields());
        if (badge.getIcon() != null) {
            Badge.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 5, badge.getIcon());
        }
        if (!Intrinsics.e(badge.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, badge.getText_color());
        }
        if (!Intrinsics.e(badge.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, badge.getBackground_color());
        }
        if (!Intrinsics.e(badge.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, badge.getText());
        }
        if (Intrinsics.e(badge.getType(), Badge.BadgeType.BADGE_TYPE_INVALID.INSTANCE)) {
            return;
        }
        Badge.BadgeType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, badge.getType());
    }
}
