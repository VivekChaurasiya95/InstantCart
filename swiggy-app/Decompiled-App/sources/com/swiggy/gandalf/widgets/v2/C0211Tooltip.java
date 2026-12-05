package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.swiggy.gandalf.widgets.v2.Tooltip, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Tooltip;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "", "frequency", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ILokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "I", "getFrequency", "()I", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class C0211Tooltip extends Message {

    @NotNull
    public static final ProtoAdapter<C0211Tooltip> ADAPTER = new tp(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(C0211Tooltip.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Tooltip", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/filter_sort.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int frequency;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public /* synthetic */ C0211Tooltip(String str, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static C0211Tooltip a(C0211Tooltip c0211Tooltip, ByteString byteString) {
        String str = c0211Tooltip.title;
        int i2 = c0211Tooltip.frequency;
        c0211Tooltip.getClass();
        return new C0211Tooltip(str, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0211Tooltip)) {
            return false;
        }
        C0211Tooltip c0211Tooltip = (C0211Tooltip) obj;
        return Intrinsics.e(unknownFields(), c0211Tooltip.unknownFields()) && Intrinsics.e(this.title, c0211Tooltip.title) && this.frequency == c0211Tooltip.frequency;
    }

    public final int getFrequency() {
        return this.frequency;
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
        int iHashCode = Integer.hashCode(this.frequency) + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title);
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
        com.appsflyer.internal.k.q(this.frequency, "frequency=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Tooltip{", "}", null, 56);
    }

    public C0211Tooltip() {
        this(null, 0, null, 7, null);
    }

    public C0211Tooltip(@NotNull String str, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.frequency = i2;
    }
}
