package com.google.net.cronet.okhttptransport;

import android.util.Pair;
import com.facebook.internal.x;
import com.google.common.base.VerifyException;
import com.google.common.util.concurrent.AbstractFuture;
import defpackage.w;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.RequestBody;
import okio.i0;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends UploadDataProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RequestBody f23479a;
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.common.util.concurrent.k f23480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f23481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.common.util.concurrent.j f23482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f23483f;

    public m(RequestBody requestBody, q qVar, ExecutorService executorService, long j2) {
        com.google.common.util.concurrent.k nVar;
        this.f23479a = requestBody;
        this.b = qVar;
        boolean z = executorService instanceof com.google.common.util.concurrent.k;
        if (z) {
            this.f23480c = (com.google.common.util.concurrent.k) executorService;
        } else {
            if (z) {
                nVar = (com.google.common.util.concurrent.k) executorService;
            } else {
                nVar = executorService instanceof ScheduledExecutorService ? new com.google.common.util.concurrent.n((ScheduledExecutorService) executorService) : new com.google.common.util.concurrent.k(executorService);
            }
            this.f23480c = nVar;
        }
        this.f23481d = j2 == 0 ? 2147483647L : j2;
    }

    public final void a(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        if (!d(byteBuffer).equals(UploadBodyDataBroker$ReadResult.END_OF_BODY)) {
            long jContentLength = this.f23479a.contentLength();
            long j2 = this.f23483f;
            StringBuilder sbS = w.s(jContentLength, "Expected ", " bytes but got at least ");
            sbS.append(j2);
            throw new IOException(sbS.toString());
        }
        Object[] objArr = new Object[0];
        if (!(byteBuffer.position() == 0)) {
            throw new VerifyException(in.swiggy.android.discovery.viewmodels.l.B("END_OF_BODY reads shouldn't write anything to the buffer", objArr));
        }
        byteBuffer.position(iPosition);
        uploadDataSink.onReadSucceeded(false);
    }

    public final UploadBodyDataBroker$ReadResult d(ByteBuffer byteBuffer) {
        AbstractFuture.g iVar;
        Object obj;
        int iPosition = byteBuffer.position();
        q qVar = this.b;
        AtomicReference atomicReference = qVar.f23492c;
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            iVar = new com.google.common.util.concurrent.i();
            iVar.s(th);
        } else {
            AbstractFuture.g oVar = new com.google.common.util.concurrent.o();
            qVar.f23491a.add(Pair.create(byteBuffer, oVar));
            Throwable th2 = (Throwable) atomicReference.get();
            if (th2 != null) {
                oVar.s(th2);
            }
            iVar = oVar;
        }
        boolean z = false;
        try {
            long nanos = TimeUnit.MILLISECONDS.toNanos(this.f23481d);
            long jNanoTime = System.nanoTime() + nanos;
            while (true) {
                try {
                    obj = iVar.get(nanos, TimeUnit.NANOSECONDS);
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                    nanos = jNanoTime - System.nanoTime();
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            UploadBodyDataBroker$ReadResult uploadBodyDataBroker$ReadResult = (UploadBodyDataBroker$ReadResult) obj;
            this.f23483f += (long) (byteBuffer.position() - iPosition);
            return uploadBodyDataBroker$ReadResult;
        } catch (Throwable th3) {
            if (z) {
                Thread.currentThread().interrupt();
            }
            throw th3;
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return this.f23479a.contentLength();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.google.net.cronet.okhttptransport.l] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        int i2 = 0;
        if (this.f23482e == null) {
            com.google.common.util.concurrent.j jVarA = this.f23480c.a(new Callable() { // from class: com.google.net.cronet.okhttptransport.l
                @Override // java.util.concurrent.Callable
                public final Object call() throws IOException {
                    m mVar = this.f23478a;
                    q qVar = mVar.b;
                    i0 i0VarR = x.r(qVar);
                    mVar.f23479a.writeTo(i0VarR);
                    i0VarR.flush();
                    if (qVar.b.getAndSet(true)) {
                        defpackage.e.f("Already closed");
                        return null;
                    }
                    try {
                        ((com.google.common.util.concurrent.o) ((Pair) qVar.f23491a.take()).second).r(UploadBodyDataBroker$ReadResult.END_OF_BODY);
                        return null;
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        kotlinx.io.a.B("Interrupted while waiting for a read to finish!");
                        return null;
                    }
                }
            });
            this.f23482e = jVarA;
            jVarA.addListener(new com.google.common.util.concurrent.h(i2, jVarA, new com.google.android.gms.dynamic.d(this, 8)), com.google.common.util.concurrent.d.a());
        }
        RequestBody requestBody = this.f23479a;
        if (requestBody.contentLength() == -1) {
            try {
                uploadDataSink.onReadSucceeded(d(byteBuffer).equals(UploadBodyDataBroker$ReadResult.END_OF_BODY));
                return;
            } catch (ExecutionException | TimeoutException e2) {
                this.f23482e.cancel(true);
                uploadDataSink.onReadError(new IOException(e2));
                return;
            }
        }
        try {
            UploadBodyDataBroker$ReadResult uploadBodyDataBroker$ReadResultD = d(byteBuffer);
            if (this.f23483f > requestBody.contentLength()) {
                throw new IOException("Expected " + requestBody.contentLength() + " bytes but got at least " + this.f23483f);
            }
            if (this.f23483f >= requestBody.contentLength()) {
                a(uploadDataSink, byteBuffer);
                return;
            }
            int i3 = j.f23474a[uploadBodyDataBroker$ReadResultD.ordinal()];
            if (i3 == 1) {
                uploadDataSink.onReadSucceeded(false);
            } else if (i3 == 2) {
                throw new IOException("The source has been exhausted but we expected more data!");
            }
        } catch (ExecutionException e3) {
            e = e3;
            this.f23482e.cancel(true);
            uploadDataSink.onReadError(new IOException(e));
        } catch (TimeoutException e4) {
            e = e4;
            this.f23482e.cancel(true);
            uploadDataSink.onReadError(new IOException(e));
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) {
        uploadDataSink.onRewindError(new UnsupportedOperationException("Rewind is not supported!"));
    }
}
