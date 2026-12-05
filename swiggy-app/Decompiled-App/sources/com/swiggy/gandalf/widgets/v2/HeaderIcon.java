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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/HeaderIcon;", "Lcom/squareup/wire/Message;", "", "", "heading_prefix_icon", "heading_suffix_icon", "sub_heading_prefix_icon", "sub_heading_suffix_icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getHeading_prefix_icon", "()Ljava/lang/String;", "getHeading_suffix_icon", "getSub_heading_prefix_icon", "getSub_heading_suffix_icon", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HeaderIcon extends Message {

    @NotNull
    public static final ProtoAdapter<HeaderIcon> ADAPTER = new ca(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HeaderIcon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.HeaderIcon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/header.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headingPrefixIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String heading_prefix_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headingSuffixIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String heading_suffix_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subHeadingPrefixIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String sub_heading_prefix_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subHeadingSuffixIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String sub_heading_suffix_icon;

    public /* synthetic */ HeaderIcon(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static HeaderIcon a(HeaderIcon headerIcon, ByteString byteString) {
        String str = headerIcon.heading_prefix_icon;
        String str2 = headerIcon.heading_suffix_icon;
        String str3 = headerIcon.sub_heading_prefix_icon;
        String str4 = headerIcon.sub_heading_suffix_icon;
        headerIcon.getClass();
        return new HeaderIcon(str, str2, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeaderIcon)) {
            return false;
        }
        HeaderIcon headerIcon = (HeaderIcon) obj;
        return Intrinsics.e(unknownFields(), headerIcon.unknownFields()) && Intrinsics.e(this.heading_prefix_icon, headerIcon.heading_prefix_icon) && Intrinsics.e(this.heading_suffix_icon, headerIcon.heading_suffix_icon) && Intrinsics.e(this.sub_heading_prefix_icon, headerIcon.sub_heading_prefix_icon) && Intrinsics.e(this.sub_heading_suffix_icon, headerIcon.sub_heading_suffix_icon);
    }

    @NotNull
    public final String getHeading_prefix_icon() {
        return this.heading_prefix_icon;
    }

    @NotNull
    public final String getHeading_suffix_icon() {
        return this.heading_suffix_icon;
    }

    @NotNull
    public final String getSub_heading_prefix_icon() {
        return this.sub_heading_prefix_icon;
    }

    @NotNull
    public final String getSub_heading_suffix_icon() {
        return this.sub_heading_suffix_icon;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.sub_heading_suffix_icon.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.heading_prefix_icon), 37, this.heading_suffix_icon), 37, this.sub_heading_prefix_icon);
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
        com.google.android.gms.internal.ads.a.v("heading_prefix_icon=", Internal.sanitize(this.heading_prefix_icon), arrayList);
        com.google.android.gms.internal.ads.a.v("heading_suffix_icon=", Internal.sanitize(this.heading_suffix_icon), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_heading_prefix_icon=", Internal.sanitize(this.sub_heading_prefix_icon), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_heading_suffix_icon=", Internal.sanitize(this.sub_heading_suffix_icon), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "HeaderIcon{", "}", null, 56);
    }

    public HeaderIcon() {
        this(null, null, null, null, null, 31, null);
    }

    public HeaderIcon(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.heading_prefix_icon = str;
        this.heading_suffix_icon = str2;
        this.sub_heading_prefix_icon = str3;
        this.sub_heading_suffix_icon = str4;
    }
}
