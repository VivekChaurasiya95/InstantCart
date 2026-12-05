package in.swiggy.android.commons.utils;

import androidx.lifecycle.Observer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f32016a;

    public m(Function1 function1) {
        this.f32016a = function1;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        Object objA = lVar.a();
        if (objA != null) {
            this.f32016a.invoke(objA);
        }
    }
}
