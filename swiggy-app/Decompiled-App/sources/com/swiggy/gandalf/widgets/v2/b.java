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
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CtaBehaviour.CTA_BEHAVIOUR_INVALID cta_behaviour_invalid = CtaBehaviour.CTA_BEHAVIOUR_INVALID.INSTANCE;
        ActionType.ACTION_TYPE_INVALID action_type_invalid = ActionType.ACTION_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        Cta ctaDecode = null;
        ContainerStyle containerStyleDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        ActionType actionTypeDecode = action_type_invalid;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        CtaBehaviour ctaBehaviourDecode = cta_behaviour_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Action(strDecode4, ctaDecode, ctaBehaviourDecode, strDecode5, strDecode, strDecode2, iIntValue, iIntValue2, iIntValue3, actionTypeDecode, strDecode3, containerStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    actionTypeDecode = actionTypeDecode;
                    strDecode4 = strDecode4;
                    try {
                        strDecode4 = strDecode4;
                        ctaBehaviourDecode = CtaBehaviour.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        strDecode4 = strDecode4;
                        strDecode5 = strDecode5;
                    }
                    actionTypeDecode = actionTypeDecode;
                    break;
                case 4:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 8:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 9:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 10:
                    try {
                        actionTypeDecode = ActionType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        strDecode4 = strDecode4;
                        strDecode5 = strDecode5;
                        actionTypeDecode = actionTypeDecode;
                    }
                    break;
                case 11:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 12:
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode4 = strDecode4;
                    strDecode5 = strDecode5;
                    actionTypeDecode = actionTypeDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Action action = (Action) obj;
        if (!Intrinsics.e(action.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, action.getText());
        }
        if (action.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, action.getCta());
        }
        if (!Intrinsics.e(action.getBehaviour(), CtaBehaviour.CTA_BEHAVIOUR_INVALID.INSTANCE)) {
            CtaBehaviour.ADAPTER.encodeWithTag(protoWriter, 3, action.getBehaviour());
        }
        if (!Intrinsics.e(action.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, action.getSub_text());
        }
        if (!Intrinsics.e(action.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, action.getTitle());
        }
        if (!Intrinsics.e(action.getCloudinary_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, action.getCloudinary_image_id());
        }
        if (action.getScroll_threshold() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(action.getScroll_threshold()));
        }
        if (action.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(action.getHeight()));
        }
        if (action.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 9, Integer.valueOf(action.getWidth()));
        }
        if (!Intrinsics.e(action.getType(), ActionType.ACTION_TYPE_INVALID.INSTANCE)) {
            ActionType.ADAPTER.encodeWithTag(protoWriter, 10, action.getType());
        }
        if (!Intrinsics.e(action.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, action.getWidget_id());
        }
        if (action.getStyle() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 12, action.getStyle());
        }
        protoWriter.writeBytes(action.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Action action = (Action) obj;
        int iE = action.unknownFields().e();
        if (!Intrinsics.e(action.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, action.getText());
        }
        if (action.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(2, action.getCta());
        }
        if (!Intrinsics.e(action.getBehaviour(), CtaBehaviour.CTA_BEHAVIOUR_INVALID.INSTANCE)) {
            iE += CtaBehaviour.ADAPTER.encodedSizeWithTag(3, action.getBehaviour());
        }
        if (!Intrinsics.e(action.getSub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, action.getSub_text());
        }
        if (!Intrinsics.e(action.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, action.getTitle());
        }
        if (!Intrinsics.e(action.getCloudinary_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, action.getCloudinary_image_id());
        }
        if (action.getScroll_threshold() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(action.getScroll_threshold()));
        }
        if (action.getHeight() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(action.getHeight()));
        }
        if (action.getWidth() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(9, Integer.valueOf(action.getWidth()));
        }
        if (!Intrinsics.e(action.getType(), ActionType.ACTION_TYPE_INVALID.INSTANCE)) {
            iE += ActionType.ADAPTER.encodedSizeWithTag(10, action.getType());
        }
        if (!Intrinsics.e(action.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, action.getWidget_id());
        }
        return action.getStyle() != null ? ContainerStyle.ADAPTER.encodedSizeWithTag(12, action.getStyle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Action action = (Action) obj;
        Cta cta = action.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        ContainerStyle style = action.getStyle();
        return Action.a(action, ctaRedact, style != null ? ContainerStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Action action = (Action) obj;
        reverseProtoWriter.writeBytes(action.unknownFields());
        if (action.getStyle() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 12, action.getStyle());
        }
        if (!Intrinsics.e(action.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, action.getWidget_id());
        }
        if (!Intrinsics.e(action.getType(), ActionType.ACTION_TYPE_INVALID.INSTANCE)) {
            ActionType.ADAPTER.encodeWithTag(reverseProtoWriter, 10, action.getType());
        }
        if (action.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 9, Integer.valueOf(action.getWidth()));
        }
        if (action.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(action.getHeight()));
        }
        if (action.getScroll_threshold() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(action.getScroll_threshold()));
        }
        if (!Intrinsics.e(action.getCloudinary_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, action.getCloudinary_image_id());
        }
        if (!Intrinsics.e(action.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, action.getTitle());
        }
        if (!Intrinsics.e(action.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, action.getSub_text());
        }
        if (!Intrinsics.e(action.getBehaviour(), CtaBehaviour.CTA_BEHAVIOUR_INVALID.INSTANCE)) {
            CtaBehaviour.ADAPTER.encodeWithTag(reverseProtoWriter, 3, action.getBehaviour());
        }
        if (action.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, action.getCta());
        }
        if (Intrinsics.e(action.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, action.getText());
    }
}
