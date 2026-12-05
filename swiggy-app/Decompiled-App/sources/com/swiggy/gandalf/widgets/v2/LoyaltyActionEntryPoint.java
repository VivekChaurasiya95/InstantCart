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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/LoyaltyActionEntryPoint;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard;", "info", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation_type", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard;Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard;", "getInfo", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation_type", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LoyaltyActionEntryPoint extends Message {

    @NotNull
    public static final ProtoAdapter<LoyaltyActionEntryPoint> ADAPTER = new xd(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LoyaltyActionEntryPoint.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.LoyaltyActionEntryPoint", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/loyalty_action.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", jsonName = "animationType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final AnimationConfig animation_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LotteInfoLayoutCard info;

    public /* synthetic */ LoyaltyActionEntryPoint(LotteInfoLayoutCard lotteInfoLayoutCard, AnimationConfig animationConfig, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : lotteInfoLayoutCard, (i2 & 2) != 0 ? null : animationConfig, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LoyaltyActionEntryPoint)) {
            return false;
        }
        LoyaltyActionEntryPoint loyaltyActionEntryPoint = (LoyaltyActionEntryPoint) obj;
        return Intrinsics.e(unknownFields(), loyaltyActionEntryPoint.unknownFields()) && Intrinsics.e(this.info, loyaltyActionEntryPoint.info) && Intrinsics.e(this.animation_type, loyaltyActionEntryPoint.animation_type) && Intrinsics.e(this.cta, loyaltyActionEntryPoint.cta);
    }

    public final AnimationConfig getAnimation_type() {
        return this.animation_type;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final LotteInfoLayoutCard getInfo() {
        return this.info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        LotteInfoLayoutCard lotteInfoLayoutCard = this.info;
        int iHashCode2 = (iHashCode + (lotteInfoLayoutCard != null ? lotteInfoLayoutCard.hashCode() : 0)) * 37;
        AnimationConfig animationConfig = this.animation_type;
        int iHashCode3 = (iHashCode2 + (animationConfig != null ? animationConfig.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode4 = iHashCode3 + (cta != null ? cta.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        LotteInfoLayoutCard lotteInfoLayoutCard = this.info;
        if (lotteInfoLayoutCard != null) {
            arrayList.add("info=" + lotteInfoLayoutCard);
        }
        AnimationConfig animationConfig = this.animation_type;
        if (animationConfig != null) {
            arrayList.add("animation_type=" + animationConfig);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "LoyaltyActionEntryPoint{", "}", null, 56);
    }

    public LoyaltyActionEntryPoint() {
        this(null, null, null, null, 15, null);
    }

    public LoyaltyActionEntryPoint(LotteInfoLayoutCard lotteInfoLayoutCard, AnimationConfig animationConfig, Cta cta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = lotteInfoLayoutCard;
        this.animation_type = animationConfig;
        this.cta = cta;
    }
}
