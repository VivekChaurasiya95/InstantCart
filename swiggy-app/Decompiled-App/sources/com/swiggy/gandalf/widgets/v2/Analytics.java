package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.juspay.hyper.constants.LogCategory;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/squareup/wire/Message;", "", "", "screen_name", LogCategory.CONTEXT, "object_value", "impression_object_name", "click_object_name", "attribution_context", "", "extra_fields", "", "position", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ILokio/ByteString;)V", "Ljava/lang/String;", "getScreen_name", "()Ljava/lang/String;", "getContext", "getObject_value", "getImpression_object_name", "getClick_object_name", "getAttribution_context", "I", "getPosition", "()I", "Ljava/util/Map;", "getExtra_fields", "()Ljava/util/Map;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Analytics extends Message {

    @NotNull
    public static final ProtoAdapter<Analytics> ADAPTER = new s(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Analytics.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "attributionContext", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String attribution_context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "clickObjectName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String click_object_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String context;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "extraFields", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 6, tag = 7)
    @NotNull
    private final Map<String, String> extra_fields;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "impressionObjectName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String impression_object_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "objectValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String object_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "screenName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String screen_name;

    public /* synthetic */ Analytics(String str, String str2, String str3, String str4, String str5, String str6, Map map, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? "" : str5, (i3 & 32) != 0 ? "" : str6, (i3 & 64) != 0 ? kotlin.collections.p0.c() : map, (i3 & 128) != 0 ? 0 : i2, (i3 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static Analytics a(Analytics analytics, ByteString byteString, int i2) {
        String str = (i2 & 1) != 0 ? analytics.screen_name : "new-home-page";
        String str2 = analytics.context;
        String str3 = analytics.object_value;
        String str4 = analytics.impression_object_name;
        String str5 = analytics.click_object_name;
        String str6 = analytics.attribution_context;
        Map<String, String> map = analytics.extra_fields;
        int i3 = analytics.position;
        if ((i2 & 256) != 0) {
            byteString = analytics.unknownFields();
        }
        analytics.getClass();
        return new Analytics(str, str2, str3, str4, str5, str6, map, i3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Analytics)) {
            return false;
        }
        Analytics analytics = (Analytics) obj;
        return Intrinsics.e(unknownFields(), analytics.unknownFields()) && Intrinsics.e(this.screen_name, analytics.screen_name) && Intrinsics.e(this.context, analytics.context) && Intrinsics.e(this.object_value, analytics.object_value) && Intrinsics.e(this.impression_object_name, analytics.impression_object_name) && Intrinsics.e(this.click_object_name, analytics.click_object_name) && Intrinsics.e(this.attribution_context, analytics.attribution_context) && Intrinsics.e(this.extra_fields, analytics.extra_fields) && this.position == analytics.position;
    }

    @NotNull
    public final String getAttribution_context() {
        return this.attribution_context;
    }

    @NotNull
    public final String getClick_object_name() {
        return this.click_object_name;
    }

    @NotNull
    public final String getContext() {
        return this.context;
    }

    @NotNull
    public final Map<String, String> getExtra_fields() {
        return this.extra_fields;
    }

    @NotNull
    public final String getImpression_object_name() {
        return this.impression_object_name;
    }

    @NotNull
    public final String getObject_value() {
        return this.object_value;
    }

    public final int getPosition() {
        return this.position;
    }

    @NotNull
    public final String getScreen_name() {
        return this.screen_name;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.position) + androidx.activity.a.d(this.extra_fields, defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.screen_name), 37, this.context), 37, this.object_value), 37, this.impression_object_name), 37, this.click_object_name), 37, this.attribution_context), 37);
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
        com.google.android.gms.internal.ads.a.v("screen_name=", Internal.sanitize(this.screen_name), arrayList);
        com.google.android.gms.internal.ads.a.v("context=", Internal.sanitize(this.context), arrayList);
        com.google.android.gms.internal.ads.a.v("object_value=", Internal.sanitize(this.object_value), arrayList);
        com.google.android.gms.internal.ads.a.v("impression_object_name=", Internal.sanitize(this.impression_object_name), arrayList);
        com.google.android.gms.internal.ads.a.v("click_object_name=", Internal.sanitize(this.click_object_name), arrayList);
        com.google.android.gms.internal.ads.a.v("attribution_context=", Internal.sanitize(this.attribution_context), arrayList);
        if (!this.extra_fields.isEmpty()) {
            com.swiggy.assure.v1.x0.A("extra_fields=", this.extra_fields, arrayList);
        }
        com.appsflyer.internal.k.q(this.position, "position=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Analytics{", "}", null, 56);
    }

    public Analytics() {
        this(null, null, null, null, null, null, null, 0, null, 511, null);
    }

    public Analytics(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull Map<String, String> map, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.screen_name = str;
        this.context = str2;
        this.object_value = str3;
        this.impression_object_name = str4;
        this.click_object_name = str5;
        this.attribution_context = str6;
        this.position = i2;
        this.extra_fields = Internal.immutableCopyOf("extra_fields", map);
    }
}
