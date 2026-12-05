package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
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
public final class e8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Layout.AutoScrollConfig.AutoScrollType autoScrollTypeDecode = Layout.AutoScrollConfig.AutoScrollType.AUTO_SCROLL_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        while (true) {
            int i2 = iIntValue;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new FollowupNudges(autoScrollTypeDecode, i2, arrayList, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    try {
                        autoScrollTypeDecode = Layout.AutoScrollConfig.AutoScrollType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag != 2) {
                    if (iNextTag == 3) {
                        arrayList.add(Nudge.ADAPTER.decode(protoReader));
                    } else if (iNextTag != 4) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                    }
                }
            }
            iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FollowupNudges followupNudges = (FollowupNudges) obj;
        if (!Intrinsics.e(followupNudges.getAuto_scroll_type(), Layout.AutoScrollConfig.AutoScrollType.AUTO_SCROLL_TYPE_INVALID.INSTANCE)) {
            Layout.AutoScrollConfig.AutoScrollType.ADAPTER.encodeWithTag(protoWriter, 1, followupNudges.getAuto_scroll_type());
        }
        if (followupNudges.getRows() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(followupNudges.getRows()));
        }
        Nudge.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, followupNudges.getNudges());
        if (!Intrinsics.e(followupNudges.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, followupNudges.getId());
        }
        protoWriter.writeBytes(followupNudges.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FollowupNudges followupNudges = (FollowupNudges) obj;
        int iE = followupNudges.unknownFields().e();
        if (!Intrinsics.e(followupNudges.getAuto_scroll_type(), Layout.AutoScrollConfig.AutoScrollType.AUTO_SCROLL_TYPE_INVALID.INSTANCE)) {
            iE += Layout.AutoScrollConfig.AutoScrollType.ADAPTER.encodedSizeWithTag(1, followupNudges.getAuto_scroll_type());
        }
        if (followupNudges.getRows() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(followupNudges.getRows()));
        }
        int iEncodedSizeWithTag = Nudge.ADAPTER.asRepeated().encodedSizeWithTag(3, followupNudges.getNudges()) + iE;
        return !Intrinsics.e(followupNudges.getId(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, followupNudges.getId()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FollowupNudges followupNudges = (FollowupNudges) obj;
        return FollowupNudges.a(followupNudges, Internal.m256redactElements(followupNudges.getNudges(), Nudge.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FollowupNudges followupNudges = (FollowupNudges) obj;
        reverseProtoWriter.writeBytes(followupNudges.unknownFields());
        if (!Intrinsics.e(followupNudges.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, followupNudges.getId());
        }
        Nudge.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, followupNudges.getNudges());
        if (followupNudges.getRows() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(followupNudges.getRows()));
        }
        if (Intrinsics.e(followupNudges.getAuto_scroll_type(), Layout.AutoScrollConfig.AutoScrollType.AUTO_SCROLL_TYPE_INVALID.INSTANCE)) {
            return;
        }
        Layout.AutoScrollConfig.AutoScrollType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, followupNudges.getAuto_scroll_type());
    }
}
