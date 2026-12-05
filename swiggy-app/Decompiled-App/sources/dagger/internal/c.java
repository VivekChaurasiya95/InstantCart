package dagger.internal;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e, dagger.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f27364a;

    public c(Object obj) {
        this.f27364a = obj;
    }

    public static c a(Object obj) {
        com.facebook.appevents.internal.e.h(obj, "instance cannot be null");
        return new c(obj);
    }

    @Override // javax.inject.a
    public final Object get() {
        return this.f27364a;
    }
}
