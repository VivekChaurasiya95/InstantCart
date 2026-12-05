package com.appsflyer.internal;

import android.content.Intent;
import android.os.Parcelable;
import com.appsflyer.AFLogger;
import defpackage.w;
import java.util.ConcurrentModificationException;
import kotlin.Result;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class AFj1jSDK {

    @NotNull
    final Intent getCurrencyIso4217Code;

    public AFj1jSDK(@NotNull Intent intent) {
        intent.getClass();
        this.getCurrencyIso4217Code = intent;
    }

    private final <T> T getMonetizationNetwork(Function0<? extends T> function0, String str, T t, boolean z) {
        Object failure;
        Object monetizationNetwork;
        synchronized (this.getCurrencyIso4217Code) {
            try {
                kotlin.k kVar = Result.b;
                failure = function0.invoke();
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            kotlin.reflect.c[] cVarArr = {q.a(ConcurrentModificationException.class), q.a(ArrayIndexOutOfBoundsException.class)};
            Throwable thA = Result.a(failure);
            if (thA != null) {
                try {
                    if (!x.u(cVarArr, q.a(thA.getClass()))) {
                        throw thA;
                    }
                    if (z) {
                        monetizationNetwork = getMonetizationNetwork(function0, str, t, false);
                    } else {
                        AFLogger.afErrorLog(str, thA, false, false);
                        monetizationNetwork = t;
                    }
                    failure = monetizationNetwork;
                } catch (Throwable th2) {
                    kotlin.k kVar3 = Result.b;
                    failure = new Result.Failure(th2);
                }
            }
            Throwable thA2 = Result.a(failure);
            if (thA2 == null) {
                t = (T) failure;
            } else {
                AFLogger.afErrorLog(str, thA2, false, false);
            }
        }
        return t;
    }

    public final <T extends Parcelable> T H_(@NotNull final String str) {
        str.getClass();
        return (T) getMonetizationNetwork(new Function0<T>() { // from class: com.appsflyer.internal.AFj1jSDK.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: J_, reason: merged with bridge method [inline-methods] */
            public final Parcelable invoke() {
                return AFj1jSDK.this.getCurrencyIso4217Code.getParcelableExtra(str);
            }
        }, w.D("Error while trying to read ", str, " extra from intent"), null, true);
    }

    public final Intent I_(@NotNull final String str, final long j2) {
        str.getClass();
        return (Intent) getMonetizationNetwork(new Function0<Intent>() { // from class: com.appsflyer.internal.AFj1jSDK.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: K_, reason: merged with bridge method [inline-methods] */
            public final Intent invoke() {
                return AFj1jSDK.this.getCurrencyIso4217Code.putExtra(str, j2);
            }
        }, w.D("Error while trying to write ", str, " extra to intent"), null, true);
    }

    public final String getRevenue(@NotNull final String str) {
        str.getClass();
        return (String) getMonetizationNetwork(new Function0<String>() { // from class: com.appsflyer.internal.AFj1jSDK.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return AFj1jSDK.this.getCurrencyIso4217Code.getStringExtra(str);
            }
        }, w.D("Error while trying to read ", str, " extra from intent"), null, true);
    }

    public final boolean getMonetizationNetwork(@NotNull final String str) {
        str.getClass();
        Boolean bool = (Boolean) getMonetizationNetwork(new Function0<Boolean>() { // from class: com.appsflyer.internal.AFj1jSDK.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(AFj1jSDK.this.getCurrencyIso4217Code.hasExtra(str));
            }
        }, w.D("Error while trying to check presence of ", str, " extra from intent"), Boolean.TRUE, true);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }
}
