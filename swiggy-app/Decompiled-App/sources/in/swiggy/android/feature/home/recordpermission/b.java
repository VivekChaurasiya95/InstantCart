package in.swiggy.android.feature.home.recordpermission;

import com.google.android.gms.ads.internal.client.b2;
import in.swiggy.address.v5.ui.map.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b2 f49054a;
    public final /* synthetic */ j b;

    public b(b2 b2Var, j jVar) {
        this.f49054a = b2Var;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (((Boolean) ((Function0) this.f49054a.f20071m).invoke()).booleanValue()) {
            this.b.invoke();
        }
        return Unit.f87273a;
    }
}
