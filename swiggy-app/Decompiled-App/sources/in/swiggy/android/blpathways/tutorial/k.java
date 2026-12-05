package in.swiggy.android.blpathways.tutorial;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30649a;

    public k(String str) {
        str.getClass();
        this.f30649a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.e(this.f30649a, ((k) obj).f30649a);
    }

    public final int hashCode() {
        return Integer.hashCode(48) + (this.f30649a.hashCode() * 31);
    }

    public final String toString() {
        return w.D("TutorialPointerData(lottieUrl=", this.f30649a, ", sizeDp=48)");
    }
}
