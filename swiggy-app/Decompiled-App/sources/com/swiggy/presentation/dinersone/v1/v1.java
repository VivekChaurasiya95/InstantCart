package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.AutoHide;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Position;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Position.POSITION_INVALID position_invalid = Position.POSITION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Analytics analyticsDecode = null;
        Cta ctaDecode = null;
        Nudge.NudgeFrequency nudgeFrequencyDecode = null;
        AutoHide autoHideDecode = null;
        Cta ctaDecode2 = null;
        String strDecode = "";
        Position positionDecode = position_invalid;
        Content contentDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Nudge(contentDecode, positionDecode, analyticsDecode, ctaDecode, strDecode, nudgeFrequencyDecode, autoHideDecode, ctaDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    contentDecode = Content.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    try {
                        positionDecode = Position.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 3:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    nudgeFrequencyDecode = Nudge.NudgeFrequency.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    autoHideDecode = AutoHide.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Nudge nudge = (Nudge) obj;
        if (nudge.getContent() != null) {
            Content.ADAPTER.encodeWithTag(protoWriter, 1, nudge.getContent());
        }
        if (!Intrinsics.e(nudge.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(protoWriter, 2, nudge.getPosition());
        }
        if (nudge.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, nudge.getAnalytics());
        }
        if (nudge.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, nudge.getCta());
        }
        if (!Intrinsics.e(nudge.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, nudge.getId());
        }
        if (nudge.getFrequency_capping() != null) {
            Nudge.NudgeFrequency.ADAPTER.encodeWithTag(protoWriter, 6, nudge.getFrequency_capping());
        }
        if (nudge.getAuto_hide() != null) {
            AutoHide.ADAPTER.encodeWithTag(protoWriter, 7, nudge.getAuto_hide());
        }
        if (nudge.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 8, nudge.getSecondary_cta());
        }
        protoWriter.writeBytes(nudge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Nudge nudge = (Nudge) obj;
        int iE = nudge.unknownFields().e();
        if (nudge.getContent() != null) {
            iE += Content.ADAPTER.encodedSizeWithTag(1, nudge.getContent());
        }
        if (!Intrinsics.e(nudge.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            iE += Position.ADAPTER.encodedSizeWithTag(2, nudge.getPosition());
        }
        if (nudge.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(3, nudge.getAnalytics());
        }
        if (nudge.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(4, nudge.getCta());
        }
        if (!Intrinsics.e(nudge.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, nudge.getId());
        }
        if (nudge.getFrequency_capping() != null) {
            iE += Nudge.NudgeFrequency.ADAPTER.encodedSizeWithTag(6, nudge.getFrequency_capping());
        }
        if (nudge.getAuto_hide() != null) {
            iE += AutoHide.ADAPTER.encodedSizeWithTag(7, nudge.getAuto_hide());
        }
        return nudge.getSecondary_cta() != null ? Cta.ADAPTER.encodedSizeWithTag(8, nudge.getSecondary_cta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Nudge nudge = (Nudge) obj;
        Content content = nudge.getContent();
        Content contentRedact = content != null ? Content.ADAPTER.redact(content) : null;
        Analytics analytics = nudge.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Cta cta = nudge.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Nudge.NudgeFrequency frequency_capping = nudge.getFrequency_capping();
        Nudge.NudgeFrequency nudgeFrequencyRedact = frequency_capping != null ? Nudge.NudgeFrequency.ADAPTER.redact(frequency_capping) : null;
        AutoHide auto_hide = nudge.getAuto_hide();
        AutoHide autoHideRedact = auto_hide != null ? AutoHide.ADAPTER.redact(auto_hide) : null;
        Cta secondary_cta = nudge.getSecondary_cta();
        return Nudge.a(nudge, contentRedact, analyticsRedact, ctaRedact, nudgeFrequencyRedact, autoHideRedact, secondary_cta != null ? Cta.ADAPTER.redact(secondary_cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Nudge nudge = (Nudge) obj;
        reverseProtoWriter.writeBytes(nudge.unknownFields());
        if (nudge.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 8, nudge.getSecondary_cta());
        }
        if (nudge.getAuto_hide() != null) {
            AutoHide.ADAPTER.encodeWithTag(reverseProtoWriter, 7, nudge.getAuto_hide());
        }
        if (nudge.getFrequency_capping() != null) {
            Nudge.NudgeFrequency.ADAPTER.encodeWithTag(reverseProtoWriter, 6, nudge.getFrequency_capping());
        }
        if (!Intrinsics.e(nudge.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, nudge.getId());
        }
        if (nudge.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, nudge.getCta());
        }
        if (nudge.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, nudge.getAnalytics());
        }
        if (!Intrinsics.e(nudge.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(reverseProtoWriter, 2, nudge.getPosition());
        }
        if (nudge.getContent() != null) {
            Content.ADAPTER.encodeWithTag(reverseProtoWriter, 1, nudge.getContent());
        }
    }
}
