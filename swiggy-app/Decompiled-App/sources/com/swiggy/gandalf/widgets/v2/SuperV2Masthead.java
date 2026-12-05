package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SuperV2Masthead;", "Lcom/squareup/wire/Message;", "", "", "user_status", "super_state", "super_type", "creative_id", "Lcom/swiggy/gandalf/widgets/v2/Plan;", "plan", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", EntityTileTextContainer.TITLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Plan;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getUser_status", "()Ljava/lang/String;", "getSuper_state", "getSuper_type", "getCreative_id", "Lcom/swiggy/gandalf/widgets/v2/Plan;", "getPlan", "()Lcom/swiggy/gandalf/widgets/v2/Plan;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getTitle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SuperV2Masthead extends Message {

    @NotNull
    public static final ProtoAdapter<SuperV2Masthead> ADAPTER = new sn(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SuperV2Masthead.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SuperV2Masthead", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/super_v2_masthead.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "creativeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String creative_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Plan#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Plan plan;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "superState", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String super_state;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "superType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String super_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "userStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String user_status;

    public /* synthetic */ SuperV2Masthead(String str, String str2, String str3, String str4, Plan plan, Cta cta, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? null : plan, (i2 & 32) != 0 ? null : cta, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static SuperV2Masthead a(SuperV2Masthead superV2Masthead, Plan plan, Cta cta, ByteString byteString) {
        String str = superV2Masthead.user_status;
        String str2 = superV2Masthead.super_state;
        String str3 = superV2Masthead.super_type;
        String str4 = superV2Masthead.creative_id;
        String str5 = superV2Masthead.title;
        superV2Masthead.getClass();
        return new SuperV2Masthead(str, str2, str3, str4, plan, cta, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SuperV2Masthead)) {
            return false;
        }
        SuperV2Masthead superV2Masthead = (SuperV2Masthead) obj;
        return Intrinsics.e(unknownFields(), superV2Masthead.unknownFields()) && Intrinsics.e(this.user_status, superV2Masthead.user_status) && Intrinsics.e(this.super_state, superV2Masthead.super_state) && Intrinsics.e(this.super_type, superV2Masthead.super_type) && Intrinsics.e(this.creative_id, superV2Masthead.creative_id) && Intrinsics.e(this.plan, superV2Masthead.plan) && Intrinsics.e(this.cta, superV2Masthead.cta) && Intrinsics.e(this.title, superV2Masthead.title);
    }

    @NotNull
    public final String getCreative_id() {
        return this.creative_id;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final Plan getPlan() {
        return this.plan;
    }

    @NotNull
    public final String getSuper_state() {
        return this.super_state;
    }

    @NotNull
    public final String getSuper_type() {
        return this.super_type;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUser_status() {
        return this.user_status;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.user_status), 37, this.super_state), 37, this.super_type), 37, this.creative_id);
        Plan plan = this.plan;
        int iHashCode = (iB + (plan != null ? plan.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode2 = this.title.hashCode() + ((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("user_status=", Internal.sanitize(this.user_status), arrayList);
        com.google.android.gms.internal.ads.a.v("super_state=", Internal.sanitize(this.super_state), arrayList);
        com.google.android.gms.internal.ads.a.v("super_type=", Internal.sanitize(this.super_type), arrayList);
        com.google.android.gms.internal.ads.a.v("creative_id=", Internal.sanitize(this.creative_id), arrayList);
        Plan plan = this.plan;
        if (plan != null) {
            arrayList.add("plan=" + plan);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SuperV2Masthead{", "}", null, 56);
    }

    public SuperV2Masthead() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public SuperV2Masthead(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, Plan plan, Cta cta, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_status = str;
        this.super_state = str2;
        this.super_type = str3;
        this.creative_id = str4;
        this.plan = plan;
        this.cta = cta;
        this.title = str5;
    }
}
