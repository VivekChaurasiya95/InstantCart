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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FaqsWidget;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "", "Lcom/swiggy/gandalf/widgets/v2/Faq;", "faq", "Lcom/swiggy/gandalf/widgets/v2/FaqUiMetaInfo;", "faq_ui_meta_info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/FaqUiMetaInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/FaqUiMetaInfo;", "getFaq_ui_meta_info", "()Lcom/swiggy/gandalf/widgets/v2/FaqUiMetaInfo;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getFaq", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FaqsWidget extends Message {

    @NotNull
    public static final ProtoAdapter<FaqsWidget> ADAPTER = new j7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FaqsWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FaqsWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/swiggy_one_faqs.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Faq#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Faq> faq;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FaqUiMetaInfo#ADAPTER", jsonName = "faqUiMetaInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final FaqUiMetaInfo faq_ui_meta_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public FaqsWidget(String str, List list, FaqUiMetaInfo faqUiMetaInfo, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : faqUiMetaInfo, (i2 & 8) != 0 ? null : analytics, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static FaqsWidget a(FaqsWidget faqsWidget, List list, FaqUiMetaInfo faqUiMetaInfo, Analytics analytics, ByteString byteString) {
        String str = faqsWidget.title;
        faqsWidget.getClass();
        return new FaqsWidget(str, list, faqUiMetaInfo, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FaqsWidget)) {
            return false;
        }
        FaqsWidget faqsWidget = (FaqsWidget) obj;
        return Intrinsics.e(unknownFields(), faqsWidget.unknownFields()) && Intrinsics.e(this.title, faqsWidget.title) && Intrinsics.e(this.faq, faqsWidget.faq) && Intrinsics.e(this.faq_ui_meta_info, faqsWidget.faq_ui_meta_info) && Intrinsics.e(this.analytics, faqsWidget.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<Faq> getFaq() {
        return this.faq;
    }

    public final FaqUiMetaInfo getFaq_ui_meta_info() {
        return this.faq_ui_meta_info;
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
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.faq);
        FaqUiMetaInfo faqUiMetaInfo = this.faq_ui_meta_info;
        int iHashCode = (iD + (faqUiMetaInfo != null ? faqUiMetaInfo.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode2 = iHashCode + (analytics != null ? analytics.hashCode() : 0);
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
        if (!this.faq.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("faq=", arrayList, this.faq);
        }
        FaqUiMetaInfo faqUiMetaInfo = this.faq_ui_meta_info;
        if (faqUiMetaInfo != null) {
            arrayList.add("faq_ui_meta_info=" + faqUiMetaInfo);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "FaqsWidget{", "}", null, 56);
    }

    public FaqsWidget() {
        this(null, null, null, null, null, 31, null);
    }

    public FaqsWidget(@NotNull String str, @NotNull List<Faq> list, FaqUiMetaInfo faqUiMetaInfo, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.faq_ui_meta_info = faqUiMetaInfo;
        this.analytics = analytics;
        this.faq = Internal.immutableCopyOf("faq", list);
    }
}
