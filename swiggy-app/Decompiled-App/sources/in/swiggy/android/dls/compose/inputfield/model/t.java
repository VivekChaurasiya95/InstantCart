package in.swiggy.android.dls.compose.inputfield.model;

import in.swiggy.android.dls.icon.IconColor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class t extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.icon.compose.b f44427a;
    public final IconColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.a f44428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f44429d;

    public t(in.swiggy.android.dls.icon.compose.b bVar, IconColor iconColor, in.swiggy.android.dls.a aVar, Function0 function0) {
        iconColor.getClass();
        this.f44427a = bVar;
        this.b = iconColor;
        this.f44428c = aVar;
        this.f44429d = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f44427a == tVar.f44427a && this.b == tVar.b && this.f44428c.equals(tVar.f44428c) && this.f44429d.equals(tVar.f44429d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f44429d.hashCode() + ((this.f44428c.hashCode() + ((this.b.hashCode() + (this.f44427a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Icon(icon=" + this.f44427a + ", iconColor=" + this.b + ", accessibilityInfo=" + this.f44428c + ", clickListener=" + this.f44429d + ")";
    }
}
