package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.juspay.hypersdk.core.PaymentConstants;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\"\u0010\u0017R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b$\u0010%R&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Videos;", "Lcom/squareup/wire/Message;", "", "", "id", PaymentConstants.URL, "", "max_count", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "meta_info", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "frequency_capping", "entity_type", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/Map;Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getUrl", "I", "getMax_count", "()I", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getFrequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCapping;", "getEntity_type", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/Map;", "getMeta_info", "()Ljava/util/Map;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Videos extends Message {

    @NotNull
    public static final ProtoAdapter<Videos> ADAPTER = new vq(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Videos.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "entityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String entity_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCapping#ADAPTER", jsonName = "frequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final FrequencyCapping frequency_capping;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int max_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "metaInfo", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 4, tag = 5)
    @NotNull
    private final Map<String, String> meta_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String url;

    public /* synthetic */ Videos(String str, String str2, int i2, Cta cta, Map map, FrequencyCapping frequencyCapping, String str3, Analytics analytics, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : cta, (i3 & 16) != 0 ? kotlin.collections.p0.c() : map, (i3 & 32) != 0 ? null : frequencyCapping, (i3 & 64) != 0 ? "" : str3, (i3 & 128) != 0 ? null : analytics, (i3 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static Videos a(Videos videos, Cta cta, FrequencyCapping frequencyCapping, Analytics analytics, ByteString byteString) {
        String str = videos.id;
        String str2 = videos.url;
        int i2 = videos.max_count;
        Map<String, String> map = videos.meta_info;
        String str3 = videos.entity_type;
        videos.getClass();
        return new Videos(str, str2, i2, cta, map, frequencyCapping, str3, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Videos)) {
            return false;
        }
        Videos videos = (Videos) obj;
        return Intrinsics.e(unknownFields(), videos.unknownFields()) && Intrinsics.e(this.id, videos.id) && Intrinsics.e(this.url, videos.url) && this.max_count == videos.max_count && Intrinsics.e(this.cta, videos.cta) && Intrinsics.e(this.meta_info, videos.meta_info) && Intrinsics.e(this.frequency_capping, videos.frequency_capping) && Intrinsics.e(this.entity_type, videos.entity_type) && Intrinsics.e(this.analytics, videos.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getEntity_type() {
        return this.entity_type;
    }

    public final FrequencyCapping getFrequency_capping() {
        return this.frequency_capping;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getMax_count() {
        return this.max_count;
    }

    @NotNull
    public final Map<String, String> getMeta_info() {
        return this.meta_info;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.max_count, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.url), 37);
        Cta cta = this.cta;
        int iD = androidx.activity.a.d(this.meta_info, (iB + (cta != null ? cta.hashCode() : 0)) * 37, 37);
        FrequencyCapping frequencyCapping = this.frequency_capping;
        int iB2 = defpackage.w.b((iD + (frequencyCapping != null ? frequencyCapping.hashCode() : 0)) * 37, 37, this.entity_type);
        Analytics analytics = this.analytics;
        int iHashCode = iB2 + (analytics != null ? analytics.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("url=", Internal.sanitize(this.url), arrayList);
        com.appsflyer.internal.k.q(this.max_count, "max_count=", arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        if (!this.meta_info.isEmpty()) {
            com.swiggy.assure.v1.x0.A("meta_info=", this.meta_info, arrayList);
        }
        FrequencyCapping frequencyCapping = this.frequency_capping;
        if (frequencyCapping != null) {
            com.appsflyer.internal.k.v("frequency_capping=", frequencyCapping, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("entity_type=", Internal.sanitize(this.entity_type), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "Videos{", "}", null, 56);
    }

    public Videos() {
        this(null, null, 0, null, null, null, null, null, null, 511, null);
    }

    public Videos(@NotNull String str, @NotNull String str2, int i2, Cta cta, @NotNull Map<String, String> map, FrequencyCapping frequencyCapping, @NotNull String str3, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.url = str2;
        this.max_count = i2;
        this.cta = cta;
        this.frequency_capping = frequencyCapping;
        this.entity_type = str3;
        this.analytics = analytics;
        this.meta_info = Internal.immutableCopyOf("meta_info", map);
    }
}
