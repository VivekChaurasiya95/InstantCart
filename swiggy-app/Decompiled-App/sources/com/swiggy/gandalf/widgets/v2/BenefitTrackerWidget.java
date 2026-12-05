package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BenefitTrackerWidget;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/CategoryBenefitTracker;", "category_benefit_tracker", "", "bg_color", "notes", "notes_bg_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getBg_color", "()Ljava/lang/String;", "getNotes_bg_color", "Ljava/util/List;", "getCategory_benefit_tracker", "()Ljava/util/List;", "getNotes", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BenefitTrackerWidget extends Message {

    @NotNull
    public static final ProtoAdapter<BenefitTrackerWidget> ADAPTER = new w0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BenefitTrackerWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BenefitTrackerWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v3.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String bg_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CategoryBenefitTracker#ADAPTER", jsonName = "categoryBenefitTracker", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<CategoryBenefitTracker> category_benefit_tracker;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<String> notes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "notesBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String notes_bg_color;

    public BenefitTrackerWidget(List list, String str, List list2, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? EmptyList.f87280a : list2, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static BenefitTrackerWidget a(BenefitTrackerWidget benefitTrackerWidget, List list, ByteString byteString) {
        String str = benefitTrackerWidget.bg_color;
        List<String> list2 = benefitTrackerWidget.notes;
        String str2 = benefitTrackerWidget.notes_bg_color;
        benefitTrackerWidget.getClass();
        return new BenefitTrackerWidget(list, str, list2, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BenefitTrackerWidget)) {
            return false;
        }
        BenefitTrackerWidget benefitTrackerWidget = (BenefitTrackerWidget) obj;
        return Intrinsics.e(unknownFields(), benefitTrackerWidget.unknownFields()) && Intrinsics.e(this.category_benefit_tracker, benefitTrackerWidget.category_benefit_tracker) && Intrinsics.e(this.bg_color, benefitTrackerWidget.bg_color) && Intrinsics.e(this.notes, benefitTrackerWidget.notes) && Intrinsics.e(this.notes_bg_color, benefitTrackerWidget.notes_bg_color);
    }

    @NotNull
    public final String getBg_color() {
        return this.bg_color;
    }

    @NotNull
    public final List<CategoryBenefitTracker> getCategory_benefit_tracker() {
        return this.category_benefit_tracker;
    }

    @NotNull
    public final List<String> getNotes() {
        return this.notes;
    }

    @NotNull
    public final String getNotes_bg_color() {
        return this.notes_bg_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.notes_bg_color.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.category_benefit_tracker), 37, this.bg_color), 37, this.notes);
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
        if (!this.category_benefit_tracker.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("category_benefit_tracker=", arrayList, this.category_benefit_tracker);
        }
        com.google.android.gms.internal.ads.a.v("bg_color=", Internal.sanitize(this.bg_color), arrayList);
        if (!this.notes.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("notes=", Internal.sanitize(this.notes), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("notes_bg_color=", Internal.sanitize(this.notes_bg_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "BenefitTrackerWidget{", "}", null, 56);
    }

    public BenefitTrackerWidget(@NotNull List<CategoryBenefitTracker> list, @NotNull String str, @NotNull List<String> list2, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.bg_color = str;
        this.notes_bg_color = str2;
        this.category_benefit_tracker = Internal.immutableCopyOf("category_benefit_tracker", list);
        this.notes = Internal.immutableCopyOf("notes", list2);
    }

    public BenefitTrackerWidget() {
        this(null, null, null, null, null, 31, null);
    }
}
