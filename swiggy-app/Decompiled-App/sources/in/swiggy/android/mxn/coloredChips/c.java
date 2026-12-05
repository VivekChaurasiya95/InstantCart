package in.swiggy.android.mxn.coloredChips;

import in.swiggy.dls.common_component_kit.model.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58384a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f58385c;

    public c(String str, Function0 function0, Function1 function1, Integer num, boolean z, a aVar, String str2, String str3, l lVar, Integer num2, int i2) {
        str2 = (i2 & 64) != 0 ? null : str2;
        str3 = (i2 & 128) != 0 ? null : str3;
        lVar = (i2 & 256) != 0 ? new l(12.0f, 5.0f, 12.0f, 7.0f) : lVar;
        num2 = (i2 & 512) != 0 ? null : num2;
        str.getClass();
        this.f58384a = str;
        this.b = function1;
        this.f58385c = new b(str, function0, num, z, aVar, str2, str3, lVar, num2);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        this.b.invoke(this.f58384a);
    }
}
