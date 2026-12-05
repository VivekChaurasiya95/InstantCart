package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s3 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27143a;

    public s3(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.food.v2.EdgeCacheApiHeaders", syntax, (Object) null, "swiggy/presentation/food/v2/configuration_group.proto");
        this.f27143a = LazyKt.lazy(new cp(23));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EdgeCacheApiHeaders(strDecode, linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27143a.getF87262a()).decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EdgeCacheApiHeaders edgeCacheApiHeaders = (EdgeCacheApiHeaders) obj;
        if (!Intrinsics.e(edgeCacheApiHeaders.getApi_path(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, edgeCacheApiHeaders.getApi_path());
        }
        ((ProtoAdapter) this.f27143a.getF87262a()).encodeWithTag(protoWriter, 2, edgeCacheApiHeaders.getHeaders());
        protoWriter.writeBytes(edgeCacheApiHeaders.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EdgeCacheApiHeaders edgeCacheApiHeaders = (EdgeCacheApiHeaders) obj;
        int iE = edgeCacheApiHeaders.unknownFields().e();
        if (!Intrinsics.e(edgeCacheApiHeaders.getApi_path(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, edgeCacheApiHeaders.getApi_path());
        }
        return ((ProtoAdapter) this.f27143a.getF87262a()).encodedSizeWithTag(2, edgeCacheApiHeaders.getHeaders()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return EdgeCacheApiHeaders.a((EdgeCacheApiHeaders) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EdgeCacheApiHeaders edgeCacheApiHeaders = (EdgeCacheApiHeaders) obj;
        reverseProtoWriter.writeBytes(edgeCacheApiHeaders.unknownFields());
        ((ProtoAdapter) this.f27143a.getF87262a()).encodeWithTag(reverseProtoWriter, 2, edgeCacheApiHeaders.getHeaders());
        if (Intrinsics.e(edgeCacheApiHeaders.getApi_path(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, edgeCacheApiHeaders.getApi_path());
    }
}
