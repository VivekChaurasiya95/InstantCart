package com.swiggy.presentation.dinersone.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        int iIntValue = 0;
        int iIntValue2 = 0;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LegalDrinkingAgeConfig(zBooleanValue, iIntValue, strDecode, strDecode2, strDecode3, strDecode4, strDecode5, iIntValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 2:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LegalDrinkingAgeConfig legalDrinkingAgeConfig = (LegalDrinkingAgeConfig) obj;
        if (legalDrinkingAgeConfig.getIs_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(legalDrinkingAgeConfig.getIs_enabled()));
        }
        if (legalDrinkingAgeConfig.getLegal_drinking_age() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(legalDrinkingAgeConfig.getLegal_drinking_age()));
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getConsent_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, legalDrinkingAgeConfig.getConsent_text());
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getTitle_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, legalDrinkingAgeConfig.getTitle_text());
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getSubtitle_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, legalDrinkingAgeConfig.getSubtitle_text());
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getPrimary_button_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, legalDrinkingAgeConfig.getPrimary_button_text());
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getSecondary_button_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, legalDrinkingAgeConfig.getSecondary_button_text());
        }
        if (legalDrinkingAgeConfig.getWindow_time_in_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(legalDrinkingAgeConfig.getWindow_time_in_seconds()));
        }
        protoWriter.writeBytes(legalDrinkingAgeConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LegalDrinkingAgeConfig legalDrinkingAgeConfig = (LegalDrinkingAgeConfig) obj;
        int iE = legalDrinkingAgeConfig.unknownFields().e();
        if (legalDrinkingAgeConfig.getIs_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(legalDrinkingAgeConfig.getIs_enabled()));
        }
        if (legalDrinkingAgeConfig.getLegal_drinking_age() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(legalDrinkingAgeConfig.getLegal_drinking_age()));
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getConsent_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, legalDrinkingAgeConfig.getConsent_text());
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getTitle_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, legalDrinkingAgeConfig.getTitle_text());
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getSubtitle_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, legalDrinkingAgeConfig.getSubtitle_text());
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getPrimary_button_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, legalDrinkingAgeConfig.getPrimary_button_text());
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getSecondary_button_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, legalDrinkingAgeConfig.getSecondary_button_text());
        }
        return legalDrinkingAgeConfig.getWindow_time_in_seconds() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(legalDrinkingAgeConfig.getWindow_time_in_seconds())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return LegalDrinkingAgeConfig.a((LegalDrinkingAgeConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LegalDrinkingAgeConfig legalDrinkingAgeConfig = (LegalDrinkingAgeConfig) obj;
        reverseProtoWriter.writeBytes(legalDrinkingAgeConfig.unknownFields());
        if (legalDrinkingAgeConfig.getWindow_time_in_seconds() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(legalDrinkingAgeConfig.getWindow_time_in_seconds()));
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getSecondary_button_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, legalDrinkingAgeConfig.getSecondary_button_text());
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getPrimary_button_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, legalDrinkingAgeConfig.getPrimary_button_text());
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getSubtitle_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, legalDrinkingAgeConfig.getSubtitle_text());
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getTitle_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, legalDrinkingAgeConfig.getTitle_text());
        }
        if (!Intrinsics.e(legalDrinkingAgeConfig.getConsent_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, legalDrinkingAgeConfig.getConsent_text());
        }
        if (legalDrinkingAgeConfig.getLegal_drinking_age() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(legalDrinkingAgeConfig.getLegal_drinking_age()));
        }
        if (legalDrinkingAgeConfig.getIs_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(legalDrinkingAgeConfig.getIs_enabled()));
        }
    }
}
