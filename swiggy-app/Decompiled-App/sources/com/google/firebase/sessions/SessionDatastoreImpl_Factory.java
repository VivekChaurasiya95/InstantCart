package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Background"})
@DaggerGenerated
public final class SessionDatastoreImpl_Factory implements Factory<SessionDatastoreImpl> {
    private final javax.inject.a appContextProvider;
    private final javax.inject.a backgroundDispatcherProvider;

    public SessionDatastoreImpl_Factory(javax.inject.a aVar, javax.inject.a aVar2) {
        this.appContextProvider = aVar;
        this.backgroundDispatcherProvider = aVar2;
    }

    public static SessionDatastoreImpl_Factory create(javax.inject.a aVar, javax.inject.a aVar2) {
        return new SessionDatastoreImpl_Factory(aVar, aVar2);
    }

    public static SessionDatastoreImpl newInstance(Context context, CoroutineContext coroutineContext) {
        return new SessionDatastoreImpl(context, coroutineContext);
    }

    @Override // com.google.firebase.sessions.dagger.internal.Factory, javax.inject.a
    public SessionDatastoreImpl get() {
        return newInstance((Context) this.appContextProvider.get(), (CoroutineContext) this.backgroundDispatcherProvider.get());
    }
}
