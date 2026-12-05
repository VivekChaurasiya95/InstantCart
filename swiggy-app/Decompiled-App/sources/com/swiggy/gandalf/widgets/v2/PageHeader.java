package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PageHeader;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Label;", EntityTileTextContainer.TITLE, "subtitle", "", "image_id", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Label;Lcom/swiggy/gandalf/widgets/v2/Label;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Label;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/Label;", "getSubtitle", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/util/List;", "getDescription", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PageHeader extends Message {

    @NotNull
    public static final ProtoAdapter<PageHeader> ADAPTER = new eh(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PageHeader.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PageHeader", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/page_header.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<String> description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Label subtitle;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Label#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Label title;

    public PageHeader(Label label, Label label2, String str, Cta cta, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : label, (i2 & 2) != 0 ? null : label2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static PageHeader a(PageHeader pageHeader, Label label, Label label2, Cta cta, ByteString byteString) {
        String str = pageHeader.image_id;
        List<String> list = pageHeader.description;
        pageHeader.getClass();
        return new PageHeader(label, label2, str, cta, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PageHeader)) {
            return false;
        }
        PageHeader pageHeader = (PageHeader) obj;
        return Intrinsics.e(unknownFields(), pageHeader.unknownFields()) && Intrinsics.e(this.title, pageHeader.title) && Intrinsics.e(this.subtitle, pageHeader.subtitle) && Intrinsics.e(this.image_id, pageHeader.image_id) && Intrinsics.e(this.cta, pageHeader.cta) && Intrinsics.e(this.description, pageHeader.description);
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<String> getDescription() {
        return this.description;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    public final Label getSubtitle() {
        return this.subtitle;
    }

    public final Label getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Label label = this.title;
        int iHashCode2 = (iHashCode + (label != null ? label.hashCode() : 0)) * 37;
        Label label2 = this.subtitle;
        int iB = defpackage.w.b((iHashCode2 + (label2 != null ? label2.hashCode() : 0)) * 37, 37, this.image_id);
        Cta cta = this.cta;
        int iHashCode3 = this.description.hashCode() + ((iB + (cta != null ? cta.hashCode() : 0)) * 37);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Label label = this.title;
        if (label != null) {
            arrayList.add("title=" + label);
        }
        Label label2 = this.subtitle;
        if (label2 != null) {
            arrayList.add("subtitle=" + label2);
        }
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        if (!this.description.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "PageHeader{", "}", null, 56);
    }

    public PageHeader() {
        this(null, null, null, null, null, null, 63, null);
    }

    public PageHeader(Label label, Label label2, @NotNull String str, Cta cta, @NotNull List<String> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = label;
        this.subtitle = label2;
        this.image_id = str;
        this.cta = cta;
        this.description = Internal.immutableCopyOf(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, list);
    }
}
