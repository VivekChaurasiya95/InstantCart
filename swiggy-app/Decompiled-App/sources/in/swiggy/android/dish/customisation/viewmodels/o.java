package in.swiggy.android.dish.customisation.viewmodels;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f43483a;
    public final i0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f43484c;

    public o(h0 h0Var, i0 i0Var) {
        this.f43483a = h0Var;
        this.b = i0Var;
    }

    public final boolean equals(Object obj) {
        if (obj != null && o.class.isAssignableFrom(obj.getClass())) {
            o oVar = (o) obj;
            if (this.b.f43449f.mId.equals(oVar.b.f43449f.mId) && this.f43483a.n.mId.equals(oVar.f43483a.n.mId)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.f43449f.mId.hashCode() + this.f43483a.n.mId.hashCode();
    }
}
