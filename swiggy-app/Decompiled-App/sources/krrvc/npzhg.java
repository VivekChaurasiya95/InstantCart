package krrvc;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes8.dex */
public class npzhg implements jmjou.rmqfk {

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public jmjou.jmjou f88742chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public zihjx f88743cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public Context f88744irjuc;

    public static String chmha() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    public static String cqqlq() {
        return Build.MANUFACTURER;
    }

    @Override // jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        jmjouVar.getClass();
        this.f88744irjuc = jmjou.jmjou.f87239irjuc;
        this.f88743cqqlq = (zihjx) jmjouVar.irjuc(zihjx.class);
        this.f88742chmha = jmjouVar;
    }

    public final Context irjuc() {
        if (this.f88744irjuc == null) {
            this.f88742chmha.getClass();
            this.f88744irjuc = jmjou.jmjou.f87239irjuc;
        }
        return this.f88744irjuc;
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return true;
    }
}
