package in.swiggy.android.commonapp.search.compose.result;

import java.util.IdentityHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements in.swiggy.android.widget.compose.kit.j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f31468a;
    public final /* synthetic */ IdentityHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f31469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.j0 f31470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.accounts.components.ui.header.m f31471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f31472f;

    public b0(Ref$ObjectRef ref$ObjectRef, IdentityHashMap identityHashMap, String str, in.swiggy.android.widget.compose.kit.j0 j0Var, in.swiggy.android.accounts.components.ui.header.m mVar, Ref$BooleanRef ref$BooleanRef) {
        this.f31468a = ref$ObjectRef;
        this.b = identityHashMap;
        this.f31469c = str;
        this.f31470d = j0Var;
        this.f31471e = mVar;
        this.f31472f = ref$BooleanRef;
    }

    @Override // in.swiggy.android.widget.compose.kit.j0
    public final boolean a() {
        boolean zA = this.f31470d.a();
        if (zA) {
            this.f31472f.f87424a = true;
            this.f31468a.f87429a = null;
        }
        return zA;
    }

    @Override // in.swiggy.android.widget.compose.kit.j0
    public final boolean b() {
        return this.f31470d.b();
    }

    @Override // in.swiggy.android.widget.compose.kit.j0
    public final boolean c(boolean z) {
        boolean zC = this.f31470d.c(z);
        if (zC) {
            this.f31472f.f87424a = false;
            this.f31468a.f87429a = null;
        }
        return zC;
    }

    @Override // in.swiggy.android.widget.compose.kit.j0
    public final boolean d(in.swiggy.android.widget.compose.kit.h0 h0Var) {
        Ref$ObjectRef ref$ObjectRef = this.f31468a;
        if (h0Var == ref$ObjectRef.f87429a) {
            return true;
        }
        if (this.b.put(h0Var, Unit.f87273a) != null) {
            return false;
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        kotlinx.coroutines.flow.p0 p0Var = h0Var.f69889a;
        in.swiggy.android.accounts.components.ui.header.m mVar = this.f31471e;
        boolean zD = this.f31470d.d(new in.swiggy.android.widget.compose.kit.h0(p0Var, new z(ref$BooleanRef, mVar, h0Var, 1), new u(ref$BooleanRef, mVar, h0Var, 1), null, h0Var.f69890c, this.f31469c, h0Var.f69892e, null, null, h0Var.f69895h, null, null, new w(ref$BooleanRef, h0Var, 1), null, null, null, 60808));
        if (zD) {
            this.f31472f.f87424a = false;
            ref$ObjectRef.f87429a = h0Var;
        }
        return zD;
    }
}
