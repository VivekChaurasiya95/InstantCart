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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Icon;", "Lcom/squareup/wire/Message;", "", "", "id", "color", "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "size", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getColor", "Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "getSize", "()Lcom/swiggy/gandalf/widgets/v2/Container$ContainerSize;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Icon extends Message {

    @NotNull
    public static final ProtoAdapter<Icon> ADAPTER = new na(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Icon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Icon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/text_chart.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Container$ContainerSize#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Container.ContainerSize size;

    public /* synthetic */ Icon(String str, String str2, Container.ContainerSize containerSize, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : containerSize, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static Icon a(Icon icon, Container.ContainerSize containerSize, ByteString byteString) {
        String str = icon.id;
        String str2 = icon.color;
        icon.getClass();
        return new Icon(str, str2, containerSize, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Icon)) {
            return false;
        }
        Icon icon = (Icon) obj;
        return Intrinsics.e(unknownFields(), icon.unknownFields()) && Intrinsics.e(this.id, icon.id) && Intrinsics.e(this.color, icon.color) && Intrinsics.e(this.size, icon.size);
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Container.ContainerSize getSize() {
        return this.size;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.color);
        Container.ContainerSize containerSize = this.size;
        int iHashCode = iB + (containerSize != null ? containerSize.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("color=", Internal.sanitize(this.color), arrayList);
        Container.ContainerSize containerSize = this.size;
        if (containerSize != null) {
            arrayList.add("size=" + containerSize);
        }
        return CollectionsKt.b0(arrayList, ", ", "Icon{", "}", null, 56);
    }

    public Icon() {
        this(null, null, null, null, 15, null);
    }

    public Icon(@NotNull String str, @NotNull String str2, Container.ContainerSize containerSize, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.color = str2;
        this.size = containerSize;
    }
}
