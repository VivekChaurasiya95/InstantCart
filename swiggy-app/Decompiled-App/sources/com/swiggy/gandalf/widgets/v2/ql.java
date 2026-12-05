package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ql extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26833a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f26834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f26835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f26836e;

    public ql(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.SkeletonAPISuccessResponse", syntax, (Object) null, "swiggy/gandalf/widgets/v2/response.proto");
        this.f26833a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(22));
        this.b = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(23));
        this.f26834c = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(24));
        this.f26835d = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(25));
        this.f26836e = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(26));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        SkeletonAPISuccessResponse.UXVersion.UX_VERSION_INVALID ux_version_invalid = SkeletonAPISuccessResponse.UXVersion.UX_VERSION_INVALID.INSTANCE;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        String strDecode = "";
        SkeletonAPISuccessResponse.UXVersion uXVersionDecode = ux_version_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SkeletonAPISuccessResponse(strDecode, arrayList, uXVersionDecode, zBooleanValue, linkedHashMap, linkedHashMap2, zBooleanValue2, linkedHashMap3, linkedHashMap4, linkedHashMap5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    linkedHashMap = linkedHashMap;
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    arrayList.add(CardInfo.ADAPTER.decode(protoReader));
                    uXVersionDecode = uXVersionDecode;
                    break;
                case 3:
                    try {
                        uXVersionDecode = SkeletonAPISuccessResponse.UXVersion.ADAPTER.decode(protoReader);
                        linkedHashMap = linkedHashMap;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        uXVersionDecode = uXVersionDecode;
                    }
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    linkedHashMap = linkedHashMap;
                    break;
                case 5:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26833a.getF87262a()).decode(protoReader));
                    uXVersionDecode = uXVersionDecode;
                    break;
                case 6:
                    linkedHashMap2.putAll((Map) ((ProtoAdapter) this.b.getF87262a()).decode(protoReader));
                    uXVersionDecode = uXVersionDecode;
                    break;
                case 7:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    linkedHashMap = linkedHashMap;
                    break;
                case 8:
                    linkedHashMap3.putAll((Map) ((ProtoAdapter) this.f26834c.getF87262a()).decode(protoReader));
                    uXVersionDecode = uXVersionDecode;
                    break;
                case 9:
                    linkedHashMap4.putAll((Map) ((ProtoAdapter) this.f26835d.getF87262a()).decode(protoReader));
                    uXVersionDecode = uXVersionDecode;
                    break;
                case 10:
                    linkedHashMap5.putAll((Map) ((ProtoAdapter) this.f26836e.getF87262a()).decode(protoReader));
                    uXVersionDecode = uXVersionDecode;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    uXVersionDecode = uXVersionDecode;
                    break;
            }
            linkedHashMap = linkedHashMap;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SkeletonAPISuccessResponse skeletonAPISuccessResponse = (SkeletonAPISuccessResponse) obj;
        if (!Intrinsics.e(skeletonAPISuccessResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, skeletonAPISuccessResponse.getStatus_message());
        }
        CardInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, skeletonAPISuccessResponse.getCards());
        if (!Intrinsics.e(skeletonAPISuccessResponse.getVersion(), SkeletonAPISuccessResponse.UXVersion.UX_VERSION_INVALID.INSTANCE)) {
            SkeletonAPISuccessResponse.UXVersion.ADAPTER.encodeWithTag(protoWriter, 3, skeletonAPISuccessResponse.getVersion());
        }
        if (skeletonAPISuccessResponse.getEnable_food_prefetch()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(skeletonAPISuccessResponse.getEnable_food_prefetch()));
        }
        ((ProtoAdapter) this.f26833a.getF87262a()).encodeWithTag(protoWriter, 5, skeletonAPISuccessResponse.getDineout_rn_stack());
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(protoWriter, 6, skeletonAPISuccessResponse.getIm_rn_stack());
        if (skeletonAPISuccessResponse.getShow_search_bar_on_home_page()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(skeletonAPISuccessResponse.getShow_search_bar_on_home_page()));
        }
        ((ProtoAdapter) this.f26834c.getF87262a()).encodeWithTag(protoWriter, 8, skeletonAPISuccessResponse.getIm_rn_l2_stack());
        ((ProtoAdapter) this.f26835d.getF87262a()).encodeWithTag(protoWriter, 9, skeletonAPISuccessResponse.getDineout_scenes());
        ((ProtoAdapter) this.f26836e.getF87262a()).encodeWithTag(protoWriter, 10, skeletonAPISuccessResponse.getExperiment_map());
        protoWriter.writeBytes(skeletonAPISuccessResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SkeletonAPISuccessResponse skeletonAPISuccessResponse = (SkeletonAPISuccessResponse) obj;
        int iE = skeletonAPISuccessResponse.unknownFields().e();
        if (!Intrinsics.e(skeletonAPISuccessResponse.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, skeletonAPISuccessResponse.getStatus_message());
        }
        int iEncodedSizeWithTag = CardInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, skeletonAPISuccessResponse.getCards()) + iE;
        if (!Intrinsics.e(skeletonAPISuccessResponse.getVersion(), SkeletonAPISuccessResponse.UXVersion.UX_VERSION_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += SkeletonAPISuccessResponse.UXVersion.ADAPTER.encodedSizeWithTag(3, skeletonAPISuccessResponse.getVersion());
        }
        if (skeletonAPISuccessResponse.getEnable_food_prefetch()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(skeletonAPISuccessResponse.getEnable_food_prefetch()));
        }
        int iEncodedSizeWithTag2 = ((ProtoAdapter) this.b.getF87262a()).encodedSizeWithTag(6, skeletonAPISuccessResponse.getIm_rn_stack()) + ((ProtoAdapter) this.f26833a.getF87262a()).encodedSizeWithTag(5, skeletonAPISuccessResponse.getDineout_rn_stack()) + iEncodedSizeWithTag;
        if (skeletonAPISuccessResponse.getShow_search_bar_on_home_page()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(skeletonAPISuccessResponse.getShow_search_bar_on_home_page()));
        }
        return ((ProtoAdapter) this.f26836e.getF87262a()).encodedSizeWithTag(10, skeletonAPISuccessResponse.getExperiment_map()) + ((ProtoAdapter) this.f26835d.getF87262a()).encodedSizeWithTag(9, skeletonAPISuccessResponse.getDineout_scenes()) + ((ProtoAdapter) this.f26834c.getF87262a()).encodedSizeWithTag(8, skeletonAPISuccessResponse.getIm_rn_l2_stack()) + iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SkeletonAPISuccessResponse skeletonAPISuccessResponse = (SkeletonAPISuccessResponse) obj;
        return SkeletonAPISuccessResponse.a(skeletonAPISuccessResponse, Internal.m256redactElements(skeletonAPISuccessResponse.getCards(), CardInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SkeletonAPISuccessResponse skeletonAPISuccessResponse = (SkeletonAPISuccessResponse) obj;
        reverseProtoWriter.writeBytes(skeletonAPISuccessResponse.unknownFields());
        ((ProtoAdapter) this.f26836e.getF87262a()).encodeWithTag(reverseProtoWriter, 10, skeletonAPISuccessResponse.getExperiment_map());
        ((ProtoAdapter) this.f26835d.getF87262a()).encodeWithTag(reverseProtoWriter, 9, skeletonAPISuccessResponse.getDineout_scenes());
        ((ProtoAdapter) this.f26834c.getF87262a()).encodeWithTag(reverseProtoWriter, 8, skeletonAPISuccessResponse.getIm_rn_l2_stack());
        if (skeletonAPISuccessResponse.getShow_search_bar_on_home_page()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(skeletonAPISuccessResponse.getShow_search_bar_on_home_page()));
        }
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(reverseProtoWriter, 6, skeletonAPISuccessResponse.getIm_rn_stack());
        ((ProtoAdapter) this.f26833a.getF87262a()).encodeWithTag(reverseProtoWriter, 5, skeletonAPISuccessResponse.getDineout_rn_stack());
        if (skeletonAPISuccessResponse.getEnable_food_prefetch()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(skeletonAPISuccessResponse.getEnable_food_prefetch()));
        }
        if (!Intrinsics.e(skeletonAPISuccessResponse.getVersion(), SkeletonAPISuccessResponse.UXVersion.UX_VERSION_INVALID.INSTANCE)) {
            SkeletonAPISuccessResponse.UXVersion.ADAPTER.encodeWithTag(reverseProtoWriter, 3, skeletonAPISuccessResponse.getVersion());
        }
        CardInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, skeletonAPISuccessResponse.getCards());
        if (Intrinsics.e(skeletonAPISuccessResponse.getStatus_message(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, skeletonAPISuccessResponse.getStatus_message());
    }
}
