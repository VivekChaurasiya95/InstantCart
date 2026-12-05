package coil.decode;

import okio.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends okio.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13124a;
    public Exception b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(p0 p0Var, int i2) {
        super(p0Var);
        this.f13124a = i2;
    }

    @Override // okio.r, okio.p0
    public final long read(okio.f fVar, long j2) throws Exception {
        switch (this.f13124a) {
            case 0:
                try {
                    return super.read(fVar, j2);
                } catch (Exception e2) {
                    this.b = e2;
                    throw e2;
                }
            default:
                try {
                    return super.read(fVar, j2);
                } catch (Exception e3) {
                    this.b = e3;
                    throw e3;
                }
        }
    }
}
