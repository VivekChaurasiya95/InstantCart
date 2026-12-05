package com.swiggy.presentation.dinersone.v2;

import com.payu.threeDS2.constants.LoggingConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\n\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u000b\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/DigitalMenuConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion;", LoggingConstants.VERSION_KEY, "Lcom/swiggy/presentation/dinersone/v2/MenuLayout;", "menu_layout", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo;", "theme_info", "", "is_new_pin_flow", "is_new_payment_flow", "Lcom/swiggy/presentation/dinersone/v2/LegalDrinkingAgeConfig;", "legal_drinking_age_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion;Lcom/swiggy/presentation/dinersone/v2/MenuLayout;Lcom/swiggy/presentation/dinersone/v2/ThemeInfo;ZZLcom/swiggy/presentation/dinersone/v2/LegalDrinkingAgeConfig;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion;", "getVersion", "()Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion;", "Lcom/swiggy/presentation/dinersone/v2/MenuLayout;", "getMenu_layout", "()Lcom/swiggy/presentation/dinersone/v2/MenuLayout;", "Lcom/swiggy/presentation/dinersone/v2/ThemeInfo;", "getTheme_info", "()Lcom/swiggy/presentation/dinersone/v2/ThemeInfo;", "Z", "()Z", "Lcom/swiggy/presentation/dinersone/v2/LegalDrinkingAgeConfig;", "getLegal_drinking_age_config", "()Lcom/swiggy/presentation/dinersone/v2/LegalDrinkingAgeConfig;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DigitalMenuConfig extends Message {

    @NotNull
    public static final ProtoAdapter<DigitalMenuConfig> ADAPTER = new a(FieldEncoding.LENGTH_DELIMITED, q.a(DigitalMenuConfig.class), "type.googleapis.com/swiggy.presentation.dinersone.v2.DigitalMenuConfig", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v2/digital_menu_config.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isNewPaymentFlow", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean is_new_payment_flow;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isNewPinFlow", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean is_new_pin_flow;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v2.LegalDrinkingAgeConfig#ADAPTER", jsonName = "legalDrinkingAgeConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final LegalDrinkingAgeConfig legal_drinking_age_config;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v2.MenuLayout#ADAPTER", jsonName = "menuLayout", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final MenuLayout menu_layout;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v2.ThemeInfo#ADAPTER", jsonName = "themeInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ThemeInfo theme_info;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v2.DigitalMenuVersion#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final DigitalMenuVersion version;

    public /* synthetic */ DigitalMenuConfig(DigitalMenuVersion digitalMenuVersion, MenuLayout menuLayout, ThemeInfo themeInfo, boolean z, boolean z2, LegalDrinkingAgeConfig legalDrinkingAgeConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? DigitalMenuVersion.DIGITAL_MENU_VERSION_INVALID.INSTANCE : digitalMenuVersion, (i2 & 2) != 0 ? MenuLayout.MENU_LAYOUT_INVALID.INSTANCE : menuLayout, (i2 & 4) != 0 ? null : themeInfo, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? null : legalDrinkingAgeConfig, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static DigitalMenuConfig a(DigitalMenuConfig digitalMenuConfig, ThemeInfo themeInfo, LegalDrinkingAgeConfig legalDrinkingAgeConfig, ByteString byteString) {
        DigitalMenuVersion digitalMenuVersion = digitalMenuConfig.version;
        MenuLayout menuLayout = digitalMenuConfig.menu_layout;
        boolean z = digitalMenuConfig.is_new_pin_flow;
        boolean z2 = digitalMenuConfig.is_new_payment_flow;
        digitalMenuConfig.getClass();
        return new DigitalMenuConfig(digitalMenuVersion, menuLayout, themeInfo, z, z2, legalDrinkingAgeConfig, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DigitalMenuConfig)) {
            return false;
        }
        DigitalMenuConfig digitalMenuConfig = (DigitalMenuConfig) obj;
        return Intrinsics.e(unknownFields(), digitalMenuConfig.unknownFields()) && Intrinsics.e(this.version, digitalMenuConfig.version) && Intrinsics.e(this.menu_layout, digitalMenuConfig.menu_layout) && Intrinsics.e(this.theme_info, digitalMenuConfig.theme_info) && this.is_new_pin_flow == digitalMenuConfig.is_new_pin_flow && this.is_new_payment_flow == digitalMenuConfig.is_new_payment_flow && Intrinsics.e(this.legal_drinking_age_config, digitalMenuConfig.legal_drinking_age_config);
    }

    public final LegalDrinkingAgeConfig getLegal_drinking_age_config() {
        return this.legal_drinking_age_config;
    }

    @NotNull
    public final MenuLayout getMenu_layout() {
        return this.menu_layout;
    }

    public final ThemeInfo getTheme_info() {
        return this.theme_info;
    }

    @NotNull
    public final DigitalMenuVersion getVersion() {
        return this.version;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.menu_layout.hashCode() + ((this.version.hashCode() + (unknownFields().hashCode() * 37)) * 37)) * 37;
        ThemeInfo themeInfo = this.theme_info;
        int iC = w.c(w.c((iHashCode + (themeInfo != null ? themeInfo.hashCode() : 0)) * 37, 37, this.is_new_pin_flow), 37, this.is_new_payment_flow);
        LegalDrinkingAgeConfig legalDrinkingAgeConfig = this.legal_drinking_age_config;
        int iHashCode2 = iC + (legalDrinkingAgeConfig != null ? legalDrinkingAgeConfig.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_new_payment_flow, reason: from getter */
    public final boolean getIs_new_payment_flow() {
        return this.is_new_payment_flow;
    }

    /* JADX INFO: renamed from: is_new_pin_flow, reason: from getter */
    public final boolean getIs_new_pin_flow() {
        return this.is_new_pin_flow;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("version=" + this.version);
        arrayList.add("menu_layout=" + this.menu_layout);
        ThemeInfo themeInfo = this.theme_info;
        if (themeInfo != null) {
            arrayList.add("theme_info=" + themeInfo);
        }
        com.appsflyer.internal.k.y("is_new_pin_flow=", arrayList, this.is_new_pin_flow);
        com.appsflyer.internal.k.y("is_new_payment_flow=", arrayList, this.is_new_payment_flow);
        LegalDrinkingAgeConfig legalDrinkingAgeConfig = this.legal_drinking_age_config;
        if (legalDrinkingAgeConfig != null) {
            arrayList.add("legal_drinking_age_config=" + legalDrinkingAgeConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "DigitalMenuConfig{", "}", null, 56);
    }

    public DigitalMenuConfig() {
        this(null, null, null, false, false, null, null, 127, null);
    }

    public DigitalMenuConfig(@NotNull DigitalMenuVersion digitalMenuVersion, @NotNull MenuLayout menuLayout, ThemeInfo themeInfo, boolean z, boolean z2, LegalDrinkingAgeConfig legalDrinkingAgeConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.version = digitalMenuVersion;
        this.menu_layout = menuLayout;
        this.theme_info = themeInfo;
        this.is_new_pin_flow = z;
        this.is_new_payment_flow = z2;
        this.legal_drinking_age_config = legalDrinkingAgeConfig;
    }
}
