package com.swiggy.presentation.dinersone.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        DigitalMenuVersion digitalMenuVersionDecode = DigitalMenuVersion.DIGITAL_MENU_VERSION_INVALID.INSTANCE;
        MenuLayout.MENU_LAYOUT_INVALID menu_layout_invalid = MenuLayout.MENU_LAYOUT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        LegalDrinkingAgeConfig legalDrinkingAgeConfigDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        MenuLayout menuLayoutDecode = menu_layout_invalid;
        ThemeInfo themeInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DigitalMenuConfig(digitalMenuVersionDecode, menuLayoutDecode, themeInfoDecode, zBooleanValue, zBooleanValue2, legalDrinkingAgeConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    try {
                        digitalMenuVersionDecode = DigitalMenuVersion.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 2:
                    try {
                        menuLayoutDecode = MenuLayout.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                    break;
                case 3:
                    themeInfoDecode = ThemeInfo.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    legalDrinkingAgeConfigDecode = LegalDrinkingAgeConfig.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DigitalMenuConfig digitalMenuConfig = (DigitalMenuConfig) obj;
        if (!Intrinsics.e(digitalMenuConfig.getVersion(), DigitalMenuVersion.DIGITAL_MENU_VERSION_INVALID.INSTANCE)) {
            DigitalMenuVersion.ADAPTER.encodeWithTag(protoWriter, 1, digitalMenuConfig.getVersion());
        }
        if (!Intrinsics.e(digitalMenuConfig.getMenu_layout(), MenuLayout.MENU_LAYOUT_INVALID.INSTANCE)) {
            MenuLayout.ADAPTER.encodeWithTag(protoWriter, 2, digitalMenuConfig.getMenu_layout());
        }
        if (digitalMenuConfig.getTheme_info() != null) {
            ThemeInfo.ADAPTER.encodeWithTag(protoWriter, 3, digitalMenuConfig.getTheme_info());
        }
        if (digitalMenuConfig.getIs_new_pin_flow()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(digitalMenuConfig.getIs_new_pin_flow()));
        }
        if (digitalMenuConfig.getIs_new_payment_flow()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(digitalMenuConfig.getIs_new_payment_flow()));
        }
        if (digitalMenuConfig.getLegal_drinking_age_config() != null) {
            LegalDrinkingAgeConfig.ADAPTER.encodeWithTag(protoWriter, 6, digitalMenuConfig.getLegal_drinking_age_config());
        }
        protoWriter.writeBytes(digitalMenuConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DigitalMenuConfig digitalMenuConfig = (DigitalMenuConfig) obj;
        int iE = digitalMenuConfig.unknownFields().e();
        if (!Intrinsics.e(digitalMenuConfig.getVersion(), DigitalMenuVersion.DIGITAL_MENU_VERSION_INVALID.INSTANCE)) {
            iE += DigitalMenuVersion.ADAPTER.encodedSizeWithTag(1, digitalMenuConfig.getVersion());
        }
        if (!Intrinsics.e(digitalMenuConfig.getMenu_layout(), MenuLayout.MENU_LAYOUT_INVALID.INSTANCE)) {
            iE += MenuLayout.ADAPTER.encodedSizeWithTag(2, digitalMenuConfig.getMenu_layout());
        }
        if (digitalMenuConfig.getTheme_info() != null) {
            iE += ThemeInfo.ADAPTER.encodedSizeWithTag(3, digitalMenuConfig.getTheme_info());
        }
        if (digitalMenuConfig.getIs_new_pin_flow()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(digitalMenuConfig.getIs_new_pin_flow()));
        }
        if (digitalMenuConfig.getIs_new_payment_flow()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(digitalMenuConfig.getIs_new_payment_flow()));
        }
        return digitalMenuConfig.getLegal_drinking_age_config() != null ? LegalDrinkingAgeConfig.ADAPTER.encodedSizeWithTag(6, digitalMenuConfig.getLegal_drinking_age_config()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DigitalMenuConfig digitalMenuConfig = (DigitalMenuConfig) obj;
        ThemeInfo theme_info = digitalMenuConfig.getTheme_info();
        ThemeInfo themeInfoRedact = theme_info != null ? ThemeInfo.ADAPTER.redact(theme_info) : null;
        LegalDrinkingAgeConfig legal_drinking_age_config = digitalMenuConfig.getLegal_drinking_age_config();
        return DigitalMenuConfig.a(digitalMenuConfig, themeInfoRedact, legal_drinking_age_config != null ? LegalDrinkingAgeConfig.ADAPTER.redact(legal_drinking_age_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DigitalMenuConfig digitalMenuConfig = (DigitalMenuConfig) obj;
        reverseProtoWriter.writeBytes(digitalMenuConfig.unknownFields());
        if (digitalMenuConfig.getLegal_drinking_age_config() != null) {
            LegalDrinkingAgeConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 6, digitalMenuConfig.getLegal_drinking_age_config());
        }
        if (digitalMenuConfig.getIs_new_payment_flow()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(digitalMenuConfig.getIs_new_payment_flow()));
        }
        if (digitalMenuConfig.getIs_new_pin_flow()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(digitalMenuConfig.getIs_new_pin_flow()));
        }
        if (digitalMenuConfig.getTheme_info() != null) {
            ThemeInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, digitalMenuConfig.getTheme_info());
        }
        if (!Intrinsics.e(digitalMenuConfig.getMenu_layout(), MenuLayout.MENU_LAYOUT_INVALID.INSTANCE)) {
            MenuLayout.ADAPTER.encodeWithTag(reverseProtoWriter, 2, digitalMenuConfig.getMenu_layout());
        }
        if (Intrinsics.e(digitalMenuConfig.getVersion(), DigitalMenuVersion.DIGITAL_MENU_VERSION_INVALID.INSTANCE)) {
            return;
        }
        DigitalMenuVersion.ADAPTER.encodeWithTag(reverseProtoWriter, 1, digitalMenuConfig.getVersion());
    }
}
