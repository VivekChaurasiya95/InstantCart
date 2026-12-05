package in.swiggy.android.accounts.fragmentservices.impl;

import androidx.compose.foundation.text.input.internal.n;
import in.swiggy.android.swiggylynx.ui.LynxData;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.k;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29590a;
    public final /* synthetic */ f b;

    public /* synthetic */ a(f fVar, int i2) {
        this.f29590a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29590a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.dls.componentkit.snackbar.helpers.e eVar = fVar.J;
                if (eVar != null) {
                    eVar.b();
                }
                return Unit.f87273a;
            case 1:
                n nVar = ((in.swiggy.android.feature.web.a) fVar.T()).f50666m;
                k kVar = in.swiggy.android.feature.web.a.O[0];
                nVar.getClass();
                kVar.getClass();
                in.swiggy.android.differentialapps.b bVar = (in.swiggy.android.differentialapps.b) nVar.f4810c;
                String str = (String) nVar.b;
                ((in.swiggy.android.differentialapps.c) bVar).getClass();
                return new LynxData(str.concat("/support"), true, -9, new HashMap(), new HashSet(), null, false, null, 192, null);
            default:
                in.swiggy.android.apputils.swiggymoneywallet.d dVar = fVar.C;
                if (dVar != null) {
                    return dVar.c(null);
                }
                Intrinsics.l("swiggyMoneyWalletUtil");
                throw null;
        }
    }
}
