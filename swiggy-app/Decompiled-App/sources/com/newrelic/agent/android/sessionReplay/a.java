package com.newrelic.agent.android.sessionReplay;

import com.newrelic.com.google.gson.JsonArray;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.function.IOStream;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24920a = 0;
    public final /* synthetic */ AtomicReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Serializable f24923e;

    public /* synthetic */ a(CrashSessionReplayHandler crashSessionReplayHandler, JsonArray jsonArray, AtomicReference atomicReference, AtomicReference atomicReference2) {
        this.f24921c = crashSessionReplayHandler;
        this.f24922d = jsonArray;
        this.b = atomicReference;
        this.f24923e = atomicReference2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.f24920a;
        Serializable serializable = this.f24923e;
        Object obj2 = this.f24922d;
        AtomicReference atomicReference = this.b;
        Object obj3 = this.f24921c;
        switch (i2) {
            case 0:
                ((CrashSessionReplayHandler) obj3).lambda$processSessionReplayFile$1((JsonArray) obj2, atomicReference, (AtomicReference) serializable, (String) obj);
                break;
            default:
                IOStream.lambda$forAll$11((IOConsumer) obj3, atomicReference, (BiFunction) obj2, (AtomicInteger) serializable, obj);
                break;
        }
    }

    public /* synthetic */ a(IOConsumer iOConsumer, AtomicReference atomicReference, BiFunction biFunction, AtomicInteger atomicInteger) {
        this.f24921c = iOConsumer;
        this.b = atomicReference;
        this.f24922d = biFunction;
        this.f24923e = atomicInteger;
    }
}
