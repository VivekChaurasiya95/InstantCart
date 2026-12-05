package androidx.work.impl.utils.taskexecutor;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    default void a(Runnable runnable) {
        ((c) this).f12776a.execute(runnable);
    }
}
