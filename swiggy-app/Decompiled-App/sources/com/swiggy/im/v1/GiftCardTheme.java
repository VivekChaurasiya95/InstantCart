package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/im/v1/GiftCardTheme;", "Lcom/squareup/wire/Message;", "", "", "theme_id", "thumbnail_url", "creative_url", "", "Lcom/swiggy/im/v1/ThemeMessage;", "messages", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getTheme_id", "()Ljava/lang/String;", "getThumbnail_url", "getCreative_url", "Ljava/util/List;", "getMessages", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GiftCardTheme extends Message {

    @NotNull
    public static final ProtoAdapter<GiftCardTheme> ADAPTER = new t0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GiftCardTheme.class), "type.googleapis.com/swiggy.im.v1.GiftCardTheme", Syntax.PROTO_3, null, "swiggy/im/v1/customize_item_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String creative_url;

    @WireField(adapter = "com.swiggy.im.v1.ThemeMessage#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<ThemeMessage> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "themeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String theme_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "thumbnailUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String thumbnail_url;

    public GiftCardTheme(String str, String str2, String str3, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static GiftCardTheme a(GiftCardTheme giftCardTheme, List list, ByteString byteString) {
        String str = giftCardTheme.theme_id;
        String str2 = giftCardTheme.thumbnail_url;
        String str3 = giftCardTheme.creative_url;
        giftCardTheme.getClass();
        return new GiftCardTheme(str, str2, str3, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GiftCardTheme)) {
            return false;
        }
        GiftCardTheme giftCardTheme = (GiftCardTheme) obj;
        return Intrinsics.e(unknownFields(), giftCardTheme.unknownFields()) && Intrinsics.e(this.theme_id, giftCardTheme.theme_id) && Intrinsics.e(this.thumbnail_url, giftCardTheme.thumbnail_url) && Intrinsics.e(this.creative_url, giftCardTheme.creative_url) && Intrinsics.e(this.messages, giftCardTheme.messages);
    }

    @NotNull
    public final String getCreative_url() {
        return this.creative_url;
    }

    @NotNull
    public final List<ThemeMessage> getMessages() {
        return this.messages;
    }

    @NotNull
    public final String getTheme_id() {
        return this.theme_id;
    }

    @NotNull
    public final String getThumbnail_url() {
        return this.thumbnail_url;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.messages.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.theme_id), 37, this.thumbnail_url), 37, this.creative_url);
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
        com.google.android.gms.internal.ads.a.v("theme_id=", Internal.sanitize(this.theme_id), arrayList);
        com.google.android.gms.internal.ads.a.v("thumbnail_url=", Internal.sanitize(this.thumbnail_url), arrayList);
        com.google.android.gms.internal.ads.a.v("creative_url=", Internal.sanitize(this.creative_url), arrayList);
        if (!this.messages.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("messages=", arrayList, this.messages);
        }
        return CollectionsKt.b0(arrayList, ", ", "GiftCardTheme{", "}", null, 56);
    }

    public GiftCardTheme() {
        this(null, null, null, null, null, 31, null);
    }

    public GiftCardTheme(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<ThemeMessage> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.theme_id = str;
        this.thumbnail_url = str2;
        this.creative_url = str3;
        this.messages = Internal.immutableCopyOf("messages", list);
    }
}
