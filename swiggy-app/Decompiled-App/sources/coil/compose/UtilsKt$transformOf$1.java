package coil.compose;

import coil.request.NullRequestDataException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcoil/compose/g;", "state", "invoke", "(Lcoil/compose/g;)Lcoil/compose/g;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
final class UtilsKt$transformOf$1 extends Lambda implements Function1<g, g> {
    public final /* synthetic */ androidx.compose.ui.graphics.painter.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.graphics.painter.c f13082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.graphics.painter.c f13083d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtilsKt$transformOf$1(androidx.compose.ui.graphics.painter.c cVar, androidx.compose.ui.graphics.painter.c cVar2, androidx.compose.ui.graphics.painter.c cVar3) {
        super(1);
        this.b = cVar;
        this.f13082c = cVar2;
        this.f13083d = cVar3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        g gVar = (g) obj;
        if (gVar instanceof e) {
            androidx.compose.ui.graphics.painter.c cVar = this.b;
            return cVar != null ? new e(cVar) : (e) gVar;
        }
        if (!(gVar instanceof d)) {
            return gVar;
        }
        d dVar = (d) gVar;
        coil.request.e eVar = dVar.b;
        if (eVar.f13336c instanceof NullRequestDataException) {
            androidx.compose.ui.graphics.painter.c cVar2 = this.f13082c;
            return cVar2 != null ? new d(cVar2, eVar) : dVar;
        }
        androidx.compose.ui.graphics.painter.c cVar3 = this.f13083d;
        return cVar3 != null ? new d(cVar3, eVar) : dVar;
    }
}
