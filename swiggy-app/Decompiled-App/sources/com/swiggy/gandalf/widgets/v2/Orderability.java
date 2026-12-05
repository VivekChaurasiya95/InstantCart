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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Orderability;", "Lcom/squareup/wire/Message;", "", "", "serviceability", "availability", "", "delivery_time", "Lcom/swiggy/gandalf/widgets/v2/IconType;", "icon_type", "Lokio/ByteString;", "unknownFields", "<init>", "(ZZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/IconType;Lokio/ByteString;)V", "Z", "getServiceability", "()Z", "getAvailability", "Ljava/lang/String;", "getDelivery_time", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/IconType;", "getIcon_type", "()Lcom/swiggy/gandalf/widgets/v2/IconType;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Orderability extends Message {

    @NotNull
    public static final ProtoAdapter<Orderability> ADAPTER = new bh(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Orderability.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Orderability", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/global_auto_suggestion.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean availability;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "deliveryTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String delivery_time;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.IconType#ADAPTER", jsonName = "iconType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final IconType icon_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean serviceability;

    public /* synthetic */ Orderability(boolean z, boolean z2, String str, IconType iconType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? IconType.ICON_TYPE_INVALID.INSTANCE : iconType, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static Orderability a(Orderability orderability, ByteString byteString) {
        boolean z = orderability.serviceability;
        boolean z2 = orderability.availability;
        String str = orderability.delivery_time;
        IconType iconType = orderability.icon_type;
        orderability.getClass();
        return new Orderability(z, z2, str, iconType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Orderability)) {
            return false;
        }
        Orderability orderability = (Orderability) obj;
        return Intrinsics.e(unknownFields(), orderability.unknownFields()) && this.serviceability == orderability.serviceability && this.availability == orderability.availability && Intrinsics.e(this.delivery_time, orderability.delivery_time) && Intrinsics.e(this.icon_type, orderability.icon_type);
    }

    public final boolean getAvailability() {
        return this.availability;
    }

    @NotNull
    public final String getDelivery_time() {
        return this.delivery_time;
    }

    @NotNull
    public final IconType getIcon_type() {
        return this.icon_type;
    }

    public final boolean getServiceability() {
        return this.serviceability;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.icon_type.hashCode() + defpackage.w.b(defpackage.w.c(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.serviceability), 37, this.availability), 37, this.delivery_time);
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
        com.appsflyer.internal.k.y("serviceability=", arrayList, this.serviceability);
        com.appsflyer.internal.k.y("availability=", arrayList, this.availability);
        com.google.android.gms.internal.ads.a.v("delivery_time=", Internal.sanitize(this.delivery_time), arrayList);
        arrayList.add("icon_type=" + this.icon_type);
        return CollectionsKt.b0(arrayList, ", ", "Orderability{", "}", null, 56);
    }

    public Orderability() {
        this(false, false, null, null, null, 31, null);
    }

    public Orderability(boolean z, boolean z2, @NotNull String str, @NotNull IconType iconType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.serviceability = z;
        this.availability = z2;
        this.delivery_time = str;
        this.icon_type = iconType;
    }
}
