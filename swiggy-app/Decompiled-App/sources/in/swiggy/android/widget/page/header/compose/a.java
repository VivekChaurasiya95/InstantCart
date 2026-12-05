package in.swiggy.android.widget.page.header.compose;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f76015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f76016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f76018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f76019i;

    public a(String str, String str2, int i2) {
        k2 k2Var = new k2(1.0f);
        this.f76013c = str;
        this.f76014d = str2;
        this.f76015e = i2;
        this.f76016f = 1.0f;
        this.f76017g = k2Var;
        this.f76018h = l2.b;
        this.f76019i = "page_header";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f76013c, aVar.f76013c) && Intrinsics.e(this.f76014d, aVar.f76014d) && this.f76015e == aVar.f76015e && Float.compare(this.f76016f, aVar.f76016f) == 0 && Intrinsics.e(this.f76017g, aVar.f76017g) && Intrinsics.e(this.f76018h, aVar.f76018h);
    }

    public final int hashCode() {
        return this.f76018h.hashCode() + h.c(this.f76017g, a1.c(this.f76016f, l.b(this.f76015e, w.b(this.f76013c.hashCode() * 31, 31, this.f76014d), 31), 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.f76019i;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f76018h;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76013c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f76017g;
    }

    public final String toString() {
        StringBuilder sbW = w.w("PageHeaderUiItem(id=", this.f76013c, ", imageUrl=", this.f76014d, ", placeholderRes=");
        sbW.append(this.f76015e);
        sbW.append(", imageAspectRatio=");
        sbW.append(this.f76016f);
        sbW.append(", widthDimension=");
        sbW.append(this.f76017g);
        sbW.append(", heightDimension=");
        sbW.append(this.f76018h);
        sbW.append(")");
        return sbW.toString();
    }
}
