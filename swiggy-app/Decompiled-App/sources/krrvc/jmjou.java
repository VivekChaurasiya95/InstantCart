package krrvc;

import android.content.Context;
import android.provider.Settings;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class jmjou implements jmjou.rmqfk {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    @NotNull
    public final Lazy f88734cqqlq = LazyKt.lazy(new irjuc());

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou.jmjou f88735irjuc;

    public static final class irjuc extends Lambda implements Function0<Context> {
        public irjuc() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            if (jmjou.this.f88735irjuc == null) {
                return null;
            }
            return jmjou.jmjou.f87239irjuc;
        }
    }

    @Override // jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        this.f88735irjuc = jmjouVar;
    }

    @NotNull
    public final String irjuc() {
        Context context = (Context) this.f88734cqqlq.getF87262a();
        String string = Settings.Secure.getString(context == null ? null : context.getContentResolver(), "android_id");
        string.getClass();
        return string;
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return true;
    }
}
