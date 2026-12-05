package in.swiggy.android.swiggylynx.plugin.addressplugin;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.k;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64969a;
    public final /* synthetic */ m b;

    public /* synthetic */ a(m mVar, int i2) {
        this.f64969a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f64969a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                if (mVar.x()) {
                    k kVar = Result.b;
                    mVar.resumeWith(Boolean.FALSE);
                }
                break;
            default:
                if (mVar.x()) {
                    k kVar2 = Result.b;
                    mVar.resumeWith(Boolean.FALSE);
                }
                break;
        }
        return Unit.f87273a;
    }
}
