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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/EntityGSTDetails;", "Lcom/squareup/wire/Message;", "", "", "sgst", "cgst", "igst", "Lokio/ByteString;", "unknownFields", "<init>", "(FFFLokio/ByteString;)V", "F", "getSgst", "()F", "getCgst", "getIgst", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EntityGSTDetails extends Message {

    @NotNull
    public static final ProtoAdapter<EntityGSTDetails> ADAPTER = new h6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EntityGSTDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.EntityGSTDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/entity_gst_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float cgst;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final float igst;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final float sgst;

    public /* synthetic */ EntityGSTDetails(float f2, float f3, float f4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0f : f2, (i2 & 2) != 0 ? 0.0f : f3, (i2 & 4) != 0 ? 0.0f : f4, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static EntityGSTDetails a(EntityGSTDetails entityGSTDetails, ByteString byteString) {
        float f2 = entityGSTDetails.sgst;
        float f3 = entityGSTDetails.cgst;
        float f4 = entityGSTDetails.igst;
        entityGSTDetails.getClass();
        return new EntityGSTDetails(f2, f3, f4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntityGSTDetails)) {
            return false;
        }
        EntityGSTDetails entityGSTDetails = (EntityGSTDetails) obj;
        return Intrinsics.e(unknownFields(), entityGSTDetails.unknownFields()) && this.sgst == entityGSTDetails.sgst && this.cgst == entityGSTDetails.cgst && this.igst == entityGSTDetails.igst;
    }

    public final float getCgst() {
        return this.cgst;
    }

    public final float getIgst() {
        return this.igst;
    }

    public final float getSgst() {
        return this.sgst;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Float.hashCode(this.igst) + androidx.appcompat.widget.a1.c(this.cgst, androidx.appcompat.widget.a1.c(this.sgst, unknownFields().hashCode() * 37, 37), 37);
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
        com.google.android.gms.internal.ads.a.p("sgst=", this.sgst, arrayList);
        com.google.android.gms.internal.ads.a.p("cgst=", this.cgst, arrayList);
        com.google.android.gms.internal.ads.a.p("igst=", this.igst, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "EntityGSTDetails{", "}", null, 56);
    }

    public EntityGSTDetails() {
        this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 15, null);
    }

    public EntityGSTDetails(float f2, float f3, float f4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.sgst = f2;
        this.cgst = f3;
        this.igst = f4;
    }
}
