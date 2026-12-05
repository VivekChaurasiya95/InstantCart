package in.swiggy.android.widget.clustercard.itemwidget;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69388a;
    public final /* synthetic */ v b;

    public /* synthetic */ s(v vVar, int i2) {
        this.f69388a = i2;
        this.b = vVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f69388a;
        v vVar = this.b;
        switch (i2) {
            case 0:
                vVar.R0();
                return Unit.f87273a;
            case 1:
                return in.swiggy.android.commonsui.utils.dls.i.c(vVar.f69428e, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 28);
            default:
                return in.swiggy.android.commonsui.utils.dls.j.a(vVar.f69427d, BusinessLine.Instamart, null, Integer.valueOf(vVar.f69429f.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_58dp)), false, false, 1014);
        }
    }
}
