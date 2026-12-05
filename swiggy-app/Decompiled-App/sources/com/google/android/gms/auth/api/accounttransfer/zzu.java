package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import com.google.android.gms.internal.auth.zzbz;
import defpackage.e;
import in.juspay.airborne.ota.Constants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzu extends zzbz {
    public static final Parcelable.Creator<zzu> CREATOR = new com.google.android.exoplayer2.scheduler.a(11);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap f20365g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f20366a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public zzw f20367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f20368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f20369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f20370f;

    static {
        HashMap map = new HashMap();
        f20365g = map;
        map.put("authenticatorInfo", new FastJsonResponse$Field(11, false, 11, false, "authenticatorInfo", 2, zzw.class));
        map.put("signature", new FastJsonResponse$Field(7, false, 7, false, "signature", 3, null));
        map.put(Constants.PACKAGE_DIR_NAME, new FastJsonResponse$Field(7, false, 7, false, Constants.PACKAGE_DIR_NAME, 4, null));
    }

    public zzu(HashSet hashSet, int i2, zzw zzwVar, String str, String str2, String str3) {
        this.f20366a = hashSet;
        this.b = i2;
        this.f20367c = zzwVar;
        this.f20368d = str;
        this.f20369e = str2;
        this.f20370f = str3;
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void addConcreteTypeInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, com.google.android.gms.common.server.response.a aVar) {
        int i2 = fastJsonResponse$Field.f20861g;
        if (i2 != 2) {
            kotlinx.io.a.m("Field with id=%d is not a known custom type. Found %s", new Object[]{Integer.valueOf(i2), aVar.getClass().getCanonicalName()});
        } else {
            this.f20367c = (zzw) aVar;
            this.f20366a.add(Integer.valueOf(i2));
        }
    }

    @Override // com.google.android.gms.common.server.response.a
    public final /* synthetic */ Map getFieldMappings() {
        return f20365g;
    }

    @Override // com.google.android.gms.common.server.response.a
    public final Object getFieldValue(FastJsonResponse$Field fastJsonResponse$Field) {
        int i2 = fastJsonResponse$Field.f20861g;
        if (i2 == 1) {
            return Integer.valueOf(this.b);
        }
        if (i2 == 2) {
            return this.f20367c;
        }
        if (i2 == 3) {
            return this.f20368d;
        }
        if (i2 == 4) {
            return this.f20369e;
        }
        e.f(l.i(i2, "Unknown SafeParcelable id="));
        return null;
    }

    @Override // com.google.android.gms.common.server.response.a
    public final boolean isFieldSet(FastJsonResponse$Field fastJsonResponse$Field) {
        return this.f20366a.contains(Integer.valueOf(fastJsonResponse$Field.f20861g));
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void setStringInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, String str2) {
        int i2 = fastJsonResponse$Field.f20861g;
        if (i2 == 3) {
            this.f20368d = str2;
        } else {
            if (i2 != 4) {
                kotlinx.io.a.m("Field with id=%d is not known to be a string.", new Object[]{Integer.valueOf(i2)});
                return;
            }
            this.f20369e = str2;
        }
        this.f20366a.add(Integer.valueOf(i2));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        HashSet hashSet = this.f20366a;
        if (hashSet.contains(1)) {
            x.d1(parcel, 1, 4);
            parcel.writeInt(this.b);
        }
        if (hashSet.contains(2)) {
            x.X0(parcel, 2, this.f20367c, i2, true);
        }
        if (hashSet.contains(3)) {
            x.Y0(parcel, 3, this.f20368d, true);
        }
        if (hashSet.contains(4)) {
            x.Y0(parcel, 4, this.f20369e, true);
        }
        if (hashSet.contains(5)) {
            x.Y0(parcel, 5, this.f20370f, true);
        }
        x.f1(iE1, parcel);
    }
}
