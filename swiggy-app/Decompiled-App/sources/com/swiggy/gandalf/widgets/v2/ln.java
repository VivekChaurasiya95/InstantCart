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
public final class ln extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        SuperButtonType superButtonTypeDecode = SuperButtonType.SUPER_BUTTON_TYPE_INVALID.INSTANCE;
        SuperButtonState.SUPER_BUTTON_STATE_INVALID super_button_state_invalid = SuperButtonState.SUPER_BUTTON_STATE_INVALID.INSTANCE;
        SuperButtonLoaderType.SUPER_BUTTON_LOADER_TYPE_INVALID super_button_loader_type_invalid = SuperButtonLoaderType.SUPER_BUTTON_LOADER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Analytics analyticsDecode = null;
        String strDecode = "";
        SuperButtonLoaderType superButtonLoaderTypeDecode = super_button_loader_type_invalid;
        Cta ctaDecode = null;
        SuperButtonState superButtonStateDecode = super_button_state_invalid;
        while (true) {
            SuperButtonType superButtonType = superButtonTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new SuperButton(ctaDecode, superButtonType, superButtonStateDecode, superButtonLoaderTypeDecode, analyticsDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        ctaDecode = Cta.ADAPTER.decode(protoReader);
                        break;
                    case 2:
                        try {
                            superButtonTypeDecode = SuperButtonType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 3:
                        try {
                            superButtonStateDecode = SuperButtonState.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        }
                        break;
                    case 4:
                        try {
                            superButtonLoaderTypeDecode = SuperButtonLoaderType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        }
                        break;
                    case 5:
                        analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SuperButton superButton = (SuperButton) obj;
        if (superButton.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, superButton.getCta());
        }
        if (!Intrinsics.e(superButton.getSuper_button_type(), SuperButtonType.SUPER_BUTTON_TYPE_INVALID.INSTANCE)) {
            SuperButtonType.ADAPTER.encodeWithTag(protoWriter, 2, superButton.getSuper_button_type());
        }
        if (!Intrinsics.e(superButton.getState(), SuperButtonState.SUPER_BUTTON_STATE_INVALID.INSTANCE)) {
            SuperButtonState.ADAPTER.encodeWithTag(protoWriter, 3, superButton.getState());
        }
        if (!Intrinsics.e(superButton.getLoader_type(), SuperButtonLoaderType.SUPER_BUTTON_LOADER_TYPE_INVALID.INSTANCE)) {
            SuperButtonLoaderType.ADAPTER.encodeWithTag(protoWriter, 4, superButton.getLoader_type());
        }
        if (superButton.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, superButton.getAnalytics());
        }
        if (!Intrinsics.e(superButton.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, superButton.getIcon_id());
        }
        protoWriter.writeBytes(superButton.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SuperButton superButton = (SuperButton) obj;
        int iE = superButton.unknownFields().e();
        if (superButton.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(1, superButton.getCta());
        }
        if (!Intrinsics.e(superButton.getSuper_button_type(), SuperButtonType.SUPER_BUTTON_TYPE_INVALID.INSTANCE)) {
            iE += SuperButtonType.ADAPTER.encodedSizeWithTag(2, superButton.getSuper_button_type());
        }
        if (!Intrinsics.e(superButton.getState(), SuperButtonState.SUPER_BUTTON_STATE_INVALID.INSTANCE)) {
            iE += SuperButtonState.ADAPTER.encodedSizeWithTag(3, superButton.getState());
        }
        if (!Intrinsics.e(superButton.getLoader_type(), SuperButtonLoaderType.SUPER_BUTTON_LOADER_TYPE_INVALID.INSTANCE)) {
            iE += SuperButtonLoaderType.ADAPTER.encodedSizeWithTag(4, superButton.getLoader_type());
        }
        if (superButton.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(5, superButton.getAnalytics());
        }
        return !Intrinsics.e(superButton.getIcon_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, superButton.getIcon_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SuperButton superButton = (SuperButton) obj;
        Cta cta = superButton.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = superButton.getAnalytics();
        return SuperButton.a(superButton, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SuperButton superButton = (SuperButton) obj;
        reverseProtoWriter.writeBytes(superButton.unknownFields());
        if (!Intrinsics.e(superButton.getIcon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, superButton.getIcon_id());
        }
        if (superButton.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, superButton.getAnalytics());
        }
        if (!Intrinsics.e(superButton.getLoader_type(), SuperButtonLoaderType.SUPER_BUTTON_LOADER_TYPE_INVALID.INSTANCE)) {
            SuperButtonLoaderType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, superButton.getLoader_type());
        }
        if (!Intrinsics.e(superButton.getState(), SuperButtonState.SUPER_BUTTON_STATE_INVALID.INSTANCE)) {
            SuperButtonState.ADAPTER.encodeWithTag(reverseProtoWriter, 3, superButton.getState());
        }
        if (!Intrinsics.e(superButton.getSuper_button_type(), SuperButtonType.SUPER_BUTTON_TYPE_INVALID.INSTANCE)) {
            SuperButtonType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, superButton.getSuper_button_type());
        }
        if (superButton.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, superButton.getCta());
        }
    }
}
