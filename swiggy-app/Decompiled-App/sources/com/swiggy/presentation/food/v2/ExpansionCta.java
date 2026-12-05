package com.swiggy.presentation.food.v2;

import com.google.firebase.messaging.Constants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.Label;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/ExpansionCta;", "Lcom/squareup/wire/Message;", "", "", "max_restaurants_to_be_displayed", "Lcom/swiggy/gandalf/widgets/v2/Label;", Constants.ScionAnalytics.PARAM_LABEL, "Lokio/ByteString;", "unknownFields", "<init>", "(ILcom/swiggy/gandalf/widgets/v2/Label;Lokio/ByteString;)V", "I", "getMax_restaurants_to_be_displayed", "()I", "Lcom/swiggy/gandalf/widgets/v2/Label;", "getLabel", "()Lcom/swiggy/gandalf/widgets/v2/Label;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExpansionCta extends Message {

    @NotNull
    public static final ProtoAdapter<ExpansionCta> ADAPTER = new y3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ExpansionCta.class), "type.googleapis.com/swiggy.presentation.food.v2.ExpansionCta", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant_collection.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Label label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxRestaurantsToBeDisplayed", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int max_restaurants_to_be_displayed;

    public /* synthetic */ ExpansionCta(int i2, Label label, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? null : label, (i3 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static ExpansionCta a(ExpansionCta expansionCta, Label label, ByteString byteString) {
        int i2 = expansionCta.max_restaurants_to_be_displayed;
        expansionCta.getClass();
        return new ExpansionCta(i2, label, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExpansionCta)) {
            return false;
        }
        ExpansionCta expansionCta = (ExpansionCta) obj;
        return Intrinsics.e(unknownFields(), expansionCta.unknownFields()) && this.max_restaurants_to_be_displayed == expansionCta.max_restaurants_to_be_displayed && Intrinsics.e(this.label, expansionCta.label);
    }

    public final Label getLabel() {
        return this.label;
    }

    public final int getMax_restaurants_to_be_displayed() {
        return this.max_restaurants_to_be_displayed;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.max_restaurants_to_be_displayed, unknownFields().hashCode() * 37, 37);
        Label label = this.label;
        int iHashCode = iB + (label != null ? label.hashCode() : 0);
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
        com.appsflyer.internal.k.q(this.max_restaurants_to_be_displayed, "max_restaurants_to_be_displayed=", arrayList);
        Label label = this.label;
        if (label != null) {
            arrayList.add("label=" + label);
        }
        return CollectionsKt.b0(arrayList, ", ", "ExpansionCta{", "}", null, 56);
    }

    public ExpansionCta() {
        this(0, null, null, 7, null);
    }

    public ExpansionCta(int i2, Label label, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.max_restaurants_to_be_displayed = i2;
        this.label = label;
    }
}
