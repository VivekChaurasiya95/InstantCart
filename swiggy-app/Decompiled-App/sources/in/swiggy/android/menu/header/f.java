package in.swiggy.android.menu.header;

import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.view.storyView.model.BrandPagesState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55862a;
    public final /* synthetic */ g b;

    public /* synthetic */ f(g gVar, int i2) {
        this.f55862a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f55862a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                gVar.f55865e.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.m(new in.swiggy.android.dls.span.d(21, gVar, (String) obj))));
                gVar.f55871k.f(false);
                gVar.f55867g.f(false);
                break;
            default:
                BrandPagesState brandPagesState = (BrandPagesState) obj;
                brandPagesState.getClass();
                ObservableField observableField = gVar.f55870j;
                observableField.f(BrandPagesState.NONE);
                observableField.f(brandPagesState);
                break;
        }
        return Unit.f87273a;
    }
}
