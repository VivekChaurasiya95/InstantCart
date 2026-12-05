package in.swiggy.android.discovery.usecases;

import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42799a;
    public final /* synthetic */ kotlin.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42800c;

    public /* synthetic */ d(int i2, Object obj, kotlin.f fVar) {
        this.f42799a = i2;
        this.b = fVar;
        this.f42800c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42799a;
        Object obj = this.f42800c;
        kotlin.f fVar = this.b;
        switch (i2) {
            case 0:
                e eVar = (e) obj;
                ((in.swiggy.android.discovery.viewmodels.j) fVar).invoke();
                String str = (String) eVar.f42811j.getF87262a();
                str.getClass();
                eVar.f42807f.d(eVar.f42807f.i(eVar.f42808g, "click-snack-bar", "close", "-", str, new LinkedHashMap()));
                break;
            default:
                ((a0) fVar).invoke(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.r0(((in.swiggy.android.discovery.quicksconfig.c) ((s) obj).f42961e.getF87262a()).f42314d, null, null)));
                break;
        }
        return Unit.f87273a;
    }
}
