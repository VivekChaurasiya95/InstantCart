package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.Tab;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/presentation/food/v2/ChinHeader;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/TokenText;", CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "badge_media", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "gradient", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/TokenText;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/TokenText;", "getToken", "()Lcom/swiggy/presentation/food/v2/TokenText;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "getBadge_media", "()Lcom/swiggy/gandalf/widgets/v2/Tab$MediaDetails;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ChinHeader extends Message {

    @NotNull
    public static final ProtoAdapter<ChinHeader> ADAPTER = new z0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ChinHeader.class), "type.googleapis.com/swiggy.presentation.food.v2.ChinHeader", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/spannable_text.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab$MediaDetails#ADAPTER", jsonName = "badgeMedia", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Tab.MediaDetails badge_media;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final LinearGradient gradient;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TokenText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TokenText token;

    public /* synthetic */ ChinHeader(TokenText tokenText, Cta cta, Tab.MediaDetails mediaDetails, LinearGradient linearGradient, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : tokenText, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? null : mediaDetails, (i2 & 8) != 0 ? null : linearGradient, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChinHeader)) {
            return false;
        }
        ChinHeader chinHeader = (ChinHeader) obj;
        return Intrinsics.e(unknownFields(), chinHeader.unknownFields()) && Intrinsics.e(this.token, chinHeader.token) && Intrinsics.e(this.cta, chinHeader.cta) && Intrinsics.e(this.badge_media, chinHeader.badge_media) && Intrinsics.e(this.gradient, chinHeader.gradient);
    }

    public final Tab.MediaDetails getBadge_media() {
        return this.badge_media;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final LinearGradient getGradient() {
        return this.gradient;
    }

    public final TokenText getToken() {
        return this.token;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TokenText tokenText = this.token;
        int iHashCode2 = (iHashCode + (tokenText != null ? tokenText.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode3 = (iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37;
        Tab.MediaDetails mediaDetails = this.badge_media;
        int iHashCode4 = (iHashCode3 + (mediaDetails != null ? mediaDetails.hashCode() : 0)) * 37;
        LinearGradient linearGradient = this.gradient;
        int iHashCode5 = iHashCode4 + (linearGradient != null ? linearGradient.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TokenText tokenText = this.token;
        if (tokenText != null) {
            arrayList.add("token=" + tokenText);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        Tab.MediaDetails mediaDetails = this.badge_media;
        if (mediaDetails != null) {
            arrayList.add("badge_media=" + mediaDetails);
        }
        LinearGradient linearGradient = this.gradient;
        if (linearGradient != null) {
            com.appsflyer.internal.k.w("gradient=", linearGradient, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ChinHeader{", "}", null, 56);
    }

    public ChinHeader() {
        this(null, null, null, null, null, 31, null);
    }

    public ChinHeader(TokenText tokenText, Cta cta, Tab.MediaDetails mediaDetails, LinearGradient linearGradient, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.token = tokenText;
        this.cta = cta;
        this.badge_media = mediaDetails;
        this.gradient = linearGradient;
    }
}
