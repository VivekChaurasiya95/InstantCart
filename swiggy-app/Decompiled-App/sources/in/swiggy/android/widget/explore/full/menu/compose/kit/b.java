package in.swiggy.android.widget.explore.full.menu.compose.kit;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71367a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f71368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f71370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f71371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f71372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f71373h;

    public b(String str, String str2, List list, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, a aVar3, Function0 function0, Function0 function1) {
        str2.getClass();
        list.getClass();
        this.f71367a = str;
        this.b = str2;
        this.f71368c = list;
        this.f71369d = aVar;
        this.f71370e = aVar2;
        this.f71371f = aVar3;
        this.f71372g = function0;
        this.f71373h = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f71367a.equals(bVar.f71367a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f71368c, bVar.f71368c) && this.f71369d.equals(bVar.f71369d) && this.f71370e.equals(bVar.f71370e) && Intrinsics.e(this.f71371f, bVar.f71371f) && this.f71372g.equals(bVar.f71372g) && this.f71373h.equals(bVar.f71373h);
    }

    public final int hashCode() {
        int iC = h.c(this.f71370e, h.c(this.f71369d, l.d(w.b(this.f71367a.hashCode() * 31, 31, this.b), 31, this.f71368c), 31), 31);
        a aVar = this.f71371f;
        return this.f71373h.hashCode() + androidx.activity.a.e(this.f71372g, (iC + (aVar == null ? 0 : aVar.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ExploreFullMenuChildRequest(occurrenceId=", this.f71367a, ", text=", this.b, ", imageIds=");
        sbW.append(this.f71368c);
        sbW.append(", widthDimension=");
        sbW.append(this.f71369d);
        sbW.append(", heightDimension=");
        sbW.append(this.f71370e);
        sbW.append(", analytics=");
        sbW.append(this.f71371f);
        sbW.append(", impressionExtrasProvider=");
        sbW.append(this.f71372g);
        sbW.append(", onTap=");
        sbW.append(this.f71373h);
        sbW.append(")");
        return sbW.toString();
    }
}
