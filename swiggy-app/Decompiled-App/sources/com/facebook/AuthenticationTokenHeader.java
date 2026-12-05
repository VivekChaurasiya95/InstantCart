package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.a1;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/AuthenticationTokenHeader;", "Landroid/os/Parcelable;", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class AuthenticationTokenHeader implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AuthenticationTokenHeader> CREATOR = new com.google.android.gms.maps.model.j(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15907a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15908c;

    public AuthenticationTokenHeader(Parcel parcel) {
        String string = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string, "alg");
        this.f15907a = string;
        String string2 = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string2, "typ");
        this.b = string2;
        String string3 = parcel.readString();
        com.facebook.appevents.cloudbridge.c.P(string3, "kid");
        this.f15908c = string3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationTokenHeader)) {
            return false;
        }
        AuthenticationTokenHeader authenticationTokenHeader = (AuthenticationTokenHeader) obj;
        return Intrinsics.e(this.f15907a, authenticationTokenHeader.f15907a) && Intrinsics.e(this.b, authenticationTokenHeader.b) && Intrinsics.e(this.f15908c, authenticationTokenHeader.f15908c);
    }

    public final int hashCode() {
        return this.f15908c.hashCode() + defpackage.w.b(defpackage.w.b(527, 31, this.f15907a), 31, this.b);
    }

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", this.f15907a);
        jSONObject.put("typ", this.b);
        return a1.o(jSONObject, jSONObject, "kid", this.f15908c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f15907a);
        parcel.writeString(this.b);
        parcel.writeString(this.f15908c);
    }
}
