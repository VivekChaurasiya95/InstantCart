package com.swiggy.pos.service.grpc.v1;

import androidx.appcompat.widget.a1;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TipOptionView;", "Lcom/squareup/wire/Message;", "", "", "amount", "", "pre_selected", "most_tipped", "Lokio/ByteString;", "unknownFields", "<init>", "(FZZLokio/ByteString;)V", "F", "getAmount", "()F", "Z", "getPre_selected", "()Z", "getMost_tipped", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TipOptionView extends Message {

    @NotNull
    public static final ProtoAdapter<TipOptionView> ADAPTER = new m0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TipOptionView.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.TipOptionView", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/tipping_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final float amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "mostTipped", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean most_tipped;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "preSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean pre_selected;

    public /* synthetic */ TipOptionView(float f2, boolean z, boolean z2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static TipOptionView a(TipOptionView tipOptionView, ByteString byteString) {
        float f2 = tipOptionView.amount;
        boolean z = tipOptionView.pre_selected;
        boolean z2 = tipOptionView.most_tipped;
        tipOptionView.getClass();
        return new TipOptionView(f2, z, z2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TipOptionView)) {
            return false;
        }
        TipOptionView tipOptionView = (TipOptionView) obj;
        return Intrinsics.e(unknownFields(), tipOptionView.unknownFields()) && this.amount == tipOptionView.amount && this.pre_selected == tipOptionView.pre_selected && this.most_tipped == tipOptionView.most_tipped;
    }

    public final float getAmount() {
        return this.amount;
    }

    public final boolean getMost_tipped() {
        return this.most_tipped;
    }

    public final boolean getPre_selected() {
        return this.pre_selected;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.most_tipped) + defpackage.w.c(a1.c(this.amount, unknownFields().hashCode() * 37, 37), 37, this.pre_selected);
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
        com.google.android.gms.internal.ads.a.p("amount=", this.amount, arrayList);
        com.appsflyer.internal.k.y("pre_selected=", arrayList, this.pre_selected);
        com.appsflyer.internal.k.y("most_tipped=", arrayList, this.most_tipped);
        return CollectionsKt.b0(arrayList, ", ", "TipOptionView{", "}", null, 56);
    }

    public TipOptionView() {
        this(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, null, 15, null);
    }

    public TipOptionView(float f2, boolean z, boolean z2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.amount = f2;
        this.pre_selected = z;
        this.most_tipped = z2;
    }
}
