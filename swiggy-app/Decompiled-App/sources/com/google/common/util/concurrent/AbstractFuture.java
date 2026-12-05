package com.google.common.util.concurrent;

import androidx.appcompat.widget.a1;
import com.newrelic.agent.android.agentdata.HexAttribute;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.v;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractFuture<V> extends com.google.common.util.concurrent.internal.a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final boolean f23114a;
    private static final Logger b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f23115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f23116d;
    private volatile c listeners;
    private volatile Object value;
    private volatile i waiters;

    public static final class Failure {
        static final Failure b = new Failure(new AnonymousClass1("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f23117a;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.AbstractFuture$Failure$1, reason: invalid class name */
        public class AnonymousClass1 extends Throwable {
            @Override // java.lang.Throwable
            public final synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        public Failure(Throwable th) {
            th.getClass();
            this.f23117a = th;
        }
    }

    public static abstract class a {
        public abstract boolean a(AbstractFuture abstractFuture, c cVar, c cVar2);

        public abstract boolean b(AbstractFuture abstractFuture, Object obj, Object obj2);

        public abstract boolean c(AbstractFuture abstractFuture, i iVar, i iVar2);

        public abstract c d(AbstractFuture abstractFuture, c cVar);

        public abstract i e(AbstractFuture abstractFuture, i iVar);

        public abstract void f(i iVar, i iVar2);

        public abstract void g(i iVar, Thread thread);
    }

    public static final class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final b f23118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final b f23119d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f23120a;
        final Throwable b;

        static {
            if (AbstractFuture.f23114a) {
                f23119d = null;
                f23118c = null;
            } else {
                f23119d = new b(false, null);
                f23118c = new b(true, null);
            }
        }

        public b(boolean z, Throwable th) {
            this.f23120a = z;
            this.b = th;
        }
    }

    public static final class d extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f23123a;
        final AtomicReferenceFieldUpdater<i, i> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<AbstractFuture, i> f23124c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<AbstractFuture, c> f23125d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<AbstractFuture, Object> f23126e;

        public d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            this.f23123a = atomicReferenceFieldUpdater;
            this.b = atomicReferenceFieldUpdater2;
            this.f23124c = atomicReferenceFieldUpdater3;
            this.f23125d = atomicReferenceFieldUpdater4;
            this.f23126e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final boolean a(AbstractFuture abstractFuture, c cVar, c cVar2) {
            AtomicReferenceFieldUpdater<AbstractFuture, c> atomicReferenceFieldUpdater = this.f23125d;
            while (!atomicReferenceFieldUpdater.compareAndSet(abstractFuture, cVar, cVar2)) {
                if (atomicReferenceFieldUpdater.get(abstractFuture) != cVar) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final boolean b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            AtomicReferenceFieldUpdater<AbstractFuture, Object> atomicReferenceFieldUpdater = this.f23126e;
            while (!atomicReferenceFieldUpdater.compareAndSet(abstractFuture, obj, obj2)) {
                if (atomicReferenceFieldUpdater.get(abstractFuture) != obj) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final boolean c(AbstractFuture abstractFuture, i iVar, i iVar2) {
            AtomicReferenceFieldUpdater<AbstractFuture, i> atomicReferenceFieldUpdater = this.f23124c;
            while (!atomicReferenceFieldUpdater.compareAndSet(abstractFuture, iVar, iVar2)) {
                if (atomicReferenceFieldUpdater.get(abstractFuture) != iVar) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final c d(AbstractFuture abstractFuture, c cVar) {
            return this.f23125d.getAndSet(abstractFuture, cVar);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final i e(AbstractFuture abstractFuture, i iVar) {
            return this.f23124c.getAndSet(abstractFuture, iVar);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final void f(i iVar, i iVar2) {
            this.b.lazySet(iVar, iVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final void g(i iVar, Thread thread) {
            this.f23123a.lazySet(iVar, thread);
        }
    }

    public static final class e extends a {
        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final boolean a(AbstractFuture abstractFuture, c cVar, c cVar2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.listeners != cVar) {
                        return false;
                    }
                    abstractFuture.listeners = cVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final boolean b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.value != obj) {
                        return false;
                    }
                    abstractFuture.value = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final boolean c(AbstractFuture abstractFuture, i iVar, i iVar2) {
            synchronized (abstractFuture) {
                try {
                    if (abstractFuture.waiters != iVar) {
                        return false;
                    }
                    abstractFuture.waiters = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final c d(AbstractFuture abstractFuture, c cVar) {
            c cVar2;
            synchronized (abstractFuture) {
                try {
                    cVar2 = abstractFuture.listeners;
                    if (cVar2 != cVar) {
                        abstractFuture.listeners = cVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return cVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final i e(AbstractFuture abstractFuture, i iVar) {
            i iVar2;
            synchronized (abstractFuture) {
                try {
                    iVar2 = abstractFuture.waiters;
                    if (iVar2 != iVar) {
                        abstractFuture.waiters = iVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final void f(i iVar, i iVar2) {
            iVar.next = iVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final void g(i iVar, Thread thread) {
            iVar.thread = thread;
        }
    }

    public interface f<V> extends j {
    }

    public static abstract class g<V> extends AbstractFuture<V> implements f<V> {
    }

    public static final class h extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Unsafe f23127a;
        static final long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final long f23128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final long f23129d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final long f23130e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final long f23131f;

        public class a implements PrivilegedExceptionAction<Unsafe> {
            public static Unsafe a() throws IllegalAccessException {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }

            @Override // java.security.PrivilegedExceptionAction
            public final /* bridge */ /* synthetic */ Unsafe run() {
                return a();
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e2) {
                    retrofit2.b.c("Could not initialize intrinsics", e2.getCause());
                    return;
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new a());
            }
            try {
                f23128c = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("waiters"));
                b = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("listeners"));
                f23129d = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("value"));
                f23130e = unsafe.objectFieldOffset(i.class.getDeclaredField(HexAttribute.HEX_ATTR_THREAD));
                f23131f = unsafe.objectFieldOffset(i.class.getDeclaredField("next"));
                f23127a = unsafe;
            } catch (NoSuchFieldException e3) {
                kotlinx.io.a.n(e3);
            } catch (RuntimeException e4) {
                throw e4;
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final boolean a(AbstractFuture abstractFuture, c cVar, c cVar2) {
            return com.google.common.util.concurrent.b.a(f23127a, abstractFuture, b, cVar, cVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final boolean b(AbstractFuture abstractFuture, Object obj, Object obj2) {
            return com.google.common.util.concurrent.a.a(f23127a, abstractFuture, f23129d, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final boolean c(AbstractFuture abstractFuture, i iVar, i iVar2) {
            return com.google.common.util.concurrent.a.a(f23127a, abstractFuture, f23128c, iVar, iVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final c d(AbstractFuture abstractFuture, c cVar) {
            return (c) f23127a.getAndSetObject(abstractFuture, b, cVar);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final i e(AbstractFuture abstractFuture, i iVar) {
            return (i) f23127a.getAndSetObject(abstractFuture, f23128c, iVar);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final void f(i iVar, i iVar2) {
            f23127a.putObject(iVar, f23131f, iVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.a
        public final void g(i iVar, Thread thread) {
            f23127a.putObject(iVar, f23130e, thread);
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f23132a = new i();
        volatile i next;
        volatile Thread thread;

        public i() {
            AbstractFuture.f23115c.g(this, Thread.currentThread());
        }
    }

    static {
        boolean z;
        Throwable th;
        a eVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT));
        } catch (SecurityException unused) {
            z = false;
        }
        f23114a = z;
        b = Logger.getLogger(AbstractFuture.class.getName());
        Throwable th2 = null;
        try {
            eVar = new h();
            th = null;
        } catch (Error | RuntimeException e2) {
            th = e2;
            try {
                eVar = new d(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, HexAttribute.HEX_ATTR_THREAD), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "next"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, i.class, "waiters"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, c.class, "listeners"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, "value"));
            } catch (Error | RuntimeException e3) {
                th2 = e3;
                eVar = new e();
            }
        }
        f23115c = eVar;
        if (th2 != null) {
            Logger logger = b;
            Level level = Level.SEVERE;
            logger.log(level, "UnsafeAtomicHelper is broken!", th);
            logger.log(level, "SafeAtomicHelper is broken!", th2);
        }
        f23116d = new Object();
    }

    public static void l(AbstractFuture abstractFuture) {
        for (i iVarE = f23115c.e(abstractFuture, i.f23132a); iVarE != null; iVarE = iVarE.next) {
            Thread thread = iVarE.thread;
            if (thread != null) {
                iVarE.thread = null;
                LockSupport.unpark(thread);
            }
        }
        abstractFuture.j();
        c cVarD = f23115c.d(abstractFuture, c.f23121c);
        c cVar = null;
        while (cVarD != null) {
            c cVar2 = cVarD.next;
            cVarD.next = cVar;
            cVar = cVarD;
            cVarD = cVar2;
        }
        while (cVar != null) {
            c cVar3 = cVar.next;
            Runnable runnable = cVar.f23122a;
            Objects.requireNonNull(runnable);
            Executor executor = cVar.b;
            Objects.requireNonNull(executor);
            m(runnable, executor);
            cVar = cVar3;
        }
    }

    public static void m(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            b.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    public static Object n(Object obj) throws ExecutionException {
        if (obj instanceof b) {
            Throwable th = ((b) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f23117a);
        }
        if (obj == f23116d) {
            return null;
        }
        return obj;
    }

    public static Object o(AbstractFuture abstractFuture) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = abstractFuture.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // com.google.common.util.concurrent.internal.a
    public final Throwable a() {
        if (!(this instanceof f)) {
            return null;
        }
        Object obj = this.value;
        if (obj instanceof Failure) {
            return ((Failure) obj).f23117a;
        }
        return null;
    }

    @Override // com.google.common.util.concurrent.j
    public void addListener(Runnable runnable, Executor executor) {
        c cVar;
        com.google.android.gms.dynamite.f.O(runnable, "Runnable was null.");
        com.google.android.gms.dynamite.f.O(executor, "Executor was null.");
        if (!isDone() && (cVar = this.listeners) != c.f23121c) {
            c cVar2 = new c(runnable, executor);
            do {
                cVar2.next = cVar;
                if (f23115c.a(this, cVar, cVar2)) {
                    return;
                } else {
                    cVar = this.listeners;
                }
            } while (cVar != c.f23121c);
        }
        m(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        b bVar;
        Object obj = this.value;
        if (obj != null) {
            return false;
        }
        if (f23114a) {
            bVar = new b(z, new CancellationException("Future.cancel() was called."));
        } else {
            bVar = z ? b.f23118c : b.f23119d;
            Objects.requireNonNull(bVar);
        }
        if (!f23115c.b(this, obj, bVar)) {
            return false;
        }
        l(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j2, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j2);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.value;
        if (obj != null) {
            return n(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.waiters;
            if (iVar != i.f23132a) {
                i iVar2 = new i();
                while (true) {
                    f23115c.f(iVar2, iVar);
                    if (f23115c.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                q(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.value;
                            if (obj2 != null) {
                                return n(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        q(iVar2);
                        break;
                    }
                    iVar = this.waiters;
                    if (iVar == i.f23132a) {
                    }
                }
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return n(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.value;
            if (obj4 != null) {
                return n(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbS = w.s(j2, "Waited ", " ");
        sbS.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbS.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j3 = -nanos;
            long jConvert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
            long nanos2 = j3 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat2 = strConcat + jConvert + " " + lowerCase;
                if (z) {
                    strConcat2 = strConcat2.concat(",");
                }
                strConcat = strConcat2.concat(" ");
            }
            if (z) {
                strConcat = strConcat + nanos2 + " nanoseconds ";
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(w.m(string3, " for ", string));
    }

    public final void i(StringBuilder sb) {
        try {
            Object objO = o(this);
            sb.append("SUCCESS, result=[");
            k(sb, objO);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.value instanceof b;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.value != null;
    }

    public void j() {
    }

    public final void k(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String p() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void q(i iVar) {
        iVar.thread = null;
        while (true) {
            i iVar2 = this.waiters;
            if (iVar2 == i.f23132a) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.next;
                if (iVar2.thread != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.next = iVar4;
                    if (iVar3.thread == null) {
                    }
                } else if (!f23115c.c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    public boolean r(Object obj) {
        if (obj == null) {
            obj = f23116d;
        }
        if (!f23115c.b(this, null, obj)) {
            return false;
        }
        l(this);
        return true;
    }

    public boolean s(Throwable th) {
        th.getClass();
        if (!f23115c.b(this, null, new Failure(th))) {
            return false;
        }
        l(this);
        return true;
    }

    public final boolean t() {
        Object obj = this.value;
        return (obj instanceof b) && ((b) obj).f23120a;
    }

    public final String toString() {
        String strP;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                strP = p();
                int i2 = com.google.common.base.l.f22916a;
                if (strP == null || strP.isEmpty()) {
                    strP = null;
                }
            } catch (RuntimeException | StackOverflowError e2) {
                strP = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strP != null) {
                a1.B(sb, ", info=[", strP, "]");
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                i(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f23121c = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f23122a;
        final Executor b;
        c next;

        public c() {
            this.f23122a = null;
            this.b = null;
        }

        public c(Runnable runnable, Executor executor) {
            this.f23122a = runnable;
            this.b = executor;
        }
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if (obj2 != null) {
                return n(obj2);
            }
            i iVar = this.waiters;
            if (iVar != i.f23132a) {
                i iVar2 = new i();
                do {
                    f23115c.f(iVar2, iVar);
                    if (f23115c.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                q(iVar2);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return n(obj);
                    }
                    iVar = this.waiters;
                } while (iVar != i.f23132a);
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return n(obj3);
        }
        throw new InterruptedException();
    }
}
