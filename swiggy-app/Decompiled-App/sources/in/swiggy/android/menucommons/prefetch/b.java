package in.swiggy.android.menucommons.prefetch;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.j0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f56140a;
    public final /* synthetic */ Ref$BooleanRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f56141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f56142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f56143e;

    public /* synthetic */ b(long j2, Ref$BooleanRef ref$BooleanRef, Ref$ObjectRef ref$ObjectRef, j0 j0Var, long j3) {
        this.f56140a = j2;
        this.b = ref$BooleanRef;
        this.f56141c = ref$ObjectRef;
        this.f56142d = j0Var;
        this.f56143e = j3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        d dVar = (d) obj2;
        ((String) obj).getClass();
        Ref$ObjectRef ref$ObjectRef = this.f56141c;
        if (dVar != null && dVar.b > this.f56140a) {
            ref$ObjectRef.f87429a = "skip_live";
            return dVar;
        }
        if (dVar != null) {
            dVar.f56145a.e(null);
        }
        this.b.f87424a = true;
        ref$ObjectRef.f87429a = dVar == null ? "insert" : "replace_expired";
        return new d(this.f56142d, this.f56143e);
    }
}
