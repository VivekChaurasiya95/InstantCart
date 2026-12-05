package in.swiggy.android.application;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30187a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SystemThemeTracker$ChangeSource f30188c;

    public e(String str, String str2, SystemThemeTracker$ChangeSource systemThemeTracker$ChangeSource) {
        str.getClass();
        systemThemeTracker$ChangeSource.getClass();
        this.f30187a = str;
        this.b = str2;
        this.f30188c = systemThemeTracker$ChangeSource;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.f30187a;
    }

    public final SystemThemeTracker$ChangeSource c() {
        return this.f30188c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f30187a, eVar.f30187a) && this.b.equals(eVar.b) && this.f30188c == eVar.f30188c;
    }

    public final int hashCode() {
        return this.f30188c.hashCode() + w.b(this.f30187a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ThemeChange(previousTheme=", this.f30187a, ", currentTheme=", this.b, ", source=");
        sbW.append(this.f30188c);
        sbW.append(")");
        return sbW.toString();
    }
}
