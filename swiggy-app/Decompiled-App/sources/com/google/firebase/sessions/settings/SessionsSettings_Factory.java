package com.google.firebase.sessions.settings;

import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import javax.inject.a;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Blocking", "com.google.firebase.annotations.concurrent.Background"})
@DaggerGenerated
public final class SessionsSettings_Factory implements Factory<SessionsSettings> {
    private final a backgroundDispatcherProvider;
    private final a blockingDispatcherProvider;
    private final a firebaseAppProvider;
    private final a firebaseInstallationsApiProvider;

    public SessionsSettings_Factory(a aVar, a aVar2, a aVar3, a aVar4) {
        this.firebaseAppProvider = aVar;
        this.blockingDispatcherProvider = aVar2;
        this.backgroundDispatcherProvider = aVar3;
        this.firebaseInstallationsApiProvider = aVar4;
    }

    public static SessionsSettings_Factory create(a aVar, a aVar2, a aVar3, a aVar4) {
        return new SessionsSettings_Factory(aVar, aVar2, aVar3, aVar4);
    }

    public static SessionsSettings newInstance(FirebaseApp firebaseApp, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, FirebaseInstallationsApi firebaseInstallationsApi) {
        return new SessionsSettings(firebaseApp, coroutineContext, coroutineContext2, firebaseInstallationsApi);
    }

    @Override // com.google.firebase.sessions.dagger.internal.Factory, javax.inject.a
    public SessionsSettings get() {
        return newInstance((FirebaseApp) this.firebaseAppProvider.get(), (CoroutineContext) this.blockingDispatcherProvider.get(), (CoroutineContext) this.backgroundDispatcherProvider.get(), (FirebaseInstallationsApi) this.firebaseInstallationsApiProvider.get());
    }
}
