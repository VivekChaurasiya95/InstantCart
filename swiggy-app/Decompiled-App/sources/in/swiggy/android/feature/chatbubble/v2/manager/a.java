package in.swiggy.android.feature.chatbubble.v2.manager;

import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.l;
import kotlin.Unit;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f47903a = new a();

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        in.swiggy.android.feature.chatbubble.v2.d dVar2 = (in.swiggy.android.feature.chatbubble.v2.d) ((l) obj).a();
        if (dVar2 != null) {
            if (dVar2 instanceof in.swiggy.android.feature.chatbubble.v2.c) {
                b.f47907e = 0;
                b bVar = b.f47904a;
                b.b(null);
            } else if (dVar2.equals(in.swiggy.android.feature.chatbubble.v2.b.b)) {
                b.d(b.f47904a);
            } else if (dVar2.equals(in.swiggy.android.feature.chatbubble.v2.b.f47887a)) {
                int i2 = b.f47907e;
                if (i2 >= 1) {
                    b.f47904a.a();
                } else {
                    b.f47907e = i2 + 1;
                    in.swiggy.android.feature.logout.a.g(i2);
                }
            } else if (!dVar2.equals(in.swiggy.android.feature.chatbubble.v2.a.f47886a)) {
                p.j();
                return null;
            }
        }
        return Unit.f87273a;
    }
}
