package in.swiggy.android.widget.searchsuggestion.nudge.compose.factory;

import in.swiggy.android.commonapp.search.compose.suggestion.q;
import in.swiggy.android.commonapp.search.compose.suggestion.x;
import in.swiggy.android.commonapp.search.compose.suggestion.y;
import in.swiggy.android.widget.compose.kit.o;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f78278a;
    public final e0 b;

    public a(in.swiggy.android.widget.searchsuggestion.nudge.compose.b bVar, in.swiggy.android.tejas.feature.search.suggestionnudge.model.a aVar, e eVar) {
        this.f78278a = eVar;
        this.b = i.d(i.a(bVar));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        y yVar;
        bVar.getClass();
        if (bVar.equals(in.swiggy.android.widget.searchsuggestion.nudge.compose.c.f78273a) && (yVar = this.f78278a.f78283c) != null) {
            yVar.f31814a.f31811c.c(yVar.b, yVar.f31815c);
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        y yVar = this.f78278a.f78284d;
        if (yVar != null) {
            x xVar = yVar.f31814a;
            in.swiggy.android.tejas.feature.search.suggestionnudge.model.b bVar = yVar.b;
            q qVar = yVar.f31815c;
            in.swiggy.android.commonapp.search.compose.suggestion.a aVar = xVar.f31811c;
            aVar.getClass();
            aVar.d(bVar, qVar, true);
        }
    }
}
