package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.startup.AppInitializer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class EmojiCompatInitializer implements androidx.startup.a {
    @Override // androidx.startup.a
    public final Object create(Context context) {
        s sVar = new s(new l(context));
        sVar.b = 1;
        if (i.f10571k == null) {
            synchronized (i.f10570j) {
                try {
                    if (i.f10571k == null) {
                        i.f10571k = new i(sVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Lifecycle lifecycle = ((LifecycleOwner) AppInitializer.c(context).d(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.addObserver(new j(this, lifecycle));
        return Boolean.TRUE;
    }

    @Override // androidx.startup.a
    public final List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
