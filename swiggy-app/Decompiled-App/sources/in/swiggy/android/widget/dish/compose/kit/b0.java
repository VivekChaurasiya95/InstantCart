package in.swiggy.android.widget.dish.compose.kit;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f70855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f70856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BusinessLine f70857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a0 f70858h;

    public b0(String str, String str2, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, BusinessLine businessLine, a0 a0Var) {
        businessLine.getClass();
        this.f70853c = str;
        this.f70854d = str2;
        this.f70855e = aVar;
        this.f70856f = aVar2;
        this.f70857g = businessLine;
        this.f70858h = a0Var;
    }

    public static b0 n(b0 b0Var, a0 a0Var) {
        String str = b0Var.f70853c;
        String str2 = b0Var.f70854d;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar = b0Var.f70855e;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = b0Var.f70856f;
        BusinessLine businessLine = b0Var.f70857g;
        str.getClass();
        str2.getClass();
        aVar.getClass();
        aVar2.getClass();
        businessLine.getClass();
        return new b0(str, str2, aVar, aVar2, businessLine, a0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.e(this.f70853c, b0Var.f70853c) && Intrinsics.e(this.f70854d, b0Var.f70854d) && Intrinsics.e(this.f70855e, b0Var.f70855e) && Intrinsics.e(this.f70856f, b0Var.f70856f) && this.f70857g == b0Var.f70857g && Intrinsics.e(this.f70858h, b0Var.f70858h);
    }

    public final int hashCode() {
        return this.f70858h.hashCode() + ((this.f70857g.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f70856f, com.swiggy.gandalf.widgets.v2.h.c(this.f70855e, defpackage.w.b(this.f70853c.hashCode() * 31, 31, this.f70854d), 31), 31)) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f70856f;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f70853c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f70855e;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("DishUiItem(id=", this.f70853c, ", placementKey=", this.f70854d, ", widthDimension=");
        sbW.append(this.f70855e);
        sbW.append(", heightDimension=");
        sbW.append(this.f70856f);
        sbW.append(", businessLine=");
        sbW.append(this.f70857g);
        sbW.append(", data=");
        sbW.append(this.f70858h);
        sbW.append(")");
        return sbW.toString();
    }
}
