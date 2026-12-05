package in.swiggy.android.menupage.receiver;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.appevents.cloudbridge.c;
import com.payu.otpparser.d;
import in.swiggy.android.analytics.interfaces.a;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/menupage/receiver/MenuSharedReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuSharedReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f56534a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        c.z(this, context);
        if (intent != null) {
            ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT");
            Bundle extras = intent.getExtras();
            String string = extras != null ? extras.getString(CollectionLinkProcessor.QUERY_PARAM_REST_ID, "") : null;
            a aVar = this.f56534a;
            if (aVar == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            in.swiggy.android.analytics.gtm.c cVarQ = aVar.q("menu", "click-share-source", string, "-", d.G(componentName != null ? componentName.getPackageName() : null));
            a aVar2 = this.f56534a;
            if (aVar2 != null) {
                aVar2.d(cVarQ);
            } else {
                Intrinsics.l("eventHandler");
                throw null;
            }
        }
    }
}
