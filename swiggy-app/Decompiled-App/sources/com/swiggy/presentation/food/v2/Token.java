package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/Token;", "Lcom/squareup/wire/Message;", "", "", "value_", "Lcom/swiggy/presentation/food/v2/TokenType;", "type", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextStyle;", "text_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/TokenType;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getValue_", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/TokenType;", "getType", "()Lcom/swiggy/presentation/food/v2/TokenType;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextStyle;", "getText_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$TextStyle;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Token extends Message {

    @NotNull
    public static final ProtoAdapter<Token> ADAPTER = new dd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Token.class), "type.googleapis.com/swiggy.presentation.food.v2.Token", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/spannable_text.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$TextStyle#ADAPTER", jsonName = "textStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ImageInfoLayoutCard.TextStyle text_style;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TokenType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final TokenType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "value", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String value_;

    public /* synthetic */ Token(String str, TokenType tokenType, ImageInfoLayoutCard.TextStyle textStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? TokenType.TOKEN_TYPE_INVALID.INSTANCE : tokenType, (i2 & 4) != 0 ? null : textStyle, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static Token a(Token token, ImageInfoLayoutCard.TextStyle textStyle, ByteString byteString) {
        String str = token.value_;
        TokenType tokenType = token.type;
        token.getClass();
        return new Token(str, tokenType, textStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Token)) {
            return false;
        }
        Token token = (Token) obj;
        return Intrinsics.e(unknownFields(), token.unknownFields()) && Intrinsics.e(this.value_, token.value_) && Intrinsics.e(this.type, token.type) && Intrinsics.e(this.text_style, token.text_style);
    }

    public final ImageInfoLayoutCard.TextStyle getText_style() {
        return this.text_style;
    }

    @NotNull
    public final TokenType getType() {
        return this.type;
    }

    @NotNull
    public final String getValue_() {
        return this.value_;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.type.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.value_)) * 37;
        ImageInfoLayoutCard.TextStyle textStyle = this.text_style;
        int iHashCode2 = iHashCode + (textStyle != null ? textStyle.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("value_=", Internal.sanitize(this.value_), arrayList);
        arrayList.add("type=" + this.type);
        ImageInfoLayoutCard.TextStyle textStyle = this.text_style;
        if (textStyle != null) {
            arrayList.add("text_style=" + textStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "Token{", "}", null, 56);
    }

    public Token() {
        this(null, null, null, null, 15, null);
    }

    public Token(@NotNull String str, @NotNull TokenType tokenType, ImageInfoLayoutCard.TextStyle textStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.value_ = str;
        this.type = tokenType;
        this.text_style = textStyle;
    }
}
