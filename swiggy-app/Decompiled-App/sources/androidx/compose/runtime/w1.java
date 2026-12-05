package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v1 f6825a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w0 f6826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f6828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6829f = true;

    public w1(v1 v1Var, Object obj, boolean z, w0 w0Var, boolean z2) {
        this.f6825a = v1Var;
        this.b = z;
        this.f6826c = w0Var;
        this.f6827d = z2;
        this.f6828e = obj;
    }

    public final Object a() {
        if (this.b) {
            return null;
        }
        Object obj = this.f6828e;
        if (obj != null) {
            return obj;
        }
        o.b("Unexpected form of a provided value");
        androidx.work.impl.model.p.e();
        return null;
    }
}
