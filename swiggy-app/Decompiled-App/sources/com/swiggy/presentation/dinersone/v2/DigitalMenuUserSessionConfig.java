package com.swiggy.presentation.dinersone.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.assure.v1.x0;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/DigitalMenuUserSessionConfig;", "Lcom/squareup/wire/Message;", "", "", "", "Lcom/swiggy/presentation/dinersone/v2/UserSessionConfigState;", "session_configs", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/Map;Lokio/ByteString;)V", "Ljava/util/Map;", "getSession_configs", "()Ljava/util/Map;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DigitalMenuUserSessionConfig extends Message {

    @NotNull
    public static final ProtoAdapter<DigitalMenuUserSessionConfig> ADAPTER = new c(FieldEncoding.LENGTH_DELIMITED, q.a(DigitalMenuUserSessionConfig.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v2.UserSessionConfigState#ADAPTER", jsonName = "sessionConfigs", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 0, tag = 1)
    @NotNull
    private final Map<String, UserSessionConfigState> session_configs;

    public /* synthetic */ DigitalMenuUserSessionConfig(Map map, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? p0.c() : map, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DigitalMenuUserSessionConfig)) {
            return false;
        }
        DigitalMenuUserSessionConfig digitalMenuUserSessionConfig = (DigitalMenuUserSessionConfig) obj;
        return Intrinsics.e(unknownFields(), digitalMenuUserSessionConfig.unknownFields()) && Intrinsics.e(this.session_configs, digitalMenuUserSessionConfig.session_configs);
    }

    @NotNull
    public final Map<String, UserSessionConfigState> getSession_configs() {
        return this.session_configs;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.session_configs.hashCode() + (unknownFields().hashCode() * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.session_configs.isEmpty()) {
            x0.A("session_configs=", this.session_configs, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "DigitalMenuUserSessionConfig{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DigitalMenuUserSessionConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public DigitalMenuUserSessionConfig(@NotNull Map<String, UserSessionConfigState> map, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.session_configs = Internal.immutableCopyOf("session_configs", map);
    }
}
