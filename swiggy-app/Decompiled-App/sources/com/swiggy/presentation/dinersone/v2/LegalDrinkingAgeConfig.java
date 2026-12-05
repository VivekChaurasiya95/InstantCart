package com.swiggy.presentation.dinersone.v2;

import androidx.camera.camera2.internal.l;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0004\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/LegalDrinkingAgeConfig;", "Lcom/squareup/wire/Message;", "", "", "is_enabled", "", "legal_drinking_age", "", "consent_text", "title_text", "subtitle_text", "primary_button_text", "secondary_button_text", "window_time_in_seconds", "Lokio/ByteString;", "unknownFields", "<init>", "(ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILokio/ByteString;)V", "Z", "()Z", "I", "getLegal_drinking_age", "()I", "Ljava/lang/String;", "getConsent_text", "()Ljava/lang/String;", "getTitle_text", "getSubtitle_text", "getPrimary_button_text", "getSecondary_button_text", "getWindow_time_in_seconds", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LegalDrinkingAgeConfig extends Message {

    @NotNull
    public static final ProtoAdapter<LegalDrinkingAgeConfig> ADAPTER = new f(FieldEncoding.LENGTH_DELIMITED, q.a(LegalDrinkingAgeConfig.class), "type.googleapis.com/swiggy.presentation.dinersone.v2.LegalDrinkingAgeConfig", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v2/digital_menu_config.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "consentText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String consent_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean is_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "legalDrinkingAge", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int legal_drinking_age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "primaryButtonText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String primary_button_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "secondaryButtonText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String secondary_button_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtitleText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String subtitle_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String title_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "windowTimeInSeconds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int window_time_in_seconds;

    public /* synthetic */ LegalDrinkingAgeConfig(boolean z, int i2, String str, String str2, String str3, String str4, String str5, int i3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? false : z, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? "" : str2, (i4 & 16) != 0 ? "" : str3, (i4 & 32) != 0 ? "" : str4, (i4 & 64) != 0 ? "" : str5, (i4 & 128) != 0 ? 0 : i3, (i4 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static LegalDrinkingAgeConfig a(LegalDrinkingAgeConfig legalDrinkingAgeConfig, ByteString byteString) {
        boolean z = legalDrinkingAgeConfig.is_enabled;
        int i2 = legalDrinkingAgeConfig.legal_drinking_age;
        String str = legalDrinkingAgeConfig.consent_text;
        String str2 = legalDrinkingAgeConfig.title_text;
        String str3 = legalDrinkingAgeConfig.subtitle_text;
        String str4 = legalDrinkingAgeConfig.primary_button_text;
        String str5 = legalDrinkingAgeConfig.secondary_button_text;
        int i3 = legalDrinkingAgeConfig.window_time_in_seconds;
        legalDrinkingAgeConfig.getClass();
        return new LegalDrinkingAgeConfig(z, i2, str, str2, str3, str4, str5, i3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LegalDrinkingAgeConfig)) {
            return false;
        }
        LegalDrinkingAgeConfig legalDrinkingAgeConfig = (LegalDrinkingAgeConfig) obj;
        return Intrinsics.e(unknownFields(), legalDrinkingAgeConfig.unknownFields()) && this.is_enabled == legalDrinkingAgeConfig.is_enabled && this.legal_drinking_age == legalDrinkingAgeConfig.legal_drinking_age && Intrinsics.e(this.consent_text, legalDrinkingAgeConfig.consent_text) && Intrinsics.e(this.title_text, legalDrinkingAgeConfig.title_text) && Intrinsics.e(this.subtitle_text, legalDrinkingAgeConfig.subtitle_text) && Intrinsics.e(this.primary_button_text, legalDrinkingAgeConfig.primary_button_text) && Intrinsics.e(this.secondary_button_text, legalDrinkingAgeConfig.secondary_button_text) && this.window_time_in_seconds == legalDrinkingAgeConfig.window_time_in_seconds;
    }

    @NotNull
    public final String getConsent_text() {
        return this.consent_text;
    }

    public final int getLegal_drinking_age() {
        return this.legal_drinking_age;
    }

    @NotNull
    public final String getPrimary_button_text() {
        return this.primary_button_text;
    }

    @NotNull
    public final String getSecondary_button_text() {
        return this.secondary_button_text;
    }

    @NotNull
    public final String getSubtitle_text() {
        return this.subtitle_text;
    }

    @NotNull
    public final String getTitle_text() {
        return this.title_text;
    }

    public final int getWindow_time_in_seconds() {
        return this.window_time_in_seconds;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.window_time_in_seconds) + w.b(w.b(w.b(w.b(w.b(l.b(this.legal_drinking_age, w.c(unknownFields().hashCode() * 37, 37, this.is_enabled), 37), 37, this.consent_text), 37, this.title_text), 37, this.subtitle_text), 37, this.primary_button_text), 37, this.secondary_button_text);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_enabled, reason: from getter */
    public final boolean getIs_enabled() {
        return this.is_enabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("is_enabled=", arrayList, this.is_enabled);
        com.appsflyer.internal.k.q(this.legal_drinking_age, "legal_drinking_age=", arrayList);
        com.google.android.gms.internal.ads.a.v("consent_text=", Internal.sanitize(this.consent_text), arrayList);
        com.google.android.gms.internal.ads.a.v("title_text=", Internal.sanitize(this.title_text), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle_text=", Internal.sanitize(this.subtitle_text), arrayList);
        com.google.android.gms.internal.ads.a.v("primary_button_text=", Internal.sanitize(this.primary_button_text), arrayList);
        com.google.android.gms.internal.ads.a.v("secondary_button_text=", Internal.sanitize(this.secondary_button_text), arrayList);
        com.appsflyer.internal.k.q(this.window_time_in_seconds, "window_time_in_seconds=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "LegalDrinkingAgeConfig{", "}", null, 56);
    }

    public LegalDrinkingAgeConfig() {
        this(false, 0, null, null, null, null, null, 0, null, 511, null);
    }

    public LegalDrinkingAgeConfig(boolean z, int i2, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_enabled = z;
        this.legal_drinking_age = i2;
        this.consent_text = str;
        this.title_text = str2;
        this.subtitle_text = str3;
        this.primary_button_text = str4;
        this.secondary_button_text = str5;
        this.window_time_in_seconds = i3;
    }
}
