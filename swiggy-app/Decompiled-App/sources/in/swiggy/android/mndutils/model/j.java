package in.swiggy.android.mndutils.model;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57218a;
    public final View b;

    public j(View view, String str) {
        view.getClass();
        this.f57218a = str;
        this.b = view;
    }

    public final View a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f57218a.equals(jVar.f57218a) && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57218a.hashCode() * 31);
    }

    public final String toString() {
        return "SharedView(transitionName=" + this.f57218a + ", view=" + this.b + ")";
    }
}
