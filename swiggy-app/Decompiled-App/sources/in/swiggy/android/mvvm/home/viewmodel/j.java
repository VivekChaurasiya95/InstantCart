package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.android.mvvm.home.b1;
import in.swiggy.android.mvvm.home.d1;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57848a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i2) {
        this.f57848a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        d1 d1VarR4;
        int i2 = this.f57848a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str.getClass();
                w wVar = (w) ((WeakReference) obj3).get();
                if (wVar != null && (d1VarR4 = wVar.R4()) != null) {
                    d1VarR4.a(new in.swiggy.android.mvvm.home.x(str, zBooleanValue));
                }
                break;
            default:
                ((c0) obj3).f57824h.setValue(new in.swiggy.android.commons.utils.l(new b1(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue())));
                break;
        }
        return Unit.f87273a;
    }
}
