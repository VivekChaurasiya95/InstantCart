package in.swiggy.android.feature.botd;

import in.swiggy.android.bottombar.j;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.services.y;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarType;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f47747a;
    public final d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f47748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BusinessLine f47749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y f47750e;

    public a(List list, d0 d0Var, c cVar, BusinessLine businessLine, y yVar) {
        d0Var.getClass();
        cVar.getClass();
        businessLine.getClass();
        this.f47747a = list;
        this.b = d0Var;
        this.f47748c = cVar;
        this.f47749d = businessLine;
        this.f47750e = yVar;
    }

    public final void a() {
        Object next;
        List list = this.f47747a;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                j jVar = (j) next;
                String str = jVar.r;
                if (str != null && str.length() != 0 && jVar.s == BottomBarType.TYPE_FLICKER) {
                    break;
                }
            }
            j jVar2 = (j) next;
            if (jVar2 == null) {
                return;
            }
            String str2 = jVar2.r;
            if (str2 == null) {
                str2 = "";
            }
            e eVar = o0.f88175a;
            n.w(this.b, d.f88225a, null, new BrandOfTheDayUseCase$preFetchBotdImage$1(this, str2, null), 2);
        }
    }
}
