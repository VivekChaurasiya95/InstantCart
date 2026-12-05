package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "logo", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoPosition;", "position", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoPosition;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getLogo", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoPosition;", "getPosition", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoPosition;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LogoCtx extends Message {

    @NotNull
    public static final ProtoAdapter<LogoCtx> ADAPTER = new h(FieldEncoding.LENGTH_DELIMITED, q.a(LogoCtx.class), "type.googleapis.com/swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx", Syntax.PROTO_3, null, "swiggy/rng/growth/offersfoodbusiness/v1/offers_food_business.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String logo;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.LogoPosition#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final LogoPosition position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    public /* synthetic */ LogoCtx(String str, String str2, LogoPosition logoPosition, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? LogoPosition.LOGO_POSITION_INVALID.INSTANCE : logoPosition, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static LogoCtx a(LogoCtx logoCtx, ByteString byteString) {
        String str = logoCtx.text;
        String str2 = logoCtx.logo;
        LogoPosition logoPosition = logoCtx.position;
        logoCtx.getClass();
        return new LogoCtx(str, str2, logoPosition, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LogoCtx)) {
            return false;
        }
        LogoCtx logoCtx = (LogoCtx) obj;
        return Intrinsics.e(unknownFields(), logoCtx.unknownFields()) && Intrinsics.e(this.text, logoCtx.text) && Intrinsics.e(this.logo, logoCtx.logo) && Intrinsics.e(this.position, logoCtx.position);
    }

    @NotNull
    public final String getLogo() {
        return this.logo;
    }

    @NotNull
    public final LogoPosition getPosition() {
        return this.position;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.position.hashCode() + w.b(w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.logo);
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
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.google.android.gms.internal.ads.a.v("logo=", Internal.sanitize(this.logo), arrayList);
        arrayList.add("position=" + this.position);
        return CollectionsKt.b0(arrayList, ", ", "LogoCtx{", "}", null, 56);
    }

    public LogoCtx() {
        this(null, null, null, null, 15, null);
    }

    public LogoCtx(@NotNull String str, @NotNull String str2, @NotNull LogoPosition logoPosition, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.logo = str2;
        this.position = logoPosition;
    }
}
