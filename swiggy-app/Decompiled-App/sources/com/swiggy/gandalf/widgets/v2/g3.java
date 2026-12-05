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
public final class g3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CreativeType.CREATIVE_TYPE_INVALID creative_type_invalid = CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        float fFloatValue = 0.0f;
        long jLongValue = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        FrequencyCappingInfo frequencyCappingInfoDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        CreativeType creativeTypeDecode = creative_type_invalid;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CartCroutonWidget(ctaDecode, strDecode, creativeTypeDecode, fFloatValue, jLongValue, frequencyCappingInfoDecode, strDecode2, zBooleanValue, zBooleanValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    try {
                        creativeTypeDecode = CreativeType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 4:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 5:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 6:
                    frequencyCappingInfoDecode = FrequencyCappingInfo.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 9:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CartCroutonWidget cartCroutonWidget = (CartCroutonWidget) obj;
        if (cartCroutonWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, cartCroutonWidget.getAction());
        }
        if (!Intrinsics.e(cartCroutonWidget.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, cartCroutonWidget.getCreative_id());
        }
        if (!Intrinsics.e(cartCroutonWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 3, cartCroutonWidget.getCreative_type());
        }
        if (!Float.valueOf(cartCroutonWidget.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, Float.valueOf(cartCroutonWidget.getAspect_ratio()));
        }
        if (cartCroutonWidget.getAuto_close_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 5, Long.valueOf(cartCroutonWidget.getAuto_close_time()));
        }
        if (cartCroutonWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(protoWriter, 6, cartCroutonWidget.getFrequency_capping_info());
        }
        if (!Intrinsics.e(cartCroutonWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, cartCroutonWidget.getWidget_id());
        }
        if (cartCroutonWidget.getIs_menu_redirection_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(cartCroutonWidget.getIs_menu_redirection_disabled()));
        }
        if (cartCroutonWidget.getShow_pmm_on_mro_crouton()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(cartCroutonWidget.getShow_pmm_on_mro_crouton()));
        }
        protoWriter.writeBytes(cartCroutonWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CartCroutonWidget cartCroutonWidget = (CartCroutonWidget) obj;
        int iE = cartCroutonWidget.unknownFields().e();
        if (cartCroutonWidget.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(1, cartCroutonWidget.getAction());
        }
        if (!Intrinsics.e(cartCroutonWidget.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, cartCroutonWidget.getCreative_id());
        }
        if (!Intrinsics.e(cartCroutonWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += CreativeType.ADAPTER.encodedSizeWithTag(3, cartCroutonWidget.getCreative_type());
        }
        if (!Float.valueOf(cartCroutonWidget.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(4, Float.valueOf(cartCroutonWidget.getAspect_ratio()));
        }
        if (cartCroutonWidget.getAuto_close_time() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(5, Long.valueOf(cartCroutonWidget.getAuto_close_time()));
        }
        if (cartCroutonWidget.getFrequency_capping_info() != null) {
            iE += FrequencyCappingInfo.ADAPTER.encodedSizeWithTag(6, cartCroutonWidget.getFrequency_capping_info());
        }
        if (!Intrinsics.e(cartCroutonWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, cartCroutonWidget.getWidget_id());
        }
        if (cartCroutonWidget.getIs_menu_redirection_disabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(cartCroutonWidget.getIs_menu_redirection_disabled()));
        }
        return cartCroutonWidget.getShow_pmm_on_mro_crouton() ? ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(cartCroutonWidget.getShow_pmm_on_mro_crouton())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CartCroutonWidget cartCroutonWidget = (CartCroutonWidget) obj;
        Cta action = cartCroutonWidget.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        FrequencyCappingInfo frequency_capping_info = cartCroutonWidget.getFrequency_capping_info();
        return CartCroutonWidget.a(cartCroutonWidget, ctaRedact, frequency_capping_info != null ? FrequencyCappingInfo.ADAPTER.redact(frequency_capping_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CartCroutonWidget cartCroutonWidget = (CartCroutonWidget) obj;
        reverseProtoWriter.writeBytes(cartCroutonWidget.unknownFields());
        if (cartCroutonWidget.getShow_pmm_on_mro_crouton()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 9, Boolean.valueOf(cartCroutonWidget.getShow_pmm_on_mro_crouton()));
        }
        if (cartCroutonWidget.getIs_menu_redirection_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(cartCroutonWidget.getIs_menu_redirection_disabled()));
        }
        if (!Intrinsics.e(cartCroutonWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, cartCroutonWidget.getWidget_id());
        }
        if (cartCroutonWidget.getFrequency_capping_info() != null) {
            FrequencyCappingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, cartCroutonWidget.getFrequency_capping_info());
        }
        if (cartCroutonWidget.getAuto_close_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 5, Long.valueOf(cartCroutonWidget.getAuto_close_time()));
        }
        if (!Float.valueOf(cartCroutonWidget.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 4, Float.valueOf(cartCroutonWidget.getAspect_ratio()));
        }
        if (!Intrinsics.e(cartCroutonWidget.getCreative_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, cartCroutonWidget.getCreative_type());
        }
        if (!Intrinsics.e(cartCroutonWidget.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, cartCroutonWidget.getCreative_id());
        }
        if (cartCroutonWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, cartCroutonWidget.getAction());
        }
    }
}
