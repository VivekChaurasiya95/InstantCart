package com.amazon.identity.auth.device.interactive;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.api.workflow.ListenerNotFoundException;
import com.amazon.identity.auth.device.api.workflow.RequestContext;
import com.amazon.identity.auth.device.interactive.InteractiveListener;
import com.google.gson.internal.c;
import l.a;

/* JADX INFO: loaded from: classes3.dex */
public abstract class InteractiveRequest<T extends InteractiveListener<S, U, V>, S, U, V> implements InteractiveAPI, InteractiveListener<S, U, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RequestContext f14821a;

    public static abstract class Builder<W extends InteractiveRequest<?, ?, ?, ?>> {
        protected RequestContext requestContext;

        public Builder(RequestContext requestContext) {
            if (requestContext != null) {
                this.requestContext = requestContext;
            } else {
                c.t("A RequestContext is necessary for making interactive requests");
                throw null;
            }
        }

        public abstract W build();
    }

    public InteractiveRequest(RequestContext requestContext) {
        setRequestContext(requestContext);
    }

    public void assertListenerPresent() throws ListenerNotFoundException {
        this.f14821a.assertListenerPresent(this);
    }

    public Context getContext() {
        return this.f14821a.getContext();
    }

    public abstract Class<T> getListenerClass();

    public RequestContext getRequestContext() {
        return this.f14821a;
    }

    public Bundle getRequestExtras() {
        return null;
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveListener, com.amazon.identity.auth.device.api.CancellableListener
    public void onCancel(U u) {
        this.f14821a.getAggregateListener(this).onCancel(u);
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveListener, com.amazon.identity.auth.device.api.CancellableListener, com.amazon.identity.auth.device.api.Listener
    public void onError(V v) {
        this.f14821a.getAggregateListener(this).onError(v);
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveListener
    public void onRequestCancel(Context context, InteractiveRequestRecord interactiveRequestRecord, a aVar) {
        this.f14821a.getAggregateListener(this).onRequestCancel(context, interactiveRequestRecord, aVar);
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveListener
    public void onRequestCompletion(Context context, InteractiveRequestRecord interactiveRequestRecord, Uri uri) {
        this.f14821a.getAggregateListener(this).onRequestCompletion(context, interactiveRequestRecord, uri);
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveListener
    public void onRequestError(Context context, InteractiveRequestRecord interactiveRequestRecord, Exception exc) {
        this.f14821a.getAggregateListener(this).onRequestError(context, interactiveRequestRecord, exc);
    }

    @Override // com.amazon.identity.auth.device.interactive.InteractiveListener, com.amazon.identity.auth.device.api.CancellableListener, com.amazon.identity.auth.device.api.Listener
    public void onSuccess(S s) {
        this.f14821a.getAggregateListener(this).onSuccess(s);
    }

    public void setRequestContext(RequestContext requestContext) {
        if (requestContext != null) {
            this.f14821a = requestContext;
        } else {
            c.t("requestContext must be non-null");
        }
    }
}
