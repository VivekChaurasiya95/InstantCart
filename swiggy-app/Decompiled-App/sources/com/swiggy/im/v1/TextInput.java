package com.swiggy.im.v1;

import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\t\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/im/v1/TextInput;", "Lcom/squareup/wire/Message;", "", "", Constants.ScionAnalytics.PARAM_LABEL, ComposeSessionReplayConstants.CSS.PLACEHOLDER, "Lcom/swiggy/im/v1/InputType;", "input_type", "", "is_optional", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/InputType;ZLokio/ByteString;)V", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "getPlaceholder", "Lcom/swiggy/im/v1/InputType;", "getInput_type", "()Lcom/swiggy/im/v1/InputType;", "Z", "()Z", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextInput extends Message {

    @NotNull
    public static final ProtoAdapter<TextInput> ADAPTER = new l5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextInput.class), "type.googleapis.com/swiggy.im.v1.TextInput", Syntax.PROTO_3, null, "swiggy/im/v1/customize_item_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.InputType#ADAPTER", jsonName = "inputType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final InputType input_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isOptional", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean is_optional;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String placeholder;

    public /* synthetic */ TextInput(String str, String str2, InputType inputType, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? InputType.INPUT_TYPE_INVALID.INSTANCE : inputType, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static TextInput a(TextInput textInput, ByteString byteString) {
        String str = textInput.label;
        String str2 = textInput.placeholder;
        InputType inputType = textInput.input_type;
        boolean z = textInput.is_optional;
        textInput.getClass();
        return new TextInput(str, str2, inputType, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextInput)) {
            return false;
        }
        TextInput textInput = (TextInput) obj;
        return Intrinsics.e(unknownFields(), textInput.unknownFields()) && Intrinsics.e(this.label, textInput.label) && Intrinsics.e(this.placeholder, textInput.placeholder) && Intrinsics.e(this.input_type, textInput.input_type) && this.is_optional == textInput.is_optional;
    }

    @NotNull
    public final InputType getInput_type() {
        return this.input_type;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.is_optional) + ((this.input_type.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.label), 37, this.placeholder)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_optional, reason: from getter */
    public final boolean getIs_optional() {
        return this.is_optional;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("label=", Internal.sanitize(this.label), arrayList);
        com.google.android.gms.internal.ads.a.v("placeholder=", Internal.sanitize(this.placeholder), arrayList);
        arrayList.add("input_type=" + this.input_type);
        com.appsflyer.internal.k.y("is_optional=", arrayList, this.is_optional);
        return CollectionsKt.b0(arrayList, ", ", "TextInput{", "}", null, 56);
    }

    public TextInput() {
        this(null, null, null, false, null, 31, null);
    }

    public TextInput(@NotNull String str, @NotNull String str2, @NotNull InputType inputType, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.label = str;
        this.placeholder = str2;
        this.input_type = inputType;
        this.is_optional = z;
    }
}
