package com.google.common.collect;

import java.io.File;
import java.util.Spliterator;
import java.util.function.Consumer;
import org.apache.commons.io.monitor.FileAlterationListener;
import org.apache.commons.io.monitor.FileAlterationObserver;
import org.apache.commons.io.monitor.FileEntry;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23016a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23017c;

    public /* synthetic */ a0(int i2, Object obj, Object obj2) {
        this.f23016a = i2;
        this.f23017c = obj;
        this.b = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.f23016a;
        Object obj2 = this.b;
        Object obj3 = this.f23017c;
        switch (i2) {
            case 0:
                Consumer consumer = (Consumer) obj2;
                Spliterator spliterator = (Spliterator) ((c0) obj3).f23024c.apply(obj);
                if (spliterator != null) {
                    spliterator.forEachRemaining(consumer);
                }
                break;
            case 1:
                Consumer consumer2 = (Consumer) obj2;
                if (((o1) obj3).b.test(obj)) {
                    consumer2.accept(obj);
                }
                break;
            default:
                FileAlterationObserver.lambda$doMatch$5((FileEntry) obj3, (File) obj2, (FileAlterationListener) obj);
                break;
        }
    }
}
