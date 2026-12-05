package in.swiggy.android.customisationsheets.sheets.viewmodels;

import in.swiggy.android.commons.utils.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39240a;
    public final /* synthetic */ k b;

    public /* synthetic */ e(k kVar, int i2) {
        this.f39240a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name;
        String name2;
        int i2 = this.f39240a;
        k kVar = this.b;
        Throwable th = (Throwable) obj;
        switch (i2) {
            case 0:
                if (kVar.getClass().isAnonymousClass()) {
                    name = k.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = k.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, th);
                break;
            default:
                if (kVar.getClass().isAnonymousClass()) {
                    name2 = k.class.getName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(name2.length() - 23, name2.length());
                    }
                } else {
                    name2 = k.class.getSimpleName();
                    if (name2.length() > 23) {
                        name2 = name2.substring(0, 23);
                    }
                }
                w.l(name2, th);
                break;
        }
        return Unit.f87273a;
    }
}
