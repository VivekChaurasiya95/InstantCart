package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u000f\u0010\u000eR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PageOffset;", "Lcom/squareup/wire/Message;", "", "", "next_offset", "", "widget_offset", "next_end_point", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getNext_offset", "()Ljava/lang/String;", "getNext_end_point", "Ljava/util/Map;", "getWidget_offset", "()Ljava/util/Map;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PageOffset extends Message {

    @NotNull
    public static final ProtoAdapter<PageOffset> ADAPTER = new fh(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PageOffset.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nextEndPoint", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String next_end_point;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nextOffset", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String next_offset;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetOffset", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 1, tag = 2)
    @NotNull
    private final Map<String, String> widget_offset;

    public /* synthetic */ PageOffset(String str, Map map, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? kotlin.collections.p0.c() : map, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static PageOffset a(PageOffset pageOffset, ByteString byteString) {
        String str = pageOffset.next_offset;
        Map<String, String> map = pageOffset.widget_offset;
        String str2 = pageOffset.next_end_point;
        pageOffset.getClass();
        return new PageOffset(str, map, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PageOffset)) {
            return false;
        }
        PageOffset pageOffset = (PageOffset) obj;
        return Intrinsics.e(unknownFields(), pageOffset.unknownFields()) && Intrinsics.e(this.next_offset, pageOffset.next_offset) && Intrinsics.e(this.widget_offset, pageOffset.widget_offset) && Intrinsics.e(this.next_end_point, pageOffset.next_end_point);
    }

    @NotNull
    public final String getNext_end_point() {
        return this.next_end_point;
    }

    @NotNull
    public final String getNext_offset() {
        return this.next_offset;
    }

    @NotNull
    public final Map<String, String> getWidget_offset() {
        return this.widget_offset;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.next_end_point.hashCode() + androidx.activity.a.d(this.widget_offset, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.next_offset), 37);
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
        com.google.android.gms.internal.ads.a.v("next_offset=", Internal.sanitize(this.next_offset), arrayList);
        if (!this.widget_offset.isEmpty()) {
            com.swiggy.assure.v1.x0.A("widget_offset=", this.widget_offset, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("next_end_point=", Internal.sanitize(this.next_end_point), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "PageOffset{", "}", null, 56);
    }

    public PageOffset() {
        this(null, null, null, null, 15, null);
    }

    public PageOffset(@NotNull String str, @NotNull Map<String, String> map, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_offset = str;
        this.next_end_point = str2;
        this.widget_offset = Internal.immutableCopyOf("widget_offset", map);
    }
}
