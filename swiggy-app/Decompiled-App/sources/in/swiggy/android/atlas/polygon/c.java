package in.swiggy.android.atlas.polygon;

import com.google.android.gms.maps.model.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30485a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f30486c;

    public /* synthetic */ c(int i2, Function1 function1) {
        this.f30485a = 5;
        this.f30486c = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f30485a;
        Function1 function1 = this.b;
        int i3 = this.f30486c;
        switch (i2) {
            case 0:
                ((e) obj).getClass();
                function1.invoke(Integer.valueOf(i3));
                return Boolean.FALSE;
            case 1:
                ((Integer) obj).intValue();
                function1.invoke(Integer.valueOf(i3));
                return Unit.f87273a;
            case 2:
                ((Integer) obj).intValue();
                function1.invoke(Integer.valueOf(i3));
                return Unit.f87273a;
            case 3:
                ((Integer) obj).intValue();
                function1.invoke(Integer.valueOf(i3));
                return Unit.f87273a;
            case 4:
                ((Integer) obj).intValue();
                function1.invoke(Integer.valueOf(i3));
                return Unit.f87273a;
            default:
                String str = (String) obj;
                str.getClass();
                if (str.length() <= i3) {
                    function1.invoke(str);
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ c(int i2, int i3, Function1 function1) {
        this.f30485a = i3;
        this.b = function1;
        this.f30486c = i2;
    }
}
