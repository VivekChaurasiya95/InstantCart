package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Suggestion;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/CreativeInfo;", "prefix_icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CreativeInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/CreativeInfo;", "getPrefix_icon", "()Lcom/swiggy/gandalf/widgets/v2/CreativeInfo;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Suggestion extends Message {

    @NotNull
    public static final ProtoAdapter<Suggestion> ADAPTER = new in(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Suggestion.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Suggestion", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/search_bar_suggestions.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeInfo#ADAPTER", jsonName = "prefixIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final CreativeInfo prefix_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    public /* synthetic */ Suggestion(String str, CreativeInfo creativeInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : creativeInfo, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static Suggestion a(Suggestion suggestion, CreativeInfo creativeInfo, ByteString byteString) {
        String str = suggestion.text;
        suggestion.getClass();
        return new Suggestion(str, creativeInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Suggestion)) {
            return false;
        }
        Suggestion suggestion = (Suggestion) obj;
        return Intrinsics.e(unknownFields(), suggestion.unknownFields()) && Intrinsics.e(this.text, suggestion.text) && Intrinsics.e(this.prefix_icon, suggestion.prefix_icon);
    }

    public final CreativeInfo getPrefix_icon() {
        return this.prefix_icon;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
        CreativeInfo creativeInfo = this.prefix_icon;
        int iHashCode = iB + (creativeInfo != null ? creativeInfo.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        CreativeInfo creativeInfo = this.prefix_icon;
        if (creativeInfo != null) {
            arrayList.add("prefix_icon=" + creativeInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "Suggestion{", "}", null, 56);
    }

    public Suggestion() {
        this(null, null, null, 7, null);
    }

    public Suggestion(@NotNull String str, CreativeInfo creativeInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.prefix_icon = creativeInfo;
    }
}
