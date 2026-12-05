package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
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
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b$\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bá\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b(\u0010'R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b/\u0010'R\u001a\u0010\u0011\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b0\u0010'R\u001a\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b1\u0010'R\u001a\u0010\u0013\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b2\u0010'R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00103\u001a\u0004\b\u0015\u00104R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0018\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010%\u001a\u0004\b8\u0010'R\u001a\u0010\u0019\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b9\u0010'R\u001a\u0010\u001a\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b:\u0010'R\u001a\u0010\u001b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b;\u0010'R\u001a\u0010\u001c\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b<\u0010'R\u001a\u0010\u001d\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010%\u001a\u0004\b=\u0010'R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010>\u001a\u0004\b?\u0010@R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010>\u001a\u0004\bA\u0010@¨\u0006B"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Plan;", "Lcom/squareup/wire/Message;", "", "", "id", "", "tag", "name", "", "savings", "Lcom/swiggy/gandalf/widgets/v2/Benefit;", "benefits", "Lcom/swiggy/gandalf/widgets/v2/UpgradeComms;", "upgrade_comms", "Lcom/swiggy/gandalf/widgets/v2/Copy;", "copy", "duration", "price_comm", "price_comm_subtitle", "price_comm_per_month", "", "is_recommended", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "badge_text", "badge_type", "plan_footer", "plan_offer_header_text", "plan_offer_header_bg_color", "plan_offer_header_text_color", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/UpgradeComms;Lcom/swiggy/gandalf/widgets/v2/Copy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "I", "getId", "()I", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "getName", "Lcom/swiggy/gandalf/widgets/v2/UpgradeComms;", "getUpgrade_comms", "()Lcom/swiggy/gandalf/widgets/v2/UpgradeComms;", "Lcom/swiggy/gandalf/widgets/v2/Copy;", "getCopy", "()Lcom/swiggy/gandalf/widgets/v2/Copy;", "getDuration", "getPrice_comm", "getPrice_comm_subtitle", "getPrice_comm_per_month", "Z", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getBadge_text", "getBadge_type", "getPlan_footer", "getPlan_offer_header_text", "getPlan_offer_header_bg_color", "getPlan_offer_header_text_color", "Ljava/util/List;", "getSavings", "()Ljava/util/List;", "getBenefits", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Plan extends Message {

    @NotNull
    public static final ProtoAdapter<Plan> ADAPTER = new th(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Plan.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Plan", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v2_masthead.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "badgeText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String badge_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.BADGE_TYPE, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String badge_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Benefit#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<Benefit> benefits;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Copy#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Copy copy;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isRecommended", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final boolean is_recommended;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "planFooter", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String plan_footer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "planOfferHeaderBgColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final String plan_offer_header_bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "planOfferHeaderText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String plan_offer_header_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "planOfferHeaderTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = 18)
    @NotNull
    private final String plan_offer_header_text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "priceComm", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String price_comm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "priceCommPerMonth", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String price_comm_per_month;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "priceCommSubtitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String price_comm_subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<String> savings;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String tag;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.UpgradeComms#ADAPTER", jsonName = "upgradeComms", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final UpgradeComms upgrade_comms;

    public Plan(int i2, String str, String str2, List list, List list2, UpgradeComms upgradeComms, Copy copy, String str3, String str4, String str5, String str6, boolean z, Cta cta, String str7, String str8, String str9, String str10, String str11, String str12, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? EmptyList.f87280a : list, (i3 & 16) != 0 ? EmptyList.f87280a : list2, (i3 & 32) != 0 ? null : upgradeComms, (i3 & 64) != 0 ? null : copy, (i3 & 128) != 0 ? "" : str3, (i3 & 256) != 0 ? "" : str4, (i3 & 512) != 0 ? "" : str5, (i3 & 1024) != 0 ? "" : str6, (i3 & Barcode.FORMAT_PDF417) == 0 ? z : false, (i3 & 4096) == 0 ? cta : null, (i3 & 8192) != 0 ? "" : str7, (i3 & 16384) != 0 ? "" : str8, (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str9, (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str10, (i3 & 131072) != 0 ? "" : str11, (i3 & 262144) == 0 ? str12 : "", (i3 & 524288) != 0 ? ByteString.f88811d : byteString);
    }

    public static Plan a(Plan plan, List list, UpgradeComms upgradeComms, Copy copy, Cta cta, ByteString byteString) {
        int i2 = plan.id;
        String str = plan.tag;
        String str2 = plan.name;
        List<String> list2 = plan.savings;
        String str3 = plan.duration;
        String str4 = plan.price_comm;
        String str5 = plan.price_comm_subtitle;
        String str6 = plan.price_comm_per_month;
        boolean z = plan.is_recommended;
        String str7 = plan.badge_text;
        String str8 = plan.badge_type;
        String str9 = plan.plan_footer;
        String str10 = plan.plan_offer_header_text;
        String str11 = plan.plan_offer_header_bg_color;
        String str12 = plan.plan_offer_header_text_color;
        plan.getClass();
        return new Plan(i2, str, str2, list2, list, upgradeComms, copy, str3, str4, str5, str6, z, cta, str7, str8, str9, str10, str11, str12, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Plan)) {
            return false;
        }
        Plan plan = (Plan) obj;
        return Intrinsics.e(unknownFields(), plan.unknownFields()) && this.id == plan.id && Intrinsics.e(this.tag, plan.tag) && Intrinsics.e(this.name, plan.name) && Intrinsics.e(this.savings, plan.savings) && Intrinsics.e(this.benefits, plan.benefits) && Intrinsics.e(this.upgrade_comms, plan.upgrade_comms) && Intrinsics.e(this.copy, plan.copy) && Intrinsics.e(this.duration, plan.duration) && Intrinsics.e(this.price_comm, plan.price_comm) && Intrinsics.e(this.price_comm_subtitle, plan.price_comm_subtitle) && Intrinsics.e(this.price_comm_per_month, plan.price_comm_per_month) && this.is_recommended == plan.is_recommended && Intrinsics.e(this.cta, plan.cta) && Intrinsics.e(this.badge_text, plan.badge_text) && Intrinsics.e(this.badge_type, plan.badge_type) && Intrinsics.e(this.plan_footer, plan.plan_footer) && Intrinsics.e(this.plan_offer_header_text, plan.plan_offer_header_text) && Intrinsics.e(this.plan_offer_header_bg_color, plan.plan_offer_header_bg_color) && Intrinsics.e(this.plan_offer_header_text_color, plan.plan_offer_header_text_color);
    }

    @NotNull
    public final String getBadge_text() {
        return this.badge_text;
    }

    @NotNull
    public final String getBadge_type() {
        return this.badge_type;
    }

    @NotNull
    public final List<Benefit> getBenefits() {
        return this.benefits;
    }

    public final Copy getCopy() {
        return this.copy;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getDuration() {
        return this.duration;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPlan_footer() {
        return this.plan_footer;
    }

    @NotNull
    public final String getPlan_offer_header_bg_color() {
        return this.plan_offer_header_bg_color;
    }

    @NotNull
    public final String getPlan_offer_header_text() {
        return this.plan_offer_header_text;
    }

    @NotNull
    public final String getPlan_offer_header_text_color() {
        return this.plan_offer_header_text_color;
    }

    @NotNull
    public final String getPrice_comm() {
        return this.price_comm;
    }

    @NotNull
    public final String getPrice_comm_per_month() {
        return this.price_comm_per_month;
    }

    @NotNull
    public final String getPrice_comm_subtitle() {
        return this.price_comm_subtitle;
    }

    @NotNull
    public final List<String> getSavings() {
        return this.savings;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    public final UpgradeComms getUpgrade_comms() {
        return this.upgrade_comms;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.id, unknownFields().hashCode() * 37, 37), 37, this.tag), 37, this.name), 37, this.savings), 37, this.benefits);
        UpgradeComms upgradeComms = this.upgrade_comms;
        int iHashCode = (iD + (upgradeComms != null ? upgradeComms.hashCode() : 0)) * 37;
        Copy copy = this.copy;
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iHashCode + (copy != null ? copy.hashCode() : 0)) * 37, 37, this.duration), 37, this.price_comm), 37, this.price_comm_subtitle), 37, this.price_comm_per_month), 37, this.is_recommended);
        Cta cta = this.cta;
        int iHashCode2 = this.plan_offer_header_text_color.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iC + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.badge_text), 37, this.badge_type), 37, this.plan_footer), 37, this.plan_offer_header_text), 37, this.plan_offer_header_bg_color);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_recommended, reason: from getter */
    public final boolean getIs_recommended() {
        return this.is_recommended;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.q(this.id, "id=", arrayList);
        com.google.android.gms.internal.ads.a.v("tag=", Internal.sanitize(this.tag), arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        if (!this.savings.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("savings=", Internal.sanitize(this.savings), arrayList);
        }
        if (!this.benefits.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("benefits=", arrayList, this.benefits);
        }
        UpgradeComms upgradeComms = this.upgrade_comms;
        if (upgradeComms != null) {
            arrayList.add("upgrade_comms=" + upgradeComms);
        }
        Copy copy = this.copy;
        if (copy != null) {
            arrayList.add("copy=" + copy);
        }
        com.google.android.gms.internal.ads.a.v("duration=", Internal.sanitize(this.duration), arrayList);
        com.google.android.gms.internal.ads.a.v("price_comm=", Internal.sanitize(this.price_comm), arrayList);
        com.google.android.gms.internal.ads.a.v("price_comm_subtitle=", Internal.sanitize(this.price_comm_subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("price_comm_per_month=", Internal.sanitize(this.price_comm_per_month), arrayList);
        com.appsflyer.internal.k.y("is_recommended=", arrayList, this.is_recommended);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("badge_text=", Internal.sanitize(this.badge_text), arrayList);
        com.google.android.gms.internal.ads.a.v("badge_type=", Internal.sanitize(this.badge_type), arrayList);
        com.google.android.gms.internal.ads.a.v("plan_footer=", Internal.sanitize(this.plan_footer), arrayList);
        com.google.android.gms.internal.ads.a.v("plan_offer_header_text=", Internal.sanitize(this.plan_offer_header_text), arrayList);
        com.google.android.gms.internal.ads.a.v("plan_offer_header_bg_color=", Internal.sanitize(this.plan_offer_header_bg_color), arrayList);
        com.google.android.gms.internal.ads.a.v("plan_offer_header_text_color=", Internal.sanitize(this.plan_offer_header_text_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Plan{", "}", null, 56);
    }

    public Plan() {
        this(0, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, 1048575, null);
    }

    public Plan(int i2, @NotNull String str, @NotNull String str2, @NotNull List<String> list, @NotNull List<Benefit> list2, UpgradeComms upgradeComms, Copy copy, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, boolean z, Cta cta, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = i2;
        this.tag = str;
        this.name = str2;
        this.upgrade_comms = upgradeComms;
        this.copy = copy;
        this.duration = str3;
        this.price_comm = str4;
        this.price_comm_subtitle = str5;
        this.price_comm_per_month = str6;
        this.is_recommended = z;
        this.cta = cta;
        this.badge_text = str7;
        this.badge_type = str8;
        this.plan_footer = str9;
        this.plan_offer_header_text = str10;
        this.plan_offer_header_bg_color = str11;
        this.plan_offer_header_text_color = str12;
        this.savings = Internal.immutableCopyOf("savings", list);
        this.benefits = Internal.immutableCopyOf("benefits", list2);
    }
}
