package com.swiggy.presentation.dinersone.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.RichText;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u009b\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\r\u0010\"R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b#\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b$\u0010\u001cR\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b%\u0010\u001cR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0013\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b\u0013\u0010\"R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010)\u001a\u0004\b*\u0010+R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010.R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b/\u0010.¨\u00060"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantShortInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "name", "", "cuisines", "Lcom/swiggy/presentation/dinersone/v1/Serviceability;", "serviceability", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "info_list", "", "is_one_exclusive", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY, EntityTileTextContainer.TITLE, "landmark_name", "Lcom/swiggy/presentation/dinersone/v1/City;", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, "is_favourite", "Lcom/swiggy/presentation/dinersone/v1/StyleInfo;", "style_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/presentation/dinersone/v1/Serviceability;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/City;ZLcom/swiggy/presentation/dinersone/v1/StyleInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "Lcom/swiggy/presentation/dinersone/v1/Serviceability;", "getServiceability", "()Lcom/swiggy/presentation/dinersone/v1/Serviceability;", "Z", "()Z", "getLocality", "getTitle", "getLandmark_name", "Lcom/swiggy/presentation/dinersone/v1/City;", "getCity", "()Lcom/swiggy/presentation/dinersone/v1/City;", "Lcom/swiggy/presentation/dinersone/v1/StyleInfo;", "getStyle_info", "()Lcom/swiggy/presentation/dinersone/v1/StyleInfo;", "Ljava/util/List;", "getCuisines", "()Ljava/util/List;", "getInfo_list", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DinersoneRestaurantShortInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DinersoneRestaurantShortInfo> ADAPTER = new o0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DinersoneRestaurantShortInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DinersoneRestaurantShortInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.City#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final City city;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<String> cuisines;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", jsonName = "infoList", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<RichText> info_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFavourite", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final boolean is_favourite;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isOneExclusive", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean is_one_exclusive;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "landmarkName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String landmark_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String locality;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String name;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Serviceability#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Serviceability serviceability;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.StyleInfo#ADAPTER", jsonName = "styleInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final StyleInfo style_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String title;

    public DinersoneRestaurantShortInfo(String str, String str2, List list, Serviceability serviceability, List list2, boolean z, String str3, String str4, String str5, City city, boolean z2, StyleInfo styleInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : serviceability, (i2 & 16) != 0 ? EmptyList.f87280a : list2, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? "" : str4, (i2 & 256) == 0 ? str5 : "", (i2 & 512) != 0 ? null : city, (i2 & 1024) == 0 ? z2 : false, (i2 & Barcode.FORMAT_PDF417) == 0 ? styleInfo : null, (i2 & 4096) != 0 ? ByteString.f88811d : byteString);
    }

    public static DinersoneRestaurantShortInfo a(DinersoneRestaurantShortInfo dinersoneRestaurantShortInfo, Serviceability serviceability, List list, City city, StyleInfo styleInfo, ByteString byteString) {
        String str = dinersoneRestaurantShortInfo.id;
        String str2 = dinersoneRestaurantShortInfo.name;
        List<String> list2 = dinersoneRestaurantShortInfo.cuisines;
        boolean z = dinersoneRestaurantShortInfo.is_one_exclusive;
        String str3 = dinersoneRestaurantShortInfo.locality;
        String str4 = dinersoneRestaurantShortInfo.title;
        String str5 = dinersoneRestaurantShortInfo.landmark_name;
        boolean z2 = dinersoneRestaurantShortInfo.is_favourite;
        dinersoneRestaurantShortInfo.getClass();
        return new DinersoneRestaurantShortInfo(str, str2, list2, serviceability, list, z, str3, str4, str5, city, z2, styleInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DinersoneRestaurantShortInfo)) {
            return false;
        }
        DinersoneRestaurantShortInfo dinersoneRestaurantShortInfo = (DinersoneRestaurantShortInfo) obj;
        return Intrinsics.e(unknownFields(), dinersoneRestaurantShortInfo.unknownFields()) && Intrinsics.e(this.id, dinersoneRestaurantShortInfo.id) && Intrinsics.e(this.name, dinersoneRestaurantShortInfo.name) && Intrinsics.e(this.cuisines, dinersoneRestaurantShortInfo.cuisines) && Intrinsics.e(this.serviceability, dinersoneRestaurantShortInfo.serviceability) && Intrinsics.e(this.info_list, dinersoneRestaurantShortInfo.info_list) && this.is_one_exclusive == dinersoneRestaurantShortInfo.is_one_exclusive && Intrinsics.e(this.locality, dinersoneRestaurantShortInfo.locality) && Intrinsics.e(this.title, dinersoneRestaurantShortInfo.title) && Intrinsics.e(this.landmark_name, dinersoneRestaurantShortInfo.landmark_name) && Intrinsics.e(this.city, dinersoneRestaurantShortInfo.city) && this.is_favourite == dinersoneRestaurantShortInfo.is_favourite && Intrinsics.e(this.style_info, dinersoneRestaurantShortInfo.style_info);
    }

    public final City getCity() {
        return this.city;
    }

    @NotNull
    public final List<String> getCuisines() {
        return this.cuisines;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<RichText> getInfo_list() {
        return this.info_list;
    }

    @NotNull
    public final String getLandmark_name() {
        return this.landmark_name;
    }

    @NotNull
    public final String getLocality() {
        return this.locality;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final Serviceability getServiceability() {
        return this.serviceability;
    }

    public final StyleInfo getStyle_info() {
        return this.style_info;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.name), 37, this.cuisines);
        Serviceability serviceability = this.serviceability;
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c(androidx.camera.camera2.internal.l.d((iD + (serviceability != null ? serviceability.hashCode() : 0)) * 37, 37, this.info_list), 37, this.is_one_exclusive), 37, this.locality), 37, this.title), 37, this.landmark_name);
        City city = this.city;
        int iC = defpackage.w.c((iB + (city != null ? city.hashCode() : 0)) * 37, 37, this.is_favourite);
        StyleInfo styleInfo = this.style_info;
        int iHashCode = iC + (styleInfo != null ? styleInfo.hashCode() : 0);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_favourite, reason: from getter */
    public final boolean getIs_favourite() {
        return this.is_favourite;
    }

    /* JADX INFO: renamed from: is_one_exclusive, reason: from getter */
    public final boolean getIs_one_exclusive() {
        return this.is_one_exclusive;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        if (!this.cuisines.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("cuisines=", Internal.sanitize(this.cuisines), arrayList);
        }
        Serviceability serviceability = this.serviceability;
        if (serviceability != null) {
            arrayList.add("serviceability=" + serviceability);
        }
        if (!this.info_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info_list=", arrayList, this.info_list);
        }
        com.appsflyer.internal.k.y("is_one_exclusive=", arrayList, this.is_one_exclusive);
        com.google.android.gms.internal.ads.a.v("locality=", Internal.sanitize(this.locality), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("landmark_name=", Internal.sanitize(this.landmark_name), arrayList);
        City city = this.city;
        if (city != null) {
            arrayList.add("city=" + city);
        }
        com.appsflyer.internal.k.y("is_favourite=", arrayList, this.is_favourite);
        StyleInfo styleInfo = this.style_info;
        if (styleInfo != null) {
            arrayList.add("style_info=" + styleInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "DinersoneRestaurantShortInfo{", "}", null, 56);
    }

    public DinersoneRestaurantShortInfo() {
        this(null, null, null, null, null, false, null, null, null, null, false, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }

    public DinersoneRestaurantShortInfo(@NotNull String str, @NotNull String str2, @NotNull List<String> list, Serviceability serviceability, @NotNull List<RichText> list2, boolean z, @NotNull String str3, @NotNull String str4, @NotNull String str5, City city, boolean z2, StyleInfo styleInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = str2;
        this.serviceability = serviceability;
        this.is_one_exclusive = z;
        this.locality = str3;
        this.title = str4;
        this.landmark_name = str5;
        this.city = city;
        this.is_favourite = z2;
        this.style_info = styleInfo;
        this.cuisines = Internal.immutableCopyOf("cuisines", list);
        this.info_list = Internal.immutableCopyOf("info_list", list2);
    }
}
