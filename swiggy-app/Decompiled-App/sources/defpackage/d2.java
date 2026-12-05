package defpackage;

import android.content.Context;
import androidx.compose.ui.unit.a;
import androidx.datastore.core.f;
import androidx.datastore.preferences.core.e;
import androidx.datastore.preferences.core.j;
import com.bureau.base.Environment;
import com.bureau.base.extensions.b;
import com.bureau.base.extensions.c;
import com.bureau.base.g;
import java.security.NoSuchAlgorithmException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes5.dex */
public final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f27357a;

    public d2(Context context, Environment environment) {
        context.getClass();
        environment.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.f27357a = (f) n1.b.getValue(applicationContext, n1.f88782a[0]);
    }

    public final Object a(String str, String str2, ContinuationImpl continuationImpl) {
        Object objA = j.a(this.f27357a, new volatile$a0b1c2(g.b(str + str2), null), continuationImpl);
        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) throws NoSuchAlgorithmException {
        volatile$key volatile_key;
        d2 d2Var;
        String str;
        f fVar;
        e eVar;
        String strB;
        if (continuationImpl instanceof volatile$key) {
            volatile_key = (volatile$key) continuationImpl;
            int i2 = volatile_key.f91157e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                volatile_key.f91157e = i2 - Integer.MIN_VALUE;
            } else {
                volatile_key = new volatile$key(this, continuationImpl);
            }
        } else {
            volatile_key = new volatile$key(this, continuationImpl);
        }
        Object objK = volatile_key.f91155c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = volatile_key.f91157e;
        if (i3 == 0) {
            l.b(objK);
            b bVarA = c.a(this.f27357a, c2.f12953a);
            volatile_key.f91154a = this;
            volatile_key.f91157e = 1;
            objK = i.k(bVarA, volatile_key);
            if (objK != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            this = (d2) volatile_key.f91154a;
            l.b(objK);
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str2 = (String) volatile_key.f91154a;
                l.b(objK);
                ((Result) objK).getClass();
                return str2;
            }
            str = volatile_key.b;
            d2Var = (d2) volatile_key.f91154a;
            l.b(objK);
            ((Result) objK).getClass();
        }
        fVar = d2Var.f27357a;
        eVar = c2.b;
        strB = g.b(str);
        volatile_key.f91154a = str;
        volatile_key.b = null;
        volatile_key.f91157e = 3;
        if (c.b(fVar, eVar, strB, volatile_key) != coroutineSingletons) {
            return coroutineSingletons;
        }
        return str;
        String str3 = (String) objK;
        if (str3.length() != 0) {
            return str3;
        }
        String strG = a.g();
        f fVar2 = this.f27357a;
        e eVar2 = c2.f12953a;
        volatile_key.f91154a = this;
        volatile_key.b = strG;
        volatile_key.f91157e = 2;
        if (c.b(fVar2, eVar2, strG, volatile_key) != coroutineSingletons) {
            d2Var = this;
            str = strG;
            fVar = d2Var.f27357a;
            eVar = c2.b;
            strB = g.b(str);
            volatile_key.f91154a = str;
            volatile_key.b = null;
            volatile_key.f91157e = 3;
            if (c.b(fVar, eVar, strB, volatile_key) != coroutineSingletons) {
                return str;
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) {
        volatile$while volatile_while;
        String str;
        if (continuationImpl instanceof volatile$while) {
            volatile_while = (volatile$while) continuationImpl;
            int i2 = volatile_while.f91164d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                volatile_while.f91164d = i2 - Integer.MIN_VALUE;
            } else {
                volatile_while = new volatile$while(this, continuationImpl);
            }
        } else {
            volatile_while = new volatile$while(this, continuationImpl);
        }
        Object objK = volatile_while.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = volatile_while.f91164d;
        boolean z = true;
        if (i3 == 0) {
            l.b(objK);
            b bVarA = c.a(this.f27357a, c2.f12953a);
            volatile_while.f91162a = this;
            volatile_while.f91164d = 1;
            objK = i.k(bVarA, volatile_while);
            if (objK != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            this = (d2) volatile_while.f91162a;
            l.b(objK);
        } else {
            if (i3 != 2) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) volatile_while.f91162a;
            l.b(objK);
        }
        String str2 = (String) objK;
        if (str.length() != 0 && str2.length() != 0 && str2.equals(g.b(str))) {
            z = false;
        }
        return Boolean.valueOf(z);
        String str3 = (String) objK;
        b bVarA2 = c.a(this.f27357a, c2.b);
        volatile_while.f91162a = str3;
        volatile_while.f91164d = 2;
        Object objK2 = i.k(bVarA2, volatile_while);
        if (objK2 != coroutineSingletons) {
            objK = objK2;
            str = str3;
            String str4 = (String) objK;
            if (str.length() != 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) throws NoSuchAlgorithmException {
        volatile$public volatile_public;
        d2 d2Var;
        String str;
        String str2;
        Object objK;
        String str3;
        String strB;
        String str4;
        StringBuilder sb;
        if (continuationImpl instanceof volatile$public) {
            volatile_public = (volatile$public) continuationImpl;
            int i2 = volatile_public.f91161e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                volatile_public.f91161e = i2 - Integer.MIN_VALUE;
            } else {
                volatile_public = new volatile$public(this, continuationImpl);
            }
        } else {
            volatile_public = new volatile$public(this, continuationImpl);
        }
        Object objB = volatile_public.f91159c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = volatile_public.f91161e;
        if (i3 == 0) {
            l.b(objB);
            volatile_public.f91158a = this;
            volatile_public.f91161e = 1;
            objB = b(volatile_public);
            if (objB != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            this = (d2) volatile_public.f91158a;
            l.b(objB);
        } else {
            if (i3 == 2) {
                str = volatile_public.b;
                d2Var = (d2) volatile_public.f91158a;
                l.b(objB);
                str2 = (String) objB;
                b bVarA = c.a(d2Var.f27357a, c2.f12955d);
                volatile_public.f91158a = str;
                volatile_public.b = str2;
                volatile_public.f91161e = 3;
                objK = i.k(bVarA, volatile_public);
                if (objK != coroutineSingletons) {
                    str3 = str;
                    strB = str2;
                    objB = objK;
                }
                return coroutineSingletons;
            }
            if (i3 != 3) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            strB = volatile_public.b;
            str3 = (String) volatile_public.f91158a;
            l.b(objB);
        }
        str4 = (String) objB;
        if (strB.length() <= 0) {
            if (str4.length() > 0) {
                sb = new StringBuilder();
                sb.append(str3);
                sb.append(str4);
            } else {
                sb = new StringBuilder();
                sb.append(str3);
            }
            strB = g.b(sb.toString());
        }
        return new u(str3, a.g(), strB);
        String str5 = (String) objB;
        b bVarA2 = c.a(this.f27357a, c2.f12954c);
        volatile_public.f91158a = this;
        volatile_public.b = str5;
        volatile_public.f91161e = 2;
        Object objK2 = i.k(bVarA2, volatile_public);
        if (objK2 != coroutineSingletons) {
            d2Var = this;
            str = str5;
            objB = objK2;
            str2 = (String) objB;
            b bVarA3 = c.a(d2Var.f27357a, c2.f12955d);
            volatile_public.f91158a = str;
            volatile_public.b = str2;
            volatile_public.f91161e = 3;
            objK = i.k(bVarA3, volatile_public);
            if (objK != coroutineSingletons) {
                str3 = str;
                strB = str2;
                objB = objK;
                str4 = (String) objB;
                if (strB.length() <= 0) {
                    if (str4.length() > 0) {
                        sb = new StringBuilder();
                        sb.append(str3);
                        sb.append(str4);
                    } else {
                        sb = new StringBuilder();
                        sb.append(str3);
                    }
                    strB = g.b(sb.toString());
                }
                return new u(str3, a.g(), strB);
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ContinuationImpl continuationImpl) {
        volatile$finally volatile_finally;
        if (continuationImpl instanceof volatile$finally) {
            volatile_finally = (volatile$finally) continuationImpl;
            int i2 = volatile_finally.f91153d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                volatile_finally.f91153d = i2 - Integer.MIN_VALUE;
            } else {
                volatile_finally = new volatile$finally(this, continuationImpl);
            }
        } else {
            volatile_finally = new volatile$finally(this, continuationImpl);
        }
        Object obj = volatile_finally.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = volatile_finally.f91153d;
        if (i3 == 0) {
            l.b(obj);
            volatile_finally.f91151a = this;
            volatile_finally.f91153d = 1;
            if (b(volatile_finally) != coroutineSingletons) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                l.b(obj);
                return obj;
            }
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = volatile_finally.f91151a;
        l.b(obj);
        b bVarA = c.a(this.f27357a, c2.b);
        volatile_finally.f91151a = null;
        volatile_finally.f91153d = 2;
        Object objK = i.k(bVarA, volatile_finally);
        return objK == coroutineSingletons ? coroutineSingletons : objK;
    }
}
