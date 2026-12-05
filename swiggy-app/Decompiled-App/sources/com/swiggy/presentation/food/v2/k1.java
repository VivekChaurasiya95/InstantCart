package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        EdgeCacheApiConfiguration edgeCacheApiConfigurationDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ConfigurationGroup(strDecode, arrayList, edgeCacheApiConfigurationDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(ConfigurationGroupInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                edgeCacheApiConfigurationDecode = EdgeCacheApiConfiguration.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ConfigurationGroup configurationGroup = (ConfigurationGroup) obj;
        if (!Intrinsics.e(configurationGroup.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, configurationGroup.getId());
        }
        ConfigurationGroupInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, configurationGroup.getGeneric());
        if (configurationGroup.getEdge_cache_api_configuration() != null) {
            EdgeCacheApiConfiguration.ADAPTER.encodeWithTag(protoWriter, 3, configurationGroup.getEdge_cache_api_configuration());
        }
        protoWriter.writeBytes(configurationGroup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ConfigurationGroup configurationGroup = (ConfigurationGroup) obj;
        int iE = configurationGroup.unknownFields().e();
        if (!Intrinsics.e(configurationGroup.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, configurationGroup.getId());
        }
        int iEncodedSizeWithTag = ConfigurationGroupInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, configurationGroup.getGeneric()) + iE;
        return configurationGroup.getEdge_cache_api_configuration() != null ? EdgeCacheApiConfiguration.ADAPTER.encodedSizeWithTag(3, configurationGroup.getEdge_cache_api_configuration()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ConfigurationGroup configurationGroup = (ConfigurationGroup) obj;
        List listM256redactElements = Internal.m256redactElements(configurationGroup.getGeneric(), ConfigurationGroupInfo.ADAPTER);
        EdgeCacheApiConfiguration edge_cache_api_configuration = configurationGroup.getEdge_cache_api_configuration();
        return ConfigurationGroup.a(configurationGroup, listM256redactElements, edge_cache_api_configuration != null ? EdgeCacheApiConfiguration.ADAPTER.redact(edge_cache_api_configuration) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ConfigurationGroup configurationGroup = (ConfigurationGroup) obj;
        reverseProtoWriter.writeBytes(configurationGroup.unknownFields());
        if (configurationGroup.getEdge_cache_api_configuration() != null) {
            EdgeCacheApiConfiguration.ADAPTER.encodeWithTag(reverseProtoWriter, 3, configurationGroup.getEdge_cache_api_configuration());
        }
        ConfigurationGroupInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, configurationGroup.getGeneric());
        if (Intrinsics.e(configurationGroup.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, configurationGroup.getId());
    }
}
