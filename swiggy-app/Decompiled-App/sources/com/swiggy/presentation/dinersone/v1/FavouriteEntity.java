package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0006\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/FavouriteEntity;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie;", "entity_lotte", "", "is_favourite", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie;ZLcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie;", "getEntity_lotte", "()Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie;", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FavouriteEntity extends Message {

    @NotNull
    public static final ProtoAdapter<FavouriteEntity> ADAPTER = new g1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FavouriteEntity.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.FavouriteEntity", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DineoutEntityLottie#ADAPTER", jsonName = "entityLotte", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final DineoutEntityLottie entity_lotte;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFavourite", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean is_favourite;

    public /* synthetic */ FavouriteEntity(DineoutEntityLottie dineoutEntityLottie, boolean z, ImageInfoLayoutCard.Accessibility accessibility, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dineoutEntityLottie, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : accessibility, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static FavouriteEntity a(FavouriteEntity favouriteEntity, DineoutEntityLottie dineoutEntityLottie, ImageInfoLayoutCard.Accessibility accessibility, ByteString byteString) {
        boolean z = favouriteEntity.is_favourite;
        favouriteEntity.getClass();
        return new FavouriteEntity(dineoutEntityLottie, z, accessibility, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FavouriteEntity)) {
            return false;
        }
        FavouriteEntity favouriteEntity = (FavouriteEntity) obj;
        return Intrinsics.e(unknownFields(), favouriteEntity.unknownFields()) && Intrinsics.e(this.entity_lotte, favouriteEntity.entity_lotte) && this.is_favourite == favouriteEntity.is_favourite && Intrinsics.e(this.accessibility, favouriteEntity.accessibility);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    public final DineoutEntityLottie getEntity_lotte() {
        return this.entity_lotte;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        DineoutEntityLottie dineoutEntityLottie = this.entity_lotte;
        int iC = defpackage.w.c((iHashCode + (dineoutEntityLottie != null ? dineoutEntityLottie.hashCode() : 0)) * 37, 37, this.is_favourite);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iHashCode2 = iC + (accessibility != null ? accessibility.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_favourite, reason: from getter */
    public final boolean getIs_favourite() {
        return this.is_favourite;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        DineoutEntityLottie dineoutEntityLottie = this.entity_lotte;
        if (dineoutEntityLottie != null) {
            arrayList.add("entity_lotte=" + dineoutEntityLottie);
        }
        com.appsflyer.internal.k.y("is_favourite=", arrayList, this.is_favourite);
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            com.swiggy.gandalf.widgets.v2.h.y("accessibility=", accessibility, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "FavouriteEntity{", "}", null, 56);
    }

    public FavouriteEntity() {
        this(null, false, null, null, 15, null);
    }

    public FavouriteEntity(DineoutEntityLottie dineoutEntityLottie, boolean z, ImageInfoLayoutCard.Accessibility accessibility, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.entity_lotte = dineoutEntityLottie;
        this.is_favourite = z;
        this.accessibility = accessibility;
    }
}
