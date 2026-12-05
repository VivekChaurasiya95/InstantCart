package com.swiggy.im.v1;

import com.google.firebase.messaging.Constants;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0006\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/swiggy/im/v1/RadioInput;", "Lcom/squareup/wire/Message;", "", "", Constants.ScionAnalytics.PARAM_LABEL, "", "is_selected", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ZLokio/ByteString;)V", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Z", "()Z", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RadioInput extends Message {

    @NotNull
    public static final ProtoAdapter<RadioInput> ADAPTER = new c4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RadioInput.class), "type.googleapis.com/swiggy.im.v1.RadioInput", Syntax.PROTO_3, null, "swiggy/im/v1/customize_item_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean is_selected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String label;

    public /* synthetic */ RadioInput(String str, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static RadioInput a(RadioInput radioInput, ByteString byteString) {
        String str = radioInput.label;
        boolean z = radioInput.is_selected;
        radioInput.getClass();
        return new RadioInput(str, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RadioInput)) {
            return false;
        }
        RadioInput radioInput = (RadioInput) obj;
        return Intrinsics.e(unknownFields(), radioInput.unknownFields()) && Intrinsics.e(this.label, radioInput.label) && this.is_selected == radioInput.is_selected;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.is_selected) + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.label);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_selected, reason: from getter */
    public final boolean getIs_selected() {
        return this.is_selected;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("label=", Internal.sanitize(this.label), arrayList);
        com.appsflyer.internal.k.y("is_selected=", arrayList, this.is_selected);
        return CollectionsKt.b0(arrayList, ", ", "RadioInput{", "}", null, 56);
    }

    public RadioInput() {
        this(null, false, null, 7, null);
    }

    public RadioInput(@NotNull String str, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.label = str;
        this.is_selected = z;
    }
}
