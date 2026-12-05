package in.swiggy.android.dodigitalmenu.transformers;

import in.swiggy.android.commons.exceptions.SwiggyExpiredTokenException;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.error.o;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.r;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.j;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.tejas.coroutineUtils.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46079a;

    public /* synthetic */ c(int i2) {
        this.f46079a = i2;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.android.tejas.g gVar;
        in.swiggy.android.tejas.g gVar2;
        in.swiggy.android.tejas.g gVar3;
        in.swiggy.android.tejas.g gVar4;
        switch (this.f46079a) {
            case 0:
                Throwable th = (Throwable) obj;
                th.getClass();
                if (th instanceof SwiggyExpiredTokenException) {
                    gVar = new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.d(((SwiggyExpiredTokenException) th).b), null, null, 30);
                } else {
                    if (th instanceof HttpException) {
                        HttpException httpException = (HttpException) th;
                        if (httpException.code() == 503 || httpException.code() == 403) {
                            new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), null, null, 30);
                        } else if (httpException.code() == 429) {
                            new in.swiggy.android.tejas.g(new o(), null, null, 30);
                        }
                    }
                    if (th instanceof CancellationException) {
                        String message = th.getMessage();
                        if (message == null) {
                            message = j4.l(in.swiggy.android.tejas.e.MESSAGE_HTTP_EXCEPTION, th);
                        }
                        gVar = new in.swiggy.android.tejas.g(new r(message, th), null, null, 30);
                    } else {
                        String message2 = th.getMessage();
                        if (message2 == null) {
                            message2 = j4.l(in.swiggy.android.tejas.e.MESSAGE_HTTP_EXCEPTION, th);
                        }
                        gVar = new in.swiggy.android.tejas.g(new q(message2, null, null, null, th, 14), null, null, 30);
                    }
                }
                return new j(gVar, 1);
            case 1:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                if (th2 instanceof SwiggyExpiredTokenException) {
                    gVar2 = new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.d(((SwiggyExpiredTokenException) th2).b), null, null, 30);
                } else {
                    if (th2 instanceof HttpException) {
                        HttpException httpException2 = (HttpException) th2;
                        if (httpException2.code() == 503 || httpException2.code() == 403) {
                            new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), null, null, 30);
                        } else if (httpException2.code() == 429) {
                            new in.swiggy.android.tejas.g(new o(), null, null, 30);
                        }
                    }
                    if (th2 instanceof CancellationException) {
                        String message3 = th2.getMessage();
                        if (message3 == null) {
                            message3 = j4.l(in.swiggy.android.tejas.e.MESSAGE_HTTP_EXCEPTION, th2);
                        }
                        gVar2 = new in.swiggy.android.tejas.g(new r(message3, th2), null, null, 30);
                    } else {
                        String message4 = th2.getMessage();
                        if (message4 == null) {
                            message4 = j4.l(in.swiggy.android.tejas.e.MESSAGE_HTTP_EXCEPTION, th2);
                        }
                        gVar2 = new in.swiggy.android.tejas.g(new q(message4, null, null, null, th2, 14), null, null, 30);
                    }
                }
                return new j(gVar2, 1);
            case 2:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                if (th3 instanceof SwiggyExpiredTokenException) {
                    gVar3 = new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.d(((SwiggyExpiredTokenException) th3).b), null, null, 30);
                } else {
                    if (th3 instanceof HttpException) {
                        HttpException httpException3 = (HttpException) th3;
                        if (httpException3.code() == 503 || httpException3.code() == 403) {
                            new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), null, null, 30);
                        } else if (httpException3.code() == 429) {
                            new in.swiggy.android.tejas.g(new o(), null, null, 30);
                        }
                    }
                    if (th3 instanceof CancellationException) {
                        String message5 = th3.getMessage();
                        if (message5 == null) {
                            message5 = j4.l(in.swiggy.android.tejas.e.MESSAGE_HTTP_EXCEPTION, th3);
                        }
                        gVar3 = new in.swiggy.android.tejas.g(new r(message5, th3), null, null, 30);
                    } else {
                        String message6 = th3.getMessage();
                        if (message6 == null) {
                            message6 = j4.l(in.swiggy.android.tejas.e.MESSAGE_HTTP_EXCEPTION, th3);
                        }
                        gVar3 = new in.swiggy.android.tejas.g(new q(message6, null, null, null, th3, 14), null, null, 30);
                    }
                }
                return new j(gVar3, 1);
            default:
                Throwable th4 = (Throwable) obj;
                th4.getClass();
                if (th4 instanceof SwiggyExpiredTokenException) {
                    gVar4 = new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.d(((SwiggyExpiredTokenException) th4).b), null, null, 30);
                } else {
                    if (th4 instanceof HttpException) {
                        HttpException httpException4 = (HttpException) th4;
                        if (httpException4.code() == 503 || httpException4.code() == 403) {
                            new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), Integer.valueOf(httpException4.code()), null, 22);
                        } else if (httpException4.code() == 429) {
                            new in.swiggy.android.tejas.g(new o(), Integer.valueOf(httpException4.code()), null, 22);
                        }
                    }
                    if (th4 instanceof CancellationException) {
                        String message7 = th4.getMessage();
                        if (message7 == null) {
                            message7 = j4.l(in.swiggy.android.tejas.e.MESSAGE_HTTP_EXCEPTION, th4);
                        }
                        gVar4 = new in.swiggy.android.tejas.g(new r(message7, th4), null, null, 30);
                    } else {
                        String message8 = th4.getMessage();
                        if (message8 == null) {
                            message8 = j4.l(in.swiggy.android.tejas.e.MESSAGE_HTTP_EXCEPTION, th4);
                        }
                        gVar4 = new in.swiggy.android.tejas.g(new q(message8, null, null, null, th4, 14), null, null, 30);
                    }
                }
                return new j(gVar4, 1);
        }
    }

    public /* synthetic */ c(boolean z, int i2) {
        this.f46079a = i2;
    }
}
