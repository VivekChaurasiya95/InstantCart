package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import androidx.collection.g;
import com.facebook.internal.x;
import com.google.android.exoplayer2.offline.b;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import com.google.android.gms.internal.auth.zzbz;
import defpackage.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzs extends zzbz {
    public static final Parcelable.Creator<zzs> CREATOR = new b(11);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f20359g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20360a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f20361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f20362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f20363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f20364f;

    static {
        g gVar = new g(0);
        f20359g = gVar;
        gVar.put("registered", FastJsonResponse$Field.a(2, "registered"));
        gVar.put("in_progress", FastJsonResponse$Field.a(3, "in_progress"));
        gVar.put("success", FastJsonResponse$Field.a(4, "success"));
        gVar.put("failed", FastJsonResponse$Field.a(5, "failed"));
        gVar.put("escrowed", FastJsonResponse$Field.a(6, "escrowed"));
    }

    public zzs(int i2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5) {
        this.f20360a = i2;
        this.b = arrayList;
        this.f20361c = arrayList2;
        this.f20362d = arrayList3;
        this.f20363e = arrayList4;
        this.f20364f = arrayList5;
    }

    @Override // com.google.android.gms.common.server.response.a
    public final Map getFieldMappings() {
        return f20359g;
    }

    @Override // com.google.android.gms.common.server.response.a
    public final Object getFieldValue(FastJsonResponse$Field fastJsonResponse$Field) {
        int i2 = fastJsonResponse$Field.f20861g;
        switch (i2) {
            case 1:
                return Integer.valueOf(this.f20360a);
            case 2:
                return this.b;
            case 3:
                return this.f20361c;
            case 4:
                return this.f20362d;
            case 5:
                return this.f20363e;
            case 6:
                return this.f20364f;
            default:
                e.f(l.i(i2, "Unknown SafeParcelable id="));
                return null;
        }
    }

    @Override // com.google.android.gms.common.server.response.a
    public final boolean isFieldSet(FastJsonResponse$Field fastJsonResponse$Field) {
        return true;
    }

    @Override // com.google.android.gms.common.server.response.a
    public final void setStringsInternal(FastJsonResponse$Field fastJsonResponse$Field, String str, ArrayList arrayList) {
        int i2 = fastJsonResponse$Field.f20861g;
        if (i2 == 2) {
            this.b = arrayList;
            return;
        }
        if (i2 == 3) {
            this.f20361c = arrayList;
            return;
        }
        if (i2 == 4) {
            this.f20362d = arrayList;
            return;
        }
        if (i2 == 5) {
            this.f20363e = arrayList;
        } else if (i2 == 6) {
            this.f20364f = arrayList;
        } else {
            kotlinx.io.a.m("Field with id=%d is not known to be a string list.", new Object[]{Integer.valueOf(i2)});
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20360a);
        x.a1(parcel, 2, this.b);
        x.a1(parcel, 3, this.f20361c);
        x.a1(parcel, 4, this.f20362d);
        x.a1(parcel, 5, this.f20363e);
        x.a1(parcel, 6, this.f20364f);
        x.f1(iE1, parcel);
    }
}
