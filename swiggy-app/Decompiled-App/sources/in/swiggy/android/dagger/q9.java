package in.swiggy.android.dagger;

import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class q9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.services.c f40207a;

    public q9(Optional optional) {
        optional = optional.isPresent() ? optional : null;
        this.f40207a = optional != null ? (in.swiggy.android.services.c) optional.get() : null;
    }
}
