package com.swiggy.assure.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ItemCollectionCard.VariantTheme.ThemeMode themeModeDecode = ItemCollectionCard.VariantTheme.ThemeMode.THEME_MODE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCollectionCard.VariantTheme(strDecode, themeModeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    themeModeDecode = ItemCollectionCard.VariantTheme.ThemeMode.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCollectionCard.VariantTheme variantTheme = (ItemCollectionCard.VariantTheme) obj;
        if (!Intrinsics.e(variantTheme.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, variantTheme.getBackground_color());
        }
        if (!Intrinsics.e(variantTheme.getTheme_mode(), ItemCollectionCard.VariantTheme.ThemeMode.THEME_MODE_INVALID.INSTANCE)) {
            ItemCollectionCard.VariantTheme.ThemeMode.ADAPTER.encodeWithTag(protoWriter, 2, variantTheme.getTheme_mode());
        }
        protoWriter.writeBytes(variantTheme.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCollectionCard.VariantTheme variantTheme = (ItemCollectionCard.VariantTheme) obj;
        int iE = variantTheme.unknownFields().e();
        if (!Intrinsics.e(variantTheme.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, variantTheme.getBackground_color());
        }
        return !Intrinsics.e(variantTheme.getTheme_mode(), ItemCollectionCard.VariantTheme.ThemeMode.THEME_MODE_INVALID.INSTANCE) ? ItemCollectionCard.VariantTheme.ThemeMode.ADAPTER.encodedSizeWithTag(2, variantTheme.getTheme_mode()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ItemCollectionCard.VariantTheme.a((ItemCollectionCard.VariantTheme) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCollectionCard.VariantTheme variantTheme = (ItemCollectionCard.VariantTheme) obj;
        reverseProtoWriter.writeBytes(variantTheme.unknownFields());
        if (!Intrinsics.e(variantTheme.getTheme_mode(), ItemCollectionCard.VariantTheme.ThemeMode.THEME_MODE_INVALID.INSTANCE)) {
            ItemCollectionCard.VariantTheme.ThemeMode.ADAPTER.encodeWithTag(reverseProtoWriter, 2, variantTheme.getTheme_mode());
        }
        if (Intrinsics.e(variantTheme.getBackground_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, variantTheme.getBackground_color());
    }
}
