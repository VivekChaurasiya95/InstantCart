package com.swiggy.presentation.food.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/swiggy/presentation/food/v2/BrandPages;", "Lcom/squareup/wire/Message;", "", "", "image_max_duration", "lottie_max_duration", "", "Lcom/squareup/wire/AnyMessage;", "info", "Lokio/ByteString;", "unknownFields", "<init>", "(JJLjava/util/List;Lokio/ByteString;)V", "J", "getImage_max_duration", "()J", "getLottie_max_duration", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BrandPages extends Message {

    @NotNull
    public static final ProtoAdapter<BrandPages> ADAPTER = new e0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BrandPages.class), "type.googleapis.com/swiggy.presentation.food.v2.BrandPages", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "imageMaxDuration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long image_max_duration;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<AnyMessage> info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "lottieMaxDuration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final long lottie_max_duration;

    public BrandPages(long j2, long j3, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? 0L : j3, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static BrandPages a(BrandPages brandPages, List list, ByteString byteString) {
        long j2 = brandPages.image_max_duration;
        long j3 = brandPages.lottie_max_duration;
        brandPages.getClass();
        return new BrandPages(j2, j3, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BrandPages)) {
            return false;
        }
        BrandPages brandPages = (BrandPages) obj;
        return Intrinsics.e(unknownFields(), brandPages.unknownFields()) && this.image_max_duration == brandPages.image_max_duration && this.lottie_max_duration == brandPages.lottie_max_duration && Intrinsics.e(this.info, brandPages.info);
    }

    public final long getImage_max_duration() {
        return this.image_max_duration;
    }

    @NotNull
    public final List<AnyMessage> getInfo() {
        return this.info;
    }

    public final long getLottie_max_duration() {
        return this.lottie_max_duration;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.info.hashCode() + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.image_max_duration), 37, this.lottie_max_duration);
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
        com.google.android.gms.internal.ads.a.o(this.image_max_duration, "image_max_duration=", arrayList);
        com.google.android.gms.internal.ads.a.o(this.lottie_max_duration, "lottie_max_duration=", arrayList);
        if (!this.info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info=", arrayList, this.info);
        }
        return CollectionsKt.b0(arrayList, ", ", "BrandPages{", "}", null, 56);
    }

    public BrandPages(long j2, long j3, @NotNull List<AnyMessage> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.image_max_duration = j2;
        this.lottie_max_duration = j3;
        this.info = Internal.immutableCopyOf("info", list);
    }

    public BrandPages() {
        this(0L, 0L, null, null, 15, null);
    }
}
