package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestionList;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/GlobalAutoSuggestion;", "suggestion_list", "Lcom/swiggy/gandalf/widgets/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Style;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Style;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/Style;", "Ljava/util/List;", "getSuggestion_list", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GlobalAutoSuggestionList extends Message {

    @NotNull
    public static final ProtoAdapter<GlobalAutoSuggestionList> ADAPTER = new c9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GlobalAutoSuggestionList.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.GlobalAutoSuggestionList", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/global_auto_suggestion.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Style style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestion#ADAPTER", jsonName = "suggestionList", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<GlobalAutoSuggestion> suggestion_list;

    public GlobalAutoSuggestionList(List list, Style style, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : style, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GlobalAutoSuggestionList)) {
            return false;
        }
        GlobalAutoSuggestionList globalAutoSuggestionList = (GlobalAutoSuggestionList) obj;
        return Intrinsics.e(unknownFields(), globalAutoSuggestionList.unknownFields()) && Intrinsics.e(this.suggestion_list, globalAutoSuggestionList.suggestion_list) && Intrinsics.e(this.style, globalAutoSuggestionList.style);
    }

    public final Style getStyle() {
        return this.style;
    }

    @NotNull
    public final List<GlobalAutoSuggestion> getSuggestion_list() {
        return this.suggestion_list;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.suggestion_list);
        Style style = this.style;
        int iHashCode = iD + (style != null ? style.hashCode() : 0);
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
        if (!this.suggestion_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("suggestion_list=", arrayList, this.suggestion_list);
        }
        Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        return CollectionsKt.b0(arrayList, ", ", "GlobalAutoSuggestionList{", "}", null, 56);
    }

    public GlobalAutoSuggestionList(@NotNull List<GlobalAutoSuggestion> list, Style style, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.style = style;
        this.suggestion_list = Internal.immutableCopyOf("suggestion_list", list);
    }

    public GlobalAutoSuggestionList() {
        this(null, null, null, 7, null);
    }
}
