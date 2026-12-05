package in.swiggy.android.feature.moengage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.moengage.pushbase.push.PushMessageListener;
import in.swiggy.android.notificationkit.iconshortcuts.IconShortcutsBuilder;
import in.swiggy.android.perfmetrics.h;
import org.slf4j.helpers.g;

/* JADX INFO: loaded from: classes.dex */
public final class a extends PushMessageListener {
    public final /* synthetic */ Application b;

    public a(Application application) {
        this.b = application;
    }

    @Override // com.moengage.pushbase.push.PushMessageListener
    public final boolean a(Context context, Bundle bundle) {
        context.getClass();
        bundle.getClass();
        dagger.a aVar = b.f49623a;
        IconShortcutsBuilder iconShortcutsBuilder = aVar != null ? (IconShortcutsBuilder) aVar.get() : null;
        if (iconShortcutsBuilder == null || !iconShortcutsBuilder.isForThisTemplate(bundle)) {
            super.a(context, bundle);
            return true;
        }
        iconShortcutsBuilder.buildAndShow(bundle);
        return false;
    }

    @Override // com.moengage.pushbase.push.PushMessageListener
    public final void b(Bundle bundle, FragmentActivity fragmentActivity) {
        in.swiggy.android.analytics.interfaces.a aVar;
        bundle.getClass();
        dagger.a aVar2 = b.b;
        if (aVar2 != null && (aVar = (in.swiggy.android.analytics.interfaces.a) aVar2.get()) != null) {
            g.S(this.b, bundle, aVar);
        }
        h.f62127i = true;
        super.b(bundle, fragmentActivity);
    }

    @Override // com.moengage.pushbase.push.PushMessageListener
    public final void c(Context context, Bundle bundle) {
        context.getClass();
        bundle.getClass();
        dagger.a aVar = b.f49623a;
        IconShortcutsBuilder iconShortcutsBuilder = aVar != null ? (IconShortcutsBuilder) aVar.get() : null;
        if (iconShortcutsBuilder == null || !iconShortcutsBuilder.isForThisTemplate(bundle)) {
            super.c(context, bundle);
        } else {
            iconShortcutsBuilder.buildAndShow(bundle);
        }
    }
}
