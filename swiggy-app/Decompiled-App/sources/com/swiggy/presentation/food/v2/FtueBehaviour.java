package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/FtueBehaviour;", "Lcom/squareup/wire/Message;", "", "", "enabled", "should_auto_scroll", "Lokio/ByteString;", "unknownFields", "<init>", "(ZZLokio/ByteString;)V", "Z", "getEnabled", "()Z", "getShould_auto_scroll", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FtueBehaviour extends Message {

    @NotNull
    public static final ProtoAdapter<FtueBehaviour> ADAPTER = new q4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FtueBehaviour.class), "type.googleapis.com/swiggy.presentation.food.v2.FtueBehaviour", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_veg_filter_and_badge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "shouldAutoScroll", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean should_auto_scroll;

    public /* synthetic */ FtueBehaviour(boolean z, boolean z2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static FtueBehaviour a(FtueBehaviour ftueBehaviour, ByteString byteString) {
        boolean z = ftueBehaviour.enabled;
        boolean z2 = ftueBehaviour.should_auto_scroll;
        ftueBehaviour.getClass();
        return new FtueBehaviour(z, z2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FtueBehaviour)) {
            return false;
        }
        FtueBehaviour ftueBehaviour = (FtueBehaviour) obj;
        return Intrinsics.e(unknownFields(), ftueBehaviour.unknownFields()) && this.enabled == ftueBehaviour.enabled && this.should_auto_scroll == ftueBehaviour.should_auto_scroll;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final boolean getShould_auto_scroll() {
        return this.should_auto_scroll;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.should_auto_scroll) + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.enabled);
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
        com.appsflyer.internal.k.y("enabled=", arrayList, this.enabled);
        com.appsflyer.internal.k.y("should_auto_scroll=", arrayList, this.should_auto_scroll);
        return CollectionsKt.b0(arrayList, ", ", "FtueBehaviour{", "}", null, 56);
    }

    public FtueBehaviour() {
        this(false, false, null, 7, null);
    }

    public FtueBehaviour(boolean z, boolean z2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.enabled = z;
        this.should_auto_scroll = z2;
    }
}
