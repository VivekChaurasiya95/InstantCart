package in.swiggy.android.feature.dbbpopup.view.viewmodel;

import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.ActionScrollToWidgetType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48430a = 1;
    public final /* synthetic */ in.swiggy.android.feature.dbbpopup.datamodel.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f48431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f48432d;

    public /* synthetic */ a(in.swiggy.android.feature.dbbpopup.datamodel.b bVar, d dVar, Function0 function0) {
        this.b = bVar;
        this.f48431c = dVar;
        this.f48432d = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f48430a;
        Function0 function0 = this.f48432d;
        d dVar = this.f48431c;
        in.swiggy.android.feature.dbbpopup.datamodel.b bVar = this.b;
        switch (i2) {
            case 0:
                dVar.a(function0, bVar, 0);
                break;
            default:
                bVar.p.invoke(bVar.f48299j.f48329e, ActionScrollToWidgetType.INVALID);
                dVar.a(function0, bVar, 1);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(d dVar, Function0 function0, in.swiggy.android.feature.dbbpopup.datamodel.b bVar) {
        this.f48431c = dVar;
        this.f48432d = function0;
        this.b = bVar;
    }
}
