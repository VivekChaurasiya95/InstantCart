package com.swiggy.im.v1;

import com.payu.threedsbase.constants.APIConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B_\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/swiggy/im/v1/CardInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/im/v1/MetaInfo;", "meta_info", "Lcom/swiggy/im/v1/StateProperties;", "default_state", "toggled_state", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lcom/swiggy/im/v1/CreativeType;", "asset_media_type", "Lcom/swiggy/im/v1/CardType;", APIConstants.BIN_INFO_CARD_TYPE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/im/v1/MetaInfo;Lcom/swiggy/im/v1/StateProperties;Lcom/swiggy/im/v1/StateProperties;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/im/v1/CreativeType;Lcom/swiggy/im/v1/CardType;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/im/v1/MetaInfo;", "getMeta_info", "()Lcom/swiggy/im/v1/MetaInfo;", "Lcom/swiggy/im/v1/StateProperties;", "getDefault_state", "()Lcom/swiggy/im/v1/StateProperties;", "getToggled_state", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/im/v1/CreativeType;", "getAsset_media_type", "()Lcom/swiggy/im/v1/CreativeType;", "Lcom/swiggy/im/v1/CardType;", "getCard_type", "()Lcom/swiggy/im/v1/CardType;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CardInfo extends Message {

    @NotNull
    public static final ProtoAdapter<CardInfo> ADAPTER = new l(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CardInfo.class), "type.googleapis.com/swiggy.im.v1.CardInfo", Syntax.PROTO_3, null, "swiggy/im/v1/composite_media_layout_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta action;

    @WireField(adapter = "com.swiggy.im.v1.CreativeType#ADAPTER", jsonName = "assetMediaType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final CreativeType asset_media_type;

    @WireField(adapter = "com.swiggy.im.v1.CardType#ADAPTER", jsonName = "cardType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final CardType card_type;

    @WireField(adapter = "com.swiggy.im.v1.StateProperties#ADAPTER", jsonName = "defaultState", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final StateProperties default_state;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.im.v1.MetaInfo#ADAPTER", jsonName = "metaInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final MetaInfo meta_info;

    @WireField(adapter = "com.swiggy.im.v1.StateProperties#ADAPTER", jsonName = "toggledState", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final StateProperties toggled_state;

    public /* synthetic */ CardInfo(String str, MetaInfo metaInfo, StateProperties stateProperties, StateProperties stateProperties2, Cta cta, CreativeType creativeType, CardType cardType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : metaInfo, (i2 & 4) != 0 ? null : stateProperties, (i2 & 8) != 0 ? null : stateProperties2, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 64) != 0 ? CardType.CARD_TYPE_INVALID.INSTANCE : cardType, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static CardInfo a(CardInfo cardInfo, MetaInfo metaInfo, StateProperties stateProperties, StateProperties stateProperties2, Cta cta, ByteString byteString) {
        String str = cardInfo.id;
        CreativeType creativeType = cardInfo.asset_media_type;
        CardType cardType = cardInfo.card_type;
        cardInfo.getClass();
        return new CardInfo(str, metaInfo, stateProperties, stateProperties2, cta, creativeType, cardType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CardInfo)) {
            return false;
        }
        CardInfo cardInfo = (CardInfo) obj;
        return Intrinsics.e(unknownFields(), cardInfo.unknownFields()) && Intrinsics.e(this.id, cardInfo.id) && Intrinsics.e(this.meta_info, cardInfo.meta_info) && Intrinsics.e(this.default_state, cardInfo.default_state) && Intrinsics.e(this.toggled_state, cardInfo.toggled_state) && Intrinsics.e(this.action, cardInfo.action) && Intrinsics.e(this.asset_media_type, cardInfo.asset_media_type) && Intrinsics.e(this.card_type, cardInfo.card_type);
    }

    public final Cta getAction() {
        return this.action;
    }

    @NotNull
    public final CreativeType getAsset_media_type() {
        return this.asset_media_type;
    }

    @NotNull
    public final CardType getCard_type() {
        return this.card_type;
    }

    public final StateProperties getDefault_state() {
        return this.default_state;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final MetaInfo getMeta_info() {
        return this.meta_info;
    }

    public final StateProperties getToggled_state() {
        return this.toggled_state;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        MetaInfo metaInfo = this.meta_info;
        int iHashCode = (iB + (metaInfo != null ? metaInfo.hashCode() : 0)) * 37;
        StateProperties stateProperties = this.default_state;
        int iHashCode2 = (iHashCode + (stateProperties != null ? stateProperties.hashCode() : 0)) * 37;
        StateProperties stateProperties2 = this.toggled_state;
        int iHashCode3 = (iHashCode2 + (stateProperties2 != null ? stateProperties2.hashCode() : 0)) * 37;
        Cta cta = this.action;
        int iHashCode4 = this.card_type.hashCode() + ((this.asset_media_type.hashCode() + ((iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37)) * 37);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        MetaInfo metaInfo = this.meta_info;
        if (metaInfo != null) {
            arrayList.add("meta_info=" + metaInfo);
        }
        StateProperties stateProperties = this.default_state;
        if (stateProperties != null) {
            arrayList.add("default_state=" + stateProperties);
        }
        StateProperties stateProperties2 = this.toggled_state;
        if (stateProperties2 != null) {
            arrayList.add("toggled_state=" + stateProperties2);
        }
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        arrayList.add("asset_media_type=" + this.asset_media_type);
        arrayList.add("card_type=" + this.card_type);
        return CollectionsKt.b0(arrayList, ", ", "CardInfo{", "}", null, 56);
    }

    public CardInfo() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public CardInfo(@NotNull String str, MetaInfo metaInfo, StateProperties stateProperties, StateProperties stateProperties2, Cta cta, @NotNull CreativeType creativeType, @NotNull CardType cardType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.meta_info = metaInfo;
        this.default_state = stateProperties;
        this.toggled_state = stateProperties2;
        this.action = cta;
        this.asset_media_type = creativeType;
        this.card_type = cardType;
    }
}
