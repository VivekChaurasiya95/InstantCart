package in.swiggy.android.widget.explore.full.menu.v2.compose.kit;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71395a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f71396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f71399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f71400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f71401h;

    public b(String str, String str2, List list, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, a aVar3, Function0 function0, Function0 function1) {
        str2.getClass();
        list.getClass();
        this.f71395a = str;
        this.b = str2;
        this.f71396c = list;
        this.f71397d = aVar;
        this.f71398e = aVar2;
        this.f71399f = aVar3;
        this.f71400g = function0;
        this.f71401h = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f71395a.equals(bVar.f71395a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f71396c, bVar.f71396c) && this.f71397d.equals(bVar.f71397d) && this.f71398e.equals(bVar.f71398e) && Intrinsics.e(this.f71399f, bVar.f71399f) && this.f71400g.equals(bVar.f71400g) && this.f71401h.equals(bVar.f71401h);
    }

    public final int hashCode() {
        int iC = h.c(this.f71398e, h.c(this.f71397d, l.d(w.b(this.f71395a.hashCode() * 31, 31, this.b), 31, this.f71396c), 31), 31);
        a aVar = this.f71399f;
        return this.f71401h.hashCode() + androidx.activity.a.e(this.f71400g, (iC + (aVar == null ? 0 : aVar.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ExploreFullMenuV2ChildRequest(occurrenceId=", this.f71395a, ", text=", this.b, ", imageIds=");
        sbW.append(this.f71396c);
        sbW.append(", widthDimension=");
        sbW.append(this.f71397d);
        sbW.append(", resolvedHeightDimension=");
        sbW.append(this.f71398e);
        sbW.append(", analytics=");
        sbW.append(this.f71399f);
        sbW.append(", impressionExtrasProvider=");
        sbW.append(this.f71400g);
        sbW.append(", onTap=");
        sbW.append(this.f71401h);
        sbW.append(")");
        return sbW.toString();
    }
}
