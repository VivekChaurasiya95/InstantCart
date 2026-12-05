package in.swiggy.android.apputils.usecase;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.AbstractList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30406a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f30409e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractList f30410f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f30411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f30412h;

    public b(String str, String str2, boolean z, String str3, String str4, AbstractList abstractList, String str5, String str6) {
        str5.getClass();
        this.f30406a = str;
        this.b = str2;
        this.f30407c = z;
        this.f30408d = str3;
        this.f30409e = str4;
        this.f30410f = abstractList;
        this.f30411g = str5;
        this.f30412h = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f30406a.equals(bVar.f30406a) && this.b.equals(bVar.b) && this.f30407c == bVar.f30407c && this.f30408d.equals(bVar.f30408d) && this.f30409e.equals(bVar.f30409e) && this.f30410f.equals(bVar.f30410f) && Intrinsics.e(this.f30411g, bVar.f30411g) && this.f30412h.equals(bVar.f30412h);
    }

    public final int hashCode() {
        return this.f30412h.hashCode() + w.b((this.f30410f.hashCode() + w.b(w.b(w.c(w.b(this.f30406a.hashCode() * 31, 31, this.b), 31, this.f30407c), 31, this.f30408d), 31, this.f30409e)) * 31, 961, this.f30411g);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DishOfferVisibilityMismatchAlertParams(restaurantId=", this.f30406a, ", restaurantName=", this.b, ", isPromoted=");
        androidx.compose.ui.unit.a.B(sbW, this.f30407c, ", dishId=", this.f30408d, ", dishName=");
        sbW.append(this.f30409e);
        sbW.append(", mismatchedOffers=");
        sbW.append(this.f30410f);
        sbW.append(", screenName=");
        return l.w(sbW, this.f30411g, ", widgetId=, classTag=", this.f30412h, ")");
    }
}
