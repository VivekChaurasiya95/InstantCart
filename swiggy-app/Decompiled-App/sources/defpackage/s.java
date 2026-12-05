package defpackage;

import android.view.View;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.widget.grid.meals.view.di.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f91084a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Haptic f91085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f91086d;

    public /* synthetic */ s(View view, Haptic haptic, Function0 function0, int i2) {
        this.f91084a = i2;
        this.b = view;
        this.f91085c = haptic;
        this.f91086d = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f91084a;
        Function0 function0 = this.f91086d;
        Haptic haptic = this.f91085c;
        View view = this.b;
        switch (i2) {
            case 0:
                a.C(view, haptic);
                function0.invoke();
                return Unit.f87273a;
            case 1:
                a.C(view, haptic);
                function0.invoke();
                return Unit.f87273a;
            case 2:
                a.C(view, haptic);
                function0.invoke();
                return Unit.f87273a;
            case 3:
                a.C(view, haptic);
                function0.invoke();
                return Unit.f87273a;
            case 4:
                a.C(view, haptic);
                function0.invoke();
                return Unit.f87273a;
            case 5:
                a.C(view, haptic);
                function0.invoke();
                return Unit.f87273a;
            case 6:
                a.C(view, haptic);
                function0.invoke();
                return Unit.f87273a;
            default:
                a.C(view, haptic);
                function0.invoke();
                return Boolean.TRUE;
        }
    }
}
