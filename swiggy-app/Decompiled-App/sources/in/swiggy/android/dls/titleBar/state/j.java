package in.swiggy.android.dls.titleBar.state;

import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f45302a;
    public final IconSize b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f45303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f45304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45305e;

    public j(i iVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar, Function0 function0, String str, int i2) {
        IconSize iconSize = IconSize.SIZE_20;
        str = (i2 & 512) != 0 ? null : str;
        iconSize.getClass();
        aVar.getClass();
        this.f45302a = iVar;
        this.b = iconSize;
        this.f45303c = aVar;
        this.f45304d = function0;
        this.f45305e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f45302a, jVar.f45302a) && this.b == jVar.b && Intrinsics.e(this.f45303c, jVar.f45303c) && Intrinsics.e(this.f45304d, jVar.f45304d) && Intrinsics.e(this.f45305e, jVar.f45305e);
    }

    public final int hashCode() {
        int iHashCode = (this.f45303c.hashCode() + w.c(w.c((this.b.hashCode() + (this.f45302a.hashCode() * 961)) * 31, 31, false), 31, false)) * 31;
        Function0 function0 = this.f45304d;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 29791;
        String str = this.f45305e;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IconState(iconSource=");
        sb.append(this.f45302a);
        sb.append(", selectedIconSource=null, size=");
        sb.append(this.b);
        sb.append(", isSelected=false, isToggleable=false, background=");
        sb.append(this.f45303c);
        sb.append(", onClick=");
        sb.append(this.f45304d);
        sb.append(", onToggle=null, onLongClick=null, contentDescription=");
        return androidx.camera.camera2.internal.l.v(sb, this.f45305e, ")");
    }
}
