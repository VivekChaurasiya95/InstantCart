package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        MultiCategoryCard.Background backgroundDecode = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiCategoryCard.WalletBanner(strDecode, strDecode5, strDecode2, strDecode3, strDecode4, backgroundDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    backgroundDecode = MultiCategoryCard.Background.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiCategoryCard.WalletBanner walletBanner = (MultiCategoryCard.WalletBanner) obj;
        if (!Intrinsics.e(walletBanner.getBalance_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, walletBanner.getBalance_text());
        }
        if (!Intrinsics.e(walletBanner.getBalance_value(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, walletBanner.getBalance_value());
        }
        if (!Intrinsics.e(walletBanner.getExpiry_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, walletBanner.getExpiry_text());
        }
        if (!Intrinsics.e(walletBanner.getExpiry_value(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, walletBanner.getExpiry_value());
        }
        if (!Intrinsics.e(walletBanner.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, walletBanner.getDescription());
        }
        if (walletBanner.getBackground() != null) {
            MultiCategoryCard.Background.ADAPTER.encodeWithTag(protoWriter, 6, walletBanner.getBackground());
        }
        protoWriter.writeBytes(walletBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiCategoryCard.WalletBanner walletBanner = (MultiCategoryCard.WalletBanner) obj;
        int iE = walletBanner.unknownFields().e();
        if (!Intrinsics.e(walletBanner.getBalance_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, walletBanner.getBalance_text());
        }
        if (!Intrinsics.e(walletBanner.getBalance_value(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, walletBanner.getBalance_value());
        }
        if (!Intrinsics.e(walletBanner.getExpiry_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, walletBanner.getExpiry_text());
        }
        if (!Intrinsics.e(walletBanner.getExpiry_value(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, walletBanner.getExpiry_value());
        }
        if (!Intrinsics.e(walletBanner.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, walletBanner.getDescription());
        }
        return walletBanner.getBackground() != null ? MultiCategoryCard.Background.ADAPTER.encodedSizeWithTag(6, walletBanner.getBackground()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MultiCategoryCard.WalletBanner walletBanner = (MultiCategoryCard.WalletBanner) obj;
        MultiCategoryCard.Background background = walletBanner.getBackground();
        return MultiCategoryCard.WalletBanner.a(walletBanner, background != null ? MultiCategoryCard.Background.ADAPTER.redact(background) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiCategoryCard.WalletBanner walletBanner = (MultiCategoryCard.WalletBanner) obj;
        reverseProtoWriter.writeBytes(walletBanner.unknownFields());
        if (walletBanner.getBackground() != null) {
            MultiCategoryCard.Background.ADAPTER.encodeWithTag(reverseProtoWriter, 6, walletBanner.getBackground());
        }
        if (!Intrinsics.e(walletBanner.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, walletBanner.getDescription());
        }
        if (!Intrinsics.e(walletBanner.getExpiry_value(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, walletBanner.getExpiry_value());
        }
        if (!Intrinsics.e(walletBanner.getExpiry_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, walletBanner.getExpiry_text());
        }
        if (!Intrinsics.e(walletBanner.getBalance_value(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, walletBanner.getBalance_value());
        }
        if (Intrinsics.e(walletBanner.getBalance_text(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, walletBanner.getBalance_text());
    }
}
