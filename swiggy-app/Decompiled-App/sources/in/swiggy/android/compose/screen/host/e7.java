package in.swiggy.android.compose.screen.host;

import android.view.View;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.dls.haptics.Haptic;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e7 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34853a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f34854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f34856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f34857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f34858g;

    public /* synthetic */ e7(q7 q7Var, boolean z, boolean z2, androidx.compose.foundation.lazy.grid.y yVar, androidx.compose.runtime.y2 y2Var, androidx.compose.runtime.y2 y2Var2) {
        this.f34855d = q7Var;
        this.b = z;
        this.f34854c = z2;
        this.f34856e = yVar;
        this.f34857f = y2Var;
        this.f34858g = y2Var2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f34853a;
        Object obj = this.f34858g;
        Object obj2 = this.f34857f;
        Object obj3 = this.f34856e;
        Object obj4 = this.f34855d;
        boolean z = this.f34854c;
        boolean z2 = this.b;
        switch (i2) {
            case 0:
                q7 q7Var = (q7) obj4;
                boolean zBooleanValue = ((Boolean) ((androidx.compose.runtime.y2) obj2).getValue()).booleanValue();
                boolean zA = ((androidx.compose.foundation.lazy.grid.y) obj3).f3886h.a();
                kotlinx.collections.immutable.b bVar = (kotlinx.collections.immutable.b) ((androidx.compose.runtime.y2) obj).getValue();
                if (z2) {
                    return "error";
                }
                if (z) {
                    return "empty";
                }
                if (zBooleanValue) {
                    return "pull_refresh";
                }
                if (!Intrinsics.e(q7Var, n7.f35304a)) {
                    return "shimmer";
                }
                if (zA) {
                    return "scrolling";
                }
                if (bVar == null || !bVar.isEmpty()) {
                    Iterator<E> it = bVar.iterator();
                    while (it.hasNext()) {
                        if (((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue() instanceof in.swiggy.android.widget.pagination.compose.h) {
                            return "pagination";
                        }
                    }
                }
                return !bVar.isEmpty() ? FirebaseAnalytics.Param.CONTENT : "launch";
            default:
                Function0 function0 = (Function0) obj4;
                View view = (View) obj3;
                Haptic haptic = (Haptic) obj2;
                Function0 function1 = (Function0) obj;
                if (!z2) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                    function1.invoke();
                } else if (z) {
                    function0.invoke();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ e7(boolean z, boolean z2, Function0 function0, View view, Haptic haptic, Function0 function1) {
        this.b = z;
        this.f34854c = z2;
        this.f34855d = function0;
        this.f34856e = view;
        this.f34857f = haptic;
        this.f34858g = function1;
    }
}
