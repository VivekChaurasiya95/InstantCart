package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import com.google.android.gms.internal.auth.zzbz;
import defpackage.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzo extends zzbz {
    public static final Parcelable.Creator<zzo> CREATOR = new com.google.android.exoplayer2.scheduler.a(10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f20354f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f20355a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f20356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public zzs f20358e;

    static {
        HashMap map = new HashMap();
        f20354f = map;
        map.put("authenticatorData", new FastJsonResponse$Field(11, true, 11, true, "authenticatorData", 2, zzu.class));
        map.put("progress", new FastJsonResponse$Field(11, false, 11, false, "progress", 4, zzs.class));
    }

    public zzo(HashSet hashSet, int i2, ArrayList arrayList, int i3, zzs zzsVar) {
        this.f20355a = hashSet;
        this.b = i2;
        this.f20356c = arrayList;
        this.f20357d = i3;
        this.f20358e = zzsVar;
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void addConcreteTypeArrayInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, ArrayList arrayList) {
        int i2 = fastJsonResponse$Field.f20861g;
        if (i2 != 2) {
            kotlinx.io.a.m("Field with id=%d is not a known ConcreteTypeArray type. Found %s", new Object[]{Integer.valueOf(i2), arrayList.getClass().getCanonicalName()});
        } else {
            this.f20356c = arrayList;
            this.f20355a.add(Integer.valueOf(i2));
        }
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void addConcreteTypeInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, com.google.android.gms.common.server.response.a aVar) {
        int i2 = fastJsonResponse$Field.f20861g;
        if (i2 != 4) {
            kotlinx.io.a.m("Field with id=%d is not a known custom type. Found %s", new Object[]{Integer.valueOf(i2), aVar.getClass().getCanonicalName()});
        } else {
            this.f20358e = (zzs) aVar;
            this.f20355a.add(Integer.valueOf(i2));
        }
    }

    @Override // com.google.android.gms.common.server.response.a
    public final /* synthetic */ Map getFieldMappings() {
        return f20354f;
    }

    @Override // com.google.android.gms.common.server.response.a
    public final Object getFieldValue(FastJsonResponse$Field fastJsonResponse$Field) {
        int i2 = fastJsonResponse$Field.f20861g;
        if (i2 == 1) {
            return Integer.valueOf(this.b);
        }
        if (i2 == 2) {
            return this.f20356c;
        }
        if (i2 == 4) {
            return this.f20358e;
        }
        e.f(l.i(i2, "Unknown SafeParcelable id="));
        return null;
    }

    @Override // com.google.android.gms.common.server.response.a
    public final boolean isFieldSet(FastJsonResponse$Field fastJsonResponse$Field) {
        return this.f20355a.contains(Integer.valueOf(fastJsonResponse$Field.f20861g));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        HashSet hashSet = this.f20355a;
        if (hashSet.contains(1)) {
            x.d1(parcel, 1, 4);
            parcel.writeInt(this.b);
        }
        if (hashSet.contains(2)) {
            x.c1(parcel, 2, this.f20356c, true);
        }
        if (hashSet.contains(3)) {
            x.d1(parcel, 3, 4);
            parcel.writeInt(this.f20357d);
        }
        if (hashSet.contains(4)) {
            x.X0(parcel, 4, this.f20358e, i2, true);
        }
        x.f1(iE1, parcel);
    }
}
