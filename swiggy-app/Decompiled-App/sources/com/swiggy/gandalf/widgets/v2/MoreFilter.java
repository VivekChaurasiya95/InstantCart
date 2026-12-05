package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MoreFilter;", "Lcom/squareup/wire/Message;", "", "", Constants.ScionAnalytics.PARAM_LABEL, ComposeSessionReplayConstants.CSS.PLACEHOLDER, "icon", "", "threshold", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLokio/ByteString;)V", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "getPlaceholder", "getIcon", "J", "getThreshold", "()J", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MoreFilter extends Message {

    @NotNull
    public static final ProtoAdapter<MoreFilter> ADAPTER = new ef(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MoreFilter.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MoreFilter", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/filter_sort.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String placeholder;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final long threshold;

    public /* synthetic */ MoreFilter(String str, String str2, String str3, long j2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? 0L : j2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static MoreFilter a(MoreFilter moreFilter, ByteString byteString) {
        String str = moreFilter.label;
        String str2 = moreFilter.placeholder;
        String str3 = moreFilter.icon;
        long j2 = moreFilter.threshold;
        moreFilter.getClass();
        return new MoreFilter(str, str2, str3, j2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MoreFilter)) {
            return false;
        }
        MoreFilter moreFilter = (MoreFilter) obj;
        return Intrinsics.e(unknownFields(), moreFilter.unknownFields()) && Intrinsics.e(this.label, moreFilter.label) && Intrinsics.e(this.placeholder, moreFilter.placeholder) && Intrinsics.e(this.icon, moreFilter.icon) && this.threshold == moreFilter.threshold;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final long getThreshold() {
        return this.threshold;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Long.hashCode(this.threshold) + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.label), 37, this.placeholder), 37, this.icon);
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
        com.google.android.gms.internal.ads.a.v("label=", Internal.sanitize(this.label), arrayList);
        com.google.android.gms.internal.ads.a.v("placeholder=", Internal.sanitize(this.placeholder), arrayList);
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        com.google.android.gms.internal.ads.a.o(this.threshold, "threshold=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "MoreFilter{", "}", null, 56);
    }

    public MoreFilter() {
        this(null, null, null, 0L, null, 31, null);
    }

    public MoreFilter(@NotNull String str, @NotNull String str2, @NotNull String str3, long j2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.label = str;
        this.placeholder = str2;
        this.icon = str3;
        this.threshold = j2;
    }
}
