package io.ktor.client.engine.okhttp;

import io.ktor.http.m;
import java.util.List;
import java.util.Set;
import okhttp3.Headers;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Headers f85877c;

    public f(Headers headers) {
        this.f85877c = headers;
    }

    @Override // io.ktor.util.h
    public final Set a() {
        return this.f85877c.toMultimap().entrySet();
    }

    @Override // io.ktor.util.h
    public final boolean c() {
        return true;
    }

    @Override // io.ktor.util.h
    public final List d(String str) {
        str.getClass();
        List<String> listValues = this.f85877c.values(str);
        if (listValues.isEmpty()) {
            return null;
        }
        return listValues;
    }
}
