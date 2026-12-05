package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.RichText;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bk\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0019\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b!\u0010 R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealNote;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/presentation/dinersone/v1/TermsAndConditions;", "things_to_remember", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "tnc", "things_to_remember_v2", "", "default_collapsed", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "widget_theme", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/TermsAndConditions;Lcom/swiggy/gandalf/widgets/v2/RichText;Lcom/swiggy/gandalf/widgets/v2/RichText;ZLcom/swiggy/gandalf/widgets/v2/Layout$Theme;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getText", "Lcom/swiggy/presentation/dinersone/v1/TermsAndConditions;", "getThings_to_remember", "()Lcom/swiggy/presentation/dinersone/v1/TermsAndConditions;", "getThings_to_remember$annotations", "()V", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "getTnc", "()Lcom/swiggy/gandalf/widgets/v2/RichText;", "getThings_to_remember_v2", "Z", "getDefault_collapsed", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getWidget_theme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics_info", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DealNote extends Message {

    @NotNull
    public static final ProtoAdapter<DealNote> ADAPTER = new x(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DealNote.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DealNote", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "analyticsInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Analytics analytics_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "defaultCollapsed", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean default_collapsed;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TermsAndConditions#ADAPTER", jsonName = "thingsToRemember", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TermsAndConditions things_to_remember;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", jsonName = "thingsToRememberV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final RichText things_to_remember_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final RichText tnc;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", jsonName = "widgetTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Layout.Theme widget_theme;

    public /* synthetic */ DealNote(String str, String str2, TermsAndConditions termsAndConditions, RichText richText, RichText richText2, boolean z, Layout.Theme theme, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : termsAndConditions, (i2 & 8) != 0 ? null : richText, (i2 & 16) != 0 ? null : richText2, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? null : theme, (i2 & 128) != 0 ? null : analytics, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static DealNote a(DealNote dealNote, TermsAndConditions termsAndConditions, RichText richText, RichText richText2, Layout.Theme theme, Analytics analytics, ByteString byteString) {
        String str = dealNote.title;
        String str2 = dealNote.text;
        boolean z = dealNote.default_collapsed;
        dealNote.getClass();
        return new DealNote(str, str2, termsAndConditions, richText, richText2, z, theme, analytics, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getThings_to_remember$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DealNote)) {
            return false;
        }
        DealNote dealNote = (DealNote) obj;
        return Intrinsics.e(unknownFields(), dealNote.unknownFields()) && Intrinsics.e(this.title, dealNote.title) && Intrinsics.e(this.text, dealNote.text) && Intrinsics.e(this.things_to_remember, dealNote.things_to_remember) && Intrinsics.e(this.tnc, dealNote.tnc) && Intrinsics.e(this.things_to_remember_v2, dealNote.things_to_remember_v2) && this.default_collapsed == dealNote.default_collapsed && Intrinsics.e(this.widget_theme, dealNote.widget_theme) && Intrinsics.e(this.analytics_info, dealNote.analytics_info);
    }

    public final Analytics getAnalytics_info() {
        return this.analytics_info;
    }

    public final boolean getDefault_collapsed() {
        return this.default_collapsed;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final TermsAndConditions getThings_to_remember() {
        return this.things_to_remember;
    }

    public final RichText getThings_to_remember_v2() {
        return this.things_to_remember_v2;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final RichText getTnc() {
        return this.tnc;
    }

    public final Layout.Theme getWidget_theme() {
        return this.widget_theme;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.text);
        TermsAndConditions termsAndConditions = this.things_to_remember;
        int iHashCode = (iB + (termsAndConditions != null ? termsAndConditions.hashCode() : 0)) * 37;
        RichText richText = this.tnc;
        int iHashCode2 = (iHashCode + (richText != null ? richText.hashCode() : 0)) * 37;
        RichText richText2 = this.things_to_remember_v2;
        int iC = defpackage.w.c((iHashCode2 + (richText2 != null ? richText2.hashCode() : 0)) * 37, 37, this.default_collapsed);
        Layout.Theme theme = this.widget_theme;
        int iHashCode3 = (iC + (theme != null ? theme.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics_info;
        int iHashCode4 = iHashCode3 + (analytics != null ? analytics.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        TermsAndConditions termsAndConditions = this.things_to_remember;
        if (termsAndConditions != null) {
            arrayList.add("things_to_remember=" + termsAndConditions);
        }
        RichText richText = this.tnc;
        if (richText != null) {
            arrayList.add("tnc=" + richText);
        }
        RichText richText2 = this.things_to_remember_v2;
        if (richText2 != null) {
            arrayList.add("things_to_remember_v2=" + richText2);
        }
        com.appsflyer.internal.k.y("default_collapsed=", arrayList, this.default_collapsed);
        Layout.Theme theme = this.widget_theme;
        if (theme != null) {
            arrayList.add("widget_theme=" + theme);
        }
        Analytics analytics = this.analytics_info;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics_info=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "DealNote{", "}", null, 56);
    }

    public DealNote() {
        this(null, null, null, null, null, false, null, null, null, 511, null);
    }

    public DealNote(@NotNull String str, @NotNull String str2, TermsAndConditions termsAndConditions, RichText richText, RichText richText2, boolean z, Layout.Theme theme, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.text = str2;
        this.things_to_remember = termsAndConditions;
        this.tnc = richText;
        this.things_to_remember_v2 = richText2;
        this.default_collapsed = z;
        this.widget_theme = theme;
        this.analytics_info = analytics;
    }
}
