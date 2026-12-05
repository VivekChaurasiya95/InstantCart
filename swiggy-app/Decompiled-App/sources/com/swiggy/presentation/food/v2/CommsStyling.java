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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/swiggy/presentation/food/v2/CommsStyling;", "Lcom/squareup/wire/Message;", "", "", "sla_text_colour", "sla_icon", "free_delivery_text_color", "offer_text_color", "offer_background_image", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getSla_text_colour", "()Ljava/lang/String;", "getSla_icon", "getFree_delivery_text_color", "getOffer_text_color", "getOffer_background_image", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CommsStyling extends Message {

    @NotNull
    public static final ProtoAdapter<CommsStyling> ADAPTER = new g1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CommsStyling.class), "type.googleapis.com/swiggy.presentation.food.v2.CommsStyling", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/communications.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "freeDeliveryTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String free_delivery_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerBackgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String offer_background_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String offer_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "slaIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String sla_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "slaTextColour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String sla_text_colour;

    public /* synthetic */ CommsStyling(String str, String str2, String str3, String str4, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static CommsStyling a(CommsStyling commsStyling, ByteString byteString) {
        String str = commsStyling.sla_text_colour;
        String str2 = commsStyling.sla_icon;
        String str3 = commsStyling.free_delivery_text_color;
        String str4 = commsStyling.offer_text_color;
        String str5 = commsStyling.offer_background_image;
        commsStyling.getClass();
        return new CommsStyling(str, str2, str3, str4, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommsStyling)) {
            return false;
        }
        CommsStyling commsStyling = (CommsStyling) obj;
        return Intrinsics.e(unknownFields(), commsStyling.unknownFields()) && Intrinsics.e(this.sla_text_colour, commsStyling.sla_text_colour) && Intrinsics.e(this.sla_icon, commsStyling.sla_icon) && Intrinsics.e(this.free_delivery_text_color, commsStyling.free_delivery_text_color) && Intrinsics.e(this.offer_text_color, commsStyling.offer_text_color) && Intrinsics.e(this.offer_background_image, commsStyling.offer_background_image);
    }

    @NotNull
    public final String getFree_delivery_text_color() {
        return this.free_delivery_text_color;
    }

    @NotNull
    public final String getOffer_background_image() {
        return this.offer_background_image;
    }

    @NotNull
    public final String getOffer_text_color() {
        return this.offer_text_color;
    }

    @NotNull
    public final String getSla_icon() {
        return this.sla_icon;
    }

    @NotNull
    public final String getSla_text_colour() {
        return this.sla_text_colour;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.offer_background_image.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.sla_text_colour), 37, this.sla_icon), 37, this.free_delivery_text_color), 37, this.offer_text_color);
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
        com.google.android.gms.internal.ads.a.v("sla_text_colour=", Internal.sanitize(this.sla_text_colour), arrayList);
        com.google.android.gms.internal.ads.a.v("sla_icon=", Internal.sanitize(this.sla_icon), arrayList);
        com.google.android.gms.internal.ads.a.v("free_delivery_text_color=", Internal.sanitize(this.free_delivery_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_text_color=", Internal.sanitize(this.offer_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_background_image=", Internal.sanitize(this.offer_background_image), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "CommsStyling{", "}", null, 56);
    }

    public CommsStyling() {
        this(null, null, null, null, null, null, 63, null);
    }

    public CommsStyling(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.sla_text_colour = str;
        this.sla_icon = str2;
        this.free_delivery_text_color = str3;
        this.offer_text_color = str4;
        this.offer_background_image = str5;
    }
}
