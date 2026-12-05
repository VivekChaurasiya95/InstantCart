package in.swiggy.dls.componentkit.searchbar.hint;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f82027a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82028c;

    public e(String str, List list, boolean z) {
        list.getClass();
        this.f82027a = list;
        this.b = z;
        this.f82028c = str;
    }

    public final String a() {
        return this.f82028c;
    }

    public final boolean b() {
        return this.b;
    }

    public final List c() {
        return this.f82027a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f82027a, eVar.f82027a) && this.b == eVar.b && Intrinsics.e(this.f82028c, eVar.f82028c);
    }

    public final int hashCode() {
        int iC = w.c(this.f82027a.hashCode() * 31, 31, this.b);
        String str = this.f82028c;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PendingAnimationParams(tokens=");
        sb.append(this.f82027a);
        sb.append(", shouldPauseAnimation=");
        sb.append(this.b);
        sb.append(", hintPlaceholder=");
        return l.v(sb, this.f82028c, ")");
    }
}
