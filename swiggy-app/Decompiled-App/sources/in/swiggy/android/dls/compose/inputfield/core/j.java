package in.swiggy.android.dls.compose.inputfield.core;

import android.view.View;
import androidx.compose.ui.text.input.y;
import in.swiggy.android.dls.compose.inputfield.model.t;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44365a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.focus.r f44366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f44368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f44369f;

    public /* synthetic */ j(boolean z, View view, Haptic haptic, Function0 function0, androidx.compose.ui.focus.r rVar) {
        this.b = z;
        this.f44367d = view;
        this.f44368e = haptic;
        this.f44369f = function0;
        this.f44366c = rVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f44365a;
        kotlin.f fVar = this.f44369f;
        Object obj = this.f44368e;
        androidx.compose.ui.focus.r rVar = this.f44366c;
        Object obj2 = this.f44367d;
        boolean z = this.b;
        switch (i2) {
            case 0:
                View view = (View) obj2;
                Haptic haptic = (Haptic) obj;
                Function0 function0 = (Function0) fVar;
                if (z) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                    function0.invoke();
                }
                androidx.compose.ui.focus.r.a(rVar);
                break;
            default:
                t tVar = (t) obj2;
                Function1 function1 = (Function1) obj;
                Function1 function2 = (Function1) fVar;
                if (z) {
                    if (tVar.f44427a == o.f44381a) {
                        androidx.compose.ui.focus.r.a(rVar);
                        function1.invoke("");
                        function2.invoke(new y(6, "", 0L));
                    }
                    tVar.f44429d.invoke();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ j(boolean z, t tVar, androidx.compose.ui.focus.r rVar, Function1 function1, Function1 function2) {
        this.b = z;
        this.f44367d = tVar;
        this.f44366c = rVar;
        this.f44368e = function1;
        this.f44369f = function2;
    }
}
