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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\u0004\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Serviceability;", "Lcom/squareup/wire/Message;", "", "", "is_serviceable", "", EntityTileTextContainer.TITLE, "subtitle", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Z", "()Z", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Serviceability extends Message {

    @NotNull
    public static final ProtoAdapter<Serviceability> ADAPTER = new ml(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Serviceability.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Serviceability", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/irctc_header.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isServiceable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean is_serviceable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public /* synthetic */ Serviceability(boolean z, String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static Serviceability a(Serviceability serviceability, ByteString byteString) {
        boolean z = serviceability.is_serviceable;
        String str = serviceability.title;
        String str2 = serviceability.subtitle;
        serviceability.getClass();
        return new Serviceability(z, str, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Serviceability)) {
            return false;
        }
        Serviceability serviceability = (Serviceability) obj;
        return Intrinsics.e(unknownFields(), serviceability.unknownFields()) && this.is_serviceable == serviceability.is_serviceable && Intrinsics.e(this.title, serviceability.title) && Intrinsics.e(this.subtitle, serviceability.subtitle);
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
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
        int iHashCode = this.subtitle.hashCode() + defpackage.w.b(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_serviceable), 37, this.title);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_serviceable, reason: from getter */
    public final boolean getIs_serviceable() {
        return this.is_serviceable;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("is_serviceable=", arrayList, this.is_serviceable);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Serviceability{", "}", null, 56);
    }

    public Serviceability() {
        this(false, null, null, null, 15, null);
    }

    public Serviceability(boolean z, @NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_serviceable = z;
        this.title = str;
        this.subtitle = str2;
    }
}
