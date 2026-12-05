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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\b\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/DidYouMean;", "Lcom/squareup/wire/Message;", "", "", "spell_correction_string", "spell_correction_highlight_pre_string", "spell_correction_highlight_post_string", "", "is_spell_corrected", "spell_corrected_query", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getSpell_correction_string", "()Ljava/lang/String;", "getSpell_correction_highlight_pre_string", "getSpell_correction_highlight_post_string", "Z", "()Z", "getSpell_corrected_query", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DidYouMean extends Message {

    @NotNull
    public static final ProtoAdapter<DidYouMean> ADAPTER = new o5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DidYouMean.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.DidYouMean", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/did_you_mean.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSpellCorrected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean is_spell_corrected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "spellCorrectedQuery", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String spell_corrected_query;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "spellCorrectionHighlightPostString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String spell_correction_highlight_post_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "spellCorrectionHighlightPreString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String spell_correction_highlight_pre_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "spellCorrectionString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String spell_correction_string;

    public /* synthetic */ DidYouMean(String str, String str2, String str3, boolean z, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static DidYouMean a(DidYouMean didYouMean, ByteString byteString) {
        String str = didYouMean.spell_correction_string;
        String str2 = didYouMean.spell_correction_highlight_pre_string;
        String str3 = didYouMean.spell_correction_highlight_post_string;
        boolean z = didYouMean.is_spell_corrected;
        String str4 = didYouMean.spell_corrected_query;
        didYouMean.getClass();
        return new DidYouMean(str, str2, str3, z, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DidYouMean)) {
            return false;
        }
        DidYouMean didYouMean = (DidYouMean) obj;
        return Intrinsics.e(unknownFields(), didYouMean.unknownFields()) && Intrinsics.e(this.spell_correction_string, didYouMean.spell_correction_string) && Intrinsics.e(this.spell_correction_highlight_pre_string, didYouMean.spell_correction_highlight_pre_string) && Intrinsics.e(this.spell_correction_highlight_post_string, didYouMean.spell_correction_highlight_post_string) && this.is_spell_corrected == didYouMean.is_spell_corrected && Intrinsics.e(this.spell_corrected_query, didYouMean.spell_corrected_query);
    }

    @NotNull
    public final String getSpell_corrected_query() {
        return this.spell_corrected_query;
    }

    @NotNull
    public final String getSpell_correction_highlight_post_string() {
        return this.spell_correction_highlight_post_string;
    }

    @NotNull
    public final String getSpell_correction_highlight_pre_string() {
        return this.spell_correction_highlight_pre_string;
    }

    @NotNull
    public final String getSpell_correction_string() {
        return this.spell_correction_string;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.spell_corrected_query.hashCode() + defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.spell_correction_string), 37, this.spell_correction_highlight_pre_string), 37, this.spell_correction_highlight_post_string), 37, this.is_spell_corrected);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_spell_corrected, reason: from getter */
    public final boolean getIs_spell_corrected() {
        return this.is_spell_corrected;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("spell_correction_string=", Internal.sanitize(this.spell_correction_string), arrayList);
        com.google.android.gms.internal.ads.a.v("spell_correction_highlight_pre_string=", Internal.sanitize(this.spell_correction_highlight_pre_string), arrayList);
        com.google.android.gms.internal.ads.a.v("spell_correction_highlight_post_string=", Internal.sanitize(this.spell_correction_highlight_post_string), arrayList);
        com.appsflyer.internal.k.y("is_spell_corrected=", arrayList, this.is_spell_corrected);
        com.google.android.gms.internal.ads.a.v("spell_corrected_query=", Internal.sanitize(this.spell_corrected_query), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DidYouMean{", "}", null, 56);
    }

    public DidYouMean() {
        this(null, null, null, false, null, null, 63, null);
    }

    public DidYouMean(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.spell_correction_string = str;
        this.spell_correction_highlight_pre_string = str2;
        this.spell_correction_highlight_post_string = str3;
        this.is_spell_corrected = z;
        this.spell_corrected_query = str4;
    }
}
