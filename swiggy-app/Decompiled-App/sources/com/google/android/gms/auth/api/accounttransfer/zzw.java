package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import com.google.android.exoplayer2.offline.b;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import com.google.android.gms.internal.auth.zzbz;
import com.google.gson.internal.c;
import defpackage.e;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzw extends zzbz {
    public static final Parcelable.Creator<zzw> CREATOR = new b(12);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f20371h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f20372a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f20373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f20375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PendingIntent f20376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DeviceMetaData f20377g;

    static {
        HashMap map = new HashMap();
        f20371h = map;
        map.put("accountType", new FastJsonResponse$Field(7, false, 7, false, "accountType", 2, null));
        map.put("status", new FastJsonResponse$Field(0, false, 0, false, "status", 3, null));
        map.put("transferBytes", new FastJsonResponse$Field(8, false, 8, false, "transferBytes", 4, null));
    }

    public zzw(HashSet hashSet, int i2, String str, int i3, byte[] bArr, PendingIntent pendingIntent, DeviceMetaData deviceMetaData) {
        this.f20372a = hashSet;
        this.b = i2;
        this.f20373c = str;
        this.f20374d = i3;
        this.f20375e = bArr;
        this.f20376f = pendingIntent;
        this.f20377g = deviceMetaData;
    }

    @Override // com.google.android.gms.common.server.response.a
    public final /* synthetic */ Map getFieldMappings() {
        return f20371h;
    }

    @Override // com.google.android.gms.common.server.response.a
    public final Object getFieldValue(FastJsonResponse$Field fastJsonResponse$Field) {
        int i2 = fastJsonResponse$Field.f20861g;
        if (i2 == 1) {
            return Integer.valueOf(this.b);
        }
        if (i2 == 2) {
            return this.f20373c;
        }
        if (i2 == 3) {
            return Integer.valueOf(this.f20374d);
        }
        if (i2 == 4) {
            return this.f20375e;
        }
        e.f(l.i(i2, "Unknown SafeParcelable id="));
        return null;
    }

    @Override // com.google.android.gms.common.server.response.a
    public final boolean isFieldSet(FastJsonResponse$Field fastJsonResponse$Field) {
        return this.f20372a.contains(Integer.valueOf(fastJsonResponse$Field.f20861g));
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void setDecodedBytesInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, byte[] bArr) {
        int i2 = fastJsonResponse$Field.f20861g;
        if (i2 != 4) {
            c.t(l.j(i2, "Field with id=", " is not known to be a byte array."));
        } else {
            this.f20375e = bArr;
            this.f20372a.add(Integer.valueOf(i2));
        }
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void setIntegerInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, int i2) {
        int i3 = fastJsonResponse$Field.f20861g;
        if (i3 != 3) {
            c.t(l.j(i3, "Field with id=", " is not known to be an int."));
        } else {
            this.f20374d = i2;
            this.f20372a.add(Integer.valueOf(i3));
        }
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void setStringInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, String str2) {
        int i2 = fastJsonResponse$Field.f20861g;
        if (i2 != 2) {
            kotlinx.io.a.m("Field with id=%d is not known to be a string.", new Object[]{Integer.valueOf(i2)});
        } else {
            this.f20373c = str2;
            this.f20372a.add(Integer.valueOf(i2));
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        HashSet hashSet = this.f20372a;
        if (hashSet.contains(1)) {
            x.d1(parcel, 1, 4);
            parcel.writeInt(this.b);
        }
        if (hashSet.contains(2)) {
            x.Y0(parcel, 2, this.f20373c, true);
        }
        if (hashSet.contains(3)) {
            int i3 = this.f20374d;
            x.d1(parcel, 3, 4);
            parcel.writeInt(i3);
        }
        if (hashSet.contains(4)) {
            x.P0(parcel, 4, this.f20375e, true);
        }
        if (hashSet.contains(5)) {
            x.X0(parcel, 5, this.f20376f, i2, true);
        }
        if (hashSet.contains(6)) {
            x.X0(parcel, 6, this.f20377g, i2, true);
        }
        x.f1(iE1, parcel);
    }
}
