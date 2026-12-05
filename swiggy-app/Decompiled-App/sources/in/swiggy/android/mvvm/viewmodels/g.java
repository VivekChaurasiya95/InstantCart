package in.swiggy.android.mvvm.viewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58122a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    public /* synthetic */ g(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f58122a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name;
        String name2;
        String name3;
        String name4;
        int i2 = this.f58122a;
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i2) {
            case 0:
                k kVar = (k) aVar;
                Throwable th = (Throwable) obj;
                if (kVar.getClass().isAnonymousClass()) {
                    name = kVar.getClass().getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = kVar.getClass().getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, th);
                break;
            case 1:
                k kVar2 = (k) aVar;
                if (((Boolean) obj).booleanValue()) {
                    in.swiggy.android.feature.egregiouscart.d.u(kVar2.a4());
                }
                break;
            case 2:
                k kVar3 = (k) aVar;
                Throwable th2 = (Throwable) obj;
                if (kVar3.getClass().isAnonymousClass()) {
                    name2 = kVar3.getClass().getName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(name2.length() - 23, name2.length());
                    }
                } else {
                    name2 = kVar3.getClass().getSimpleName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name2, th2);
                break;
            case 3:
                k kVar4 = (k) aVar;
                Throwable th3 = (Throwable) obj;
                kVar4.a4().edit().remove("CART_CHANGED").apply();
                if (kVar4.getClass().isAnonymousClass()) {
                    name3 = kVar4.getClass().getName();
                    if (name3.length() > 23) {
                        name3 = name3.substring(name3.length() - 23, name3.length());
                    }
                } else {
                    name3 = kVar4.getClass().getSimpleName();
                    if (name3.length() > 23) {
                        name3 = name3.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name3, th3);
                break;
            case 4:
                ((k) aVar).F4();
                break;
            case 5:
                k kVar5 = (k) aVar;
                Throwable th4 = (Throwable) obj;
                if (kVar5.getClass().isAnonymousClass()) {
                    name4 = kVar5.getClass().getName();
                    if (name4.length() > 23) {
                        name4 = name4.substring(name4.length() - 23, name4.length());
                    }
                } else {
                    name4 = kVar5.getClass().getSimpleName();
                    if (name4.length() > 23) {
                        name4 = name4.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name4, th4);
                break;
            case 6:
                ((k) aVar).F4();
                break;
            default:
                in.swiggy.koordinates.core.c cVar = (in.swiggy.koordinates.core.c) obj;
                cVar.getClass();
                ((o) aVar).W3(cVar);
                break;
        }
        return Unit.f87273a;
    }
}
