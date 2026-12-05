package com.bureau.backendconfig.data.local;

import android.content.Context;
import androidx.datastore.core.f;
import androidx.datastore.preferences.core.e;
import com.bureau.base.Environment;
import defpackage.w;
import java.util.Locale;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Environment f15637a;
    public final f b;

    /* JADX INFO: renamed from: com.bureau.backendconfig.data.local.a$a, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.backendconfig.data.local.BackendConfigStorage", f = "BackendConfigStorage.kt", l = {32}, m = "storeBackendConfigAsJsonString")
    public final class C0027a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15638a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15639c;

        public C0027a(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f15638a = obj;
            this.f15639c |= Integer.MIN_VALUE;
            return a.this.b(null, this);
        }
    }

    public a(Context context, Environment environment) {
        context.getClass();
        environment.getClass();
        this.f15637a = environment;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.b = (f) b.b.getValue(applicationContext, b.f15640a[0]);
    }

    public final e a() {
        String strName = this.f15637a.name();
        Locale locale = Locale.ENGLISH;
        locale.getClass();
        String lowerCase = strName.toLowerCase(locale);
        lowerCase.getClass();
        return new e(w.k("backend_config_", lowerCase));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, ContinuationImpl continuationImpl) {
        C0027a c0027a;
        if (continuationImpl instanceof C0027a) {
            c0027a = (C0027a) continuationImpl;
            int i2 = c0027a.f15639c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0027a.f15639c = i2 - Integer.MIN_VALUE;
            } else {
                c0027a = new C0027a(continuationImpl);
            }
        } else {
            c0027a = new C0027a(continuationImpl);
        }
        Object obj = c0027a.f15638a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = c0027a.f15639c;
        if (i3 == 0) {
            l.b(obj);
            e eVarA = a();
            c0027a.f15639c = 1;
            if (com.bureau.base.extensions.c.b(this.b, eVarA, str, c0027a) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            ((Result) obj).getClass();
        }
        return Unit.f87273a;
    }
}
