package androidx.compose.ui.text.input;

import android.view.Choreographer;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Choreographer f8503a;

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        this.f8503a.postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.compose.ui.text.input.e0
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j2) {
                runnable.run();
            }
        });
    }
}
