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
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InstamartUnserviceableBanner;", "Lcom/squareup/wire/Message;", "", "", "image_id", EntityTileTextContainer.TITLE, "subtitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getDescription", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartUnserviceableBanner extends Message {

    @NotNull
    public static final ProtoAdapter<InstamartUnserviceableBanner> ADAPTER = new ub(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InstamartUnserviceableBanner.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.InstamartUnserviceableBanner", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/instamart_unserviceable_banner.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public /* synthetic */ InstamartUnserviceableBanner(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static InstamartUnserviceableBanner a(InstamartUnserviceableBanner instamartUnserviceableBanner, ByteString byteString) {
        String str = instamartUnserviceableBanner.image_id;
        String str2 = instamartUnserviceableBanner.title;
        String str3 = instamartUnserviceableBanner.subtitle;
        String str4 = instamartUnserviceableBanner.description;
        instamartUnserviceableBanner.getClass();
        return new InstamartUnserviceableBanner(str, str2, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InstamartUnserviceableBanner)) {
            return false;
        }
        InstamartUnserviceableBanner instamartUnserviceableBanner = (InstamartUnserviceableBanner) obj;
        return Intrinsics.e(unknownFields(), instamartUnserviceableBanner.unknownFields()) && Intrinsics.e(this.image_id, instamartUnserviceableBanner.image_id) && Intrinsics.e(this.title, instamartUnserviceableBanner.title) && Intrinsics.e(this.subtitle, instamartUnserviceableBanner.subtitle) && Intrinsics.e(this.description, instamartUnserviceableBanner.description);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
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
        int iHashCode = this.description.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image_id), 37, this.title), 37, this.subtitle);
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
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "InstamartUnserviceableBanner{", "}", null, 56);
    }

    public InstamartUnserviceableBanner() {
        this(null, null, null, null, null, 31, null);
    }

    public InstamartUnserviceableBanner(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.image_id = str;
        this.title = str2;
        this.subtitle = str3;
        this.description = str4;
    }
}
