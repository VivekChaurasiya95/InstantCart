package com.swiggy.presentation.dinersone.v1;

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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/PollingConfig;", "Lcom/squareup/wire/Message;", "", "", "exponential_backoff", "", "exponential_backoff_factor", "", "polling_interval_seconds", "max_attempts", "Lokio/ByteString;", "unknownFields", "<init>", "(ZFIILokio/ByteString;)V", "Z", "getExponential_backoff", "()Z", "F", "getExponential_backoff_factor", "()F", "I", "getPolling_interval_seconds", "()I", "getMax_attempts", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PollingConfig extends Message {

    @NotNull
    public static final ProtoAdapter<PollingConfig> ADAPTER = new p2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PollingConfig.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.PollingConfig", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "exponentialBackoff", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean exponential_backoff;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "exponentialBackoffFactor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float exponential_backoff_factor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxAttempts", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int max_attempts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "pollingIntervalSeconds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int polling_interval_seconds;

    public /* synthetic */ PollingConfig(boolean z, float f2, int i2, int i3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? false : z, (i4 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static PollingConfig a(PollingConfig pollingConfig, ByteString byteString) {
        boolean z = pollingConfig.exponential_backoff;
        float f2 = pollingConfig.exponential_backoff_factor;
        int i2 = pollingConfig.polling_interval_seconds;
        int i3 = pollingConfig.max_attempts;
        pollingConfig.getClass();
        return new PollingConfig(z, f2, i2, i3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PollingConfig)) {
            return false;
        }
        PollingConfig pollingConfig = (PollingConfig) obj;
        return Intrinsics.e(unknownFields(), pollingConfig.unknownFields()) && this.exponential_backoff == pollingConfig.exponential_backoff && this.exponential_backoff_factor == pollingConfig.exponential_backoff_factor && this.polling_interval_seconds == pollingConfig.polling_interval_seconds && this.max_attempts == pollingConfig.max_attempts;
    }

    public final boolean getExponential_backoff() {
        return this.exponential_backoff;
    }

    public final float getExponential_backoff_factor() {
        return this.exponential_backoff_factor;
    }

    public final int getMax_attempts() {
        return this.max_attempts;
    }

    public final int getPolling_interval_seconds() {
        return this.polling_interval_seconds;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.max_attempts) + androidx.camera.camera2.internal.l.b(this.polling_interval_seconds, androidx.appcompat.widget.a1.c(this.exponential_backoff_factor, defpackage.w.c(unknownFields().hashCode() * 37, 37, this.exponential_backoff), 37), 37);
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
        com.appsflyer.internal.k.y("exponential_backoff=", arrayList, this.exponential_backoff);
        com.google.android.gms.internal.ads.a.p("exponential_backoff_factor=", this.exponential_backoff_factor, arrayList);
        com.appsflyer.internal.k.q(this.polling_interval_seconds, "polling_interval_seconds=", arrayList);
        com.appsflyer.internal.k.q(this.max_attempts, "max_attempts=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PollingConfig{", "}", null, 56);
    }

    public PollingConfig() {
        this(false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 31, null);
    }

    public PollingConfig(boolean z, float f2, int i2, int i3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.exponential_backoff = z;
        this.exponential_backoff_factor = f2;
        this.polling_interval_seconds = i2;
        this.max_attempts = i3;
    }
}
