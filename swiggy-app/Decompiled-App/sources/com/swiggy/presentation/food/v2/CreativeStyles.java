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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/food/v2/CreativeStyles;", "Lcom/squareup/wire/Message;", "", "", "adaptive", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLokio/ByteString;)V", "Z", "getAdaptive", "()Z", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CreativeStyles extends Message {

    @NotNull
    public static final ProtoAdapter<CreativeStyles> ADAPTER = new n1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CreativeStyles.class), "type.googleapis.com/swiggy.presentation.food.v2.CreativeStyles", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean adaptive;

    public /* synthetic */ CreativeStyles(boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static CreativeStyles a(CreativeStyles creativeStyles, ByteString byteString) {
        boolean z = creativeStyles.adaptive;
        creativeStyles.getClass();
        return new CreativeStyles(z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreativeStyles)) {
            return false;
        }
        CreativeStyles creativeStyles = (CreativeStyles) obj;
        return Intrinsics.e(unknownFields(), creativeStyles.unknownFields()) && this.adaptive == creativeStyles.adaptive;
    }

    public final boolean getAdaptive() {
        return this.adaptive;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.adaptive) + (unknownFields().hashCode() * 37);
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
        com.appsflyer.internal.k.y("adaptive=", arrayList, this.adaptive);
        return CollectionsKt.b0(arrayList, ", ", "CreativeStyles{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CreativeStyles() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public CreativeStyles(boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.adaptive = z;
    }
}
