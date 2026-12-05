package in.swiggy.android.view;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68274a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f68275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f68276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.discovery.usecases.j f68277e;

    public n(String str, int i2, TextColor textColor, String str2, in.swiggy.android.discovery.usecases.j jVar) {
        str.getClass();
        textColor.getClass();
        this.f68274a = str;
        this.b = i2;
        this.f68275c = textColor;
        this.f68276d = str2;
        this.f68277e = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            return Intrinsics.e(this.f68274a, nVar.f68274a) && this.b == nVar.b && this.f68275c == nVar.f68275c && Intrinsics.e(this.f68276d, nVar.f68276d) && this.f68277e == nVar.f68277e;
        }
        return false;
    }

    public final int hashCode() {
        int iC = x0.c(this.f68275c, androidx.camera.camera2.internal.l.b(this.b, this.f68274a.hashCode() * 31, 31), 31);
        String str = this.f68276d;
        return this.f68277e.hashCode() + ((iC + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "TextCta(text=", this.f68274a, ", backgroundColor=", ", textColor=");
        sbR.append(this.f68275c);
        sbR.append(", contentDescription=");
        sbR.append(this.f68276d);
        sbR.append(", onClick=");
        sbR.append(this.f68277e);
        sbR.append(")");
        return sbR.toString();
    }
}
