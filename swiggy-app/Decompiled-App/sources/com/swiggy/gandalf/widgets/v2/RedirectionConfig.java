package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RedirectionConfig;", "Lcom/squareup/wire/Message;", "", "", "is_menu_redirection_disabled", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLokio/ByteString;)V", "Z", "()Z", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RedirectionConfig extends Message {

    @NotNull
    public static final ProtoAdapter<RedirectionConfig> ADAPTER = new pj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RedirectionConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.RedirectionConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/redirection_config.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isMenuRedirectionDisabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean is_menu_redirection_disabled;

    public /* synthetic */ RedirectionConfig(boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static RedirectionConfig a(RedirectionConfig redirectionConfig, ByteString byteString) {
        boolean z = redirectionConfig.is_menu_redirection_disabled;
        redirectionConfig.getClass();
        return new RedirectionConfig(z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RedirectionConfig)) {
            return false;
        }
        RedirectionConfig redirectionConfig = (RedirectionConfig) obj;
        return Intrinsics.e(unknownFields(), redirectionConfig.unknownFields()) && this.is_menu_redirection_disabled == redirectionConfig.is_menu_redirection_disabled;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.is_menu_redirection_disabled) + (unknownFields().hashCode() * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_menu_redirection_disabled, reason: from getter */
    public final boolean getIs_menu_redirection_disabled() {
        return this.is_menu_redirection_disabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("is_menu_redirection_disabled=", arrayList, this.is_menu_redirection_disabled);
        return CollectionsKt.b0(arrayList, ", ", "RedirectionConfig{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RedirectionConfig() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public RedirectionConfig(boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_menu_redirection_disabled = z;
    }
}
