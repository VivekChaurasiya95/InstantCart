package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTransitionRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionRequest> CREATOR = new com.google.android.gms.identity.intents.model.a(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.compose.animation.graphics.vector.d f21086e = new androidx.compose.animation.graphics.vector.d(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f21087a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f21088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f21089d;

    public ActivityTransitionRequest(String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        c0.j(arrayList, "transitions can't be null");
        c0.b(arrayList.size() > 0, "transitions can't be empty.");
        TreeSet treeSet = new TreeSet(f21086e);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ActivityTransition activityTransition = (ActivityTransition) it.next();
            c0.b(treeSet.add(activityTransition), String.format("Found duplicated transition: %s.", activityTransition));
        }
        this.f21087a = Collections.unmodifiableList(arrayList);
        this.b = str;
        this.f21088c = arrayList2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList2);
        this.f21089d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityTransitionRequest activityTransitionRequest = (ActivityTransitionRequest) obj;
            if (com.facebook.appevents.j.t(this.f21087a, activityTransitionRequest.f21087a) && com.facebook.appevents.j.t(this.b, activityTransitionRequest.b) && com.facebook.appevents.j.t(this.f21089d, activityTransitionRequest.f21089d) && com.facebook.appevents.j.t(this.f21088c, activityTransitionRequest.f21088c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f21087a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        List list = this.f21088c;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.f21089d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f21087a);
        return androidx.camera.camera2.internal.l.w(w.w("ActivityTransitionRequest [mTransitions=", strValueOf, ", mTag='", this.b, "', mClients="), String.valueOf(this.f21088c), ", mAttributionTag=", this.f21089d, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        c0.i(parcel);
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 1, this.f21087a, false);
        x.Y0(parcel, 2, this.b, false);
        x.c1(parcel, 3, this.f21088c, false);
        x.Y0(parcel, 4, this.f21089d, false);
        x.f1(iE1, parcel);
    }
}
