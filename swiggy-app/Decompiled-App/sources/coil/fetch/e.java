package coil.fetch;

import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f13196a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DataSource f13197c;

    public e(Drawable drawable, boolean z, DataSource dataSource) {
        this.f13196a = drawable;
        this.b = z;
        this.f13197c = dataSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f13196a, eVar.f13196a) && this.b == eVar.b && this.f13197c == eVar.f13197c;
    }

    public final int hashCode() {
        return this.f13197c.hashCode() + w.c(this.f13196a.hashCode() * 31, 31, this.b);
    }
}
