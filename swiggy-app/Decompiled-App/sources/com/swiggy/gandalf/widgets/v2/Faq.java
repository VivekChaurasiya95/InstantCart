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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Faq;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "sub_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "hyper_link", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getSub_text", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getHyper_link", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Faq extends Message {

    @NotNull
    public static final ProtoAdapter<Faq> ADAPTER = new h7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Faq.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Faq", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/swiggy_one_faqs.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "hyperLink", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta hyper_link;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String sub_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    public /* synthetic */ Faq(String str, String str2, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static Faq a(Faq faq, Cta cta, ByteString byteString) {
        String str = faq.text;
        String str2 = faq.sub_text;
        faq.getClass();
        return new Faq(str, str2, cta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Faq)) {
            return false;
        }
        Faq faq = (Faq) obj;
        return Intrinsics.e(unknownFields(), faq.unknownFields()) && Intrinsics.e(this.text, faq.text) && Intrinsics.e(this.sub_text, faq.sub_text) && Intrinsics.e(this.hyper_link, faq.hyper_link);
    }

    public final Cta getHyper_link() {
        return this.hyper_link;
    }

    @NotNull
    public final String getSub_text() {
        return this.sub_text;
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
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text), 37, this.sub_text);
        Cta cta = this.hyper_link;
        int iHashCode = iB + (cta != null ? cta.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("sub_text=", Internal.sanitize(this.sub_text), arrayList);
        Cta cta = this.hyper_link;
        if (cta != null) {
            com.appsflyer.internal.k.u("hyper_link=", cta, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "Faq{", "}", null, 56);
    }

    public Faq() {
        this(null, null, null, null, 15, null);
    }

    public Faq(@NotNull String str, @NotNull String str2, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.sub_text = str2;
        this.hyper_link = cta;
    }
}
