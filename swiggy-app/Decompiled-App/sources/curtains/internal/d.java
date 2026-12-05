package curtains.internal;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static e a() {
        Field field;
        final e eVar = new e();
        Function1<ArrayList<View>, ArrayList<View>> function1 = new Function1<ArrayList<View>, ArrayList<View>>() { // from class: curtains.internal.RootViewsSpy$Companion$install$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                RootViewsSpy$delegatingViewList$1 rootViewsSpy$delegatingViewList$1 = eVar.b;
                rootViewsSpy$delegatingViewList$1.addAll(arrayList);
                return rootViewsSpy$delegatingViewList$1;
            }
        };
        try {
            Object f87262a = g.b.getF87262a();
            if (f87262a == null || (field = (Field) g.f27343c.getF87262a()) == null) {
                return eVar;
            }
            Object obj = field.get(f87262a);
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<android.view.View> /* = java.util.ArrayList<android.view.View> */");
            }
            field.set(f87262a, function1.invoke((ArrayList) obj));
            return eVar;
        } catch (Throwable th) {
            Log.w("WindowManagerSpy", th);
            return eVar;
        }
    }
}
