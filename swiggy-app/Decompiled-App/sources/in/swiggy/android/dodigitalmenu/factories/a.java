package in.swiggy.android.dodigitalmenu.factories;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45897a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f45897a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f45897a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                cVar.b.w();
                return Unit.f87273a;
            case 1:
                j jVar = cVar.f45905h;
                if (jVar != null) {
                    return j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
                }
                Intrinsics.l("dlsImageUrlBuilder");
                throw null;
            default:
                i iVar = cVar.f45906i;
                if (iVar != null) {
                    return i.c(iVar, 0, false, null, false, 30);
                }
                Intrinsics.l("dlsImageLoader");
                throw null;
        }
    }
}
