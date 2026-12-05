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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/FeaturedSectionInfo;", "Lcom/squareup/wire/Message;", "", "", "featured", "", "section_title", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;Lokio/ByteString;)V", "Z", "getFeatured", "()Z", "Ljava/lang/String;", "getSection_title", "()Ljava/lang/String;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FeaturedSectionInfo extends Message {

    @NotNull
    public static final ProtoAdapter<FeaturedSectionInfo> ADAPTER = new h4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FeaturedSectionInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.FeaturedSectionInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean featured;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "sectionTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String section_title;

    public /* synthetic */ FeaturedSectionInfo(boolean z, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static FeaturedSectionInfo a(FeaturedSectionInfo featuredSectionInfo, ByteString byteString) {
        boolean z = featuredSectionInfo.featured;
        String str = featuredSectionInfo.section_title;
        featuredSectionInfo.getClass();
        return new FeaturedSectionInfo(z, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeaturedSectionInfo)) {
            return false;
        }
        FeaturedSectionInfo featuredSectionInfo = (FeaturedSectionInfo) obj;
        return Intrinsics.e(unknownFields(), featuredSectionInfo.unknownFields()) && this.featured == featuredSectionInfo.featured && Intrinsics.e(this.section_title, featuredSectionInfo.section_title);
    }

    public final boolean getFeatured() {
        return this.featured;
    }

    @NotNull
    public final String getSection_title() {
        return this.section_title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.section_title.hashCode() + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.featured);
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
        com.appsflyer.internal.k.y("featured=", arrayList, this.featured);
        com.google.android.gms.internal.ads.a.v("section_title=", Internal.sanitize(this.section_title), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "FeaturedSectionInfo{", "}", null, 56);
    }

    public FeaturedSectionInfo() {
        this(false, null, null, 7, null);
    }

    public FeaturedSectionInfo(boolean z, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.featured = z;
        this.section_title = str;
    }
}
