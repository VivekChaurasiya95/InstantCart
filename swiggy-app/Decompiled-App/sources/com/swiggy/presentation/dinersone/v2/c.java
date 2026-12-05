package com.swiggy.presentation.dinersone.v2;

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
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27071a;

    public c(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.dinersone.v2.DigitalMenuUserSessionConfig", syntax, (Object) null, "swiggy/presentation/dinersone/v2/digital_menu_user_session_config.proto");
        this.f27071a = LazyKt.lazy(new cp(17));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DigitalMenuUserSessionConfig(linkedHashMap, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27071a.getF87262a()).decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DigitalMenuUserSessionConfig digitalMenuUserSessionConfig = (DigitalMenuUserSessionConfig) obj;
        ((ProtoAdapter) this.f27071a.getF87262a()).encodeWithTag(protoWriter, 1, digitalMenuUserSessionConfig.getSession_configs());
        protoWriter.writeBytes(digitalMenuUserSessionConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DigitalMenuUserSessionConfig digitalMenuUserSessionConfig = (DigitalMenuUserSessionConfig) obj;
        return ((ProtoAdapter) this.f27071a.getF87262a()).encodedSizeWithTag(1, digitalMenuUserSessionConfig.getSession_configs()) + digitalMenuUserSessionConfig.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new DigitalMenuUserSessionConfig(Internal.m257redactElements(((DigitalMenuUserSessionConfig) obj).getSession_configs(), UserSessionConfigState.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DigitalMenuUserSessionConfig digitalMenuUserSessionConfig = (DigitalMenuUserSessionConfig) obj;
        reverseProtoWriter.writeBytes(digitalMenuUserSessionConfig.unknownFields());
        ((ProtoAdapter) this.f27071a.getF87262a()).encodeWithTag(reverseProtoWriter, 1, digitalMenuUserSessionConfig.getSession_configs());
    }
}
