package in.swiggy.android.feature.search.instamart;

import android.os.Handler;
import in.swiggy.android.feature.search.modular.IMResultAction;
import in.swiggy.android.fragmentservices.impl.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50390a;
    public final /* synthetic */ f b;

    public /* synthetic */ d(f fVar, int i2) {
        this.f50390a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        IMResultAction iMResultAction;
        int i2 = this.f50390a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                ((l) fVar.f50392a).S(((in.swiggy.android.swiggylynx.model.c) obj).f64909a);
                break;
            case 1:
                String str = ((in.swiggy.android.swiggylynx.model.d) obj).b;
                IMResultAction[] iMResultActionArrValues = IMResultAction.values();
                int length = iMResultActionArrValues.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        iMResultAction = iMResultActionArrValues[i3];
                        if (!Intrinsics.e(iMResultAction.getAction(), str)) {
                            i3++;
                        }
                    } else {
                        iMResultAction = null;
                    }
                }
                if (iMResultAction == null) {
                    iMResultAction = IMResultAction.NONE;
                }
                if (iMResultAction == IMResultAction.RESULT) {
                    in.swiggy.android.commonsui.swipeslider.e eVar = new in.swiggy.android.commonsui.swipeslider.e(fVar, 23);
                    in.swiggy.android.searchpagecommons.modular.a aVar = (in.swiggy.android.searchpagecommons.modular.a) fVar.f50400j.getF87262a();
                    if (Intrinsics.e(aVar != null ? Boolean.valueOf(aVar.t0()) : null, Boolean.TRUE)) {
                        ((Handler) fVar.o.getF87262a()).postDelayed(eVar, 100L);
                    } else {
                        eVar.run();
                    }
                }
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    fVar.f();
                }
                break;
        }
        return Unit.f87273a;
    }
}
