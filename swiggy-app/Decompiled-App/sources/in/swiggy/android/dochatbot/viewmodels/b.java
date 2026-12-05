package in.swiggy.android.dochatbot.viewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45624a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ b(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f45624a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f45624a;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i2) {
            case 0:
                c cVar = (c) aVar;
                cVar.b.invoke(cVar.f45625a);
                return Unit.f87273a;
            default:
                g gVar = (g) aVar;
                in.swiggy.android.tejas.feature.bot.b bVar = gVar.f45641a;
                if (bVar.a().a().length() == 0) {
                    return "";
                }
                in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f45645f;
                if (cVar2 == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                String strA = bVar.a().a();
                in.swiggy.android.mvvm.services.k kVar = gVar.f45646g;
                if (kVar != null) {
                    return in.swiggy.android.commons.utils.contextservice.c.i(0, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_28dp), 192, cVar2, gVar.b, strA, false, false);
                }
                Intrinsics.l("resourcesService");
                throw null;
        }
    }
}
