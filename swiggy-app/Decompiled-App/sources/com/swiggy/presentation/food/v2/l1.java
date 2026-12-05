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
public final class l1 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27139a;

    public l1(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.food.v2.ConfigurationGroupInfo", syntax, (Object) null, "swiggy/presentation/food/v2/configuration_group.proto");
        this.f27139a = LazyKt.lazy(new cp(18));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ConfigurationGroupInfo(strDecode, linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27139a.getF87262a()).decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ConfigurationGroupInfo configurationGroupInfo = (ConfigurationGroupInfo) obj;
        if (!Intrinsics.e(configurationGroupInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, configurationGroupInfo.getId());
        }
        ((ProtoAdapter) this.f27139a.getF87262a()).encodeWithTag(protoWriter, 2, configurationGroupInfo.getInfo());
        protoWriter.writeBytes(configurationGroupInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ConfigurationGroupInfo configurationGroupInfo = (ConfigurationGroupInfo) obj;
        int iE = configurationGroupInfo.unknownFields().e();
        if (!Intrinsics.e(configurationGroupInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, configurationGroupInfo.getId());
        }
        return ((ProtoAdapter) this.f27139a.getF87262a()).encodedSizeWithTag(2, configurationGroupInfo.getInfo()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ConfigurationGroupInfo.a((ConfigurationGroupInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ConfigurationGroupInfo configurationGroupInfo = (ConfigurationGroupInfo) obj;
        reverseProtoWriter.writeBytes(configurationGroupInfo.unknownFields());
        ((ProtoAdapter) this.f27139a.getF87262a()).encodeWithTag(reverseProtoWriter, 2, configurationGroupInfo.getInfo());
        if (Intrinsics.e(configurationGroupInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, configurationGroupInfo.getId());
    }
}
