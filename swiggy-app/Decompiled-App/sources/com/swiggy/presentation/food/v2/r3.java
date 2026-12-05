package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r3 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27141a;

    public r3(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.food.v2.EdgeCacheApiConfiguration", syntax, (Object) null, "swiggy/presentation/food/v2/configuration_group.proto");
        this.f27141a = LazyKt.lazy(new cp(22));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EdgeCacheApiConfiguration(strDecode, linkedHashMap, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27141a.getF87262a()).decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EdgeCacheApiConfiguration edgeCacheApiConfiguration = (EdgeCacheApiConfiguration) obj;
        if (!Intrinsics.e(edgeCacheApiConfiguration.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, edgeCacheApiConfiguration.getId());
        }
        ((ProtoAdapter) this.f27141a.getF87262a()).encodeWithTag(protoWriter, 2, edgeCacheApiConfiguration.getEdge_cache_api_headers());
        if (edgeCacheApiConfiguration.getEnable_menu_edge_cache()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(edgeCacheApiConfiguration.getEnable_menu_edge_cache()));
        }
        protoWriter.writeBytes(edgeCacheApiConfiguration.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EdgeCacheApiConfiguration edgeCacheApiConfiguration = (EdgeCacheApiConfiguration) obj;
        int iE = edgeCacheApiConfiguration.unknownFields().e();
        if (!Intrinsics.e(edgeCacheApiConfiguration.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, edgeCacheApiConfiguration.getId());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f27141a.getF87262a()).encodedSizeWithTag(2, edgeCacheApiConfiguration.getEdge_cache_api_headers()) + iE;
        return edgeCacheApiConfiguration.getEnable_menu_edge_cache() ? ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(edgeCacheApiConfiguration.getEnable_menu_edge_cache())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EdgeCacheApiConfiguration edgeCacheApiConfiguration = (EdgeCacheApiConfiguration) obj;
        return EdgeCacheApiConfiguration.a(edgeCacheApiConfiguration, Internal.m257redactElements(edgeCacheApiConfiguration.getEdge_cache_api_headers(), EdgeCacheApiHeaders.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EdgeCacheApiConfiguration edgeCacheApiConfiguration = (EdgeCacheApiConfiguration) obj;
        reverseProtoWriter.writeBytes(edgeCacheApiConfiguration.unknownFields());
        if (edgeCacheApiConfiguration.getEnable_menu_edge_cache()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(edgeCacheApiConfiguration.getEnable_menu_edge_cache()));
        }
        ((ProtoAdapter) this.f27141a.getF87262a()).encodeWithTag(reverseProtoWriter, 2, edgeCacheApiConfiguration.getEdge_cache_api_headers());
        if (Intrinsics.e(edgeCacheApiConfiguration.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, edgeCacheApiConfiguration.getId());
    }
}
