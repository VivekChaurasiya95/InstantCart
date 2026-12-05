package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0006\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/swiggy/presentation/food/v2/OOSTile;", "Lcom/squareup/wire/Message;", "", "", "icon_id", "", "is_enabled", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ZLokio/ByteString;)V", "Ljava/lang/String;", "getIcon_id", "()Ljava/lang/String;", "Z", "()Z", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OOSTile extends Message {

    @NotNull
    public static final ProtoAdapter<OOSTile> ADAPTER = new t7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OOSTile.class), "type.googleapis.com/swiggy.presentation.food.v2.OOSTile", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/item_category.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String icon_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean is_enabled;

    public /* synthetic */ OOSTile(String str, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static OOSTile a(OOSTile oOSTile, ByteString byteString) {
        String str = oOSTile.icon_id;
        boolean z = oOSTile.is_enabled;
        oOSTile.getClass();
        return new OOSTile(str, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OOSTile)) {
            return false;
        }
        OOSTile oOSTile = (OOSTile) obj;
        return Intrinsics.e(unknownFields(), oOSTile.unknownFields()) && Intrinsics.e(this.icon_id, oOSTile.icon_id) && this.is_enabled == oOSTile.is_enabled;
    }

    @NotNull
    public final String getIcon_id() {
        return this.icon_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.is_enabled) + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon_id);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_enabled, reason: from getter */
    public final boolean getIs_enabled() {
        return this.is_enabled;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("icon_id=", Internal.sanitize(this.icon_id), arrayList);
        com.appsflyer.internal.k.y("is_enabled=", arrayList, this.is_enabled);
        return CollectionsKt.b0(arrayList, ", ", "OOSTile{", "}", null, 56);
    }

    public OOSTile() {
        this(null, false, null, 7, null);
    }

    public OOSTile(@NotNull String str, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon_id = str;
        this.is_enabled = z;
    }
}
