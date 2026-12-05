package com.moengage.pushbase.push;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.moengage.core.exceptions.SdkNotInitializedException;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.q;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/moengage/pushbase/push/PushMessageListener;", "", "pushbase_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class PushMessageListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24769a;

    public PushMessageListener() throws SdkNotInitializedException {
        t tVar = q.f24491c;
        if (tVar == null) {
            throw new SdkNotInitializedException("Sdk not initialised for given instance");
        }
        this.f24769a = tVar;
    }

    public boolean a(Context context, Bundle bundle) {
        context.getClass();
        bundle.getClass();
        g.a(this.f24769a.a(), 0, null, null, new com.moengage.pushbase.internal.repository.local.a(this, 22), 7);
        return true;
    }

    public void b(Bundle bundle, FragmentActivity fragmentActivity) {
        bundle.getClass();
        g.a(this.f24769a.a(), 0, null, null, new com.moengage.pushbase.internal.repository.local.a(this, 21), 7);
    }

    public void c(Context context, Bundle bundle) {
        context.getClass();
        bundle.getClass();
        g.a(this.f24769a.a(), 0, null, null, new com.moengage.pushbase.internal.repository.local.a(this, 20), 7);
    }
}
