package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = new com.google.android.gms.common.moduleinstall.b(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20872a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f20873c;

    public zal(String str, Map map) {
        ArrayList arrayList;
        this.f20872a = 1;
        this.b = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList.add(new zam((FastJsonResponse$Field) map.get(str2), str2));
            }
        }
        this.f20873c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20872a);
        x.Y0(parcel, 2, this.b, false);
        x.c1(parcel, 3, this.f20873c, false);
        x.f1(iE1, parcel);
    }

    public zal(int i2, String str, ArrayList arrayList) {
        this.f20872a = i2;
        this.b = str;
        this.f20873c = arrayList;
    }
}
