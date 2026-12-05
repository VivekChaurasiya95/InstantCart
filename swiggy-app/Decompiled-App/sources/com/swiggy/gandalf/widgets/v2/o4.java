package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ContentBox contentBoxDecode = null;
        ContentBox contentBoxDecode2 = null;
        ContentBox contentBoxDecode3 = null;
        ContentBox contentBoxDecode4 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CountdownTimer.CountdownTimerStyle(contentBoxDecode, contentBoxDecode2, contentBoxDecode3, contentBoxDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                contentBoxDecode = ContentBox.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                contentBoxDecode2 = ContentBox.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                contentBoxDecode3 = ContentBox.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                contentBoxDecode4 = ContentBox.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CountdownTimer.CountdownTimerStyle countdownTimerStyle = (CountdownTimer.CountdownTimerStyle) obj;
        if (countdownTimerStyle.getDay() != null) {
            ContentBox.ADAPTER.encodeWithTag(protoWriter, 1, countdownTimerStyle.getDay());
        }
        if (countdownTimerStyle.getHour() != null) {
            ContentBox.ADAPTER.encodeWithTag(protoWriter, 2, countdownTimerStyle.getHour());
        }
        if (countdownTimerStyle.getMinute() != null) {
            ContentBox.ADAPTER.encodeWithTag(protoWriter, 3, countdownTimerStyle.getMinute());
        }
        if (countdownTimerStyle.getSecond() != null) {
            ContentBox.ADAPTER.encodeWithTag(protoWriter, 4, countdownTimerStyle.getSecond());
        }
        protoWriter.writeBytes(countdownTimerStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CountdownTimer.CountdownTimerStyle countdownTimerStyle = (CountdownTimer.CountdownTimerStyle) obj;
        int iE = countdownTimerStyle.unknownFields().e();
        if (countdownTimerStyle.getDay() != null) {
            iE += ContentBox.ADAPTER.encodedSizeWithTag(1, countdownTimerStyle.getDay());
        }
        if (countdownTimerStyle.getHour() != null) {
            iE += ContentBox.ADAPTER.encodedSizeWithTag(2, countdownTimerStyle.getHour());
        }
        if (countdownTimerStyle.getMinute() != null) {
            iE += ContentBox.ADAPTER.encodedSizeWithTag(3, countdownTimerStyle.getMinute());
        }
        return countdownTimerStyle.getSecond() != null ? ContentBox.ADAPTER.encodedSizeWithTag(4, countdownTimerStyle.getSecond()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CountdownTimer.CountdownTimerStyle countdownTimerStyle = (CountdownTimer.CountdownTimerStyle) obj;
        ContentBox day = countdownTimerStyle.getDay();
        ContentBox contentBoxRedact = day != null ? ContentBox.ADAPTER.redact(day) : null;
        ContentBox hour = countdownTimerStyle.getHour();
        ContentBox contentBoxRedact2 = hour != null ? ContentBox.ADAPTER.redact(hour) : null;
        ContentBox minute = countdownTimerStyle.getMinute();
        ContentBox contentBoxRedact3 = minute != null ? ContentBox.ADAPTER.redact(minute) : null;
        ContentBox second = countdownTimerStyle.getSecond();
        return new CountdownTimer.CountdownTimerStyle(contentBoxRedact, contentBoxRedact2, contentBoxRedact3, second != null ? ContentBox.ADAPTER.redact(second) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CountdownTimer.CountdownTimerStyle countdownTimerStyle = (CountdownTimer.CountdownTimerStyle) obj;
        reverseProtoWriter.writeBytes(countdownTimerStyle.unknownFields());
        if (countdownTimerStyle.getSecond() != null) {
            ContentBox.ADAPTER.encodeWithTag(reverseProtoWriter, 4, countdownTimerStyle.getSecond());
        }
        if (countdownTimerStyle.getMinute() != null) {
            ContentBox.ADAPTER.encodeWithTag(reverseProtoWriter, 3, countdownTimerStyle.getMinute());
        }
        if (countdownTimerStyle.getHour() != null) {
            ContentBox.ADAPTER.encodeWithTag(reverseProtoWriter, 2, countdownTimerStyle.getHour());
        }
        if (countdownTimerStyle.getDay() != null) {
            ContentBox.ADAPTER.encodeWithTag(reverseProtoWriter, 1, countdownTimerStyle.getDay());
        }
    }
}
