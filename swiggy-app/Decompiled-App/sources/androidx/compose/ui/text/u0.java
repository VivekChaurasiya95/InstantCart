package androidx.compose.ui.text;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8679a;

    public /* synthetic */ u0(String str) {
        this.f8679a = str;
    }

    public static final /* synthetic */ u0 a(String str) {
        return new u0(str);
    }

    public final /* synthetic */ String b() {
        return this.f8679a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u0) {
            return this.f8679a.equals(((u0) obj).f8679a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8679a.hashCode();
    }

    public final String toString() {
        return defpackage.w.e(')', "StringAnnotation(value=", this.f8679a);
    }
}
