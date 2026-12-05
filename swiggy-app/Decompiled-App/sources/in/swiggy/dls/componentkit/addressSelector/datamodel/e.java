package in.swiggy.dls.componentkit.addressSelector.datamodel;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79952a;
    public final in.swiggy.android.dls.imageloading.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.restaurantlistingpage.repeatitems.e f79953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f79954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.a f79955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f79956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f79957g;

    public e(String str, in.swiggy.android.dls.imageloading.a aVar, in.swiggy.android.restaurantlistingpage.repeatitems.e eVar, Function0 function0, in.swiggy.android.dls.a aVar2, Integer num, boolean z) {
        this.f79952a = str;
        this.b = aVar;
        this.f79953c = eVar;
        this.f79954d = function0;
        this.f79955e = aVar2;
        this.f79956f = num;
        this.f79957g = z;
    }

    public final String a() {
        return this.f79952a;
    }

    public final Function0 b() {
        return this.f79954d;
    }

    public final in.swiggy.android.dls.a c() {
        return this.f79955e;
    }

    public final Integer d() {
        return this.f79956f;
    }

    public final in.swiggy.android.dls.imageloading.a e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f79952a.equals(eVar.f79952a) && this.b.equals(eVar.b) && this.f79953c.equals(eVar.f79953c) && this.f79954d.equals(eVar.f79954d) && this.f79955e.equals(eVar.f79955e) && this.f79956f.equals(eVar.f79956f) && this.f79957g == eVar.f79957g;
    }

    public final in.swiggy.android.restaurantlistingpage.repeatitems.e f() {
        return this.f79953c;
    }

    public final boolean g() {
        return this.f79957g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f79957g) + com.swiggy.gandalf.widgets.v2.h.d(this.f79956f, (this.f79955e.hashCode() + androidx.activity.a.e(this.f79954d, (this.f79953c.hashCode() + x0.b(this.b, this.f79952a.hashCode() * 31, 31)) * 31, 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProfileData(assetId=");
        sb.append(this.f79952a);
        sb.append(", drawableImageBuilder=");
        sb.append(this.b);
        sb.append(", notificationInfo=");
        sb.append(this.f79953c);
        sb.append(", clickListener=");
        sb.append(this.f79954d);
        sb.append(", componentAccessibilityInfo=");
        sb.append(this.f79955e);
        sb.append(", defaultIcon=");
        sb.append(this.f79956f);
        sb.append(", isBlackUser=");
        return w.q(sb, this.f79957g, ")");
    }
}
