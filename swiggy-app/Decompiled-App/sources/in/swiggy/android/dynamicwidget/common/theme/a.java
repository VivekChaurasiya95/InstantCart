package in.swiggy.android.dynamicwidget.common.theme;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f47580a;
    public final /* synthetic */ int b;

    public /* synthetic */ a(int i2, Function2 function2) {
        this.f47580a = function2;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Integer num = (Integer) obj;
        num.getClass();
        return (String) ((DynamicWidgetThemeResolver$colorProvider$1) this.f47580a).invoke(num, Integer.valueOf(this.b));
    }
}
