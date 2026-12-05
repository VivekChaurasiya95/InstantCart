package in.swiggy.android.widget.rdg.compose.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f76659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f76660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f76661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f76662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f76663j;

    public j(String str, i iVar, ArrayList arrayList, boolean z) {
        k2 k2Var = new k2(1.0f);
        this.f76656c = str;
        this.f76657d = k2Var;
        this.f76658e = l2.b;
        this.f76659f = iVar;
        this.f76660g = arrayList;
        this.f76661h = 156;
        this.f76662i = z;
        this.f76663j = "RdgUiItem";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f76656c, jVar.f76656c) && Intrinsics.e(this.f76657d, jVar.f76657d) && Intrinsics.e(this.f76658e, jVar.f76658e) && Intrinsics.e(this.f76659f, jVar.f76659f) && Intrinsics.e(this.f76660g, jVar.f76660g) && this.f76661h == jVar.f76661h && this.f76662i == jVar.f76662i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f76662i) + l.b(this.f76661h, androidx.activity.a.c(this.f76660g, (this.f76659f.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f76658e, com.swiggy.gandalf.widgets.v2.h.c(this.f76657d, this.f76656c.hashCode() * 31, 31), 31)) * 31, 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f76663j;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f76658e;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76656c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f76657d;
    }

    public final String toString() {
        StringBuilder sbW = n0.w("RdgUiItem(id=", this.f76656c, ", widthDimension=", this.f76657d, ", heightDimension=");
        sbW.append(this.f76658e);
        sbW.append(", header=");
        sbW.append(this.f76659f);
        sbW.append(", dishes=");
        sbW.append(this.f76660g);
        sbW.append(", dishWidthDp=");
        sbW.append(this.f76661h);
        sbW.append(", supportsMetaInfo=");
        return w.q(sbW, this.f76662i, ")");
    }
}
