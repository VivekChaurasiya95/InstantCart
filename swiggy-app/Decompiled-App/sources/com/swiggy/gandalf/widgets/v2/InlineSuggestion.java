package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InlineSuggestion;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "suggestion_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "prefix_icon", "suffix_icon", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSuggestion_text", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/lang/String;", "getPrefix_icon", "()Ljava/lang/String;", "getSuffix_icon", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InlineSuggestion extends Message {

    @NotNull
    public static final ProtoAdapter<InlineSuggestion> ADAPTER = new ob(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InlineSuggestion.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.InlineSuggestion", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/global_auto_suggestion.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "prefixIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String prefix_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "suffixIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String suffix_icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "suggestionText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo suggestion_text;

    public /* synthetic */ InlineSuggestion(TextInfo textInfo, Cta cta, String str, String str2, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static InlineSuggestion a(InlineSuggestion inlineSuggestion, TextInfo textInfo, Cta cta, Analytics analytics, ByteString byteString) {
        String str = inlineSuggestion.prefix_icon;
        String str2 = inlineSuggestion.suffix_icon;
        inlineSuggestion.getClass();
        return new InlineSuggestion(textInfo, cta, str, str2, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InlineSuggestion)) {
            return false;
        }
        InlineSuggestion inlineSuggestion = (InlineSuggestion) obj;
        return Intrinsics.e(unknownFields(), inlineSuggestion.unknownFields()) && Intrinsics.e(this.suggestion_text, inlineSuggestion.suggestion_text) && Intrinsics.e(this.cta, inlineSuggestion.cta) && Intrinsics.e(this.prefix_icon, inlineSuggestion.prefix_icon) && Intrinsics.e(this.suffix_icon, inlineSuggestion.suffix_icon) && Intrinsics.e(this.analytics, inlineSuggestion.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getPrefix_icon() {
        return this.prefix_icon;
    }

    @NotNull
    public final String getSuffix_icon() {
        return this.suffix_icon;
    }

    public final TextInfo getSuggestion_text() {
        return this.suggestion_text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.suggestion_text;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iB = defpackage.w.b(defpackage.w.b((iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.prefix_icon), 37, this.suffix_icon);
        Analytics analytics = this.analytics;
        int iHashCode3 = iB + (analytics != null ? analytics.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TextInfo textInfo = this.suggestion_text;
        if (textInfo != null) {
            h.z("suggestion_text=", textInfo, arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("prefix_icon=", Internal.sanitize(this.prefix_icon), arrayList);
        com.google.android.gms.internal.ads.a.v("suffix_icon=", Internal.sanitize(this.suffix_icon), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "InlineSuggestion{", "}", null, 56);
    }

    public InlineSuggestion() {
        this(null, null, null, null, null, null, 63, null);
    }

    public InlineSuggestion(TextInfo textInfo, Cta cta, @NotNull String str, @NotNull String str2, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.suggestion_text = textInfo;
        this.cta = cta;
        this.prefix_icon = str;
        this.suffix_icon = str2;
        this.analytics = analytics;
    }
}
