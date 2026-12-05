package androidx.compose.foundation.selection;

import androidx.compose.ui.node.c0;
import androidx.compose.ui.node.y0;
import androidx.compose.ui.p;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/selection/e;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/selection/j;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class e extends y0 {
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.foundation.interaction.l f4491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.ui.semantics.k f4493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f4494f;

    public e(boolean z, androidx.compose.foundation.interaction.l lVar, boolean z2, androidx.compose.ui.semantics.k kVar, Function1 function1) {
        this.b = z;
        this.f4491c = lVar;
        this.f4492d = z2;
        this.f4493e = kVar;
        this.f4494f = function1;
    }

    @Override // androidx.compose.ui.node.y0
    public final p a() {
        return new j(this.b, this.f4491c, this.f4492d, this.f4493e, this.f4494f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.b == eVar.b && Intrinsics.e(this.f4491c, eVar.f4491c) && this.f4492d == eVar.f4492d && this.f4493e.equals(eVar.f4493e) && this.f4494f == eVar.f4494f;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.b) * 31;
        androidx.compose.foundation.interaction.l lVar = this.f4491c;
        return this.f4494f.hashCode() + androidx.camera.camera2.internal.l.b(this.f4493e.f8227a, w.c(w.c((iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 961, 31, this.f4492d), 31, true), 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(p pVar) {
        j jVar = (j) pVar;
        boolean z = jVar.N;
        boolean z2 = this.b;
        if (z != z2) {
            jVar.N = z2;
            c0.e(jVar);
        }
        jVar.O = this.f4494f;
        jVar.o1(this.f4491c, null, this.f4492d, true, null, this.f4493e, jVar.P);
    }
}
