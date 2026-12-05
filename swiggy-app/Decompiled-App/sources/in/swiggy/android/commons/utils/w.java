package in.swiggy.android.commons.utils;

import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f32026a = null;
    public static boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f32027c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f32028d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static in.swiggy.android.feature.logging.a f32029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ThreadPoolExecutor f32030f = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(500), new v(0), new ThreadPoolExecutor.DiscardOldestPolicy());

    public static void a(Throwable th) {
        if (f32027c && f32028d && th != null) {
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            retrofit2.b.c("Non-fatal treated as fatal in debug build", th);
        }
    }

    public static void b(String str) {
        f32030f.execute(new defpackage.i(str, 21));
    }

    public static void c(Throwable th) {
        if (th == null || in.swiggy.android.network.interceptors.v.s(th)) {
            return;
        }
        f32030f.execute(new com.moengage.core.internal.debugger.a(th, 1));
    }

    public static void d(String str) {
        try {
            if (f32027c) {
                LogInstrumentation.d(p.g(), str);
            }
            if (b) {
                b("D|" + Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + p.g() + CLConstants.SALT_DELIMETER + str);
            }
        } catch (Throwable th) {
            m(th);
        }
    }

    public static void e(String str, String str2) {
        try {
            if (f32027c) {
                LogInstrumentation.d(str, str2);
            }
            if (b) {
                b("D|" + Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + str2);
            }
        } catch (Throwable th) {
            m(th);
        }
    }

    public static void f(String str, String str2, Throwable th) {
        try {
            if (f32027c) {
                LogInstrumentation.d(f32026a, Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + str2, th);
            }
            if (b) {
                b("D|" + Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + str2);
            }
        } catch (Throwable th2) {
            m(th2);
        }
    }

    public static void g(String str) {
        try {
            if (f32027c) {
                LogInstrumentation.e(p.g(), str);
            }
            if (b) {
                b("E|" + Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + p.g() + CLConstants.SALT_DELIMETER + str);
            }
        } catch (Throwable th) {
            m(th);
        }
    }

    public static void h(String str, String str2) {
        try {
            if (f32027c) {
                LogInstrumentation.e(str, str2);
            }
            if (b) {
                b("E|" + Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + str2);
            }
        } catch (Throwable th) {
            m(th);
        }
    }

    public static void i(String str, String str2, Throwable th) {
        try {
            if (f32027c) {
                LogInstrumentation.e(str, str2, th);
            }
            if (b) {
                b("E|" + Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + str2);
                c(th);
            }
        } catch (Throwable th2) {
            m(th2);
        }
        a(th);
    }

    public static void j(String str, String str2) {
        try {
            if (f32027c) {
                LogInstrumentation.i(f32026a, Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + str2);
            }
            if (b) {
                b("I|" + Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + str2);
            }
        } catch (Throwable th) {
            m(th);
        }
    }

    public static void k(Throwable th) {
        try {
            b("E|" + Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + p.g() + CLConstants.SALT_DELIMETER + (th != null ? th.getMessage() : ""));
            c(th);
        } catch (Throwable th2) {
            m(th2);
        }
        a(th);
    }

    public static void l(String str, Throwable th) {
        if (in.swiggy.android.network.interceptors.v.s(th)) {
            return;
        }
        try {
            if (f32027c) {
                LogInstrumentation.e(f32026a, Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + "|logging manual exception", th);
            }
            if (b) {
                b("E|" + Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + (th != null ? th.getMessage() : ""));
                c(th);
                in.swiggy.android.feature.logging.a aVar = f32029e;
                aVar.getClass();
                str.getClass();
                th.getClass();
                if (((in.swiggy.android.config.c) aVar.b).a("new_relic_exception_enabled", false)) {
                    com.facebook.internal.x.E(new androidx.work.impl.c(aVar, str, th), io.reactivex.schedulers.f.f86927c);
                }
            }
        } catch (Throwable th2) {
            m(th2);
        }
        a(th);
    }

    public static void m(Throwable th) {
        if (f32027c) {
            th.printStackTrace();
        }
    }

    public static void n(String str, String str2) {
        try {
            if (f32027c) {
                LogInstrumentation.v(f32026a, Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + str2);
            }
            if (b) {
                b("V|" + Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + str2);
            }
        } catch (Throwable th) {
            m(th);
        }
    }

    public static void o(String str, String str2) {
        try {
            if (f32027c) {
                LogInstrumentation.w(f32026a, Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + str2);
            }
            if (b) {
                b("W|" + Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + str2);
            }
        } catch (Throwable th) {
            m(th);
        }
    }

    public static void p(String str, String str2, Throwable th) {
        try {
            if (f32027c) {
                LogInstrumentation.w(f32026a, Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + str2, th);
            }
            if (b) {
                b("W|" + Thread.currentThread().getName() + CLConstants.SALT_DELIMETER + str + CLConstants.SALT_DELIMETER + str2);
            }
        } catch (Throwable th2) {
            m(th2);
        }
    }
}
