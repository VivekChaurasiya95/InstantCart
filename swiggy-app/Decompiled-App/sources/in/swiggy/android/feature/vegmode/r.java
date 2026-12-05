package in.swiggy.android.feature.vegmode;

import android.view.View;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50613a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f50614c;

    public /* synthetic */ r(View view, l lVar, int i2) {
        this.f50613a = i2;
        this.b = view;
        this.f50614c = lVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50613a;
        l lVar = this.f50614c;
        View view = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                lVar.f50600g.invoke();
                break;
            case 1:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                String text = lVar.f50597d.getText();
                if (text == null) {
                    text = "";
                }
                view.announceForAccessibility(text);
                lVar.f50603j.invoke();
                break;
            default:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                lVar.f50601h.invoke();
                break;
        }
        return Unit.f87273a;
    }
}
