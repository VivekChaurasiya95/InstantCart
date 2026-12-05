package in.swiggy.android.feature.print.viewmodels;

import in.swiggy.android.commonsui.view.decorations.HorizontalListMarginDecoration$MarginStrategy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49765a;
    public final /* synthetic */ d b;

    public /* synthetic */ a(d dVar, int i2) {
        this.f49765a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f49765a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                return new in.swiggy.android.commonsui.view.decorations.c(dVar.f49787f, HorizontalListMarginDecoration$MarginStrategy.TYPE_2, in.swiggy.android.commonsui.ui.g.dimen_12dp);
            case 1:
                boolean z = dVar.f49785d.f49730c instanceof j;
                in.swiggy.android.mvvm.services.k kVar = dVar.f49787f;
                return Float.valueOf(z ? kVar.s(in.swiggy.android.commonsui.ui.g.dimen_12dp) : kVar.s(in.swiggy.android.commonsui.ui.g.dimen_4dp));
            default:
                dVar.R3(!dVar.o);
                return Unit.f87273a;
        }
    }
}
