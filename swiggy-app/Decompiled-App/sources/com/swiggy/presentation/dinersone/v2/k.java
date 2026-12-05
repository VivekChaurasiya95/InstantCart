package com.swiggy.presentation.dinersone.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        Boolean boolDecode = null;
        boolean zBooleanValue2 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UserSessionConfigState(zBooleanValue, zBooleanValue2, boolDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                boolDecode = ProtoAdapter.BOOL_VALUE.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UserSessionConfigState userSessionConfigState = (UserSessionConfigState) obj;
        if (userSessionConfigState.getExists()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(userSessionConfigState.getExists()));
        }
        if (userSessionConfigState.getConsent_value()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(userSessionConfigState.getConsent_value()));
        }
        if (userSessionConfigState.getConsent_value_v2() != null) {
            ProtoAdapter.BOOL_VALUE.encodeWithTag(protoWriter, 3, userSessionConfigState.getConsent_value_v2());
        }
        protoWriter.writeBytes(userSessionConfigState.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UserSessionConfigState userSessionConfigState = (UserSessionConfigState) obj;
        int iE = userSessionConfigState.unknownFields().e();
        if (userSessionConfigState.getExists()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(userSessionConfigState.getExists()));
        }
        if (userSessionConfigState.getConsent_value()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(userSessionConfigState.getConsent_value()));
        }
        return userSessionConfigState.getConsent_value_v2() != null ? ProtoAdapter.BOOL_VALUE.encodedSizeWithTag(3, userSessionConfigState.getConsent_value_v2()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        UserSessionConfigState userSessionConfigState = (UserSessionConfigState) obj;
        Boolean consent_value_v2 = userSessionConfigState.getConsent_value_v2();
        return UserSessionConfigState.a(userSessionConfigState, consent_value_v2 != null ? ProtoAdapter.BOOL_VALUE.redact(consent_value_v2) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UserSessionConfigState userSessionConfigState = (UserSessionConfigState) obj;
        reverseProtoWriter.writeBytes(userSessionConfigState.unknownFields());
        if (userSessionConfigState.getConsent_value_v2() != null) {
            ProtoAdapter.BOOL_VALUE.encodeWithTag(reverseProtoWriter, 3, userSessionConfigState.getConsent_value_v2());
        }
        if (userSessionConfigState.getConsent_value()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(userSessionConfigState.getConsent_value()));
        }
        if (userSessionConfigState.getExists()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(userSessionConfigState.getExists()));
        }
    }
}
