package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AutoHide;", "Lcom/squareup/wire/Message;", "", "", "hide", "", "duration", "Lokio/ByteString;", "unknownFields", "<init>", "(ZILokio/ByteString;)V", "Z", "getHide", "()Z", "I", "getDuration", "()I", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AutoHide extends Message {

    @NotNull
    public static final ProtoAdapter<AutoHide> ADAPTER = new i0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AutoHide.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.AutoHide", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/auto_hide.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean hide;

    public /* synthetic */ AutoHide(boolean z, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static AutoHide a(AutoHide autoHide, ByteString byteString) {
        boolean z = autoHide.hide;
        int i2 = autoHide.duration;
        autoHide.getClass();
        return new AutoHide(z, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AutoHide)) {
            return false;
        }
        AutoHide autoHide = (AutoHide) obj;
        return Intrinsics.e(unknownFields(), autoHide.unknownFields()) && this.hide == autoHide.hide && this.duration == autoHide.duration;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final boolean getHide() {
        return this.hide;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.duration) + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.hide);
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
        com.appsflyer.internal.k.y("hide=", arrayList, this.hide);
        com.appsflyer.internal.k.q(this.duration, "duration=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "AutoHide{", "}", null, 56);
    }

    public AutoHide() {
        this(false, 0, null, 7, null);
    }

    public AutoHide(boolean z, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.hide = z;
        this.duration = i2;
    }
}
