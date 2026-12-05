package in.swiggy.android.tejas.coroutines.coroutinespolling;

import in.swiggy.android.tejas.feature.chathead.d;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    @NotNull
    private final d chatManager;

    public b(d dVar) {
        this.chatManager = dVar;
    }

    public final c b(long j2) {
        return new c(new ChatCoroutinesPoller$getChatV3Polling$1(this, j2, null), EmptyCoroutineContext.f87364a, -2, BufferOverflow.SUSPEND);
    }
}
