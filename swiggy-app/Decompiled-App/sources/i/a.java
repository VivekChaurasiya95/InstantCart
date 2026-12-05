package i;

import android.content.Context;
import android.net.Uri;
import com.amazon.identity.auth.device.interactive.InteractiveListener;
import com.amazon.identity.auth.device.interactive.InteractiveRequestRecord;
import defpackage.w;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements InteractiveListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27495a;
    public final Set b;

    public a(String str, Set set) {
        this.f27495a = str;
        set = set == null ? Collections.EMPTY_SET : set;
        this.b = set;
        for (InteractiveListener interactiveListener : set) {
            if (!str.equals(interactiveListener.getRequestType())) {
                com.google.gson.internal.c.p(w.v("AggregateInteractiveListener created for request type \"", str, "\" but received listener with request type \""), interactiveListener.getRequestType(), "\"");
                throw null;
            }
        }
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveAPI
    public final String getRequestType() {
        return this.f27495a;
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveListener, com.amazon.identity.auth.device.api.CancellableListener
    public final void onCancel(Object obj) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((InteractiveListener) it.next()).onCancel(obj);
        }
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveListener, com.amazon.identity.auth.device.api.CancellableListener, com.amazon.identity.auth.device.api.Listener
    public final void onError(Object obj) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((InteractiveListener) it.next()).onError(obj);
        }
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveListener
    public final void onRequestCancel(Context context, InteractiveRequestRecord interactiveRequestRecord, l.a aVar) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((InteractiveListener) it.next()).onRequestCancel(context, interactiveRequestRecord, null);
        }
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveListener
    public final void onRequestCompletion(Context context, InteractiveRequestRecord interactiveRequestRecord, Uri uri) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((InteractiveListener) it.next()).onRequestCompletion(context, interactiveRequestRecord, uri);
        }
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveListener
    public final void onRequestError(Context context, InteractiveRequestRecord interactiveRequestRecord, Exception exc) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((InteractiveListener) it.next()).onRequestError(context, interactiveRequestRecord, exc);
        }
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveListener, com.amazon.identity.auth.device.api.CancellableListener, com.amazon.identity.auth.device.api.Listener
    public final void onSuccess(Object obj) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((InteractiveListener) it.next()).onSuccess(obj);
        }
    }
}
