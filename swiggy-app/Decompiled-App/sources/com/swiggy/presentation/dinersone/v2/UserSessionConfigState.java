package com.swiggy.presentation.dinersone.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR \u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000e\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/UserSessionConfigState;", "Lcom/squareup/wire/Message;", "", "", "exists", "consent_value", "consent_value_v2", "Lokio/ByteString;", "unknownFields", "<init>", "(ZZLjava/lang/Boolean;Lokio/ByteString;)V", "Z", "getExists", "()Z", "getConsent_value", "getConsent_value$annotations", "()V", "Ljava/lang/Boolean;", "getConsent_value_v2", "()Ljava/lang/Boolean;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UserSessionConfigState extends Message {

    @NotNull
    public static final ProtoAdapter<UserSessionConfigState> ADAPTER = new k(FieldEncoding.LENGTH_DELIMITED, q.a(UserSessionConfigState.class), "type.googleapis.com/swiggy.presentation.dinersone.v2.UserSessionConfigState", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v2/digital_menu_user_session_config.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "consentValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean consent_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL_VALUE", jsonName = "consentValueV2", schemaIndex = 2, tag = 3)
    private final Boolean consent_value_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean exists;

    public /* synthetic */ UserSessionConfigState(boolean z, boolean z2, Boolean bool, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? null : bool, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static UserSessionConfigState a(UserSessionConfigState userSessionConfigState, Boolean bool, ByteString byteString) {
        boolean z = userSessionConfigState.exists;
        boolean z2 = userSessionConfigState.consent_value;
        userSessionConfigState.getClass();
        return new UserSessionConfigState(z, z2, bool, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getConsent_value$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserSessionConfigState)) {
            return false;
        }
        UserSessionConfigState userSessionConfigState = (UserSessionConfigState) obj;
        return Intrinsics.e(unknownFields(), userSessionConfigState.unknownFields()) && this.exists == userSessionConfigState.exists && this.consent_value == userSessionConfigState.consent_value && Intrinsics.e(this.consent_value_v2, userSessionConfigState.consent_value_v2);
    }

    public final boolean getConsent_value() {
        return this.consent_value;
    }

    public final Boolean getConsent_value_v2() {
        return this.consent_value_v2;
    }

    public final boolean getExists() {
        return this.exists;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = w.c(w.c(unknownFields().hashCode() * 37, 37, this.exists), 37, this.consent_value);
        Boolean bool = this.consent_value_v2;
        int iHashCode = iC + (bool != null ? bool.hashCode() : 0);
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
        com.appsflyer.internal.k.y("exists=", arrayList, this.exists);
        com.appsflyer.internal.k.y("consent_value=", arrayList, this.consent_value);
        Boolean bool = this.consent_value_v2;
        if (bool != null) {
            arrayList.add("consent_value_v2=" + bool);
        }
        return CollectionsKt.b0(arrayList, ", ", "UserSessionConfigState{", "}", null, 56);
    }

    public UserSessionConfigState() {
        this(false, false, null, null, 15, null);
    }

    public UserSessionConfigState(boolean z, boolean z2, Boolean bool, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.exists = z;
        this.consent_value = z2;
        this.consent_value_v2 = bool;
    }
}
