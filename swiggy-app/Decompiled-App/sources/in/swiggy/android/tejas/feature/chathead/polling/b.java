package in.swiggy.android.tejas.feature.chathead.polling;

import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b extends in.swiggy.android.tejas.coroutineUtils.a {

    @NotNull
    private final in.swiggy.android.tejas.coroutines.coroutinespolling.b chatCoroutinesPoller;

    public b(in.swiggy.android.tejas.coroutines.coroutinespolling.b bVar) {
        super(0);
        this.chatCoroutinesPoller = bVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.a
    public final n a(Object obj) {
        a aVar = (a) obj;
        return new n(this.chatCoroutinesPoller.b(aVar.a()), new ChatPollingUseCase$execute$1(aVar, null), 2);
    }
}
