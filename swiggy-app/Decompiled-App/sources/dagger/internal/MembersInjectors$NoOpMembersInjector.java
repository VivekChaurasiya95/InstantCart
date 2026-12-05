package dagger.internal;

/* JADX INFO: loaded from: classes.dex */
enum MembersInjectors$NoOpMembersInjector implements dagger.b {
    INSTANCE;

    @Override // dagger.b
    public void injectMembers(Object obj) {
        com.facebook.appevents.internal.e.h(obj, "Cannot inject members into a null reference");
    }
}
