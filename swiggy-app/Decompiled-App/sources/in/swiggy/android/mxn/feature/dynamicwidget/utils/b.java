package in.swiggy.android.mxn.feature.dynamicwidget.utils;

import android.content.Context;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.imageutil.g;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f58817a;
    public BusinessLine b;

    public b(Context context) {
        context.getClass();
        this.f58817a = context;
        this.b = BusinessLine.Food;
    }

    public final String a(String str, Integer num, Integer num2) {
        str.getClass();
        return g.s(str, this.f58817a, num != null ? num.intValue() : 0, num2 != null ? num2.intValue() : 0, false, this.b, false, 64);
    }
}
