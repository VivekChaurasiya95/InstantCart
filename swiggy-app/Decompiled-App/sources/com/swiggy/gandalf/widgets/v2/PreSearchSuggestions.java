package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PreSearchSuggestions;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "", "Lcom/swiggy/gandalf/widgets/v2/Suggestions;", "suggestions", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "business_line", "", "suggestion_text_truncate_limit", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;ILokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "getBusiness_line", "()Lcom/swiggy/platform/shared/marketplace/v1/BusinessLine;", "I", "getSuggestion_text_truncate_limit", "()I", "Ljava/util/List;", "getSuggestions", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PreSearchSuggestions extends Message {

    @NotNull
    public static final ProtoAdapter<PreSearchSuggestions> ADAPTER = new ni(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PreSearchSuggestions.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PreSearchSuggestions", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/pre_search_suggestions.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.platform.shared.marketplace.v1.BusinessLine#ADAPTER", jsonName = "businessLine", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final BusinessLine business_line;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "suggestionTextTruncateLimit", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int suggestion_text_truncate_limit;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Suggestions#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Suggestions> suggestions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public PreSearchSuggestions(String str, List list, BusinessLine businessLine, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? EmptyList.f87280a : list, (i3 & 4) != 0 ? BusinessLine.BUSINESS_LINE_INVALID.INSTANCE : businessLine, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static PreSearchSuggestions a(PreSearchSuggestions preSearchSuggestions, List list, ByteString byteString) {
        String str = preSearchSuggestions.title;
        BusinessLine businessLine = preSearchSuggestions.business_line;
        int i2 = preSearchSuggestions.suggestion_text_truncate_limit;
        preSearchSuggestions.getClass();
        return new PreSearchSuggestions(str, list, businessLine, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PreSearchSuggestions)) {
            return false;
        }
        PreSearchSuggestions preSearchSuggestions = (PreSearchSuggestions) obj;
        return Intrinsics.e(unknownFields(), preSearchSuggestions.unknownFields()) && Intrinsics.e(this.title, preSearchSuggestions.title) && Intrinsics.e(this.suggestions, preSearchSuggestions.suggestions) && Intrinsics.e(this.business_line, preSearchSuggestions.business_line) && this.suggestion_text_truncate_limit == preSearchSuggestions.suggestion_text_truncate_limit;
    }

    @NotNull
    public final BusinessLine getBusiness_line() {
        return this.business_line;
    }

    public final int getSuggestion_text_truncate_limit() {
        return this.suggestion_text_truncate_limit;
    }

    @NotNull
    public final List<Suggestions> getSuggestions() {
        return this.suggestions;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.suggestion_text_truncate_limit) + ((this.business_line.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.suggestions)) * 37);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        if (!this.suggestions.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("suggestions=", arrayList, this.suggestions);
        }
        arrayList.add("business_line=" + this.business_line);
        com.appsflyer.internal.k.q(this.suggestion_text_truncate_limit, "suggestion_text_truncate_limit=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PreSearchSuggestions{", "}", null, 56);
    }

    public PreSearchSuggestions() {
        this(null, null, null, 0, null, 31, null);
    }

    public PreSearchSuggestions(@NotNull String str, @NotNull List<Suggestions> list, @NotNull BusinessLine businessLine, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.business_line = businessLine;
        this.suggestion_text_truncate_limit = i2;
        this.suggestions = Internal.immutableCopyOf("suggestions", list);
    }
}
