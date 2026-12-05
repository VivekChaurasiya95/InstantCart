package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CategoryBenefitTracker;", "Lcom/squareup/wire/Message;", "", "", "category_name", "benefit_name", "", "total_benefit_count", "remaining_benefit_count", "tracker_color", "tracker_start_color", "tracker_end_color", "banner_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getCategory_name", "()Ljava/lang/String;", "getBenefit_name", "I", "getTotal_benefit_count", "()I", "getRemaining_benefit_count", "getTracker_color", "getTracker_start_color", "getTracker_end_color", "getBanner_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategoryBenefitTracker extends Message {

    @NotNull
    public static final ProtoAdapter<CategoryBenefitTracker> ADAPTER = new j3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CategoryBenefitTracker.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CategoryBenefitTracker", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bannerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String banner_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "benefitName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String benefit_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "categoryName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String category_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "remainingBenefitCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int remaining_benefit_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "totalBenefitCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int total_benefit_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "trackerColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String tracker_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "trackerEndColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String tracker_end_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "trackerStartColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String tracker_start_color;

    public /* synthetic */ CategoryBenefitTracker(String str, String str2, int i2, int i3, String str3, String str4, String str5, String str6, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3, (i4 & 16) != 0 ? "" : str3, (i4 & 32) != 0 ? "" : str4, (i4 & 64) != 0 ? "" : str5, (i4 & 128) != 0 ? "" : str6, (i4 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static CategoryBenefitTracker a(CategoryBenefitTracker categoryBenefitTracker, ByteString byteString) {
        String str = categoryBenefitTracker.category_name;
        String str2 = categoryBenefitTracker.benefit_name;
        int i2 = categoryBenefitTracker.total_benefit_count;
        int i3 = categoryBenefitTracker.remaining_benefit_count;
        String str3 = categoryBenefitTracker.tracker_color;
        String str4 = categoryBenefitTracker.tracker_start_color;
        String str5 = categoryBenefitTracker.tracker_end_color;
        String str6 = categoryBenefitTracker.banner_id;
        categoryBenefitTracker.getClass();
        return new CategoryBenefitTracker(str, str2, i2, i3, str3, str4, str5, str6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CategoryBenefitTracker)) {
            return false;
        }
        CategoryBenefitTracker categoryBenefitTracker = (CategoryBenefitTracker) obj;
        return Intrinsics.e(unknownFields(), categoryBenefitTracker.unknownFields()) && Intrinsics.e(this.category_name, categoryBenefitTracker.category_name) && Intrinsics.e(this.benefit_name, categoryBenefitTracker.benefit_name) && this.total_benefit_count == categoryBenefitTracker.total_benefit_count && this.remaining_benefit_count == categoryBenefitTracker.remaining_benefit_count && Intrinsics.e(this.tracker_color, categoryBenefitTracker.tracker_color) && Intrinsics.e(this.tracker_start_color, categoryBenefitTracker.tracker_start_color) && Intrinsics.e(this.tracker_end_color, categoryBenefitTracker.tracker_end_color) && Intrinsics.e(this.banner_id, categoryBenefitTracker.banner_id);
    }

    @NotNull
    public final String getBanner_id() {
        return this.banner_id;
    }

    @NotNull
    public final String getBenefit_name() {
        return this.benefit_name;
    }

    @NotNull
    public final String getCategory_name() {
        return this.category_name;
    }

    public final int getRemaining_benefit_count() {
        return this.remaining_benefit_count;
    }

    public final int getTotal_benefit_count() {
        return this.total_benefit_count;
    }

    @NotNull
    public final String getTracker_color() {
        return this.tracker_color;
    }

    @NotNull
    public final String getTracker_end_color() {
        return this.tracker_end_color;
    }

    @NotNull
    public final String getTracker_start_color() {
        return this.tracker_start_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.banner_id.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.remaining_benefit_count, androidx.camera.camera2.internal.l.b(this.total_benefit_count, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.category_name), 37, this.benefit_name), 37), 37), 37, this.tracker_color), 37, this.tracker_start_color), 37, this.tracker_end_color);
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
        com.google.android.gms.internal.ads.a.v("category_name=", Internal.sanitize(this.category_name), arrayList);
        com.google.android.gms.internal.ads.a.v("benefit_name=", Internal.sanitize(this.benefit_name), arrayList);
        com.appsflyer.internal.k.q(this.total_benefit_count, "total_benefit_count=", arrayList);
        com.appsflyer.internal.k.q(this.remaining_benefit_count, "remaining_benefit_count=", arrayList);
        com.google.android.gms.internal.ads.a.v("tracker_color=", Internal.sanitize(this.tracker_color), arrayList);
        com.google.android.gms.internal.ads.a.v("tracker_start_color=", Internal.sanitize(this.tracker_start_color), arrayList);
        com.google.android.gms.internal.ads.a.v("tracker_end_color=", Internal.sanitize(this.tracker_end_color), arrayList);
        com.google.android.gms.internal.ads.a.v("banner_id=", Internal.sanitize(this.banner_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "CategoryBenefitTracker{", "}", null, 56);
    }

    public CategoryBenefitTracker() {
        this(null, null, 0, 0, null, null, null, null, null, 511, null);
    }

    public CategoryBenefitTracker(@NotNull String str, @NotNull String str2, int i2, int i3, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.category_name = str;
        this.benefit_name = str2;
        this.total_benefit_count = i2;
        this.remaining_benefit_count = i3;
        this.tracker_color = str3;
        this.tracker_start_color = str4;
        this.tracker_end_color = str5;
        this.banner_id = str6;
    }
}
