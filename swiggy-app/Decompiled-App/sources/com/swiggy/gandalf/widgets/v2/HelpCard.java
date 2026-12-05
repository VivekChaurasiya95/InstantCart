package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BU\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/HelpCard;", "Lcom/squareup/wire/Message;", "", "", "help_image", EntityTileTextContainer.TITLE, "subtitle", "call_image", "", "phone_no", "Lcom/swiggy/gandalf/widgets/v2/HelpCardButton;", "help_card_button", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/HelpCardButton;Lokio/ByteString;)V", "Ljava/lang/String;", "getHelp_image", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getCall_image", "Lcom/swiggy/gandalf/widgets/v2/HelpCardButton;", "getHelp_card_button", "()Lcom/swiggy/gandalf/widgets/v2/HelpCardButton;", "Ljava/util/List;", "getPhone_no", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HelpCard extends Message {

    @NotNull
    public static final ProtoAdapter<HelpCard> ADAPTER = new ja(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HelpCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.HelpCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/help_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "callImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String call_image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HelpCardButton#ADAPTER", jsonName = "helpCardButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final HelpCardButton help_card_button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "helpImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String help_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "phoneNo", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<String> phone_no;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public HelpCard(String str, String str2, String str3, String str4, List list, HelpCardButton helpCardButton, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? null : helpCardButton, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static HelpCard a(HelpCard helpCard, HelpCardButton helpCardButton, ByteString byteString) {
        String str = helpCard.help_image;
        String str2 = helpCard.title;
        String str3 = helpCard.subtitle;
        String str4 = helpCard.call_image;
        List<String> list = helpCard.phone_no;
        helpCard.getClass();
        return new HelpCard(str, str2, str3, str4, list, helpCardButton, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HelpCard)) {
            return false;
        }
        HelpCard helpCard = (HelpCard) obj;
        return Intrinsics.e(unknownFields(), helpCard.unknownFields()) && Intrinsics.e(this.help_image, helpCard.help_image) && Intrinsics.e(this.title, helpCard.title) && Intrinsics.e(this.subtitle, helpCard.subtitle) && Intrinsics.e(this.call_image, helpCard.call_image) && Intrinsics.e(this.phone_no, helpCard.phone_no) && Intrinsics.e(this.help_card_button, helpCard.help_card_button);
    }

    @NotNull
    public final String getCall_image() {
        return this.call_image;
    }

    public final HelpCardButton getHelp_card_button() {
        return this.help_card_button;
    }

    @NotNull
    public final String getHelp_image() {
        return this.help_image;
    }

    @NotNull
    public final List<String> getPhone_no() {
        return this.phone_no;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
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
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.help_image), 37, this.title), 37, this.subtitle), 37, this.call_image), 37, this.phone_no);
        HelpCardButton helpCardButton = this.help_card_button;
        int iHashCode = iD + (helpCardButton != null ? helpCardButton.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("help_image=", Internal.sanitize(this.help_image), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("call_image=", Internal.sanitize(this.call_image), arrayList);
        if (!this.phone_no.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("phone_no=", Internal.sanitize(this.phone_no), arrayList);
        }
        HelpCardButton helpCardButton = this.help_card_button;
        if (helpCardButton != null) {
            arrayList.add("help_card_button=" + helpCardButton);
        }
        return CollectionsKt.b0(arrayList, ", ", "HelpCard{", "}", null, 56);
    }

    public HelpCard() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public HelpCard(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<String> list, HelpCardButton helpCardButton, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.help_image = str;
        this.title = str2;
        this.subtitle = str3;
        this.call_image = str4;
        this.help_card_button = helpCardButton;
        this.phone_no = Internal.immutableCopyOf("phone_no", list);
    }
}
