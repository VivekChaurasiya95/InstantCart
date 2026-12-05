package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0014\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b \u0010\u0016R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b'\u0010\u001b¨\u0006("}, d2 = {"Lcom/swiggy/presentation/food/v2/ExpectationNotifier;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/presentation/food/v2/ExpectationNotifierIcon;", "icon", "Lcom/swiggy/presentation/food/v2/ExpectationNotifierPopup;", "popup", "type", "enriched_text", "Lcom/swiggy/presentation/food/v2/HalfCardPopUpInfo;", "half_card_popup", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "lotte", "trailing_icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/ExpectationNotifierIcon;Lcom/swiggy/presentation/food/v2/ExpectationNotifierPopup;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/HalfCardPopUpInfo;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;Lcom/swiggy/presentation/food/v2/ExpectationNotifierIcon;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "getText$annotations", "()V", "Lcom/swiggy/presentation/food/v2/ExpectationNotifierIcon;", "getIcon", "()Lcom/swiggy/presentation/food/v2/ExpectationNotifierIcon;", "Lcom/swiggy/presentation/food/v2/ExpectationNotifierPopup;", "getPopup", "()Lcom/swiggy/presentation/food/v2/ExpectationNotifierPopup;", "getType", "getEnriched_text", "Lcom/swiggy/presentation/food/v2/HalfCardPopUpInfo;", "getHalf_card_popup", "()Lcom/swiggy/presentation/food/v2/HalfCardPopUpInfo;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "getLotte", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteCardInfo;", "getTrailing_icon", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExpectationNotifier extends Message {

    @NotNull
    public static final ProtoAdapter<ExpectationNotifier> ADAPTER = new z3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ExpectationNotifier.class), "type.googleapis.com/swiggy.presentation.food.v2.ExpectationNotifier", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "enrichedText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String enriched_text;

    @WireField(adapter = "com.swiggy.presentation.food.v2.HalfCardPopUpInfo#ADAPTER", jsonName = "halfCardPopup", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final HalfCardPopUpInfo half_card_popup;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ExpectationNotifierIcon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ExpectationNotifierIcon icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteCardInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final LotteInfoLayoutCard.LotteCardInfo lotte;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ExpectationNotifierPopup#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ExpectationNotifierPopup popup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String text;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ExpectationNotifierIcon#ADAPTER", jsonName = "trailingIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ExpectationNotifierIcon trailing_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String type;

    public /* synthetic */ ExpectationNotifier(String str, ExpectationNotifierIcon expectationNotifierIcon, ExpectationNotifierPopup expectationNotifierPopup, String str2, String str3, HalfCardPopUpInfo halfCardPopUpInfo, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, ExpectationNotifierIcon expectationNotifierIcon2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : expectationNotifierIcon, (i2 & 4) != 0 ? null : expectationNotifierPopup, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? null : halfCardPopUpInfo, (i2 & 64) != 0 ? null : lotteCardInfo, (i2 & 128) != 0 ? null : expectationNotifierIcon2, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static ExpectationNotifier a(ExpectationNotifier expectationNotifier, ExpectationNotifierIcon expectationNotifierIcon, ExpectationNotifierPopup expectationNotifierPopup, HalfCardPopUpInfo halfCardPopUpInfo, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, ExpectationNotifierIcon expectationNotifierIcon2, ByteString byteString) {
        String str = expectationNotifier.text;
        String str2 = expectationNotifier.type;
        String str3 = expectationNotifier.enriched_text;
        expectationNotifier.getClass();
        return new ExpectationNotifier(str, expectationNotifierIcon, expectationNotifierPopup, str2, str3, halfCardPopUpInfo, lotteCardInfo, expectationNotifierIcon2, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getText$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExpectationNotifier)) {
            return false;
        }
        ExpectationNotifier expectationNotifier = (ExpectationNotifier) obj;
        return Intrinsics.e(unknownFields(), expectationNotifier.unknownFields()) && Intrinsics.e(this.text, expectationNotifier.text) && Intrinsics.e(this.icon, expectationNotifier.icon) && Intrinsics.e(this.popup, expectationNotifier.popup) && Intrinsics.e(this.type, expectationNotifier.type) && Intrinsics.e(this.enriched_text, expectationNotifier.enriched_text) && Intrinsics.e(this.half_card_popup, expectationNotifier.half_card_popup) && Intrinsics.e(this.lotte, expectationNotifier.lotte) && Intrinsics.e(this.trailing_icon, expectationNotifier.trailing_icon);
    }

    @NotNull
    public final String getEnriched_text() {
        return this.enriched_text;
    }

    public final HalfCardPopUpInfo getHalf_card_popup() {
        return this.half_card_popup;
    }

    public final ExpectationNotifierIcon getIcon() {
        return this.icon;
    }

    public final LotteInfoLayoutCard.LotteCardInfo getLotte() {
        return this.lotte;
    }

    public final ExpectationNotifierPopup getPopup() {
        return this.popup;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final ExpectationNotifierIcon getTrailing_icon() {
        return this.trailing_icon;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text);
        ExpectationNotifierIcon expectationNotifierIcon = this.icon;
        int iHashCode = (iB + (expectationNotifierIcon != null ? expectationNotifierIcon.hashCode() : 0)) * 37;
        ExpectationNotifierPopup expectationNotifierPopup = this.popup;
        int iB2 = defpackage.w.b(defpackage.w.b((iHashCode + (expectationNotifierPopup != null ? expectationNotifierPopup.hashCode() : 0)) * 37, 37, this.type), 37, this.enriched_text);
        HalfCardPopUpInfo halfCardPopUpInfo = this.half_card_popup;
        int iHashCode2 = (iB2 + (halfCardPopUpInfo != null ? halfCardPopUpInfo.hashCode() : 0)) * 37;
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lotte;
        int iHashCode3 = (iHashCode2 + (lotteCardInfo != null ? lotteCardInfo.hashCode() : 0)) * 37;
        ExpectationNotifierIcon expectationNotifierIcon2 = this.trailing_icon;
        int iHashCode4 = iHashCode3 + (expectationNotifierIcon2 != null ? expectationNotifierIcon2.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        ExpectationNotifierIcon expectationNotifierIcon = this.icon;
        if (expectationNotifierIcon != null) {
            arrayList.add("icon=" + expectationNotifierIcon);
        }
        ExpectationNotifierPopup expectationNotifierPopup = this.popup;
        if (expectationNotifierPopup != null) {
            arrayList.add("popup=" + expectationNotifierPopup);
        }
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("enriched_text=", Internal.sanitize(this.enriched_text), arrayList);
        HalfCardPopUpInfo halfCardPopUpInfo = this.half_card_popup;
        if (halfCardPopUpInfo != null) {
            arrayList.add("half_card_popup=" + halfCardPopUpInfo);
        }
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = this.lotte;
        if (lotteCardInfo != null) {
            arrayList.add("lotte=" + lotteCardInfo);
        }
        ExpectationNotifierIcon expectationNotifierIcon2 = this.trailing_icon;
        if (expectationNotifierIcon2 != null) {
            arrayList.add("trailing_icon=" + expectationNotifierIcon2);
        }
        return CollectionsKt.b0(arrayList, ", ", "ExpectationNotifier{", "}", null, 56);
    }

    public ExpectationNotifier() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public ExpectationNotifier(@NotNull String str, ExpectationNotifierIcon expectationNotifierIcon, ExpectationNotifierPopup expectationNotifierPopup, @NotNull String str2, @NotNull String str3, HalfCardPopUpInfo halfCardPopUpInfo, LotteInfoLayoutCard.LotteCardInfo lotteCardInfo, ExpectationNotifierIcon expectationNotifierIcon2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = str;
        this.icon = expectationNotifierIcon;
        this.popup = expectationNotifierPopup;
        this.type = str2;
        this.enriched_text = str3;
        this.half_card_popup = halfCardPopUpInfo;
        this.lotte = lotteCardInfo;
        this.trailing_icon = expectationNotifierIcon2;
    }
}
