package in.swiggy.android.dodigitalmenu.viewmodel;

import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46503a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ v(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f46503a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f46503a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                String str = (String) obj3;
                str.getClass();
                ((e0) aVar).E4(str, fFloatValue, fFloatValue2);
                break;
            default:
                Float f2 = (Float) obj;
                f2.getClass();
                Float f3 = (Float) obj2;
                f3.getClass();
                String str2 = (String) obj3;
                str2.getClass();
                v vVar = ((m0) aVar).f46456g;
                if (vVar != null) {
                    vVar.invoke(f2, f3, str2);
                }
                break;
        }
        return Unit.f87273a;
    }
}
