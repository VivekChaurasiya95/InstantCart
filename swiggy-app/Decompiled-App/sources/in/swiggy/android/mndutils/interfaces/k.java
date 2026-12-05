package in.swiggy.android.mndutils.interfaces;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f57144a;
    public final ThemeType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f57145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f57146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f57147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f57148f;

    public k(BusinessLine businessLine, ThemeType themeType, List list, int i2, boolean z, boolean z2) {
        businessLine.getClass();
        themeType.getClass();
        list.getClass();
        this.f57144a = businessLine;
        this.b = themeType;
        this.f57145c = list;
        this.f57146d = i2;
        this.f57147e = z;
        this.f57148f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f57144a == kVar.f57144a && this.b == kVar.b && Intrinsics.e(this.f57145c, kVar.f57145c) && this.f57146d == kVar.f57146d && this.f57147e == kVar.f57147e && this.f57148f == kVar.f57148f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57148f) + defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f57146d, androidx.camera.camera2.internal.l.d((this.b.hashCode() + (this.f57144a.hashCode() * 31)) * 31, 31, this.f57145c), 31), 31, this.f57147e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LaunchMediaGallery(businessLine=");
        sb.append(this.f57144a);
        sb.append(", themeType=");
        sb.append(this.b);
        sb.append(", menuImages=");
        sb.append(this.f57145c);
        sb.append(", startIndex=");
        sb.append(this.f57146d);
        sb.append(", focusSearch=");
        return com.appsflyer.internal.k.k(sb, this.f57147e, ", enableMenuSearch=", this.f57148f, ")");
    }
}
