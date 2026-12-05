package in.swiggy.android.widget.instamart.item.grid.viewModel.reels;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74285a;
    public final /* synthetic */ d b;

    public /* synthetic */ a(d dVar, int i2) {
        this.f74285a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f74285a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                return i.c(dVar.s.f74129g, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, null, false, 30);
            case 1:
                return j.a(dVar.s.f74128f, BusinessLine.Instamart, Integer.valueOf(dVar.f74299c), Integer.valueOf(dVar.f74300d), false, false, 1010);
            case 2:
                if (!dVar.O) {
                    dVar.O = true;
                    dVar.f74302f.invoke(Integer.valueOf(dVar.b));
                }
                return Unit.f87273a;
            case 3:
                return new in.swiggy.android.widget.instamart.item.grid.viewModel.reels.analytics.b(dVar.s.p, dVar.p, dVar.q, dVar.o, dVar.r, new a(dVar, 4));
            default:
                return dVar.f74298a;
        }
    }
}
