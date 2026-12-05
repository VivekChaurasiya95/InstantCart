package androidx.activity;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f179a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f181d;

    public o0(int i2, int i3, int i4, Function1 function1) {
        this.f179a = i2;
        this.b = i3;
        this.f180c = i4;
        this.f181d = function1;
    }

    public final int a(boolean z) {
        if (this.f180c == 0) {
            return 0;
        }
        return z ? this.b : this.f179a;
    }
}
