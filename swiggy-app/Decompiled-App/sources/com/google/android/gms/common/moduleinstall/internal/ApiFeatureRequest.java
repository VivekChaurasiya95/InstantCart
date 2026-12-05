package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes4.dex */
public class ApiFeatureRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = new com.google.android.exoplayer2.scheduler.a(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f20836a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20838d;

    public ApiFeatureRequest(ArrayList arrayList, boolean z, String str, String str2) {
        c0.i(arrayList);
        this.f20836a = arrayList;
        this.b = z;
        this.f20837c = str;
        this.f20838d = str2;
    }

    public static ApiFeatureRequest a(List list, boolean z) {
        TreeSet treeSet = new TreeSet(androidx.compose.animation.graphics.vector.d.f2756c);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((o) it.next()).getOptionalFeatures());
        }
        return new ApiFeatureRequest(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        return this.b == apiFeatureRequest.b && j.t(this.f20836a, apiFeatureRequest.f20836a) && j.t(this.f20837c, apiFeatureRequest.f20837c) && j.t(this.f20838d, apiFeatureRequest.f20838d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), this.f20836a, this.f20837c, this.f20838d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 1, this.f20836a, false);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        x.Y0(parcel, 3, this.f20837c, false);
        x.Y0(parcel, 4, this.f20838d, false);
        x.f1(iE1, parcel);
    }
}
