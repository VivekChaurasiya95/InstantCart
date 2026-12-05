package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/SettingsInfo;", "Lcom/squareup/wire/Message;", "", "", "", "options", "xp_config_params", "Lcom/swiggy/sf/foundation/gateway/v1/Track;", "track", "Lcom/swiggy/sf/foundation/gateway/v1/FeedbackOrderResponse;", "feedback", "Lcom/swiggy/sf/foundation/gateway/v1/Payment;", "payment", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/Map;Ljava/util/Map;Lcom/swiggy/sf/foundation/gateway/v1/Track;Lcom/swiggy/sf/foundation/gateway/v1/FeedbackOrderResponse;Lcom/swiggy/sf/foundation/gateway/v1/Payment;Lokio/ByteString;)V", "Lcom/swiggy/sf/foundation/gateway/v1/Track;", "getTrack", "()Lcom/swiggy/sf/foundation/gateway/v1/Track;", "Lcom/swiggy/sf/foundation/gateway/v1/FeedbackOrderResponse;", "getFeedback", "()Lcom/swiggy/sf/foundation/gateway/v1/FeedbackOrderResponse;", "Lcom/swiggy/sf/foundation/gateway/v1/Payment;", "getPayment", "()Lcom/swiggy/sf/foundation/gateway/v1/Payment;", "Ljava/util/Map;", "getOptions", "()Ljava/util/Map;", "getXp_config_params", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SettingsInfo extends Message {

    @NotNull
    public static final ProtoAdapter<SettingsInfo> ADAPTER = new v0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SettingsInfo.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.FeedbackOrderResponse#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final FeedbackOrderResponse feedback;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 0, tag = 1)
    @NotNull
    private final Map<String, String> options;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.Payment#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Payment payment;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.Track#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Track track;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "xp_configParams", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 1, tag = 2)
    @NotNull
    private final Map<String, String> xp_config_params;

    public /* synthetic */ SettingsInfo(Map map, Map map2, Track track, FeedbackOrderResponse feedbackOrderResponse, Payment payment, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? kotlin.collections.p0.c() : map, (i2 & 2) != 0 ? kotlin.collections.p0.c() : map2, (i2 & 4) != 0 ? null : track, (i2 & 8) != 0 ? null : feedbackOrderResponse, (i2 & 16) != 0 ? null : payment, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static SettingsInfo a(SettingsInfo settingsInfo, Track track, FeedbackOrderResponse feedbackOrderResponse, Payment payment, ByteString byteString) {
        Map<String, String> map = settingsInfo.options;
        Map<String, String> map2 = settingsInfo.xp_config_params;
        settingsInfo.getClass();
        return new SettingsInfo(map, map2, track, feedbackOrderResponse, payment, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SettingsInfo)) {
            return false;
        }
        SettingsInfo settingsInfo = (SettingsInfo) obj;
        return Intrinsics.e(unknownFields(), settingsInfo.unknownFields()) && Intrinsics.e(this.options, settingsInfo.options) && Intrinsics.e(this.xp_config_params, settingsInfo.xp_config_params) && Intrinsics.e(this.track, settingsInfo.track) && Intrinsics.e(this.feedback, settingsInfo.feedback) && Intrinsics.e(this.payment, settingsInfo.payment);
    }

    public final FeedbackOrderResponse getFeedback() {
        return this.feedback;
    }

    @NotNull
    public final Map<String, String> getOptions() {
        return this.options;
    }

    public final Payment getPayment() {
        return this.payment;
    }

    public final Track getTrack() {
        return this.track;
    }

    @NotNull
    public final Map<String, String> getXp_config_params() {
        return this.xp_config_params;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.activity.a.d(this.xp_config_params, androidx.activity.a.d(this.options, unknownFields().hashCode() * 37, 37), 37);
        Track track = this.track;
        int iHashCode = (iD + (track != null ? track.hashCode() : 0)) * 37;
        FeedbackOrderResponse feedbackOrderResponse = this.feedback;
        int iHashCode2 = (iHashCode + (feedbackOrderResponse != null ? feedbackOrderResponse.hashCode() : 0)) * 37;
        Payment payment = this.payment;
        int iHashCode3 = iHashCode2 + (payment != null ? payment.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.options.isEmpty()) {
            com.swiggy.assure.v1.x0.A("options=", this.options, arrayList);
        }
        if (!this.xp_config_params.isEmpty()) {
            com.swiggy.assure.v1.x0.A("xp_config_params=", this.xp_config_params, arrayList);
        }
        Track track = this.track;
        if (track != null) {
            arrayList.add("track=" + track);
        }
        FeedbackOrderResponse feedbackOrderResponse = this.feedback;
        if (feedbackOrderResponse != null) {
            arrayList.add("feedback=" + feedbackOrderResponse);
        }
        Payment payment = this.payment;
        if (payment != null) {
            arrayList.add("payment=" + payment);
        }
        return CollectionsKt.b0(arrayList, ", ", "SettingsInfo{", "}", null, 56);
    }

    public SettingsInfo() {
        this(null, null, null, null, null, null, 63, null);
    }

    public SettingsInfo(@NotNull Map<String, String> map, @NotNull Map<String, String> map2, Track track, FeedbackOrderResponse feedbackOrderResponse, Payment payment, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.track = track;
        this.feedback = feedbackOrderResponse;
        this.payment = payment;
        this.options = Internal.immutableCopyOf("options", map);
        this.xp_config_params = Internal.immutableCopyOf("xp_config_params", map2);
    }
}
