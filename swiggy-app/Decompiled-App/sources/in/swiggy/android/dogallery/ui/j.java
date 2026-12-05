package in.swiggy.android.dogallery.ui;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47130a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f47131c;

    public j(ArrayList arrayList, int i2, int i3) {
        this.f47130a = i2;
        this.b = i3;
        this.f47131c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f47130a == jVar.f47130a && this.b == jVar.b && this.f47131c.equals(jVar.f47131c);
    }

    public final int hashCode() {
        return this.f47131c.hashCode() + l.b(this.b, Integer.hashCode(this.f47130a) * 31, 31);
    }

    public final String toString() {
        return androidx.activity.a.l(")", w.u("PageMatchHighlights(sourceWidth=", ", sourceHeight=", this.f47130a, this.b, ", bounds="), this.f47131c);
    }
}
