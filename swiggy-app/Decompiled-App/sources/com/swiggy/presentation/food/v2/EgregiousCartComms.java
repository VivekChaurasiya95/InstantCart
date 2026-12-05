package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010!R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/swiggy/presentation/food/v2/EgregiousCartComms;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/LogoCtx;", "logo_ctx", "", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "Lcom/swiggy/presentation/food/v2/ButtonInfo;", "button_info", "", "snooze_till_days", "snooze_message", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "lotte", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/LogoCtx;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/LogoCtx;", "getLogo_ctx", "()Lcom/swiggy/presentation/food/v2/LogoCtx;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getDescription", "I", "getSnooze_till_days", "()I", "getSnooze_message", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "getLotte", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "Ljava/util/List;", "getButton_info", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EgregiousCartComms extends Message {

    @NotNull
    public static final ProtoAdapter<EgregiousCartComms> ADAPTER = new t3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EgregiousCartComms.class), "type.googleapis.com/swiggy.presentation.food.v2.EgregiousCartComms", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/offers_menu_progressbar_nudge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ButtonInfo#ADAPTER", jsonName = "buttonInfo", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<ButtonInfo> button_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.presentation.food.v2.LogoCtx#ADAPTER", jsonName = "logoCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LogoCtx logo_ctx;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteCardInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final LotteInfoLayoutCard.LotteCardInfo lotte;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "snoozeMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String snooze_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "snoozeTillDays", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int snooze_till_days;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public EgregiousCartComms(LogoCtx logoCtx, String str, String str2, List list, int i2, String str3, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : logoCtx, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? EmptyList.f87280a : list, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? "" : str3, (i3 & 64) != 0 ? null : lotteCardInfo, (i3 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static EgregiousCartComms a(EgregiousCartComms egregiousCartComms, LogoCtx logoCtx, List list, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, ByteString byteString) {
        String str = egregiousCartComms.title;
        String str2 = egregiousCartComms.description;
        int i2 = egregiousCartComms.snooze_till_days;
        String str3 = egregiousCartComms.snooze_message;
        egregiousCartComms.getClass();
        return new EgregiousCartComms(logoCtx, str, str2, list, i2, str3, lotteCardInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EgregiousCartComms)) {
            return false;
        }
        EgregiousCartComms egregiousCartComms = (EgregiousCartComms) obj;
        return Intrinsics.e(unknownFields(), egregiousCartComms.unknownFields()) && Intrinsics.e(this.logo_ctx, egregiousCartComms.logo_ctx) && Intrinsics.e(this.title, egregiousCartComms.title) && Intrinsics.e(this.description, egregiousCartComms.description) && Intrinsics.e(this.button_info, egregiousCartComms.button_info) && this.snooze_till_days == egregiousCartComms.snooze_till_days && Intrinsics.e(this.snooze_message, egregiousCartComms.snooze_message) && Intrinsics.e(this.lotte, egregiousCartComms.lotte);
    }

    @NotNull
    public final List<ButtonInfo> getButton_info() {
        return this.button_info;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final LogoCtx getLogo_ctx() {
        return this.logo_ctx;
    }

    public final LotteInfoLayoutCard.LotteCardInfo getLotte() {
        return this.lotte;
    }

    @NotNull
    public final String getSnooze_message() {
        return this.snooze_message;
    }

    public final int getSnooze_till_days() {
        return this.snooze_till_days;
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
        int iHashCode = unknownFields().hashCode() * 37;
        LogoCtx logoCtx = this.logo_ctx;
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.b(this.snooze_till_days, androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b((iHashCode + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37, 37, this.title), 37, this.description), 37, this.button_info), 37), 37, this.snooze_message);
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lotte;
        int iHashCode2 = iB + (lotteCardInfo != null ? lotteCardInfo.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        LogoCtx logoCtx = this.logo_ctx;
        if (logoCtx != null) {
            arrayList.add("logo_ctx=" + logoCtx);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        if (!this.button_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("button_info=", arrayList, this.button_info);
        }
        com.appsflyer.internal.k.q(this.snooze_till_days, "snooze_till_days=", arrayList);
        com.google.android.gms.internal.ads.a.v("snooze_message=", Internal.sanitize(this.snooze_message), arrayList);
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lotte;
        if (lotteCardInfo != null) {
            arrayList.add("lotte=" + lotteCardInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "EgregiousCartComms{", "}", null, 56);
    }

    public EgregiousCartComms() {
        this(null, null, null, null, 0, null, null, null, 255, null);
    }

    public EgregiousCartComms(LogoCtx logoCtx, @NotNull String str, @NotNull String str2, @NotNull List<ButtonInfo> list, int i2, @NotNull String str3, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.logo_ctx = logoCtx;
        this.title = str;
        this.description = str2;
        this.snooze_till_days = i2;
        this.snooze_message = str3;
        this.lotte = lotteCardInfo;
        this.button_info = Internal.immutableCopyOf("button_info", list);
    }
}
