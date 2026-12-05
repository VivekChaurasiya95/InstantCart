package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.WelcomeWidget;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        WelcomeWidget.Timer timerDecode = null;
        String strDecode = "";
        Deal.Badge.Icon iconDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Deal.Badge(textInfoDecode, strDecode, iconDecode, timerDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 2) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 5) {
                iconDecode = Deal.Badge.Icon.ADAPTER.decode(protoReader);
            } else if (iNextTag != 6) {
                protoReader.readUnknownField(iNextTag);
            } else {
                timerDecode = WelcomeWidget.Timer.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Deal.Badge badge = (Deal.Badge) obj;
        if (badge.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, badge.getText());
        }
        if (!Intrinsics.e(badge.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, badge.getBackground_color());
        }
        if (badge.getIcon() != null) {
            Deal.Badge.Icon.ADAPTER.encodeWithTag(protoWriter, 5, badge.getIcon());
        }
        if (badge.getTimer() != null) {
            WelcomeWidget.Timer.ADAPTER.encodeWithTag(protoWriter, 6, badge.getTimer());
        }
        protoWriter.writeBytes(badge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Deal.Badge badge = (Deal.Badge) obj;
        int iE = badge.unknownFields().e();
        if (badge.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, badge.getText());
        }
        if (!Intrinsics.e(badge.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, badge.getBackground_color());
        }
        if (badge.getIcon() != null) {
            iE += Deal.Badge.Icon.ADAPTER.encodedSizeWithTag(5, badge.getIcon());
        }
        return badge.getTimer() != null ? WelcomeWidget.Timer.ADAPTER.encodedSizeWithTag(6, badge.getTimer()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Deal.Badge badge = (Deal.Badge) obj;
        TextInfo text = badge.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        Deal.Badge.Icon icon = badge.getIcon();
        Deal.Badge.Icon iconRedact = icon != null ? Deal.Badge.Icon.ADAPTER.redact(icon) : null;
        WelcomeWidget.Timer timer = badge.getTimer();
        return Deal.Badge.a(badge, textInfoRedact, iconRedact, timer != null ? WelcomeWidget.Timer.ADAPTER.redact(timer) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Deal.Badge badge = (Deal.Badge) obj;
        reverseProtoWriter.writeBytes(badge.unknownFields());
        if (badge.getTimer() != null) {
            WelcomeWidget.Timer.ADAPTER.encodeWithTag(reverseProtoWriter, 6, badge.getTimer());
        }
        if (badge.getIcon() != null) {
            Deal.Badge.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 5, badge.getIcon());
        }
        if (!Intrinsics.e(badge.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, badge.getBackground_color());
        }
        if (badge.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, badge.getText());
        }
    }
}
