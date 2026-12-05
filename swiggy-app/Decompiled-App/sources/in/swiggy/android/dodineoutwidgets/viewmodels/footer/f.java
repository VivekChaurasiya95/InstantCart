package in.swiggy.android.dodineoutwidgets.viewmodels.footer;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.button.c f46787a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f46788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f46789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46790e;

    public f(in.swiggy.android.dls.button.c cVar, String str, boolean z, int i2, String str2) {
        this.f46787a = cVar;
        this.b = str;
        this.f46788c = z;
        this.f46789d = i2;
        this.f46790e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f46787a.equals(fVar.f46787a) && this.b.equals(fVar.b) && this.f46788c == fVar.f46788c && this.f46789d == fVar.f46789d && this.f46790e.equals(fVar.f46790e);
    }

    public final int hashCode() {
        return this.f46790e.hashCode() + l.b(this.f46789d, w.c(w.b(this.f46787a.hashCode() * 31, 31, this.b), 31, this.f46788c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FooterButtonData(fullWidthButtonDataModel=");
        sb.append(this.f46787a);
        sb.append(", lottieUrl=");
        sb.append(this.b);
        sb.append(", lottieVisible=");
        h.C(sb, this.f46788c, ", gravity=", this.f46789d, ", iconUrl=");
        return l.v(sb, this.f46790e, ")");
    }
}
