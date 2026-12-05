package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
@Deprecated
public class RegisteredKey extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RegisteredKey> CREATOR = new com.google.android.gms.common.moduleinstall.b(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyHandle f21052a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21053c;

    public RegisteredKey(KeyHandle keyHandle, String str, String str2) {
        c0.i(keyHandle);
        this.f21052a = keyHandle;
        this.f21053c = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisteredKey)) {
            return false;
        }
        RegisteredKey registeredKey = (RegisteredKey) obj;
        String str = registeredKey.f21053c;
        String str2 = this.f21053c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (!this.f21052a.equals(registeredKey.f21052a)) {
            return false;
        }
        String str3 = registeredKey.b;
        String str4 = this.b;
        if (str4 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str4.equals(str3)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.f21053c;
        int iHashCode = this.f21052a.hashCode() + (((str == null ? 0 : str.hashCode()) + 31) * 31);
        String str2 = this.b;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        KeyHandle keyHandle = this.f21052a;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("keyHandle", Base64.encodeToString(keyHandle.b, 11));
            ProtocolVersion protocolVersion = keyHandle.f21039c;
            if (protocolVersion != ProtocolVersion.UNKNOWN) {
                jSONObject.put(LoggingConstants.VERSION_KEY, protocolVersion.toString());
            }
            List list = keyHandle.f21040d;
            if (list != null) {
                jSONObject.put("transports", list.toString());
            }
            String str = this.f21053c;
            if (str != null) {
                jSONObject.put("challenge", str);
            }
            String str2 = this.b;
            if (str2 != null) {
                jSONObject.put("appId", str2);
            }
            return JSONObjectInstrumentation.toString(jSONObject);
        } catch (JSONException e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 2, this.f21052a, i2, false);
        x.Y0(parcel, 3, this.f21053c, false);
        x.Y0(parcel, 4, this.b, false);
        x.f1(iE1, parcel);
    }
}
