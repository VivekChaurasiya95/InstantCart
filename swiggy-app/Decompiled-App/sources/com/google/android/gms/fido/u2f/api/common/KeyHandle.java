package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.gson.internal.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class KeyHandle extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<KeyHandle> CREATOR = new com.google.android.gms.common.moduleinstall.b(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21038a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ProtocolVersion f21039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f21040d;

    public KeyHandle(int i2, String str, ArrayList arrayList, byte[] bArr) {
        this.f21038a = i2;
        this.b = bArr;
        try {
            this.f21039c = ProtocolVersion.fromString(str);
            this.f21040d = arrayList;
        } catch (ProtocolVersion.UnsupportedProtocolException e2) {
            c.q(e2);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyHandle)) {
            return false;
        }
        KeyHandle keyHandle = (KeyHandle) obj;
        List list = keyHandle.f21040d;
        if (!Arrays.equals(this.b, keyHandle.b) || !this.f21039c.equals(keyHandle.f21039c)) {
            return false;
        }
        List list2 = this.f21040d;
        if (list2 == null && list == null) {
            return true;
        }
        return list2 != null && list != null && list2.containsAll(list) && list.containsAll(list2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.b)), this.f21039c, this.f21040d});
    }

    public final String toString() {
        List list = this.f21040d;
        String string = list == null ? "null" : list.toString();
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? null : Base64.encodeToString(bArr, 0);
        StringBuilder sb = new StringBuilder("{keyHandle: ");
        sb.append(strEncodeToString);
        sb.append(", version: ");
        sb.append(this.f21039c);
        sb.append(", transports: ");
        return l.v(sb, string, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21038a);
        x.P0(parcel, 2, this.b, false);
        x.Y0(parcel, 3, this.f21039c.toString(), false);
        x.c1(parcel, 4, this.f21040d, false);
        x.f1(iE1, parcel);
    }
}
