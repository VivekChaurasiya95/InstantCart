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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BS\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TermsAndConditions;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "background_image_id", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "bullet_cloudinary_image_id", "", "bullet_texts", "close_button_text", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getBackground_image_id", "getDescription", "getBullet_cloudinary_image_id", "getClose_button_text", "Ljava/util/List;", "getBullet_texts", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TermsAndConditions extends Message {

    @NotNull
    public static final ProtoAdapter<TermsAndConditions> ADAPTER = new no(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TermsAndConditions.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TermsAndConditions", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/tip_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String background_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bulletCloudinaryImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String bullet_cloudinary_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bulletTexts", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<String> bullet_texts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "closeButtonText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String close_button_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public TermsAndConditions(String str, String str2, String str3, String str4, List list, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static TermsAndConditions a(TermsAndConditions termsAndConditions, ByteString byteString) {
        String str = termsAndConditions.title;
        String str2 = termsAndConditions.background_image_id;
        String str3 = termsAndConditions.description;
        String str4 = termsAndConditions.bullet_cloudinary_image_id;
        List<String> list = termsAndConditions.bullet_texts;
        String str5 = termsAndConditions.close_button_text;
        termsAndConditions.getClass();
        return new TermsAndConditions(str, str2, str3, str4, list, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TermsAndConditions)) {
            return false;
        }
        TermsAndConditions termsAndConditions = (TermsAndConditions) obj;
        return Intrinsics.e(unknownFields(), termsAndConditions.unknownFields()) && Intrinsics.e(this.title, termsAndConditions.title) && Intrinsics.e(this.background_image_id, termsAndConditions.background_image_id) && Intrinsics.e(this.description, termsAndConditions.description) && Intrinsics.e(this.bullet_cloudinary_image_id, termsAndConditions.bullet_cloudinary_image_id) && Intrinsics.e(this.bullet_texts, termsAndConditions.bullet_texts) && Intrinsics.e(this.close_button_text, termsAndConditions.close_button_text);
    }

    @NotNull
    public final String getBackground_image_id() {
        return this.background_image_id;
    }

    @NotNull
    public final String getBullet_cloudinary_image_id() {
        return this.bullet_cloudinary_image_id;
    }

    @NotNull
    public final List<String> getBullet_texts() {
        return this.bullet_texts;
    }

    @NotNull
    public final String getClose_button_text() {
        return this.close_button_text;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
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
        int iHashCode = this.close_button_text.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.background_image_id), 37, this.description), 37, this.bullet_cloudinary_image_id), 37, this.bullet_texts);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("background_image_id=", Internal.sanitize(this.background_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("bullet_cloudinary_image_id=", Internal.sanitize(this.bullet_cloudinary_image_id), arrayList);
        if (!this.bullet_texts.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("bullet_texts=", Internal.sanitize(this.bullet_texts), arrayList);
        }
        com.google.android.gms.internal.ads.a.v("close_button_text=", Internal.sanitize(this.close_button_text), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TermsAndConditions{", "}", null, 56);
    }

    public TermsAndConditions() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public TermsAndConditions(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<String> list, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.background_image_id = str2;
        this.description = str3;
        this.bullet_cloudinary_image_id = str4;
        this.close_button_text = str5;
        this.bullet_texts = Internal.immutableCopyOf("bullet_texts", list);
    }
}
