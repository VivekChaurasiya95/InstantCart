package com.swiggy.pos.service.grpc.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u008d\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b \u0010\u0018R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b!\u0010\u0018R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TipMessages;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "rating_text", "pre_amount_select_lottie_id", "post_amount_select_lottie_id", "empathy_head_message", "empathy_long_message", "not_now_button_name", "most_tipped_text", "manual_amount_button_name", "opt_in_message", "Lcom/swiggy/pos/service/grpc/v1/ThankYouCard;", "thank_you_card", "Lcom/swiggy/pos/service/grpc/v1/TipWarnMessage;", "tip_warn_message", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/pos/service/grpc/v1/ThankYouCard;Lcom/swiggy/pos/service/grpc/v1/TipWarnMessage;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getRating_text", "getPre_amount_select_lottie_id", "getPost_amount_select_lottie_id", "getEmpathy_head_message", "getEmpathy_long_message", "getNot_now_button_name", "getMost_tipped_text", "getManual_amount_button_name", "getOpt_in_message", "Lcom/swiggy/pos/service/grpc/v1/ThankYouCard;", "getThank_you_card", "()Lcom/swiggy/pos/service/grpc/v1/ThankYouCard;", "Lcom/swiggy/pos/service/grpc/v1/TipWarnMessage;", "getTip_warn_message", "()Lcom/swiggy/pos/service/grpc/v1/TipWarnMessage;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TipMessages extends Message {

    @NotNull
    public static final ProtoAdapter<TipMessages> ADAPTER = new l0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TipMessages.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.TipMessages", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/tipping_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "empathyHeadMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String empathy_head_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "empathyLongMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String empathy_long_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "manualAmountButtonName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String manual_amount_button_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "mostTippedText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String most_tipped_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "notNowButtonName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String not_now_button_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "optInMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String opt_in_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "postAmountSelectLottieId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String post_amount_select_lottie_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "preAmountSelectLottieId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String pre_amount_select_lottie_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ratingText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String rating_text;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.ThankYouCard#ADAPTER", jsonName = "thankYouCard", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final ThankYouCard thank_you_card;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.TipWarnMessage#ADAPTER", jsonName = "tipWarnMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final TipWarnMessage tip_warn_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public /* synthetic */ TipMessages(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, ThankYouCard thankYouCard, TipWarnMessage tipWarnMessage, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? "" : str8, (i2 & 256) != 0 ? "" : str9, (i2 & 512) == 0 ? str10 : "", (i2 & 1024) != 0 ? null : thankYouCard, (i2 & Barcode.FORMAT_PDF417) == 0 ? tipWarnMessage : null, (i2 & 4096) != 0 ? ByteString.f88811d : byteString);
    }

    public static TipMessages a(TipMessages tipMessages, ThankYouCard thankYouCard, TipWarnMessage tipWarnMessage, ByteString byteString) {
        String str = tipMessages.title;
        String str2 = tipMessages.rating_text;
        String str3 = tipMessages.pre_amount_select_lottie_id;
        String str4 = tipMessages.post_amount_select_lottie_id;
        String str5 = tipMessages.empathy_head_message;
        String str6 = tipMessages.empathy_long_message;
        String str7 = tipMessages.not_now_button_name;
        String str8 = tipMessages.most_tipped_text;
        String str9 = tipMessages.manual_amount_button_name;
        String str10 = tipMessages.opt_in_message;
        tipMessages.getClass();
        return new TipMessages(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, thankYouCard, tipWarnMessage, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TipMessages)) {
            return false;
        }
        TipMessages tipMessages = (TipMessages) obj;
        return Intrinsics.e(unknownFields(), tipMessages.unknownFields()) && Intrinsics.e(this.title, tipMessages.title) && Intrinsics.e(this.rating_text, tipMessages.rating_text) && Intrinsics.e(this.pre_amount_select_lottie_id, tipMessages.pre_amount_select_lottie_id) && Intrinsics.e(this.post_amount_select_lottie_id, tipMessages.post_amount_select_lottie_id) && Intrinsics.e(this.empathy_head_message, tipMessages.empathy_head_message) && Intrinsics.e(this.empathy_long_message, tipMessages.empathy_long_message) && Intrinsics.e(this.not_now_button_name, tipMessages.not_now_button_name) && Intrinsics.e(this.most_tipped_text, tipMessages.most_tipped_text) && Intrinsics.e(this.manual_amount_button_name, tipMessages.manual_amount_button_name) && Intrinsics.e(this.opt_in_message, tipMessages.opt_in_message) && Intrinsics.e(this.thank_you_card, tipMessages.thank_you_card) && Intrinsics.e(this.tip_warn_message, tipMessages.tip_warn_message);
    }

    @NotNull
    public final String getEmpathy_head_message() {
        return this.empathy_head_message;
    }

    @NotNull
    public final String getEmpathy_long_message() {
        return this.empathy_long_message;
    }

    @NotNull
    public final String getManual_amount_button_name() {
        return this.manual_amount_button_name;
    }

    @NotNull
    public final String getMost_tipped_text() {
        return this.most_tipped_text;
    }

    @NotNull
    public final String getNot_now_button_name() {
        return this.not_now_button_name;
    }

    @NotNull
    public final String getOpt_in_message() {
        return this.opt_in_message;
    }

    @NotNull
    public final String getPost_amount_select_lottie_id() {
        return this.post_amount_select_lottie_id;
    }

    @NotNull
    public final String getPre_amount_select_lottie_id() {
        return this.pre_amount_select_lottie_id;
    }

    @NotNull
    public final String getRating_text() {
        return this.rating_text;
    }

    public final ThankYouCard getThank_you_card() {
        return this.thank_you_card;
    }

    public final TipWarnMessage getTip_warn_message() {
        return this.tip_warn_message;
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
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.rating_text), 37, this.pre_amount_select_lottie_id), 37, this.post_amount_select_lottie_id), 37, this.empathy_head_message), 37, this.empathy_long_message), 37, this.not_now_button_name), 37, this.most_tipped_text), 37, this.manual_amount_button_name), 37, this.opt_in_message);
        ThankYouCard thankYouCard = this.thank_you_card;
        int iHashCode = (iB + (thankYouCard != null ? thankYouCard.hashCode() : 0)) * 37;
        TipWarnMessage tipWarnMessage = this.tip_warn_message;
        int iHashCode2 = iHashCode + (tipWarnMessage != null ? tipWarnMessage.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("rating_text=", Internal.sanitize(this.rating_text), arrayList);
        com.google.android.gms.internal.ads.a.v("pre_amount_select_lottie_id=", Internal.sanitize(this.pre_amount_select_lottie_id), arrayList);
        com.google.android.gms.internal.ads.a.v("post_amount_select_lottie_id=", Internal.sanitize(this.post_amount_select_lottie_id), arrayList);
        com.google.android.gms.internal.ads.a.v("empathy_head_message=", Internal.sanitize(this.empathy_head_message), arrayList);
        com.google.android.gms.internal.ads.a.v("empathy_long_message=", Internal.sanitize(this.empathy_long_message), arrayList);
        com.google.android.gms.internal.ads.a.v("not_now_button_name=", Internal.sanitize(this.not_now_button_name), arrayList);
        com.google.android.gms.internal.ads.a.v("most_tipped_text=", Internal.sanitize(this.most_tipped_text), arrayList);
        com.google.android.gms.internal.ads.a.v("manual_amount_button_name=", Internal.sanitize(this.manual_amount_button_name), arrayList);
        com.google.android.gms.internal.ads.a.v("opt_in_message=", Internal.sanitize(this.opt_in_message), arrayList);
        ThankYouCard thankYouCard = this.thank_you_card;
        if (thankYouCard != null) {
            arrayList.add("thank_you_card=" + thankYouCard);
        }
        TipWarnMessage tipWarnMessage = this.tip_warn_message;
        if (tipWarnMessage != null) {
            arrayList.add("tip_warn_message=" + tipWarnMessage);
        }
        return CollectionsKt.b0(arrayList, ", ", "TipMessages{", "}", null, 56);
    }

    public TipMessages() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }

    public TipMessages(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, ThankYouCard thankYouCard, TipWarnMessage tipWarnMessage, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.rating_text = str2;
        this.pre_amount_select_lottie_id = str3;
        this.post_amount_select_lottie_id = str4;
        this.empathy_head_message = str5;
        this.empathy_long_message = str6;
        this.not_now_button_name = str7;
        this.most_tipped_text = str8;
        this.manual_amount_button_name = str9;
        this.opt_in_message = str10;
        this.thank_you_card = thankYouCard;
        this.tip_warn_message = tipWarnMessage;
    }
}
