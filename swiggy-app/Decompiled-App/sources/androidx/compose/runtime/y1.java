package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z1 f6837a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.runtime.composer.gapbuffer.b f6838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function2 f6839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.collection.h0 f6841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.collection.p0 f6842g;

    public y1(z1 z1Var) {
        this.f6837a = z1Var;
    }

    public final boolean a() {
        if (this.f6837a != null) {
            androidx.compose.runtime.composer.gapbuffer.b bVar = this.f6838c;
            if (bVar != null ? bVar.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final InvalidationResult b(Object obj) {
        InvalidationResult invalidationResultC;
        z1 z1Var = this.f6837a;
        return (z1Var == null || (invalidationResultC = z1Var.c(this, obj)) == null) ? InvalidationResult.IGNORED : invalidationResultC;
    }

    public final void c() {
        z1 z1Var = this.f6837a;
        if (z1Var != null) {
            z1Var.a();
        }
        this.f6837a = null;
        this.f6841f = null;
        this.f6842g = null;
        this.f6839d = null;
    }

    public final void d(boolean z) {
        int i2 = this.b;
        this.b = z ? i2 | 32 : i2 & (-33);
    }

    public final void e(Function2 function2) {
        this.f6839d = function2;
    }
}
